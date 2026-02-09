package com.tmdevlab.pocmcpspringboot.domain;

import java.util.List;

public class RickAndMortyRecords {

    public record Info(int count, int pages, String next, String prev) {
    }

    public record Character(
            int id,
            String name,
            String status,
            String species,
            String type,
            String gender,
            Origin origin,
            LocationRef location,
            String image,
            List<String> episode,
            String url,
            String created) {
    }

    public record Origin(String name, String url) {
    }

    public record LocationRef(String name, String url) {
    }

    public record CharacterResponse(Info info, List<Character> results) {
    }

    public record Location(
            int id,
            String name,
            String type,
            String dimension,
            List<String> residents,
            String url,
            String created) {
    }

    public record LocationResponse(Info info, List<Location> results) {
    }

    public record Episode(
            int id,
            String name,
            String air_date,
            String episode,
            List<String> characters,
            String url,
            String created) {
    }

    public record EpisodeResponse(Info info, List<Episode> results) {
    }
}
