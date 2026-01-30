package co.edu.usbcali.HollowBank.service;

import co.edu.usbcali.HollowBank.dto.CuentaBancariaDTO;

import java.util.List;

public interface CuentaBancariaService {
    List<CuentaBancariaDTO> obtenerCuentaBancaria();

    CuentaBancariaDTO registraCuentaBancaria(CuentaBancariaDTO cuentaBancariaDTO) throws Exception;
}
