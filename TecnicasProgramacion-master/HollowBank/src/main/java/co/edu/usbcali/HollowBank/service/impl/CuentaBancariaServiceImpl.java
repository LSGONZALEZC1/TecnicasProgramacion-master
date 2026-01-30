package co.edu.usbcali.HollowBank.service.impl;

import co.edu.usbcali.HollowBank.dto.CuentaBancariaDTO;
import co.edu.usbcali.HollowBank.service.CuentaBancariaService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

public class CuentaBancariaServiceImpl implements CuentaBancariaService {
    @Override
    public List<CuentaBancariaDTO> obtenerCuentaBancaria() {
        return Arrays.asList(
                CuentaBancariaDTO.builder()
                        .id(1)
                        .usuarioId(1)
                        .nombre("Camila")
                        .apellido("Fernandez")
                        .saldo(900000)
                        .administradorId(1)
                        .build(),
                CuentaBancariaDTO.builder()
                        .id(2)
                        .usuarioId(2)
                        .nombre("Andres")
                        .apellido("Lopez")
                        .saldo(800000)
                        .administradorId(2)
                        .build()
        );

    }

    @Override
    public CuentaBancariaDTO registrarCuentaBancaria(CuentaBancariaDTO cuentaBancariaDTO) throws Exception {
        if(cuentaBancariaDTO == null) {
            throw new Exception("La cuenta bancaria no puede ser nulo");
        }

        if(cuentaBancariaDTO.getId() == null || cuentaBancariaDTO.getId().isEmpty()) {
            throw new Exception("El id de la cuenta bancaria no puede estar nulo");
        }

        if(cuentaBancariaDTO.getUsuarioId() == null || cuentaBancariaDTO.getUsuarioId().isEmpty()) {
            throw new Exception("El id del usuario de la cuenta bancaria  no puede estar nulo");
        }

        if(cuentaBancariaDTO.getNombre() == null || cuentaBancariaDTO.getNombre().isEmpty()) {
            throw new Exception("El nombre del usiario de la cuenta bancaria  no puede estar nulo");
        }

        if(cuentaBancariaDTO.getApellido() == null || cuentaBancariaDTO.getApellido().isEmpty()) {
            throw new Exception("El apellido del usiario de la cuenta bancaria  no puede estar nulo");
        }

        if(cuentaBancariaDTO.getSaldo() == null) {
            throw new Exception("El saldo la cuenta bancaria no puede estar nulo");
        }

        if(cuentaBancariaDTO.getAdministradorId() == null || cuentaBancariaDTO.getAdministradorId().isEmpty()) {
            throw new Exception("El id del administrador de la cuenta bancaria no puede estar nulo");
        }

        return cuentaBancariaDTO;

    }
}