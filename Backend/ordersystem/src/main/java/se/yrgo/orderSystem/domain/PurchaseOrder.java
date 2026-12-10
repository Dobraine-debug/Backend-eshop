package se.yrgo.orderSystem.domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class PurchaseOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long employeeId;

    // supplier_id as a foreign key (refers to Supplier table)
    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    private LocalDate orderDate;
    private LocalDate eta;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @OneToMany(mappedBy = "purchaseOrder", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PurchaseOrderLine> purchaseOrderLineList = new ArrayList<>();

    public PurchaseOrder() {
    }

    public PurchaseOrder(Long employeeId, Supplier supplier, LocalDate orderDate, LocalDate eta) {
        this.employeeId = employeeId;
        this.supplier = supplier;
        this.orderDate = orderDate;
        this.eta = eta;
        this.status = OrderStatus.ORDERED;
    }

    public void allocateSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public void addPurchaseOrderLine(PurchaseOrderLine purchaseOrderLine) {
        this.purchaseOrderLineList.add(purchaseOrderLine);
        purchaseOrderLine.setPurchaseOrder(this);
    }

    public Long getId() {
        return id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public LocalDate getEta() {
        return eta;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<PurchaseOrderLine> getPurchaseOrderLineList() {
        return purchaseOrderLineList;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public void setEta(LocalDate eta) {
        this.eta = eta;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
