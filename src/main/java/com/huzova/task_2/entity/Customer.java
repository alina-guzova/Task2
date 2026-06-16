package com.huzova.task_2.entity;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
@Builder
@EqualsAndHashCode
public class Customer {
  private String customerId;
  private String name;
  private String email;
  private LocalDateTime registeredAt;
  private int age;
  private String city;
}
