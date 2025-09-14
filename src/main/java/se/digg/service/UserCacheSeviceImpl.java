package se.digg.service;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import se.digg.models.ListUserDTO;
import se.digg.models.Pagination;
import se.digg.models.UserDTO;
import se.digg.persistance.entity.UserEntity;
import se.digg.persistance.repository.UserRepository;

@ApplicationScoped
@Slf4j
//Named CacheService to give a clear indication of its purpose, other implementations could be added later and choose correct implementation with qualifiers or factory pattern
public class UserCacheSeviceImpl implements UserService {
    @Inject
    UserRepository userRepository;

    @Override
    public Long createUser(UserDTO userDTO) {
        UserEntity userEntity = mapDtoToEntity(userDTO);
        Long userId = userRepository.save(userEntity).getId();
        return userId;
    }

    private static UserEntity mapDtoToEntity(UserDTO userDTO) {
        UserEntity userEntity = new UserEntity();
        userEntity.setName(userDTO.getName());
        userEntity.setAddress(userDTO.getAddress());
        userEntity.setEmail(userDTO.getEmail());
        userEntity.setTelephone(userDTO.getTelephone());
        return userEntity;
    }

    //Handles partial updates, only non-null fields will be updated, according to http standards
    private static UserEntity patchMapDtoToEntity(UserDTO userDTO) {
        UserEntity userEntity = new UserEntity();
        if(userDTO.getName() != null) {
            userEntity.setName(userDTO.getName());
        }
        if(userDTO.getAddress() != null) {
            userEntity.setAddress(userDTO.getAddress());
        }
        if(userDTO.getEmail() != null) {
            userEntity.setEmail(userDTO.getEmail());
        }
        if(userDTO.getTelephone() != null) {
            userEntity.setTelephone(userDTO.getTelephone());
        }
        return userEntity;
    }

    @Override
    public UserDTO getUser(Long id) {
        UserEntity userEntity = userRepository.findById(id);
        if(userEntity != null) {
            UserDTO userDTO = mapEntityToDTO(userEntity);
            return userDTO;
        }
        return null;
    }
    //Handles mapping here, could be replaced with mapstruct for better structure
    private static UserDTO mapEntityToDTO(UserEntity userEntity) {
        UserDTO userDTO = new UserDTO();
        userDTO.setName(userEntity.getName());
        userDTO.setAddress(userEntity.getAddress());
        userDTO.setEmail(userEntity.getEmail());
        userDTO.setTelephone(userEntity.getTelephone());
        return userDTO;
    }

    @Override
    public Pagination<ListUserDTO> listUsers(int page, int size) {
        Pagination<UserEntity> userEntities = userRepository.findAll(page, size);
        Pagination<ListUserDTO> listUserDTOPagination = mapUserEntityPageToDTO(userEntities);
        return listUserDTOPagination;
    }

    //Handles mapping here, could be replaced with mapstruct for better structure
    private static Pagination<ListUserDTO> mapUserEntityPageToDTO(Pagination<UserEntity> userEntities) {
        Pagination<ListUserDTO> listUserDTOPagination = new Pagination<>();
        listUserDTOPagination.setPage(userEntities.getPage());
        listUserDTOPagination.setSize(userEntities.getSize());
        listUserDTOPagination.setTotalElements(userEntities.getTotalElements());
        listUserDTOPagination.setContent(userEntities.getContent().stream().map(userEntity -> {
            ListUserDTO listUserDTO = new ListUserDTO();
            listUserDTO.setId(userEntity.getId());
            listUserDTO.setName(userEntity.getName());
            listUserDTO.setAddress(userEntity.getAddress());
            listUserDTO.setEmail(userEntity.getEmail());
            listUserDTO.setTelephone(userEntity.getTelephone());
            return listUserDTO;
        }).toList());
        return listUserDTOPagination;
    }

    @Override
    public Long deleteUser(Long id) {
        userRepository.deleteById(id);
        return id;
    }

    @Override
    public Long updateUser(Long id, UserDTO userDTO) {
        log.info("Updating user with id {}", id);
        UserEntity userEntity = patchMapDtoToEntity(userDTO);
        UserEntity updatedEntity = userRepository.update(id, userEntity);
        if(updatedEntity != null) {
            return updatedEntity.getId();
        }
        return 0L;
    }

    //Simple generation of users for testing purposes
    @Override
    public Long generateUsers(Long count) {
        log.info("Generating {} users", count);

        for(long i = 0; i < count; i++) {
            UserEntity userEntity = new UserEntity();
            userEntity.setName("User " + i);
            userEntity.setAddress("Address " + i);
            userEntity.setEmail("user" + i + "@example.com");
            userEntity.setTelephone("123456789" + i);
            userRepository.save(userEntity);
        }
        return count;
    }
}
