package com.mini_crm.service;

import com.mini_crm.dto.CustomerDTO;
import com.mini_crm.entity.Customer;
import com.mini_crm.repository.CustomerRepo;
import com.mini_crm.service.impl.CustomerServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepo customerRepo;

    @Mock
    private ModelMapper mapper;

    @InjectMocks
    private CustomerServiceImpl customerService;

    private CustomerDTO customerDTO;
    private Customer customer;

    @BeforeEach
    void setUp() {
        customerDTO = new CustomerDTO();
        customerDTO.setId(1L);
        customerDTO.setName("John Doe");
        customerDTO.setEmail("john@example.com");
        customerDTO.setPhone("1234567890");
        customerDTO.setCompany("Acme Corp");
        customerDTO.setStatus("Active");

        customer = new Customer();
        customer.setId(1L);
        customer.setName("John Doe");
        customer.setEmail("john@example.com");
        customer.setPhone("1234567890");
        customer.setCompany("Acme Corp");
        customer.setStatus("Active");
    }

    @Test
    void testGetAllCustomers() {
        List<Customer> customers = Arrays.asList(customer);
        when(customerRepo.findAll()).thenReturn(customers);
        when(mapper.map(customer, CustomerDTO.class)).thenReturn(customerDTO);

        List<CustomerDTO> result = customerService.getAllCustomers();

        assertEquals(1, result.size());
        assertEquals("John Doe", result.get(0).getName());
        verify(customerRepo, times(1)).findAll();
    }

    @Test
    void testGetCustomerById() {
        when(customerRepo.findById(1L)).thenReturn(Optional.of(customer));
        when(mapper.map(customer, CustomerDTO.class)).thenReturn(customerDTO);

        CustomerDTO result = customerService.getCustomerById(1L);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        verify(customerRepo, times(1)).findById(1L);
    }

    @Test
    void testGetCustomerByIdNotFound() {
        when(customerRepo.findById(999L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> customerService.getCustomerById(999L));
    }

    @Test
    void testCreateCustomer() {
        when(mapper.map(customerDTO, Customer.class)).thenReturn(customer);
        when(customerRepo.save(any(Customer.class))).thenReturn(customer);
        when(mapper.map(customer, CustomerDTO.class)).thenReturn(customerDTO);

        CustomerDTO result = customerService.createCustomer(customerDTO);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        verify(customerRepo, times(1)).save(any(Customer.class));
    }

    @Test
    void testUpdateCustomer() {
        when(customerRepo.findById(1L)).thenReturn(Optional.of(customer));
        when(customerRepo.save(any(Customer.class))).thenReturn(customer);
        when(mapper.map(customer, CustomerDTO.class)).thenReturn(customerDTO);

        CustomerDTO result = customerService.updateCustomer(1L, customerDTO);

        assertNotNull(result);
        verify(customerRepo, times(1)).findById(1L);
        verify(customerRepo, times(1)).save(any(Customer.class));
    }

    @Test
    void testDeleteCustomer() {
        customerService.deleteCustomer(1L);
        verify(customerRepo, times(1)).deleteById(1L);
    }
}
