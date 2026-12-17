package se.yrgo.orderSystem.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import se.yrgo.orderSystem.controller.PurchaseOrderController;
import se.yrgo.orderSystem.data.PurchaseOrderRepository;
import se.yrgo.orderSystem.data.SupplierRepository;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.PurchaseOrder;
import se.yrgo.orderSystem.domain.PurchaseOrderLine;
import se.yrgo.orderSystem.domain.Supplier;
import se.yrgo.orderSystem.dto.PurchaseOrderDto;
import se.yrgo.orderSystem.dto.PurchaseOrderLineDto;
import se.yrgo.orderSystem.dto.PurchaseOrderSummaryDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {
    private final PurchaseOrderRepository repository;
    private final SupplierRepository supplierRepository;
    private final RestClient employeeClient = RestClient.create("http://host.docker.internal:8083");
    private final PurchaseOrderLineService purchaseOrderLineService;

    public PurchaseOrderServiceImpl(PurchaseOrderRepository repository, SupplierRepository supplierRepository, PurchaseOrderLineService purchaseOrderLineService) {
        this.repository = repository;
        this.supplierRepository = supplierRepository;
        this.purchaseOrderLineService = purchaseOrderLineService;
    }

    @Transactional
    @Override
    public PurchaseOrderDto createPurchaseOrder(PurchaseOrderController.CreatePurchaseOrderRequest request) throws NotFoundException, ResponseStatusException {
        // Check that the supplier exists
        Optional<Supplier> maybeSupplier = supplierRepository.findById(request.supplierId());

        if (maybeSupplier.isEmpty()) {
            throw new NotFoundException("Supplier " + request.supplierId() + " not found.");
        }
        Supplier supplier = maybeSupplier.get();

        // Get employee from employee service, check that the service works and that the employee exists
        try {
            employeeClient.get()
                    .uri("/employees/{id}", request.employeeId())
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.NotFound e) {
            throw new NotFoundException("Employee " + request.employeeId() + " not found.");
        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Employee service is not available");
        }

        PurchaseOrder order = new PurchaseOrder();
        LocalDate orderDate = LocalDate.now();
        LocalDate eta = orderDate.plusDays(7);

        order.setEmployeeId(request.employeeId());
        order.setSupplier(supplier);
        order.setOrderDate(orderDate);
        order.setEta(eta);
        order.setStatus(OrderStatus.ORDERED);

        if (request.orderLines() == null || request.orderLines().isEmpty()) {
            throw new IllegalArgumentException("An order must contain at least one product.");
        }

        PurchaseOrder savedOrder = repository.save(order);

        for (PurchaseOrderController.OrderLineRequest lineRequest : request.orderLines()) {
            Long articleId = lineRequest.articleId();
            int quantity = lineRequest.quantity();
            purchaseOrderLineService.createPurchaseOrderLine(savedOrder.getId(), articleId, quantity);
        }
        List<PurchaseOrderLineDto> purchaseOrderLineListDto = new ArrayList<>();
        List<PurchaseOrderLine> purchaseOrderLineList = savedOrder.getPurchaseOrderLineList();
        for(PurchaseOrderLine line : purchaseOrderLineList){
            PurchaseOrderLineDto lineDto = new PurchaseOrderLineDto(
                    line.getId(),
                    line.getArticleId(),
                    line.getQuantity()
            );
            purchaseOrderLineListDto.add(lineDto);
        }
        PurchaseOrderDto orderDto = new PurchaseOrderDto(
                savedOrder.getId(),
                savedOrder.getEmployeeId(),
                savedOrder.getSupplier().getId(),
                savedOrder.getOrderDate(),
                savedOrder.getEta(),
                savedOrder.getStatus(),
                purchaseOrderLineListDto);

        return orderDto;
    }

    @Override
    public List<PurchaseOrderSummaryDto> getAll() {
        // Use purchase order summary dto (don't show the details aka order lines).
        return repository.findAll()
                .stream()
                .map(order -> new PurchaseOrderSummaryDto(
                        order.getId(),
                        order.getEmployeeId(),
                        order.getSupplier().getId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getStatus())).toList();
    }

    @Override
    public PurchaseOrderDto getById(Long id) throws NotFoundException {
        Optional<PurchaseOrder> maybeOrder = repository.findById(id);
        if (maybeOrder.isEmpty()) {
            throw new NotFoundException("Order " + id + " not found.");
        }
        PurchaseOrder order = maybeOrder.get();

        // Here we use the "normal" Dto to get even the details, i.e., lines.
        List<PurchaseOrderLineDto> purchaseOrderLineListDto = new ArrayList<>();
        List<PurchaseOrderLine> purchaseOrderLineList = order.getPurchaseOrderLineList();
        for(PurchaseOrderLine line : purchaseOrderLineList){
            PurchaseOrderLineDto lineDto = new PurchaseOrderLineDto(
                    line.getId(),
                    line.getArticleId(),
                    line.getQuantity()
            );
            purchaseOrderLineListDto.add(lineDto);
        }
        PurchaseOrderDto dto = new PurchaseOrderDto(
                order.getId(),
                order.getEmployeeId(),
                order.getSupplier().getId(),
                order.getOrderDate(),
                order.getEta(),
                order.getStatus(),
                purchaseOrderLineListDto);

        return dto;
    }

    @Override
    public List<PurchaseOrderSummaryDto> getByEmployeeId(Long employeeId) {
        // Use the summary dto, so no details (lines) as shown.
        return repository.findByEmployeeId(employeeId)
                .stream()
                .map(order -> new PurchaseOrderSummaryDto(
                        order.getId(),
                        order.getEmployeeId(),
                        order.getSupplier().getId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getStatus())).toList();
    }

    @Override
    public List<PurchaseOrderSummaryDto> getBySupplierId(Long supplierId) {
        return repository.findBySupplierId(supplierId)
                .stream()
                .map(order -> new PurchaseOrderSummaryDto(
                        order.getId(),
                        order.getEmployeeId(),
                        order.getSupplier().getId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getStatus())).toList();
    }

    @Override
    public List<PurchaseOrderSummaryDto> getByOrderDate(LocalDate date) {
        return repository.findByOrderDate(date)
                .stream()
                .map(order -> new PurchaseOrderSummaryDto(
                        order.getId(),
                        order.getEmployeeId(),
                        order.getSupplier().getId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getStatus())).toList();
    }

    @Override
    public int updateStatus(OrderStatus status, Long id) throws NotFoundException {
        Optional<PurchaseOrder> maybeOrder = repository.findById(id);
        if (maybeOrder.isEmpty()) {
            throw new NotFoundException("Order " + id + " not found.");
        }
        return repository.updateOrderStatus(status, id);
    }
}
