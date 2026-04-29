package com.codewithmosh.store.exceptions;

public class OrdersNotFoundException extends RuntimeException {
    public OrdersNotFoundException() {
        super("Orders not found");
    }
}
