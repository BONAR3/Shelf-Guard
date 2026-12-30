package com.bonar.Shelf_Guard.util;

import com.bonar.Shelf_Guard.auth.UsersAuthDetails;
import com.bonar.Shelf_Guard.entities.Users;
import com.bonar.Shelf_Guard.exceptions.UserNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtil {

    private UsersAuthDetails getCurrentUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !(auth.getPrincipal() instanceof UsersAuthDetails authDetails))
            throw new UserNotFoundException("unauthenticated");
        return authDetails;
    }

    public Users getCurrentUserEntity(){
        return getCurrentUser().users();
    }
}
