package com.citasmedicas.agendamiento.repository;

import com.citasmedicas.agendamiento.entity.Usuario;
import com.citasmedicas.agendamiento.entity.Usuario.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> { // Integer, no Long!

    Optional<Usuario> findByCorreo(String correo);
    boolean existsByCorreo(String correo);

    @Query("SELECT u FROM Usuario u ORDER BY u.nombre")
    List<Usuario> obtenerTodos();

    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.rol = :rol")
    long contarPorRol(Rol rol);

    long countByRol(Rol rol);
}