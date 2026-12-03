package app.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.entities.Paciente;
import app.service.IPacienteService;
import app.service.impl.PacienteService;
import dto.ApiResponseSuccessDto;
import dto.response.PacienteResponseDto;
import mapper.PacienteMapper;

@RestController //Convierte a mi clase en la puerta de entrada
@RequestMapping("/pacientes") //como debe iniciar la ruta de la solicitud para que la escuche estecontroller
public class PacienteController {

	@Autowired  // Esta anotacion INYECTA el BEAN que creo spring en nuestro atributo/variable "service"
	private  IPacienteService service;  //Creamos un atributo/variable para usar la isntancia (bean) que creo spring.
										
	
	 // GET localhost:8080/pacientes"
	 @GetMapping
	 public ResponseEntity<ApiResponseSuccessDto<List<PacienteResponseDto>>> findAllPacientes() {
        List<PacienteResponseDto> pacientesDTO = service.findAll();
      
        ApiResponseSuccessDto<List<PacienteResponseDto>> resp = new ApiResponseSuccessDto<>(
                true,
                pacientesDTO.isEmpty() ? "No hay pacientes registrados" : "Lista de pacientes",
                pacientesDTO
        );

        return ResponseEntity.ok(resp);
    }

	 
	
	
	 
}
