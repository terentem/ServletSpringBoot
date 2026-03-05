package org.example.servletdb.domainModel;

import java.util.List;

public record Inhabitant(
        String type,
        String breed,
        String gender,
        String chipCode,
        String name,
        String color,
        String dwellingSection,
        String passportId,
        String temperament,
        String favoriteMeal,
        String responsiblePerson,
        String registrationDate,
        List<Vaccine> vaccine
) {

}
