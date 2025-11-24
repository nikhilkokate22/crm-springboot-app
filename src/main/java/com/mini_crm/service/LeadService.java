package com.mini_crm.service;

public interface LeadService {
	java.util.List<com.mini_crm.dto.LeadDTO> getAllLeads();

	com.mini_crm.dto.LeadDTO getLeadById(Long id);

	com.mini_crm.dto.LeadDTO createLead(com.mini_crm.dto.LeadDTO dto);

	com.mini_crm.dto.LeadDTO updateLead(Long id, com.mini_crm.dto.LeadDTO dto);

	void deleteLead(Long id);

	// Convert a lead into a customer and return the created CustomerDTO
	com.mini_crm.dto.CustomerDTO convertLeadToCustomer(Long leadId);
}
