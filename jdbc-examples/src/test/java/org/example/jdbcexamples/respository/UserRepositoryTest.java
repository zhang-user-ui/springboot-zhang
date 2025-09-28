package org.example.jdbcexamples.respository;

import lombok.extern.slf4j.Slf4j;
import org.example.jdbcexamples.dox.Address;
import org.example.jdbcexamples.dox.User;
import org.example.jdbcexamples.dto.UserAddressDTO;
import org.example.jdbcexamples.dto.UserCountDTO;
import org.example.jdbcexamples.mapper.UserExtractor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
class UserRepositoryTest {
    @Autowired
    private UserRepository userRepository;

    @Test
    void save() {
        var user = User.builder()
                .name("zzz")
                .build();
        userRepository.save(user);
    }

    @Test
    void findByUserId() {
        UserAddressDTO byUserId = userRepository.findByUserId("1416321767989485568");
        for(Address address : byUserId.getAddresses()) {
            log.debug(address.toString());
        }
    }

    @Test
    void findCounts() {
        for (UserCountDTO count : userRepository.findCounts()) {
            log.debug(count.toString());
        }
    }
}