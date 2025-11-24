package com.mini_crm.service.impl;

import com.mini_crm.dto.CustomerDTO;
import com.mini_crm.dto.LeadDTO;
import com.mini_crm.entity.Customer;
import com.mini_crm.entity.Lead;
import com.mini_crm.repository.CustomerRepo;
import com.mini_crm.repository.LeadRepo;
import com.mini_crm.service.LeadService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class LeadServiceImpl implements LeadService {

	private final LeadRepo leadRepo;
	private final CustomerRepo customerRepo;
	private final ModelMapper mapper;

	public LeadServiceImpl(LeadRepo leadRepo, CustomerRepo customerRepo, ModelMapper mapper) {
		this.leadRepo = leadRepo;
		this.customerRepo = customerRepo;
		this.mapper = mapper;
	}

	@Override
	public List<LeadDTO> getAllLeads() {
		return leadRepo.findAll().stream()
				.map(l -> {
					LeadDTO dto = mapper.map(l, LeadDTO.class);
					if (l.getCustomer() != null) dto.setCustomerId(l.getCustomer().getId());
					return dto;
				})
				.collect(Collectors.toList());
	}

	@Override
	public LeadDTO getLeadById(Long id) {
		Lead l = leadRepo.findById(id).orElseThrow(() -> new RuntimeException("Lead not found"));
		LeadDTO dto = mapper.map(l, LeadDTO.class);
		if (l.getCustomer() != null) dto.setCustomerId(l.getCustomer().getId());
		return dto;
	}

	@Override
	public LeadDTO createLead(LeadDTO dto) {
		Lead entity = mapper.map(dto, Lead.class);
		if (dto.getCustomerId() != null) {
			Customer c = customerRepo.findById(dto.getCustomerId()).orElseThrow(() -> new RuntimeException("Customer not found"));
			entity.setCustomer(c);
		}
		Lead saved = leadRepo.save(entity);
		LeadDTO out = mapper.map(saved, LeadDTO.class);
		if (saved.getCustomer() != null) out.setCustomerId(saved.getCustomer().getId());
		return out;
	}

	@Override
	public LeadDTO updateLead(Long id, LeadDTO dto) {
		Lead existing = leadRepo.findById(id).orElseThrow(() -> new RuntimeException("Lead not found"));
		existing.setName(dto.getName());
		existing.setEmail(dto.getEmail());
		existing.setStatus(dto.getStatus());
		if (dto.getCustomerId() != null) {
			Customer c = customerRepo.findById(dto.getCustomerId()).orElseThrow(() -> new RuntimeException("Customer not found"));
			existing.setCustomer(c);
		} else {
			existing.setCustomer(null);
		}
		Lead saved = leadRepo.save(existing);
		LeadDTO out = mapper.map(saved, LeadDTO.class);
		if (saved.getCustomer() != null) out.setCustomerId(saved.getCustomer().getId());
		return out;
	}

	@Override
	public void deleteLead(Long id) {
		leadRepo.deleteById(id);
	}

	@Override
	public CustomerDTO convertLeadToCustomer(Long leadId) {
		Lead lead = leadRepo.findById(leadId).orElseThrow(() -> new RuntimeException("Lead not found"));
		Customer customer = new Customer();
		customer.setName(lead.getName());
		customer.setEmail(lead.getEmail());
		customer.setStatus("Active");
		Customer saved = customerRepo.save(customer);

		lead.setStatus("Converted");
		lead.setCustomer(saved);
		leadRepo.save(lead);

		return mapper.map(saved, CustomerDTO.class);
	}
}
