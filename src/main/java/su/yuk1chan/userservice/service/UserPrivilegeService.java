package su.yuk1chan.userservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import su.yuk1chan.userservice.repository.UserPrivilegeRepository;

@Service
@RequiredArgsConstructor
public class UserPrivilegeService {
    private final UserPrivilegeRepository userPrivilegeRepository;

    // ...
}
