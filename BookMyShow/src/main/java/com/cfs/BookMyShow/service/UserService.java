package com.cfs.BookMyShow.service;

import com.cfs.BookMyShow.dto.TheaterDto;
import com.cfs.BookMyShow.dto.UserDto;
import com.cfs.BookMyShow.exception.ResourceNotFoundException;
import com.cfs.BookMyShow.model.Theater;
import com.cfs.BookMyShow.model.User;
import com.cfs.BookMyShow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    private UserDto createUser(UserDto userDto)
    {
         User user=mapToEntity(userDto);
         User savedUser=userRepository.save(user);
         return mapToDto(savedUser);
    }
    public UserDto getUserById(Long id)
    {
        User user=userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("User Not Found at id"+id));
        return mapToDto(user);
    }
    public List<UserDto> getAllUsers()
    {
        List<User> users=userRepository.findAll();
        return users.stream()
                .map(
                        this::mapToDto
                ).collect(Collectors.toList());
    }
    //update user
    public UserDto updateUser(Long id, UserDto userDto)
    {
        User user=userRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User Not Found with id :"+id));
       user.setId(userDto.getId());
       user.setName(userDto.getName());
       user.setEmail(userDto.getEmail());
       user.setPhonenumber(userDto.getPhoneNumber());

        User updatedUser=userRepository.save(user);
        return mapToDto(updatedUser);
    }
    //delete user
    public void deleteUser(Long id)
    {
        User user=userRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("User is Deleted"));
        userRepository.delete(user);
    }
    private User mapToEntity(UserDto userDto)
    {
        User user=new User();
      //  user.setId(userDto.getId());//id nhi aayegi kyonki nya user bna rhe h
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPhonenumber(userDto.getPhoneNumber());
        return user;
    }

    private UserDto mapToDto(User user)
    {
        UserDto userDto=new UserDto();
        userDto.setId(user.getId());//kyonki ye databse se return ho rhi hogi na
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        userDto.setPhoneNumber(user.getPhonenumber());
       return userDto;
    }
}
