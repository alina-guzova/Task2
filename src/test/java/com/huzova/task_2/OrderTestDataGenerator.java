package com.huzova.task_2;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.huzova.task_2.entity.Category;
import com.huzova.task_2.entity.Customer;
import com.huzova.task_2.entity.Order;
import com.huzova.task_2.entity.OrderItem;
import com.huzova.task_2.entity.OrderStatus;

public class OrderTestDataGenerator {

  public static List<Order> orderListGenerator(){

    List<Order> orders = new ArrayList<>();

    Customer customer1 = Customer.builder().customerId("CUST-01").name("Alina").age(23).city("Grodno").build();
    Customer customer2 = Customer.builder().customerId("CUST-02").name("Ivan").age(30).city("Minsk").build();
    Customer customer3 = Customer.builder().customerId("CUST-03").name("Elena").age(45).city("Minsk").build();
    Customer customer4 = Customer.builder().customerId("CUST-04").name("Oleg").age(28).city("Vitebsk").build();
    Customer customer5 = Customer.builder().customerId("CUST-05").name("Anna").age(34).city("Gomel").build();
    Customer customer6 = Customer.builder().customerId("CUST-06").name("Jan").age(19).city("Brest").build();
    Customer customer7 = Customer.builder().customerId("CUST-07").name("Maria").age(52).city("Mogilev").build();

    orders.add(Order.builder()
      .orderId("ORD-001")
      .orderDate(LocalDateTime.now().minusDays(1))
      .status(OrderStatus.NEW)
      .customer(customer1)
      .items(List.of(
        OrderItem.builder().productName("Smartphone").quantity(1).price(800.0).category(Category.ELECTRONICS).build(),
        OrderItem.builder().productName("Java Guide").quantity(2).price(45.0).category(Category.BOOKS).build()
      )).build());

    orders.add(Order.builder()
      .orderId("ORD-002")
      .orderDate(LocalDateTime.now().minusDays(3))
      .status(OrderStatus.PROCESSING)
      .customer(customer2)
      .items(List.of(
        OrderItem.builder().productName("Jeans").quantity(2).price(60.0).category(Category.CLOTHING).build(),
        OrderItem.builder().productName("T-Shirt").quantity(3).price(25.0).category(Category.CLOTHING).build()
      )).build());

    orders.add(Order.builder()
      .orderId("ORD-003")
      .orderDate(LocalDateTime.now().minusDays(5))
      .status(OrderStatus.DELIVERED)
      .customer(customer5)
      .items(List.of(
        OrderItem.builder().productName("Perfume").quantity(1).price(120.0).category(Category.BEAUTY).build(),
        OrderItem.builder().productName("Vacuum").quantity(1).price(300.0).category(Category.HOME).build()
      )).build());

    orders.add(Order.builder()
      .orderId("ORD-004")
      .orderDate(LocalDateTime.now().minusDays(2))
      .status(OrderStatus.CANCELLED)
      .customer(customer4)
      .items(List.of(
        OrderItem.builder().productName("Lego Set").quantity(1).price(150.0).category(Category.TOYS).build()
      )).build());

    orders.add(Order.builder()
      .orderId("ORD-005")
      .orderDate(LocalDateTime.now().minusDays(10))
      .status(OrderStatus.DELIVERED)
      .customer(customer5)
      .items(List.of(
        OrderItem.builder().productName("Laptop").quantity(1).price(1500.0).category(Category.ELECTRONICS).build()
      )).build());

    orders.add(Order.builder()
      .orderId("ORD-006")
      .orderDate(LocalDateTime.now().minusHours(5))
      .status(OrderStatus.SHIPPED)
      .customer(customer6)
      .items(List.of(
        OrderItem.builder().productName("Fiction Book").quantity(5).price(15.0).category(Category.BOOKS).build()
      )).build());

    orders.add(Order.builder()
      .orderId("ORD-007")
      .orderDate(LocalDateTime.now().minusDays(4))
      .status(OrderStatus.NEW)
      .customer(customer5)
      .items(List.of(
        OrderItem.builder().productName("Winter Jacket").quantity(1).price(200.0).category(Category.CLOTHING).build()
      )).build());

    orders.add(Order.builder()
      .orderId("ORD-008")
      .orderDate(LocalDateTime.now().minusDays(12))
      .status(OrderStatus.DELIVERED)
      .customer(customer5)
      .items(List.of(
        OrderItem.builder().productName("Desk Lamp").quantity(2).price(40.0).category(Category.HOME).build(),
        OrderItem.builder().productName("Cushion").quantity(4).price(15.0).category(Category.HOME).build()
      )).build());

    orders.add(Order.builder()
      .orderId("ORD-009")
      .orderDate(LocalDateTime.now().minusDays(1))
      .status(OrderStatus.PROCESSING)
      .customer(customer3)
      .items(List.of(
        OrderItem.builder().productName("Headphones").quantity(1).price(100.0).category(Category.ELECTRONICS).build()
      )).build());

    orders.add(Order.builder()
      .orderId("ORD-010")
      .orderDate(LocalDateTime.now().minusHours(12))
      .status(OrderStatus.NEW)
      .customer(customer5)
      .items(List.of(
        OrderItem.builder().productName("Teddy Bear").quantity(1).price(30.0).category(Category.TOYS).build(),
        OrderItem.builder().productName("Socks").quantity(10).price(2.0).category(Category.CLOTHING).build()
      )).build());

    orders.add(Order.builder()
      .orderId("ORD-011")
      .orderDate(LocalDateTime.now().minusDays(8))
      .status(OrderStatus.DELIVERED)
      .customer(customer5)
      .items(List.of(
        OrderItem.builder().productName("History Encyclopedia").quantity(1).price(90.0).category(Category.BOOKS).build()
      )).build());

    return orders;
  }

}
