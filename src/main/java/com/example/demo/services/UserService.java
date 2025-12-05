package com.example.demo.services;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.UpdateFieldDTO;
import com.example.demo.dto.UpdateRequestDTO;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;



@Service
public class UserService{
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUser() {
        return userRepository.getAllUser();
    }

    public User createUser(User user) {
        return userRepository.createUser(user);
    }

    public User updateUser(UpdateRequestDTO request) {
        Long id=request.getId();
        User user=userRepository.getUserById(id);
        if(user==null){
            throw new IllegalArgumentException("Invalid user ID");
        }

        for(UpdateFieldDTO update : request.getUpdates()){
            String field=update.getField();
            Object value=update.getValue();
            switch(field){
                case "name":
                    user.setName((String)value);
                    break;
                case "email":
                    user.setEmail((String)value);
                    break;
                case "primary_mobile":
                    user.setPrimaryMobile((String)value);
                    break;
                case "secondary_mobile":
                    user.setSecondaryMobile((String)value);
                    break;
                case "aadhaar":
                    user.setAadhaar((String)value);
                    break;  
                case "pan":
                    user.setPan((String)value);
                    break;
                case "place_of_birth":
                    user.setPlaceOfBirth((String)value);
                    break;
                case "current_address":
                    user.setCurrentAddress((String)value);
                    break;
                case "permanent_address":
                    user.setPermanentAddress((String)value);
                    break;
            }
        }
        return userRepository.updateUser(user);
    }
}