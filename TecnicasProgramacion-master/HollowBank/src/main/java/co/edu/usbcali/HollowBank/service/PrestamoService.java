package co.edu.usbcali.HollowBank.service;

import co.edu.usbcali.HollowBank.dto.PrestamoDTO;

import java.util.List;

public interface PrestamoService {
    List<PrestamoDTO> obtenerPrestamo();

    PrestamoDTO registrarPrestamo(PrestamoDTO prestamoDTO) throws Exception;
}