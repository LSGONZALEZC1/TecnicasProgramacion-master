package co.edu.usbcali.HollowBank.service;

import co.edu.usbcali.HollowBank.dto.PagoServicioDTO;

import java.util.List;

public interface PagoServicioService {
    List<PagoServicioDTO> obtenerPagoServicio();

    PagoServicioDTO registrarPagoServicio(PagoServicioDTO pagoServicioDTO) throws Exception;
}
