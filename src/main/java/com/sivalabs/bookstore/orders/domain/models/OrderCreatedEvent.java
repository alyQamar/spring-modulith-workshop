package com.sivalabs.bookstore.orders.domain.models;

import com.sivalabs.bookstore.orders.domain.Customer;
import org.jmolecules.event.annotation.Externalized;

@Externalized("BookStoreExchange::orders.new")
public record OrderCreatedEvent(String orderNumber, String productCode, int quantity, Customer customer) {}
