package org.example.servletdb.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.servletdb.domainModel.Inhabitant;

import java.io.InputStream;
import java.util.List;
import java.util.Optional;

public class Deserializer {
    ObjectMapper objectmapper;

    public Deserializer(ObjectMapper objectmapper) {
        this.objectmapper = objectmapper;
    }

    public List<Inhabitant> toInhabitantList() {
        return Optional.ofNullable(getClass().getClassLoader().getResourceAsStream("inhabitants.json"))
                .map(this::deserailizeFromJsonToInhabitant)
                .orElseThrow(() -> new RuntimeException("There is no such file"));
    }

    private List<Inhabitant> deserailizeFromJsonToInhabitant(InputStream inputStream) {
        try (inputStream) {
            return objectmapper.readValue(inputStream, new TypeReference<>() {
            });
        } catch (Exception e) {
            throw new RuntimeException("Mapping error", e);
        }
    }
}
