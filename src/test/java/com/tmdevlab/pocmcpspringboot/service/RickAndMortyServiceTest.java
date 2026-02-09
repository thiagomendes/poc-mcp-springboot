package com.tmdevlab.pocmcpspringboot.service;

import com.tmdevlab.pocmcpspringboot.domain.RickAndMortyRecords;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class RickAndMortyServiceTest {

    @Autowired
    private RickAndMortyService rickAndMortyService;

    @Test
    void contextLoads() {
        assertThat(rickAndMortyService).isNotNull();
    }

    @Test
    void testSearchCharacters() {
        // This test calls the real API. In a real scenario, we should mock RestClient,
        // but for this POC, verifying integration is acceptable.
        RickAndMortyRecords.CharacterResponse response = rickAndMortyService.searchCharacters("Rick Sanchez", null,
                null, null, null);
        assertThat(response).isNotNull();
        assertThat(response.results()).isNotEmpty();
        assertThat(response.results().getFirst().name()).isEqualTo("Rick Sanchez");
    }
}
