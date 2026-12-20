package com.example.securitylab.user;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTest {
    @Autowired private MockMvc mockMvc;
    @Autowired private AppUserRepository repository;
    @BeforeEach void cleanDatabase() { repository.deleteAll(); }

    @Test
    void vulnerableEndpointDemonstratesClientControlledRole() throws Exception {
        mockMvc.perform(post("/api/demo/vulnerable-register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\\"email\\":\\"vulnerable@example.com\\",\\"passwordHash\\":\\"Password123!\\",\\"role\\":\\"ADMIN\\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.role", is("ADMIN")));
    }

    @Test
    void secureEndpointDoesNotAllowClientToSetRole() throws Exception {
        mockMvc.perform(post("/api/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\\"email\\":\\"secure@example.com\\",\\"password\\":\\"Password123!\\",\\"role\\":\\"ADMIN\\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.role", is("USER")));
    }

    @Test
    void secureEndpointRejectsInvalidEmail() throws Exception {
        mockMvc.perform(post("/api/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\\"email\\":\\"not-an-email\\",\\"password\\":\\"Password123!\\"}"))
            .andExpect(status().isBadRequest());
    }
}
