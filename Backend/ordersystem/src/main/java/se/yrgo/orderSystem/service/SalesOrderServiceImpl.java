package se.yrgo.orderSystem.service;

import org.springframework.stereotype.Service;
import se.yrgo.orderSystem.controller.SalesOrderController;
import se.yrgo.orderSystem.data.SalesOrderRepository;
import se.yrgo.orderSystem.domain.OrderStatus;
import se.yrgo.orderSystem.domain.SalesOrder;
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
    private final SalesOrderLineService salesOrderLineService;

    public SalesOrderServiceImpl(SalesOrderRepository repository, SalesOrderLineService salesOrderLineService) {
        this.repository = repository;
        this.salesOrderLineService = salesOrderLineService;
    }

    @Override
    public SalesOrderDto createSalesOrder(SalesOrderController.CreateSalesOrderRequest request) throws NotFoundException {

        // Check that the customer exists
        // Optional<Customer> maybecustomer = customerService.getById(customerId);
        if (request.customerId() == null) {
            throw new NotFoundException("Customer " + request.customerId() + " not found." );
        }

        SalesOrder order = new SalesOrder();
        // Set the dates automatically by the system
        LocalDate orderDate = LocalDate.now();
        LocalDate eta = orderDate.plusDays(7);

        // The total price is accumulated by each order line, that adds itself to the order.
        order.setTotalPrice(BigDecimal.ZERO);
        order.setCustomerId(request.customerId());
        order.setOrderDate(orderDate);
        order.setEta(eta);
        order.setStatus(OrderStatus.ORDERED);

        SalesOrder savedOrder = repository.save(order);

        for (SalesOrderController.OrderLineRequest lineRequest : request.orderLines()) {

            // Check that the article exists
            if (lineRequest.articleId() == null) {
                throw new NotFoundException("Product " + lineRequest.articleId() + " not found.");
            }

            Long articleId = lineRequest.articleId();
            int quantity = lineRequest.quantity();
            salesOrderLineService.createSalesOrderLine(savedOrder.getId(), articleId, quantity);
        }

        // TODO: Get all the lines and calculate total price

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
                        order.getStatus())).toList();
    }

    @Override
    public SalesOrderDto getById(Long id) throws NotFoundException {
        Optional<SalesOrder> maybeOrder = repository.findById(id);
        if (maybeOrder.isEmpty()) {
            throw new NotFoundException("Sales order: " + id + " not found.");
        }

        SalesOrder order = maybeOrder.get();
        SalesOrderDto dto = new SalesOrderDto(
                order.getId(),
                order.getCustomerId(),
                order.getOrderDate(),
                order.getEta(),
                order.getTotalPrice(),
                order.getStatus(),
                order.getSalesOrderLineList());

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
                        order.getStatus())).toList();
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
                        order.getStatus())).toList();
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
