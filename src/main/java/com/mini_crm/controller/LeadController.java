

package com.mini_crm.controller;

import com.mini_crm.dto.CustomerDTO;
import com.mini_crm.dto.LeadDTO;
import com.mini_crm.service.LeadService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/leads")
public class LeadController {

	private final LeadService leadService;

	public LeadController(LeadService leadService) {
		this.leadService = leadService;
	}

	@GetMapping
	public ResponseEntity<List<LeadDTO>> getAll() {
		return ResponseEntity.ok(leadService.getAllLeads());
	}

	@GetMapping("/{id}")
	public ResponseEntity<LeadDTO> getById(@PathVariable Long id) {
		return ResponseEntity.ok(leadService.getLeadById(id));
	}

	@PostMapping
	public ResponseEntity<LeadDTO> create(@Valid @RequestBody LeadDTO dto) {
		LeadDTO created = leadService.createLead(dto);
		return ResponseEntity.created(URI.create("/api/leads/" + created.getId())).body(created);
	}

	@PutMapping("/{id}")
	public ResponseEntity<LeadDTO> update(@PathVariable Long id, @Valid @RequestBody LeadDTO dto) {
		return ResponseEntity.ok(leadService.updateLead(id, dto));
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		leadService.deleteLead(id);
	}

	@PostMapping("/{id}/convert")
	public ResponseEntity<CustomerDTO> convert(@PathVariable Long id) {
		CustomerDTO customer = leadService.convertLeadToCustomer(id);
		return ResponseEntity.ok(customer);
	}
}
