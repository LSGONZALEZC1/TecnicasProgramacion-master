package co.edu.usbcali.HollowBank.service;

import co.edu.usbcali.HollowBank.dto.AdministradorDTO;

import java.util.List;

public interface AdministradorService {
    List<AdministradorDTO> obtenerAdministrador();

    AdministradorDTO registrarAdministrador(AdministradorDTO administradorDTO) throws Exception;
}
