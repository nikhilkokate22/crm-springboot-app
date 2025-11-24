package com.mini_crm.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mini_crm.dto.LeadDTO;
import com.mini_crm.entity.Customer;
import com.mini_crm.entity.Lead;
import com.mini_crm.repository.CustomerRepo;
import com.mini_crm.repository.LeadRepo;
import com.mini_crm.security.JwtUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(locations = "classpath:application-test.properties")
class LeadControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private LeadRepo leadRepo;

    @Autowired
    private CustomerRepo customerRepo;

    @Autowired
    private JwtUtils jwtUtils;

    private String jwtToken;
    private LeadDTO testLeadDTO;

    @BeforeEach
    void setUp() throws Exception {
        // Clean up test data
        leadRepo.deleteAll();
        customerRepo.deleteAll();

        // Create JWT token
        jwtToken = jwtUtils.generateToken("admin");

        // Initialize test data
        testLeadDTO = new LeadDTO();
        testLeadDTO.setName("Test Lead");
        testLeadDTO.setEmail("lead@example.com");
        testLeadDTO.setStatus("New");
        testLeadDTO.setCustomerId(null);
    }

    @Test
    void testGetAllLeadsWithValidToken_Returns200() throws Exception {
        // Create sample lead
        Lead lead = new Lead();
        lead.setName("John Lead");
        lead.setEmail("john.lead@example.com");
        lead.setStatus("New");
        leadRepo.save(lead);

        mockMvc.perform(get("/api/leads")
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("John Lead"));
    }

    @Test
    void testGetAllLeadsWithoutToken_Returns401() throws Exception {
        mockMvc.perform(get("/api/leads")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testCreateLeadWithValidData_Returns201() throws Exception {
        MvcResult result = mockMvc.perform(post("/api/leads")
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testLeadDTO)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andReturn();

        String responseBody = result.getResponse().getContentAsString();
        LeadDTO createdLead = objectMapper.readValue(responseBody, LeadDTO.class);

        assertThat(createdLead).isNotNull();
        assertThat(createdLead.getId()).isNotNull();
        assertThat(createdLead.getName()).isEqualTo("Test Lead");
        assertThat(createdLead.getStatus()).isEqualTo("New");
    }

    @Test
    void testCreateLeadWithInvalidEmail_Returns400() throws Exception {
        testLeadDTO.setEmail("invalid-email");

        mockMvc.perform(post("/api/leads")
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testLeadDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testGetLeadByIdWithValidId_Returns200() throws Exception {
        // Create lead
        Lead lead = new Lead();
        lead.setName("Jane Lead");
        lead.setEmail("jane.lead@example.com");
        lead.setStatus("Contacted");
        Lead savedLead = leadRepo.save(lead);

        mockMvc.perform(get("/api/leads/" + savedLead.getId())
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedLead.getId()))
                .andExpect(jsonPath("$.name").value("Jane Lead"));
    }

    @Test
    void testGetLeadByInvalidId_Returns404() throws Exception {
        mockMvc.perform(get("/api/leads/999999")
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void testUpdateLeadWithValidData_Returns200() throws Exception {
        // Create lead
        Lead lead = new Lead();
        lead.setName("Old Lead Name");
        lead.setEmail("old.lead@example.com");
        lead.setStatus("New");
        Lead savedLead = leadRepo.save(lead);

        // Update lead
        LeadDTO updateDTO = new LeadDTO();
        updateDTO.setName("Updated Lead Name");
        updateDTO.setEmail("updated.lead@example.com");
        updateDTO.setStatus("Contacted");

        mockMvc.perform(put("/api/leads/" + savedLead.getId())
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Lead Name"))
                .andExpect(jsonPath("$.status").value("Contacted"));
    }

    @Test
    void testDeleteLeadWithValidId_Returns204() throws Exception {
        // Create lead
        Lead lead = new Lead();
        lead.setName("Lead to Delete");
        lead.setEmail("delete.lead@example.com");
        lead.setStatus("New");
        Lead savedLead = leadRepo.save(lead);

        mockMvc.perform(delete("/api/leads/" + savedLead.getId())
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());

        assertThat(leadRepo.findById(savedLead.getId())).isEmpty();
    }

    @Test
    void testConvertLeadToCustomerWithValidId_Returns200() throws Exception {
        // Create lead
        Lead lead = new Lead();
        lead.setName("Lead to Convert");
        lead.setEmail("convert@example.com");
        lead.setStatus("New");
        Lead savedLead = leadRepo.save(lead);

        MvcResult result = mockMvc.perform(post("/api/leads/" + savedLead.getId() + "/convert")
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andReturn();

        String responseBody = result.getResponse().getContentAsString();
        assertThat(responseBody).isNotEmpty();
        assertThat(responseBody).containsIgnoringCase("name");
        assertThat(responseBody).containsIgnoringCase("email");
    }

    @Test
    void testConvertLeadToCustomerWithInvalidId_Returns404() throws Exception {
        mockMvc.perform(post("/api/leads/999999/convert")
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void testCreateLeadWithExistingCustomer_Returns201() throws Exception {
        // Create customer first
        Customer customer = new Customer();
        customer.setName("Existing Customer");
        customer.setEmail("existing@example.com");
        customer.setPhone("9999999999");
        customer.setCompany("Existing Corp");
        customer.setStatus("Active");
        Customer savedCustomer = customerRepo.save(customer);

        // Create lead linked to customer
        LeadDTO leadWithCustomer = new LeadDTO();
        leadWithCustomer.setName("Lead with Customer");
        leadWithCustomer.setEmail("leadwithcust@example.com");
        leadWithCustomer.setStatus("New");
        leadWithCustomer.setCustomerId(savedCustomer.getId());

        mockMvc.perform(post("/api/leads")
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(leadWithCustomer)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.customerId").value(savedCustomer.getId()));
    }
}
