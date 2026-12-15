package se.yrgo.store.controllers.orderdtos;

import java.util.ArrayList;
import java.util.List;

public class OrderForm {
    private Long employeeId;
    private Long supplierId;
    private List<OrderLineForm> lines = new ArrayList<>();
    private Long newArticleId;
    private int newQuantity;

    public OrderForm() {
    }

    public void addLine(OrderLineForm line) {
        lines.add(line);
    }

    public void removeLine(int rowIndex) {
        lines.remove(rowIndex);
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public Long getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    public List<OrderLineForm> getLines() {
        return lines;
    }

    public Long getNewArticleId() {
        return newArticleId;
    }

    public void setNewArticleId(Long newArticleId) {
        this.newArticleId = newArticleId;
    }

    public int getNewQuantity() {
        return newQuantity;
    }

    public void setNewQuantity(int newQuantity) {
        this.newQuantity = newQuantity;
    }
}
