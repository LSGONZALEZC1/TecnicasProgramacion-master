package co.edu.usbcali.HollowBank.service.impl;

import co.edu.usbcali.HollowBank.dto.AdministradorDTO;
import co.edu.usbcali.HollowBank.service.AdministradorService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

public class AdministradorServiceImpl implements AdministradorService {
    @Override
    public List<AdministradorDTO> obtenerAdministrador() {
        return Arrays.asList(
                AdministradorDTO.builder()
                        .id(1)
                        .nombre("Esteban")
                        .apellido("Campo")
                        .salario(2000000.00)
                        .telefono(333333333)
                        .build(),
                AdministradorDTO.builder()
                        .id(2)
                        .nombre("Andre")
                        .apellido("Hernandez")
                        .salario(3000000.00)
                        .telefono(344444444)
                        .build()
        );

    }

    @Override
    public AdministradorDTO registrarAdministrador(AdministradorDTO administradorDTO) throws Exception {
        if(administradorDTO == null) {
            throw new Exception("El administrador no puede estar nulo");
        }

        if(administradorDTO.getId() == null || administradorDTO.getId().isEmpty()) {
            throw new Exception("El id del administrador no puede estar nulo");
        }

        if(administradorDTO.getNombre() == null || administradorDTO.getNombre().isEmpty()) {
            throw new Exception("El nombre del administrador no puede estar nulo");
        }

        if(administradorDTO.getApellido() == null || administradorDTO.getApellido().isEmpty()) {
            throw new Exception("El apellido del administrador no puede estar nulo");
        }

        if(administradorDTO.getSalario() == null) {
            throw new Exception("El salario del administrador no puede estar nulo");
        }

        if(administradorDTO.getTelefono() == null || administradorDTO.getTelefono().isEmpty()) {
            throw new Exception("El telefono del administrador no puede estar nulo");
        }

        return administradorDTO;

    }
}
