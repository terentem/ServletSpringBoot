package org.example.servletdb;

import org.example.servletdb.dto.ResponseDTO;
import org.example.servletdb.service.InhabitantService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // Замінює @WebServlet
@RequestMapping("/inhabitants")
//@RequiredArgsConstructor
public class InhabitantController {

    private final InhabitantService service;

    public InhabitantController(InhabitantService service) {
        this.service = service;
    }

    @GetMapping // Замінює doGet

    public List<ResponseDTO> getInhabitants() {
        return service.createResponse();
    }
}
