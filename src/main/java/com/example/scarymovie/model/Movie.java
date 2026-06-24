package com.example.scarymovie.model;

public record Movie(
        int id,
        String title,
        int year,
        String parodyFocus,
        String summary
) {
}
