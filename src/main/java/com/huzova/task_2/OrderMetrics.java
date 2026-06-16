package com.huzova.task_2;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import com.huzova.task_2.entity.Customer;
import com.huzova.task_2.entity.Order;
import com.huzova.task_2.entity.OrderItem;
import com.huzova.task_2.entity.OrderStatus;
import com.huzova.task_2.exception.ItemNotFoundException;

public class OrderMetrics {

  public List<String> getUniqueListOfCities(List<Order> list) {
    return list.stream()
      .map(order -> order.getCustomer().getCity())
      .distinct()
      .toList();
  }

  public double getTotalIncome(List<Order> list) {
    return list.stream()
      .filter(order -> order.getStatus() == OrderStatus.DELIVERED)
      .flatMap(order -> order.getItems().stream())
      .mapToDouble(OrderItem::getTotalPrice)
      .sum();
  }

  public String getMostPopularProductBySales(List<Order> list) {
    return list.stream()
      .filter(order -> order.getStatus() == OrderStatus.DELIVERED || order.getStatus() == OrderStatus.SHIPPED)
      .flatMap(order -> order.getItems().stream())
      .collect(Collectors.collectingAndThen(

        Collectors.groupingBy(OrderItem::getProductName, Collectors.summingInt(OrderItem::getQuantity)),

        itemMap -> itemMap.entrySet().stream()
          .max(Map.Entry.comparingByValue())
          .map(Map.Entry::getKey)
          .orElseThrow(() -> new ItemNotFoundException("No sales"))
      ));
  }

  public double getAverageOrderValue(List<Order> list) {
    double orderCount = list.stream()
      .filter(order -> order.getStatus() == OrderStatus.DELIVERED)
      .count();

    if (orderCount == 0) {
      return 0.0;
    }
    return getTotalIncome(list) / orderCount;
  }

  public Set<Customer> getCustomersWithMoreThanFiveOrders(List<Order> list) {
    return list.stream()
      .filter(order -> order.getStatus() != OrderStatus.CANCELLED)
      .collect(Collectors.collectingAndThen(

        Collectors.groupingBy(Order::getCustomer, Collectors.counting()),

        customerLongMap -> customerLongMap.entrySet().stream()
          .filter(entry -> entry.getValue() > 5)
          .map(Map.Entry::getKey)
          .collect(Collectors.toSet())
      ));
  }

}
