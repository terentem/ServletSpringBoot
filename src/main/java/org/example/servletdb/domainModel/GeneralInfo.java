package org.example.servletdb.domainModel;

public record GeneralInfo(
        String type,
        String breed,
        String name,
        String dwellingSection,
        String chipCode,
        String passportId
) {
}
