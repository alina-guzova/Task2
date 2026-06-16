package com.huzova.task_2;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.huzova.task_2.entity.Customer;
import com.huzova.task_2.entity.Order;
import com.huzova.task_2.exception.ItemNotFoundException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderMetricsTest {

  private OrderMetrics orderMetrics;
  private List<Order> orders;

  @BeforeEach
  void setUp() {
    orderMetrics = new OrderMetrics();

    orders = OrderTestDataGenerator.orderListGenerator();
  }

  @Test
  void getUniqueListOfCities_shouldReturnUniqueListOfCities(){
    //when
    List<String> actual = orderMetrics.getUniqueListOfCities(orders);

    //then
    assertThat(actual)
      .containsExactlyInAnyOrder("Minsk", "Brest", "Gomel", "Vitebsk", "Grodno");
  }

  @Test
  void getTotalIncome_ShouldReturnTotalIncome(){
    //when
    double actual = orderMetrics.getTotalIncome(orders);

    //then
    assertThat(actual).isEqualTo(2150);
  }

  @Test
  void getTotalIncome_ShouldReturnZeroWhenListIsEmpty() {
    //when
    double actual = orderMetrics.getTotalIncome(List.of());

    //then
    assertThat(actual).isEqualTo(0.0);
  }

  @Test
  void getMostPopularProductBySales_ShouldReturnMostPopularProductBySales(){
    //when
    String actual = orderMetrics.getMostPopularProductBySales(orders);

    //then
    assertThat(actual).isEqualTo("Fiction Book");
  }

  @Test
  void getMostPopularProductBySales_ShouldThrowExceptionWhenListIsEmpty(){
    //given
    orders = List.of();

    //when & then
    assertThatThrownBy(() -> orderMetrics.getMostPopularProductBySales(orders)).
      isInstanceOf(ItemNotFoundException.class);
  }

  @Test
  void getAverageOrderValue_ShouldReturnAverageCheck(){
    //when
    double actual = orderMetrics.getAverageOrderValue(orders);

    //then
    assertThat(actual).isEqualTo(537.5);
  }

  @Test
  void getAverageOrderValue_ShouldReturnZeroWhenListIsEmpty() {
    //when
    double actual = orderMetrics.getAverageOrderValue(List.of());

    //then
    assertThat(actual).isEqualTo(0.0);
  }

  @Test
  void getCustomersWithMoreThanFiveOrders_ShouldReturnSetOfCustomers(){
    //when
    Set<Customer> actual = orderMetrics.getCustomersWithMoreThanFiveOrders(orders);

    Customer expected = Customer.builder()
      .customerId("CUST-05")
      .name("Anna")
      .age(34)
      .city("Gomel")
      .build();

    //then
    assertThat(actual)
      .containsExactly(expected)
      .hasSize(1);
  }

}
