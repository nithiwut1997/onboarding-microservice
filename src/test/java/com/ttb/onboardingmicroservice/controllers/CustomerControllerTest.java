package com.ttb.onboardingmicroservice.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.ttb.onboardingmicroservice.kafka.producer.CustomerRegisterProducer;
import com.ttb.onboardingmicroservice.models.entities.Customer;
import com.ttb.onboardingmicroservice.models.requests.CustomerRequest;
import com.ttb.onboardingmicroservice.models.responses.CustomerResponse;
import com.ttb.onboardingmicroservice.models.responses.SuccessResponse;
import com.ttb.onboardingmicroservice.services.interfaces.CustomerService;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ExtendWith(SpringExtension.class)
public class CustomerControllerTest {
  @Autowired
  private TestRestTemplate restTemplate;

  @MockBean
  private CustomerService customerService;

  @MockBean
  private CustomerRegisterProducer customerRegisterProducer;

  @Test
  public void getAllCustomer() {
    Customer customer = new Customer("0123456789222");
    List<Customer> customers = Arrays.asList(customer);
    when(customerService.findAll()).thenReturn(customers);

    List<Customer> result = restTemplate.getForObject("/v1/customers/all", List.class);
    assertTrue(!result.isEmpty());
  }

  @Test
  public void getCustomerById() {
    Customer customer = new Customer("1234567890666");
    CustomerResponse customerResponse = new CustomerResponse(customer, "");
    when(customerService.getCustomerById(anyString())).thenReturn(customerResponse);

    CustomerResponse result = restTemplate.getForObject("/v1/customers/1234567890666", CustomerResponse.class);
    assertEquals(customer.getIdNumber(), result.getIdNumber());
    assertEquals(customer.getMobileNo(), result.getMobileNo());
  }

  @Test
  public void registerCustomer() {
    CustomerRequest customerRequest = new CustomerRequest("1663820365781", "firstName", "lastName", "ชื่อทดสอบ",
        "นามสกุลทดสอบ", "1997-04-22", "0881234567", "test@gmail.com", "");
    UUID requestId = customerRequest.getRequestId();
    when(customerRegisterProducer.produce(any(CustomerRequest.class))).thenReturn(requestId);

    HttpEntity<CustomerRequest> entity = new HttpEntity<>(customerRequest);

    SuccessResponse result = restTemplate
        .exchange("/v1/customers/register", HttpMethod.POST, entity, SuccessResponse.class).getBody();

    assertEquals(requestId, result.getRequestId());
  }
}
