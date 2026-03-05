package org.example.servletdb.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.servletdb.domainModel.Inhabitant;
import org.example.servletdb.dto.ResponseDTO;
import org.example.servletdb.mapper.InhabitantMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//@RequiredArgsConstructor
public class InhabitantService {
    private final InhabitantMapper inhabitantMapper;
    private final ObjectMapper objectmapper;

    public InhabitantService(InhabitantMapper inhabitantMapper, ObjectMapper objectmapper) {
        this.inhabitantMapper = inhabitantMapper;
        this.objectmapper = objectmapper;
    }

    public List<ResponseDTO> createResponse() {

        //delay simulation
        String requestId = "Req-" + System.currentTimeMillis() % 10000;
        System.out.println(">>> [" + requestId + "] Запит отримано. Починаю обробку (затримка 5с)...");
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        //Core of service
        Deserializer deserializer = new Deserializer(objectmapper);
        List<Inhabitant> inhabitantList = deserializer.toInhabitantList();
        System.out.println("<<< [" + requestId + "] Обробка завершена.");
        return inhabitantList.stream()
                .map(inhabitantMapper::toResponseDto)
                .toList();
    }
}




