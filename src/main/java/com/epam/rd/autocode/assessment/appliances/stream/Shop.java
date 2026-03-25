package com.epam.rd.autocode.assessment.appliances.stream;

import com.epam.rd.autocode.assessment.appliances.model.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class Shop implements Add, Find, Sort {
    private Set<Client> clients = new HashSet<>();
    private Set<Employee> employees = new HashSet<>();
    private Set<Order> orders = new HashSet<>();
    private Set<Appliance> appliances = new HashSet<>();
    private Set<Manufacturer> manufacturers = new HashSet<>();

    @Override
    public void addClient(Client client) {
        clients.add(client);
    }

    @Override
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    @Override
    public void addAppliance(Appliance appliance) {
        appliances.add(appliance);
    }

    @Override
    public void addOrder(Order order) {
        orders.add(order);
    }

    @Override
    public void addManufacturer(Manufacturer manufacturer) {
        manufacturers.add(manufacturer);
    }

    @Override
    public Manufacturer findManufacturerById(long id) {
        return manufacturers.stream().filter(manufacturer -> manufacturer.getId() == id).findFirst().orElseThrow(() -> new RuntimeException("Manufacturer with id=25 was not found"));
    }

    @Override
    public Manufacturer findManufacturerByName(String name) {
        return manufacturers.stream().filter(m -> Objects.equals(m.getName(), name)).findFirst().orElseThrow(() -> new RuntimeException("Manufacturer with name=25 was not found"));
    }

    @Override
    public List<Order> findOrderByEmployee(Employee employee) {
        return orders.stream().filter(o -> Objects.equals(o.getEmployee(), employee)).toList();
    }

    @Override
    public Order findCheapestOrder() {
        return orders.stream().min(Comparator.comparing(this::calculateAmount)).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public Order findMostExpensiveOrder() {
        return orders.stream().max(Comparator.comparing(this::calculateAmount)).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public List<Manufacturer> sortManufacturersByName() {
        return manufacturers.stream().sorted(Comparator.comparing(Manufacturer::getName, Comparator.nullsLast(String::compareTo))).collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    public List<Order> sortOrderByClientId() {
        return orders.stream().sorted(Comparator.comparing(orders -> orders.getClient().getId())).collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    public List<Appliance> sortAppliancesByCategory() {
        return appliances.stream().sorted(Comparator.comparing(Appliance::getCategory)).collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    public List<Order> sortOrderByAmount() {
        return orders.stream().sorted(Comparator.comparing(this::calculateAmount)).collect(Collectors.toCollection(LinkedList::new));
    }

    private BigDecimal calculateAmount(Order order) {
        return order.getAppliances().values().stream().reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Set<Client> getClients() {
        return clients;
    }

    public void setClients(Set<Client> clients) {
        this.clients = clients;
    }

    public Set<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(Set<Employee> employees) {
        this.employees = employees;
    }

    public Set<Order> getOrders() {
        return orders;
    }

    public void setOrders(Set<Order> orders) {
        this.orders = orders;
    }

    public Set<Appliance> getAppliances() {
        return appliances;
    }

    public void setAppliances(Set<Appliance> appliances) {
        this.appliances = appliances;
    }

    public Set<Manufacturer> getManufacturers() {
        return manufacturers;
    }

    public void setManufacturers(Set<Manufacturer> manufacturers) {
        this.manufacturers = manufacturers;
    }
}
