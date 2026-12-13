package com.example.starter.service;

import com.example.starter.dto.UserRequest;
import com.example.starter.dto.UserResponse;
import com.example.starter.entity.User;
import com.example.starter.exception.ResourceNotFoundException;
import com.example.starter.repository.UserRepository;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return userRepository.findAll().stream()
                .map(UserResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponse findById(@NonNull Long id) {
        User user = userRepository.findById(Objects.requireNonNull(id))
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng với ID: " + id));
        return UserResponse.from(user);
    }

    @Transactional
    public UserResponse create(UserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email đã tồn tại trong hệ thống");
        }
        User user = new User();
        user.setEmail(request.email());
        user.setPasswordHash(request.password()); // Sẽ mã hóa BCrypt ở Bước 2
        user.setFullName(request.fullName());
        return UserResponse.from(userRepository.save(user));
    }

    @Transactional
    public UserResponse update(@NonNull Long id, UserRequest request) {
        User user = userRepository.findById(Objects.requireNonNull(id))
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy người dùng với ID: " + id));

        userRepository.findByEmailAndDeletedAtIsNull(request.email())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new IllegalArgumentException("Email đã được sử dụng bởi tài khoản khác");
                });

        user.setEmail(request.email());
        user.setPasswordHash(request.password());
        user.setFullName(request.fullName());
        return UserResponse.from(userRepository.save(user));
    }

    @Transactional
    public void delete(@NonNull Long id) {
        if (!userRepository.existsById(Objects.requireNonNull(id))) {
            throw new ResourceNotFoundException("Không tìm thấy người dùng với ID: " + id);
        }
        userRepository.deleteById(Objects.requireNonNull(id));
    }
}