package app.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.entities.Paciente;
import app.service.IPacienteService;
import app.service.impl.PacienteService;
import dto.request.PacienteRequestDto;
import dto.response.ApiResponseSuccessDto;
import dto.response.PacienteResponseDto;
import jakarta.validation.Valid;
import mapper.PacienteMapper;

@RestController //Convierte a mi clase en la puerta de entrada
@RequestMapping("/pacientes") //como debe iniciar la ruta de la solicitud para que la escuche estecontroller
public class PacienteController {

	@Autowired  // Esta anotacion INYECTA el BEAN que creo spring en nuestro atributo/variable "service"
	private  IPacienteService service;  //Creamos un atributo/variable para usar la isntancia (bean) que creo spring.
										
	
	 // GET localhost:8080/pacientes"
	 @GetMapping
	 public ResponseEntity<ApiResponseSuccessDto<List<PacienteResponseDto>>> findAllPacientes() {
        List<PacienteResponseDto> pacientesDTO = service.findAll(); //LLama al metodo del service que trae todos los pacientes
      
        ApiResponseSuccessDto<List<PacienteResponseDto>> resp = new ApiResponseSuccessDto<>( //arma el objeto de respuesta
                true,
                pacientesDTO.isEmpty() ? "No hay pacientes registrados" : "Lista de pacientes",
                pacientesDTO
        );

        return ResponseEntity.ok(resp); //devuelve la respuesta
    }

	 
	 //GET localhost:8080/pacientes/3
	 // Obtener paciente por ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseSuccessDto<PacienteResponseDto>> findPacienteById(@PathVariable("id") Long id) {
      
    	Paciente paciente = service.findById(id); //llama al metodo del service que busca el paciente por ID
    	
    	// ### llevar al service
        PacienteMapper mapper = new PacienteMapper(); //Creamos el mapper
        
        PacienteResponseDto dto = mapper.toResponseDto(paciente);//Convertimos la entidad paciente al DTO paciente
        // ###
        
        ApiResponseSuccessDto<PacienteResponseDto> resp = new ApiResponseSuccessDto<>( //armamos la respuesta al usuario
                true,
                "Paciente encontrado correctamente",
                dto
        );

