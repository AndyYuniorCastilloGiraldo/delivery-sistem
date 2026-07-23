package com.auth.auth_service.service.serviceImpl;

import com.auth.auth_service.exeption.ResourceNotFoundException;
import com.auth.auth_service.model.Rol;
import com.auth.auth_service.repository.RolRepository;
import com.auth.auth_service.service.RolService;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RolServiceImpl implements RolService {


    private final RolRepository rolRepo;



    @Override
    public Rol crear(Rol rol) {

        return rolRepo.save(rol);
    }



    @Override
    public List<Rol> listar() {

        return rolRepo.findAll();
    }



    @Override
    public Rol obtenerPorId(Long id) {

        return rolRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Rol no encontrado"
                        )
                );
    }
}