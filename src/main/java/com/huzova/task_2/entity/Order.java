package com.huzova.task_2.entity;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
@Builder
public class Order {
  private String orderId;
  private LocalDateTime orderDate;
  private Customer customer;
  private List<OrderItem> items;
  private OrderStatus status;
}
