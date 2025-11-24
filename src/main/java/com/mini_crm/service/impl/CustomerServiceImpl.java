package com.mini_crm.service.impl;

import com.mini_crm.dto.CustomerDTO;
import com.mini_crm.entity.Customer;
import com.mini_crm.repository.CustomerRepo;
import com.mini_crm.service.CustomerService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService{

	private final CustomerRepo customerRepo;
	private final ModelMapper mapper;

	public CustomerServiceImpl(CustomerRepo customerRepo, ModelMapper mapper) {
		this.customerRepo = customerRepo;
		this.mapper = mapper;
	}

	@Override
	public List<CustomerDTO> getAllCustomers() {
		return customerRepo.findAll()
				.stream()
				.map(c -> mapper.map(c, CustomerDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public CustomerDTO getCustomerById(Long id) {
		Customer c = customerRepo.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
		return mapper.map(c, CustomerDTO.class);
	}

	@Override
	public CustomerDTO createCustomer(CustomerDTO dto) {
		Customer entity = mapper.map(dto, Customer.class);
		Customer saved = customerRepo.save(entity);
		return mapper.map(saved, CustomerDTO.class);
	}

	@Override
	public CustomerDTO updateCustomer(Long id, CustomerDTO dto) {
		Customer existing = customerRepo.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
		existing.setName(dto.getName());
		existing.setEmail(dto.getEmail());
		existing.setPhone(dto.getPhone());
		existing.setCompany(dto.getCompany());
		existing.setStatus(dto.getStatus());
		Customer saved = customerRepo.save(existing);
		return mapper.map(saved, CustomerDTO.class);
	}

	@Override
	public void deleteCustomer(Long id) {
		customerRepo.deleteById(id);
	}

}