        return ResponseEntity.ok(resp); //devolvemos la respuesta
    }

    
    //GET localhost:8080/pacientes/porapellido
    // Buscar pacientes ordenados por apellido
    @GetMapping("/porapellido")
    public ResponseEntity<ApiResponseSuccessDto<List<PacienteResponseDto>>> getPacientesOrdenados() {
      
    	List<Paciente> lista = service.findAllOrder(); //llamamos al metodo del service que devuelve pacientes YA ORDENADOS
       
    	// ### llevar al service
        PacienteMapper mapper = new PacienteMapper(); //Creamos el mapper
        
        List<PacienteResponseDto> listaResponse = new ArrayList<>(); //Creamos la lista vacia del DTO 

        for (Paciente p : lista) { //recorremos la lista de entidades
            listaResponse.add(mapper.toResponseDto(p)); //convertimos la entidad en DTO y guardamos en nuestra lista de DTO
        }
        // ### 

        ApiResponseSuccessDto<List<PacienteResponseDto>> resp = new ApiResponseSuccessDto<>( //Armamos la respuesta al usuario
                true,
                listaResponse.isEmpty() ? "No hay pacientes registrados" : "Lista de pacientes ordenados por apellido",
                listaResponse
        );

        return ResponseEntity.ok(resp);
    }

    //GET localhost:8080/pacientes/dni/35689682
    // Buscar por DNI
    @GetMapping("/dni/{numeroDni}")
    public ResponseEntity<ApiResponseSuccessDto<List<PacienteResponseDto>>> getPacienteByDni(@PathVariable String numeroDni) {
        
    	List<Paciente> lista = service.findByDni(numeroDni); //buscamos el paciente por DNI y obtenemos una lista de 1 elemento
    	
        PacienteMapper mapper = new PacienteMapper(); //Creamos el mapper
        
        List<PacienteResponseDto> listaResponse = new ArrayList<>(); //Creamos la lista DTO vacia

        for (Paciente p : lista) {//Recorremos la lista de entidades
            listaResponse.add(mapper.toResponseDto(p));//Convertimos las entidades a DTO y guardamos en la lista de DTO
        }

        ApiResponseSuccessDto<List<PacienteResponseDto>> resp = new ApiResponseSuccessDto<>(//Armamos la respuesta al usuario
                true,
                listaResponse.isEmpty() ? "No se encontraron pacientes con ese DNI" : "Pacientes encontrados",
                listaResponse
        );

        return ResponseEntity.ok(resp); //Devolvemos la respuesta
    }
 
	 
    //GET localhost:8080/pacientes/domain/gmail
    // Buscar por dominio de email
    @GetMapping("/domain/{domainValue}")
    public ResponseEntity<ApiResponseSuccessDto<List<PacienteResponseDto>>> getPacienteByDomainEmail(@PathVariable String domainValue) {
        List<Paciente> lista = service.findByDomainEmail(domainValue); //Invocamos el metodo del service que busca por el dominio de correo
        
        PacienteMapper mapper = new PacienteMapper(); //Creamos el mapper
        List<PacienteResponseDto> listaResponse = new ArrayList<>(); //Creamos la lista de DTO vacia

        for (Paciente p : lista) { //Recorremos la lista de entidades
            listaResponse.add(mapper.toResponseDto(p));//Convertimos la entidad a DTO y guardamos en la lista de DTO
        }

        ApiResponseSuccessDto<List<PacienteResponseDto>> resp = new ApiResponseSuccessDto<>( //Armamos la respuesta al usuario
                true,
                listaResponse.isEmpty() ? "No se encontraron pacientes con ese dominio" : "Pacientes encontrados",
                listaResponse
        );

        return ResponseEntity.ok(resp); //Devolvemos la respuesta
    }
    
    
    //GET localhost:8080/pacientes/cantidad
    // Contar pacientes
    @GetMapping("/cantidad")
    public ResponseEntity<ApiResponseSuccessDto<Long>> getCountPacientes() {
        long cantidad = service.countBy();//LLamamos al metodo que cuenta cuantos pacientes hay

        ApiResponseSuccessDto<Long> resp = new ApiResponseSuccessDto<>( //armamos la respuesta al paciente
                true,
                cantidad == 0 ? "No hay pacientes registrados" : "Cantidad total de pacientes",
                cantidad
        );

        return ResponseEntity.ok(resp); //Devuelvo la respuesta
    }
    
    
    //GET localhost:8080/pacientes/activos
    //Buscar pacientes activos
    @GetMapping("/activos")
    public ResponseEntity<ApiResponseSuccessDto<List<PacienteResponseDto>>> getPacientesActivos() {
        List<Paciente> lista = service.findActivos(); //Invocar el metodo que busca pacientes activos
        
        PacienteMapper mapper = new PacienteMapper(); //mapper
        
        List<PacienteResponseDto> listaResponse = new ArrayList<>(); //creamos la lista de DTO vacia
        
        for (Paciente p : lista) {//recorremos la lista de entidades
            listaResponse.add(mapper.toResponseDto(p)); //Convertimos la entidad en DTO y guardamos en la lista de DTO
        }

        ApiResponseSuccessDto<List<PacienteResponseDto>> resp = new ApiResponseSuccessDto<>(//Armar la respuesta
                true,
                listaResponse.isEmpty() ? "No hay pacientes activos" : "Lista de pacientes activos",
                listaResponse
        );

        return ResponseEntity.ok(resp); //devolvemos la respuesta
    }

    
    //GET localhost:8080/pacientes/activos
    //Buscar pacientes inactivos
    @GetMapping("/inactivos")
    public ResponseEntity<ApiResponseSuccessDto<List<PacienteResponseDto>>> getPacientesInactivos() {
        List<Paciente> lista = service.findInactivos(); //Invocamos el metodo que nos devuelve los pacientes INACTIVOS
        
        PacienteMapper mapper = new PacienteMapper(); //Creamos el mapper
        List<PacienteResponseDto> listaResponse = new ArrayList<>(); //Creamos la lista de DTO vacia
        
        for (Paciente p : lista) { //Recorremos la lista de entidades
            listaResponse.add(mapper.toResponseDto(p));//Convertimos la entidad a DTO y guardamos en la lista de DTO
        }

        ApiResponseSuccessDto<List<PacienteResponseDto>> resp = new ApiResponseSuccessDto<>(//Armamos la respuesta
                true,
                listaResponse.isEmpty() ? "No hay pacientes inactivos" : "Lista de pacientes inactivos",
                listaResponse
        );

        return ResponseEntity.ok(resp); //Devolvemos la respuesta
    }
    
    
    
    //POST localhost:8080/pacientes
    // 🔹 Crear paciente
    @PostMapping
    public ResponseEntity<ApiResponseSuccessDto<PacienteResponseDto>> create(
            @Valid @RequestBody PacienteRequestDto dto) {

        PacienteMapper mapper = new PacienteMapper(); //Creamos el mapper
        
        Paciente entidad = mapper.fromDto(dto); //Convertimos el DTO en una entidad
        
        Paciente nuevo = service.create(entidad); //Creamos el usuario
        
        PacienteResponseDto responseDto = mapper.toResponseDto(nuevo); //convertimos la entidad del paciente recien crado en un DTO

        ApiResponseSuccessDto<PacienteResponseDto> resp = new ApiResponseSuccessDto<>( //armamos la respuesta
                true,
                "Paciente creado correctamente",
                responseDto
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(resp);//devolvemos la respuesta
    }
    
    
    //DELETE localhost:8080/pacientes/1
    // 🔹 Eliminar paciente
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseSuccessDto<String>> deletePaciente(@PathVariable("id") Long id) {
        service.deleteById(id); //Llamo a borrar el paciente con el id recibido

        ApiResponseSuccessDto<String> resp = new ApiResponseSuccessDto<>( //armo la respuesta
                true,
                "Paciente eliminado correctamente",
                "Id: " + id
        );

        return ResponseEntity.ok(resp); //devuelvo la respuesta
    }
    
    
    //PUT localhost:8080/pacientes/6
    // 🔹 Actualizar paciente
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseSuccessDto<PacienteResponseDto>> update(
            @PathVariable("id") Long id,
            @Valid @RequestBody PacienteRequestDto dto) {

        PacienteMapper mapper = new PacienteMapper(); //creamos el mapper
        
        Paciente entidad = mapper.fromDto(dto);//Convertimos el DTO recibido en una entidad
        
        Paciente actualizado = service.update(id, entidad);//Actualizamos la informacion del paciente
        
        PacienteResponseDto responseDto = mapper.toResponseDto(actualizado); //Convertimos la entidad actualziada en un DTO

        ApiResponseSuccessDto<PacienteResponseDto> resp = new ApiResponseSuccessDto<>(//armamos la respuesta
                true,
                "Paciente actualizado correctamente",
                responseDto
        );

        return ResponseEntity.ok(resp); //devolvemos la respuesta
    }    
    
    
}
