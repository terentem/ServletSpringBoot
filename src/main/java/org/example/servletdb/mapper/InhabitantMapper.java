package org.example.servletdb.mapper;

import org.example.servletdb.domainModel.Inhabitant;
import org.example.servletdb.domainModel.Vaccine;
import org.example.servletdb.dto.ResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface InhabitantMapper {

    @Mapping(target = "generalInfo.type", source = "type")
    @Mapping(target = "generalInfo.breed", source = "breed")
    @Mapping(target = "generalInfo.name", source = "name")
    @Mapping(target = "generalInfo.dwellingSection", source = "dwellingSection")
    @Mapping(target = "generalInfo.chipCode", source = "chipCode")
    @Mapping(target = "generalInfo.passportId", source = "inhabitant.passportId")
    @Mapping(target = "additionalInfo.color", source = "color")
    @Mapping(target = "additionalInfo.temperament", source = "temperament")
    @Mapping(target = "additionalInfo.favoriteMeal", source = "favoriteMeal")
    @Mapping(target = "vaccines", source = "vaccine")
    @Mapping(target = "responsiblePerson", source = "inhabitant.responsiblePerson")
    @Mapping(target = "registrationDate", source = "inhabitant.registrationDate")
    ResponseDTO toResponseDto(Inhabitant inhabitant);

    default List<Vaccine> mapVaccines(List<Vaccine> value) {
        if (value == null) {
            return List.of();
        }
        return value.stream()
                .map(v -> new Vaccine(v.type(), v.date()))
                .toList();
    }
}
