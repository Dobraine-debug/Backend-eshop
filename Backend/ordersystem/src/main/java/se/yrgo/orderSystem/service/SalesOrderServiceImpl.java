package se.yrgo.orderSystem.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import se.yrgo.orderSystem.controller.SalesOrderController;
import se.yrgo.orderSystem.data.SalesOrderLineRepository;
import se.yrgo.orderSystem.data.SalesOrderRepository;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.SalesOrder;
import se.yrgo.orderSystem.domain.SalesOrderLine;
import se.yrgo.orderSystem.dto.SalesOrderDto;
import se.yrgo.orderSystem.dto.SalesOrderSummaryDto;
import se.yrgo.orderSystem.exceptions.NotFoundException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class SalesOrderServiceImpl implements SalesOrderService {
    private final SalesOrderRepository repository;
    private final SalesOrderLineRepository salesOrderLineRepository;
    private final SalesOrderLineService salesOrderLineService;
    private final RestClient customerClient = RestClient.create("http://host.docker.internal:8081");

    public SalesOrderServiceImpl(SalesOrderRepository repository, SalesOrderLineService salesOrderLineService,
                                 SalesOrderLineRepository salesOrderLineRepository) {
        this.repository = repository;
        this.salesOrderLineRepository = salesOrderLineRepository;

        this.salesOrderLineService = salesOrderLineService;
    }

    @Transactional
    @Override
    public SalesOrderDto createSalesOrder(SalesOrderController.CreateSalesOrderRequest request) throws NotFoundException, ResponseStatusException {

        // Contact customer service and check that the customer exists
        try {
            customerClient.get()
                    .uri("/customers/{id}", request.customerId())
                    .retrieve()
                    .toBodilessEntity();
        } catch (HttpClientErrorException.NotFound e) {
            throw new NotFoundException("Customer " + request.customerId() + " not found.");
        } catch (ResourceAccessException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Customer service is not available");
        }

        SalesOrder order = new SalesOrder();
        // Set the dates automatically by the system
        LocalDate orderDate = LocalDate.now();
        LocalDate eta = orderDate.plusDays(7);

        order.setTotalPrice(BigDecimal.ZERO);
        order.setCustomerId(request.customerId());
        order.setOrderDate(orderDate);
        order.setEta(eta);
        order.setStatus(OrderStatus.ORDERED);

        if (request.orderLines() == null || request.orderLines().isEmpty()) {
            throw new IllegalArgumentException("An order must contain at least one product.");
        }

        SalesOrder savedOrder = repository.save(order);

        for (SalesOrderController.OrderLineRequest lineRequest : request.orderLines()) {
            Long articleId = lineRequest.articleId();
            int quantity = lineRequest.quantity();
            String name = lineRequest.name();
            salesOrderLineService.createSalesOrderLine(savedOrder.getId(), articleId, quantity, name);
        }

        SalesOrderDto orderDto = new SalesOrderDto(
                savedOrder.getId(),
                savedOrder.getCustomerId(),
                savedOrder.getOrderDate(),
                savedOrder.getEta(),
                savedOrder.getTotalPrice(),
                savedOrder.getStatus(),
                new ArrayList<>()
        );

        return orderDto;
    }

    @Override
    public List<SalesOrderSummaryDto> getAll() {
        // Use summary Dto to not get details (line list)
        return repository.findAll()
                .stream()
                .map(order -> new SalesOrderSummaryDto(
                        order.getId(),
                        order.getCustomerId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getTotalPrice(),
                        order.getStatus(),
                        order.getSalesOrderLineList())).toList();
    }

    @Override
    public SalesOrderDto getById(Long id) throws NotFoundException {
        Optional<SalesOrder> maybeOrder = repository.findById(id);

        if (maybeOrder.isEmpty()) {
            throw new NotFoundException("Sales order: " + id + " not found.");
        }
        SalesOrder order = maybeOrder.get();
        List<SalesOrderLine> lines = salesOrderLineRepository.findAllBySalesOrder_Id(order.getId());
        SalesOrderDto dto = new SalesOrderDto(
                order.getId(),
                order.getCustomerId(),
                order.getOrderDate(),
                order.getEta(),
                order.getTotalPrice(),
                order.getStatus(),
                lines);

        return dto;
    }

    @Override
    public List<SalesOrderSummaryDto> getByCustomerId(Long id) {
        // Use summary dto to not get details (line list)
        return repository.findByCustomerId(id)
                .stream()
                .map(order -> new SalesOrderSummaryDto(
                        order.getId(),
                        order.getCustomerId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getTotalPrice(),
                        order.getStatus(),
                        order.getSalesOrderLineList())).toList();
    }

    @Override
    public List<SalesOrderSummaryDto> getByOrderDate(LocalDate date) {
        return repository.findByOrderDate(date)
                .stream()
                .map(order -> new SalesOrderSummaryDto(
                        order.getId(),
                        order.getCustomerId(),
                        order.getOrderDate(),
                        order.getEta(),
                        order.getTotalPrice(),
                        order.getStatus(),
                        order.getSalesOrderLineList())).toList();
    }

    @Override
    public int updateStatus(OrderStatus status, Long id) {
        Optional<SalesOrder> maybeOrder = repository.findById(id);
        if (maybeOrder.isEmpty()) {
            throw new NotFoundException("Sales order " + id + " not found");
        }

        return repository.updateOrderStatus(status, id);
    }
}
