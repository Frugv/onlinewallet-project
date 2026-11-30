package org.project.wallet.service.impl;

import lombok.RequiredArgsConstructor;
import org.project.wallet.database.entity.Auth;
import org.project.wallet.domain.request.AuthRequest;
import org.project.wallet.domain.response.AuthResponse;
import org.project.wallet.converter.auth.AuthToCreateAuthResponseConverter;
import org.project.wallet.converter.auth.RequestToCreateAuthResponseConverter;
import org.project.wallet.exception.owner.OwnerExistsException;
import org.project.wallet.repository.AuthRepository;
import org.project.wallet.service.AuthService;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService, UserDetailsService {

    private final AuthRepository authRepository;
    private final RequestToCreateAuthResponseConverter requestToCreateAuthResponseConverter;
    private final AuthToCreateAuthResponseConverter authToCreateAuthResponseConverter;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    @Override
    public AuthResponse register(AuthRequest authRequest) {
        checkExistingOwnerWithUsername(authRequest.getUsername());

        Auth auth = requestToCreateAuthResponseConverter.convert(authRequest);

        String encodeOwnerPassword = encodePassword(auth.getPassword());
        auth.setPassword(encodeOwnerPassword);

        authRepository.save(auth);

        return authToCreateAuthResponseConverter.convert(auth);
    }

    private void checkExistingOwnerWithUsername(String ownerUsername) {
        if (authRepository.findByUsername(ownerUsername).isPresent()) {
            throw new OwnerExistsException(ownerUsername);
        }
    }

    private String encodePassword(String ownerPassword) {
        return passwordEncoder.encode(ownerPassword);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        return authRepository.findByUsername(username).map(owner -> new User(owner.getUsername(), owner.getPassword(), Collections.emptyList())).orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));
    }
}
