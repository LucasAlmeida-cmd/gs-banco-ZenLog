package com.example.gs_java.service;

import com.example.gs_java.exceptions.AdminNotFoundException;
import com.example.gs_java.model.Administrador;
import com.example.gs_java.model.Role;
import com.example.gs_java.model.Usuario;
import com.example.gs_java.repository.AdministradorRepository;
import com.example.gs_java.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdministradorService {

    @Autowired
    AdministradorRepository administradorRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRepository userRepository;

    public Administrador adicionar(Administrador administrador){
        administrador.setRole(Role.ADMIN);
        administrador.setPassword(passwordEncoder.encode(administrador.getPassword()));
        return administradorRepository.save(administrador);
    }

    public List<Administrador> listarTodos(){
        return administradorRepository.findAll();
    }

    public void removerAdmin(Long id) {
        Optional<Administrador> administrador = administradorRepository.findById(id);
        administradorRepository.deleteById(id);
    }

    public void atualizarAdminPorCpf(String codigo, Administrador administradorAtualizado) {
        Administrador administrador = administradorRepository.findByCodigo(codigo);
        if (administrador == null) {
            throw new AdminNotFoundException(codigo);
        }
        administrador.setNomeUser(administradorAtualizado.getNomeUser());
        administrador.setEmail(administradorAtualizado.getEmail());
        administrador.setPassword(passwordEncoder.encode(administrador.getPassword()));
        administradorRepository.save(administrador);
    }

    public Optional<Administrador> findById(Long id) {
        return administradorRepository.findById(id);
    }


    // para banco:

    public void criarNovoAdminBanco(Administrador dto) {
        String senhaCriptografada = passwordEncoder.encode(dto.getPassword());
        userRepository.pInsertAdmin(
                dto.getEmail(),
                dto.getNomeUser(),
                senhaCriptografada,
                dto.getCodigo()
        );
    }
}
