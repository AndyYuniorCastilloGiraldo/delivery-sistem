package com.auth.auth_service.security;

import com.auth.auth_service.model.Usuario;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;


@AllArgsConstructor
public class UserDetailsImpl implements UserDetails {


    private final Usuario usuario;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return usuario.getRoles()
                .stream()
                .map(rol ->
                        (GrantedAuthority)
                        () -> "ROLE_" + rol.getNombre()
                )
                .toList();
    }


    @Override
    public String getPassword() {

        return usuario.getPassword();
    }


    @Override
    public String getUsername() {

        return usuario.getEmail();
    }


    @Override
    public boolean isAccountNonExpired() {

        return true;
    }


    @Override
    public boolean isAccountNonLocked() {

        return true;
    }


    @Override
    public boolean isCredentialsNonExpired() {

        return true;
    }


    @Override
    public boolean isEnabled() {

        return usuario.getEstado();
    }
}