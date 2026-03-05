package org.example.servletdb.dto;

import org.example.servletdb.domainModel.Additionals;
import org.example.servletdb.domainModel.GeneralInfo;
import org.example.servletdb.domainModel.Vaccine;

import java.util.List;

public record ResponseDTO(
        GeneralInfo generalInfo,
        Additionals additionalInfo,
        List<Vaccine> vaccines,
        String responsiblePerson,
        String registrationDate
) {
}
