package com.example.gs_java.repository;

import com.example.gs_java.model.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    List<User> findAll();
    Optional<Object> findByNomeUser(String username);

    @Modifying
    @Transactional
    @Procedure(procedureName = "PKG_GESTAO_USUARIOS.P_INSERT_USUARIO")
    void pInsertUsuario(
            @Param("p_email_usuario") String email,
            @Param("p_nome_usuario") String nome,
            @Param("p_senha_usuario") String senha,
            @Param("p_cpf_usuario") String cpf,
            @Param("p_data_aniversario_usuario") LocalDate dataAniversario
    );


    @Modifying
    @Transactional
    @Procedure(procedureName = "PKG_GESTAO_USUARIOS.P_INSERT_ADMIN")
    void pInsertAdmin(
            @Param("p_email_usuario") String email,
            @Param("p_nome_usuario") String nome,
            @Param("p_senha_usuario") String senha,
            @Param("p_codigo_admin") String codigoAdmin
    );
}
