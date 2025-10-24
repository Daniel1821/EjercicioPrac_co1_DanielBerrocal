
package Biblioteca.Services;

import java.util.List;
import Biblioteca.Domain.Usuario;

public interface UsuarioServices {
    List<Usuario> listarUsuarios();
    Usuario guardarUsuario(Usuario usuario);
    Usuario obtenerUsuarioPorId(Long id);
    void eliminarUsuario(Long id);
}
