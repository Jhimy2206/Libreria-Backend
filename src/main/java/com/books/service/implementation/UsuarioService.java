package com.books.service.implementation;

import com.books.model.Rol;
import com.books.model.Usuario;
import com.books.model.Venta;
import java.util.List;
import com.books.repository.IGenericRepository;
import com.books.repository.IRolRepository;
import com.books.repository.IUsuarioRepository;
import com.books.repository.IVentaRepository;
import com.books.service.IUsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor   // inyecta el repo SIN @Autowired
public class UsuarioService extends GenericService<Usuario, Integer> implements IUsuarioService {

    private final IUsuarioRepository repo;  // ← final + RequiredArgsConstructor = 0 líneas extra
    private final IRolRepository rolRepo;
    private final IVentaRepository ventaRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    protected IGenericRepository<Usuario, Integer> getRepo() {
        return repo;
    }

    @Override
    public Usuario save(Usuario usuario) throws Exception {
        // Encriptar la contraseña antes de guardar
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        // Asignar rol por defecto si no tiene uno
        if (usuario.getRol() == null) {
            // Buscar rol "USUARIO", si no existe, crear uno
            Rol rolUsuario = rolRepo.findByNombre("USUARIO")
                    .orElseGet(() -> {
                        Rol nuevoRol = new Rol();
                        nuevoRol.setNombre("USUARIO");
                        nuevoRol.setDescripcion("Usuario estándar");
                        try {
                            return rolRepo.save(nuevoRol);
                        } catch (Exception e) {
                            throw new RuntimeException("Error al crear rol por defecto", e);
                        }
                    });
            usuario.setRol(rolUsuario);
        }

        return super.save(usuario);
    }

    @Override
    public void delete(Integer id) throws Exception {
        // Check if the user has any ventas
        List<Venta> ventas = ventaRepo.findByUsuarioId(id);
        if (!ventas.isEmpty()) {
            throw new Exception("No se puede eliminar el usuario porque tiene ventas asociadas.");
        }
        super.delete(id);
    }

    @Override
    public Page<Usuario> listPage(Pageable pageable) {return repo.findAll(pageable);}
}
