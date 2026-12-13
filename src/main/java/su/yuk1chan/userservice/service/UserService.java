package su.yuk1chan.userservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import su.yuk1chan.userservice.dto.CreateUserDTO;
import su.yuk1chan.userservice.dto.PagedResponse;
import su.yuk1chan.userservice.dto.UserUpdateDTO;
import su.yuk1chan.userservice.enums.UserSort;
import su.yuk1chan.userservice.enums.Status;
import su.yuk1chan.userservice.exceptions.NotFoundException;
import su.yuk1chan.userservice.mapper.UserMapper;
import su.yuk1chan.userservice.dto.UserDTO;
import su.yuk1chan.userservice.entity.User;
import su.yuk1chan.userservice.repository.UserRepository;
import su.yuk1chan.userservice.repository.specification.UserSpecification;

import java.util.List;

import static su.yuk1chan.userservice.repository.specification.UserSpecification.*;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Transactional
    public User addUser(CreateUserDTO createUserDTO) {
        return userRepository.save(userMapper.createUserDTOtoUser(createUserDTO));
    }

    @Transactional
    public void deleteUserById(Long id) {
        User foundUser = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найден пользователь id: " + id));

        userRepository.delete(foundUser);
    }

    public PagedResponse<UserDTO> getUsers(
            Integer page,
            Integer size,
            String firstName,
            List<String> firstNames,
            String lastName,
            List<String> lastNames,
            String company,
            List<String> companies,
            String phoneNumber,
            List<String> phoneNumbers,
            String email,
            List<String> emails,
            Status status,
            Long roleId,
            String sort
    ) {
        Specification<User> userSpecification = Specification.where(
                UserSpecification.firstNameFilter(firstName)
                        .and(firstNamesFilter(firstNames))
                        .and(lastNameFilter(lastName))
                        .and(lastNamesFilter(lastNames))
                        .and(companyFilter(company))
                        .and(companiesFilter(companies))
                        .and(phoneNumberFilter(phoneNumber))
                        .and(phoneNumbersFilter(phoneNumbers))
                        .and(emailFilter(email))
                        .and(emailsFilter(emails))
                        .and(statusFilter(status))
                        .and(roleIdFilter(roleId))
        );

        UserSort userSort = UserSort.of(sort);
        Sort sorted = Sort.by(
                userSort.getDirection(),
                userSort.getEntityValue()
        );

        Page<User> users = userRepository.findAll(userSpecification,
                PageRequest.of(page, size, sorted)
        );

        return PagedResponse.from(users
                .map(userMapper::userToUserDTO)
        );
    }

    @Transactional
    public User fullUpdateUser(Long id, UserUpdateDTO updatedUser) {
        User foundUser = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найден пользователь " + id));

        userMapper.fullUpdateUser(updatedUser, foundUser);

        return userRepository.save(foundUser);
    }

    @Transactional
    public User partUpdateUser(Long id, UserUpdateDTO patchedUser) {
        User foundUser = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найден пользователь " + id));

        userMapper.patchUpdateUser(patchedUser, foundUser);

        return userRepository.save(foundUser);
    }
}
