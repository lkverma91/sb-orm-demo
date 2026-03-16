package com.example.sb_orm_demo.services;
import com.example.sb_orm_demo.dto.AddressDto;
import com.example.sb_orm_demo.dto.UserDTO;
import com.example.sb_orm_demo.entity.Address;
import com.example.sb_orm_demo.entity.User;
import com.example.sb_orm_demo.mapper.UserMapper;
import com.example.sb_orm_demo.repository.UserRepository;
import com.example.sb_orm_demo.services.UserService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        User user = UserMapper.toEntity(userDTO);
        userRepository.save(user); //   UserMapper.toEntity(userDTO);
        return userDTO;
    }

    @Override
    public List<UserDTO> getAllUsers() {
        List<User> users = userRepository.findAll(); //UserMapper.toDTO(userRepository.findAll()>
        return users.stream().map(user -> {

            Address address = user.getAddress();

            AddressDto addressDTO = AddressDto.builder()
                    .id(address.getId())
                    .city(address.getCity())
                    .state(address.getState())
                    .country(address.getCountry())
                    .build();

            return UserDTO.builder()
                    .id(user.getId())
                    .name(user.getName())
                    .email(user.getEmail())
                    .address(addressDTO)
                    .build();

        }).toList();

    }

    @Override
    public UserDTO updateUser(Long id, UserDTO userDTO) {
        User user= userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());

        Address address = user.getAddress();
        address.setCity(userDTO.getAddress().getCity());
        address.setState(userDTO.getAddress().getState());
        address.setCountry(userDTO.getAddress().getCountry());
        userRepository.save(user);

        return userDTO;
    }

    @Override
    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return UserMapper.toDTO(user);
    }


}
