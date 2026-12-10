package app.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import app.entities.Paciente;
import app.exception.ResourceNotFoundException;
import app.repository.PacienteRepository;
import app.service.IPacienteService;
import dto.DtoPaciente;
import dto.response.PacienteResponseDto;
import mapper.PacienteMapper;

@Service
public class PacienteService  implements IPacienteService {

	@Autowired
	private PacienteRepository repository;
	
	@Override
	public List<PacienteResponseDto> findAll() {
		List<Paciente> pacientes = repository.findAll();  // Busca la entidad paciente en al base de datos
		
		List<PacienteResponseDto> pacientesResponse = new ArrayList<>(); //Creamos una lista de dto vacia
		
	    PacienteMapper mapper = new PacienteMapper(); //Creamos el mapper, encargado de convertir la entidad al deto

	    //Recorremos la lista de PACIENTES y la convertirmos en dto y guardamos en la lista de dto
        for (Paciente p : pacientes) {
            PacienteResponseDto dto = mapper.toResponseDto(p); //Aca convierte la entidad en dto
            pacientesResponse.add(dto); // y aca esta guardando el dto en la lista
        }
	        
	    return pacientesResponse; //retornamos la lista de dto
	}

	@Override
	public List<Paciente> findAllOrder() {
		return repository.findByOrderByApellidoAscNombreAsc();
	}

	@Override
	public List<Paciente> findByDni(String dni) {
		return repository.findByDni(dni);
	}

	@Override
	public List<Paciente> findByDomainEmail(String domain) {
		return repository.findByEmailEndingWith(domain);
	}  


	@Override
	public Long countBy() {
		return repository.countBy();
	}

	@Override
	public Paciente create(Paciente paciente) {
		// TODO Auto-generated method stub
		return repository.save(paciente);
	}

	@Override
	public Paciente update(Long id, Paciente paciente) {
		 
		//Busca el paciente si existe
		Paciente existente = repository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con id " + id));
		
		 // actualizar campos
        existente.setNombre(paciente.getNombre());
        existente.setApellido(paciente.getApellido());
        existente.setDni(paciente.getDni());
        existente.setEmail(paciente.getEmail());
        existente.setFechaNacimiento(paciente.getFechaNacimiento());
        existente.setTelefono(paciente.getTelefono());
   
		return repository.save(existente);
	}

	@Override
	public Paciente findById(Long id) {
		// TODO Auto-generated method stub
		return repository.findById(id).get();
	}

	@Override
	public boolean existsById(Long id) {
		// TODO Auto-generated method stub
		return repository.existsById(id);
	}

	@Override
	public void deleteById(Long id) {
		// TODO Auto-generated method stub
		Paciente existente = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paciente no encontrado con id " + id));
		
		repository.deleteById(id);
	}

	@Override
	public List<Paciente> findActivos() {
		// TODO Auto-generated method stub
		return repository.findByActiveFalse();
	}

	@Override
	public List<Paciente> findInactivos() {
		// TODO Auto-generated method stub
		return repository.findByActiveFalse();
	}

	





	
	
}