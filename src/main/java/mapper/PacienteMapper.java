package mapper;

import app.entities.Paciente;
import dto.DtoPaciente;
import dto.request.PacienteRequestDto;
import dto.response.PacienteResponseDto;

public class PacienteMapper {

	//Este metodo convierte una entidad PACIENTE en un pacienteDto
	public static DtoPaciente toDto(Paciente paciente) {
		
		DtoPaciente dtoPaciente = new DtoPaciente();
		
		dtoPaciente.setApellido(paciente.getApellido());
		dtoPaciente.setNombre(paciente.getNombre());
		dtoPaciente.setTelefono(paciente.getTelefono());
		
		return dtoPaciente;
	}
	
	
	//Este metodo convierte un dto PACIENTE en una entidad PACIENTE
	public static Paciente toEntity(DtoPaciente pacienteDto) {
		Paciente paciente = new Paciente();
		paciente.setNombre(pacienteDto.getNombre());
		paciente.setApellido(pacienteDto.getApellido());
		paciente.setTelefono(pacienteDto.getTelefono());
		
		return paciente;
	}
	
	
	public static PacienteResponseDto toResponseDto(Paciente paciente) {
        PacienteResponseDto dto = new PacienteResponseDto();
        dto.setId(paciente.getId());
        dto.setNombre(paciente.getNombre());
        dto.setApellido(paciente.getApellido());
        dto.setDni(paciente.getDni());
        dto.setEmail(paciente.getEmail());
        dto.setVersion(paciente.getVersion()); 
        dto.setActivo(paciente.isActive());
        return dto;
    }
	
    public static Paciente fromDto(PacienteRequestDto dto) {
        Paciente paciente = new Paciente();
        paciente.setNombre(dto.getNombre());
        paciente.setApellido(dto.getApellido());
        paciente.setDni(dto.getDni());
        paciente.setEmail(dto.getEmail());
        paciente.setFechaNacimiento(dto.getFechaNacimiento());
        paciente.setTelefono(dto.getTelefono());
        paciente.setActive(dto.isActivo());
        return paciente;
    }
}
