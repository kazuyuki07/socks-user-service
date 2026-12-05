package su.yuk1chan.userservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import su.yuk1chan.userservice.dto.UserPrivilegeDTO;
import su.yuk1chan.userservice.entity.UserPrivilege;
import su.yuk1chan.userservice.exceptions.NotFoundException;
import su.yuk1chan.userservice.mapper.UserPrivilegeMapper;
import su.yuk1chan.userservice.repository.UserPrivilegeRepository;

@Service
@RequiredArgsConstructor
public class UserPrivilegeService {
    private final UserPrivilegeRepository userPrivilegeRepository;
    private final UserPrivilegeMapper userPrivilegeMapper;

    public UserPrivilege createUserPrivilege(UserPrivilegeDTO userPrivilegeDTO) {
        return userPrivilegeRepository.save(userPrivilegeMapper.userPrivilegeDTOtoUserPrivilege(userPrivilegeDTO));
    }

    public UserPrivilege partUpdateUserPrivilege(Long id, UserPrivilegeDTO userPrivilegeDTO) {
        UserPrivilege targetUserPrivilege = userPrivilegeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Привилегия пользователя id: " + id + " не найдена"));

        userPrivilegeMapper.patchUpdateUserPrivilege(userPrivilegeDTO, targetUserPrivilege);

        return userPrivilegeRepository.save(targetUserPrivilege);
    }

    public UserPrivilege fullUpdateUserPrivilege(Long id, UserPrivilegeDTO userPrivilegeDTO) {
        UserPrivilege targetUserPrivilege = userPrivilegeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Привилегия пользователя id: " + id + " не найдена"));

        userPrivilegeMapper.fullUpdateUserPrivilege(userPrivilegeDTO, targetUserPrivilege);

        return userPrivilegeRepository.save(targetUserPrivilege);
    }

    public void deleteUserPrivilege(Long id) {
        if (!userPrivilegeRepository.existsById(id)) {
            throw new NotFoundException("Привилегия пользователя id: " + id + " не найдена");
        }

        userPrivilegeRepository.deleteById(id);
    }
}
