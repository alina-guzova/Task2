package com.huzova.task_2.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
@Builder
public class OrderItem {
  private String productName;
  private int quantity;
  private double price;
  private Category category;

  public double getTotalPrice() {
    return quantity * price;
  }
}
