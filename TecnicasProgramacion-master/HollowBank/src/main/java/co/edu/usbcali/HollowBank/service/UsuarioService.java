package co.edu.usbcali.HollowBank.service;

import co.edu.usbcali.HollowBank.dto.UsuarioDTO;

import java.util.List;

public interface UsuarioService {
    List<UsuarioDTO> obtenerUsuario();

    UsuarioDTO registrarUsuario(UsuarioDTO usuarioDTO) throws Exception;
}