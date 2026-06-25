package com.sivalabs.bookstore.inventory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.modulith.events.ApplicationModuleListener;
import org.springframework.stereotype.Component;

import com.sivalabs.bookstore.orders.domain.models.OrderCreatedEvent;

@Component
class OrderEventsInventoryHandler {
    private static final Logger log = LoggerFactory.getLogger(OrderEventsInventoryHandler.class);
    private final InventoryService inventoryService;

    OrderEventsInventoryHandler(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    //@EventListener
    @ApplicationModuleListener
    void handle(OrderCreatedEvent event) {
        log.info("[Inventory]: Received order created event: {}", event);
        inventoryService.decreaseStockLevel(event.productCode(), event.quantity());
    }
}
