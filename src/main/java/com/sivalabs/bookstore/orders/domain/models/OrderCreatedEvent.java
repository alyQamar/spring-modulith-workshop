package com.sivalabs.bookstore.orders.domain.models;

import org.springframework.modulith.NamedInterface;

@NamedInterface
public record OrderCreatedEvent(String orderNumber, String productCode, int quantity, Customer customer) {}
