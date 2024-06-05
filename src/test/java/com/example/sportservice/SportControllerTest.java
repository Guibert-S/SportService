package com.example.sportservice;

import com.example.sportservice.controller.SportController;
import com.example.sportservice.model.Sport;
import com.example.sportservice.repository.SportRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

@WebMvcTest(SportController.class)
public class SportControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SportRepository sportRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup(WebApplicationContext webApplicationContext) {
        mockMvc = webAppContextSetup(webApplicationContext).build();
    }

    @Test
    public void testGetAllSports() throws Exception {
        List<Sport> sports = Arrays.asList(
                new Sport(1, "Football"),
                new Sport(2, "Basketball")
        );

        when(sportRepository.findAll()).thenReturn(sports);

        mockMvc.perform(get("/api/sports"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].sportId").value(1))
                .andExpect(jsonPath("$[0].name").value("Football"))
                .andExpect(jsonPath("$[1].sportId").value(2))
                .andExpect(jsonPath("$[1].name").value("Basketball"));

        verify(sportRepository, times(1)).findAll();
    }

    @Test
    public void testGetSportById() throws Exception {
        Sport sport = new Sport(1, "Football");

        when(sportRepository.findById(1)).thenReturn(java.util.Optional.of(sport));

        mockMvc.perform(get("/api/sports/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.sportId").value(1))
                .andExpect(jsonPath("$.name").value("Football"));
    }

    @Test
    public void testAddSport() throws Exception {
        Sport sport = new Sport(1, "Football");

        when(sportRepository.save(any(Sport.class))).thenReturn(sport);

        mockMvc.perform(post("/api/sports/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sport)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sportId").value(1))
                .andExpect(jsonPath("$.name").value("Football"));
    }

    @Test
    public void testUpdateSport() throws Exception {
        Sport existingSport = new Sport(1, "Football");
        Sport updatedSport = new Sport(1, "Soccer");

        when(sportRepository.findById(1)).thenReturn(java.util.Optional.of(existingSport));
        when(sportRepository.save(any(Sport.class))).thenReturn(updatedSport);

        mockMvc.perform(put("/api/sports/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedSport)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Soccer"));
    }

    @Test
    public void testDeleteSport() throws Exception {
        Sport sport = new Sport(1, "Football");

        when(sportRepository.findById(1)).thenReturn(java.util.Optional.of(sport));
        doNothing().when(sportRepository).delete(sport);

        mockMvc.perform(delete("/api/sports/1"))
                .andExpect(status().isOk());
    }
}
