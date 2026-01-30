package co.edu.usbcali.HollowBank.service.impl;

import co.edu.usbcali.HollowBank.dto.PagoServicioDTO;
import co.edu.usbcali.HollowBank.service.PagoServicioService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class PagoServicioServiceImpl implements PagoServicioService {
    @Service
    public List<PagoServicioDTO> obtenerPagoServicio() {
        return Arrays.asList(
                PagoServicioDTO.builder()
                        .id(1)
                        .usuarioId(1)
                        .servicio("Servicio1")
                        .monto(80000)
                        .fecha("10-09-2023")
                        .build(),
                PagoServicioDTO.builder()
                        .id(2)
                        .usuarioId(2)
                        .servicio("Servicio2")
                        .monto(60000)
                        .fecha("18-09-2023")
                        .build()
        );
    }

    @Override
    public PagoServicioDTO registrarPagoServicio(PagoServicioDTO pagoServicioDTO) throws Exception {
        if(pagoServicioDTO == null) {
            throw new Exception("El pagp Servicio no puede estar nulo");
        }

        if(pagoServicioDTO.getId() == null || pagoServicioDTO.getId().isEmpty()) {
            throw new Exception("El id del pago servicio no puede estar nulo");
        }

        if (pagoServicioDTO.getUsuarioId() == null || pagoServicioDTO.getUsuarioId().isEmpty()){
            throw new Exception("El id del usuario del pago servicio no puede estar nulo");
        }

        if (pagoServicioDTO.getServicio() == null || pagoServicioDTO.getServicio().isEmpty()){
            throw new Exception("El servicio del pago servicio no puede estar nulo");
        }

        if (pagoServicioDTO.getMonto() == null){
            throw new Exception("El monto del pago servicio no puede estar nulo");
        }

        if (pagoServicioDTO.getFecha() == null || pagoServicioDTO.getUsuarioId().isEmpty()){
            throw new Exception("La fecha del pago servicio no puede estar nulo");
        }
        return pagoServicioDTO;
    }
}
