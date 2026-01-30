package co.edu.usbcali.HollowBank.service;

import co.edu.usbcali.HollowBank.dto.TransaccionDTO;

import java.util.List;

public interface TransaccionService {
    List<TransaccionDTO> obtenerTransaccion();

    TransaccionDTO registrarTransaccion(TransaccionDTO transaccionDTO) throws Exception;
}