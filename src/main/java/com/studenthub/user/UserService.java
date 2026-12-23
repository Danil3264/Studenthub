package com.studenthub.user;

import com.studenthub.user.dto.CreateUserRequest;
import com.studenthub.user.dto.UpdateUserRequest;
import com.studenthub.user.dto.UserResponse;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RequiredArgsConstructor
@Service
public class UserService{

    private final UserRepository userRepository;

    public List<UserResponse> getAllUsers(){
        return userRepository.findAll().stream().map(this::userResponseMapper).toList();
    }

    @Transactional
    public UserResponse updateUser(Long id, UpdateUserRequest request){
        User user = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User is not found with id: " + id));
        String newName = request.getName();
        String newSurname = request.getSurname();
        Integer newYearOfStudy = request.getYearOfStudy();

        if(newName != null){
            user.setName(newName);
        }
        if(newSurname != null){
            user.setSurname(newSurname);
        }
        if(newYearOfStudy != null){
            user.setYearOfStudy(newYearOfStudy);
        }

        userRepository.save(user);

        return userResponseMapper(user);
    }

    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User is not found with id: " + id));
        return userResponseMapper(user);
    }
    public UserResponse findByEmail(String email){
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User is not found with email: " + email));
        return userResponseMapper(user);
    }

    @Transactional
    public void deleteUser(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User is not found with id: " + id));
        userRepository.delete(user);
    }

    private UserResponse userResponseMapper(User user){
        return new UserResponse(user.getId(), user.getName(), user.getSurname(), user.getYearOfStudy(), user.getEmail(), user.getRole());
    }
}
