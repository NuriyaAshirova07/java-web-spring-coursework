package az.khazar.library.dto;

public record BookResponse(Long id, String title, String author, int pages, boolean available) {}