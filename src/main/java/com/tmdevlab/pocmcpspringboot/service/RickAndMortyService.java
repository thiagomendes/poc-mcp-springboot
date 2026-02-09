package com.tmdevlab.pocmcpspringboot.service;

import com.tmdevlab.pocmcpspringboot.domain.RickAndMortyRecords;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class RickAndMortyService {

    private final RestClient restClient;

    public RickAndMortyService() {
        this.restClient = RestClient.builder()
                .baseUrl("https://rickandmortyapi.com/api")
                .build();
    }

    @McpTool(description = "Search for Rick and Morty characters by name, status, species, type, or gender. Returns a list of matching characters.")
    public RickAndMortyRecords.CharacterResponse searchCharacters(
            @McpToolParam(description = "The name of the character to filter by", required = false) String name,
            @McpToolParam(description = "The status of the character (Alive, Dead or unknown)", required = false) String status,
            @McpToolParam(description = "The species of the character", required = false) String species,
            @McpToolParam(description = "The type or subspecies of the character", required = false) String type,
            @McpToolParam(description = "The gender of the character (Female, Male, Genderless or unknown)", required = false) String gender) {

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/character")
                        .queryParam("name", name)
                        .queryParam("status", status)
                        .queryParam("species", species)
                        .queryParam("type", type)
                        .queryParam("gender", gender)
                        .build())
                .retrieve()
                .body(RickAndMortyRecords.CharacterResponse.class);
    }

    @McpTool(description = "Search for Rick and Morty episodes by name or episode code. Returns a list of matching episodes.")
    public RickAndMortyRecords.EpisodeResponse searchEpisodes(
            @McpToolParam(description = "The name of the episode to filter by", required = false) String name,
            @McpToolParam(description = "The episode code (e.g., 'S01E01') to filter by", required = false) String episode) {

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/episode")
                        .queryParam("name", name)
                        .queryParam("episode", episode)
                        .build())
                .retrieve()
                .body(RickAndMortyRecords.EpisodeResponse.class);
    }

    @McpTool(description = "Search for Rick and Morty locations by name, type, or dimension. Returns a list of matching locations.")
    public RickAndMortyRecords.LocationResponse searchLocations(
            @McpToolParam(description = "The name of the location to filter by", required = false) String name,
            @McpToolParam(description = "The type of the location", required = false) String type,
            @McpToolParam(description = "The dimension of the location", required = false) String dimension) {

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/location")
                        .queryParam("name", name)
                        .queryParam("type", type)
                        .queryParam("dimension", dimension)
                        .build())
                .retrieve()
                .body(RickAndMortyRecords.LocationResponse.class);
    }
}
