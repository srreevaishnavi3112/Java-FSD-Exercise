package com.fsd.usermanagement.service;

import com.fsd.usermanagement.dto.UserRequest;
import com.fsd.usermanagement.dto.UserResponse;
import com.fsd.usermanagement.exception.DuplicateResourceException;
import com.fsd.usermanagement.exception.ResourceNotFoundException;
import com.fsd.usermanagement.model.User;
import com.fsd.usermanagement.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<UserResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public UserResponse getById(Long id) {
        return toResponse(find(id));
    }

    public UserResponse create(UserRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Email already registered: " + request.email());
        }
        User user = new User();
        apply(user, request);
        return toResponse(repository.save(user));
    }

    public UserResponse update(Long id, UserRequest request) {
        User user = find(id);
        if (!user.getEmail().equalsIgnoreCase(request.email()) && repository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Email already registered: " + request.email());
        }
        apply(user, request);
        return toResponse(repository.save(user));
    }

    public void delete(Long id) {
        repository.delete(find(id));
    }

    private User find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }

    private void apply(User user, UserRequest r) {
        user.setName(r.name());
        user.setEmail(r.email());
        user.setPhone(r.phone());
        user.setRole(r.role());
    }

    private UserResponse toResponse(User u) {
        return new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getPhone(), u.getRole(), u.getCreatedAt());
    }
}
