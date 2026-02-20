package com.mnesa.obfuscation.users;

import com.mnesa.masking_lib.mask.MaskingUtil;
import com.mnesa.obfuscation.location.Location;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class UserService implements CommandLineRunner {

    public void createUser() {
        User user = new User("myname","255677000000","myemail.company.com","234rfdertgfd34r",new Location("Saigon","25534rfdertg","Ohio"));
        log.info("User created {}", MaskingUtil.mask(user));
    }

    @Override
    public void run(String... args) {
        createUser();
    }
}
