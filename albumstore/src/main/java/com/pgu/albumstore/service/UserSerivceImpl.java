package com.pgu.albumstore.service;

import com.pgu.albumstore.dao.UserRepository;
import com.pgu.albumstore.service.exception.UserIsAlreadyExistedException;
import com.pgu.albumstore.model.Role;
import com.pgu.albumstore.model.User;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@Primary
@Transactional
public class UserSerivceImpl implements UserSerivce, UserDetailsService, InitializingBean {
    @Autowired

    private UserRepository userRepository;
    @Autowired
    @Lazy
    private PasswordEncoder passwordEncoder;


    @Override
    public void saveUser(String name, String password) throws UserIsAlreadyExistedException {
        if(name!=null && name.isEmpty()!=true && password!=null && password.isEmpty()!=true){

            if (findUserByUsername(name)!=null) {
                throw new UserIsAlreadyExistedException();
            }
            Set<Role> roleSet = new HashSet<>();
            Role r = new Role();
            r.setId(2);
            roleSet.add(r);
            User user = new User();
            user.setRoleSet(roleSet);
            user.setUsername(name);
            user.setPassword(passwordEncoder.encode(password));
            userRepository.save(user);
        } else {
            throw new NullPointerException("Username or password is null or empty");
        }
    }

    @Override
    public User findUserByUsername(String user) {
        return userRepository.findUserByUsername(user);
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User u = findUserByUsername(username);
        System.out.println(u.getPassword());
        System.out.println(u.getUsername());
        if(u==null) {
            throw new UsernameNotFoundException("user name "+username+" not found");

        }
        Set<GrantedAuthority> grantedAuthorities = new HashSet<>();

        for(Role role:  u.getRoleSet()){
            GrantedAuthority grantedAuthority = new SimpleGrantedAuthority(role.getName());
            grantedAuthorities.add(grantedAuthority);

        }
        org.springframework.security.core.userdetails.User userDetails =
                new org.springframework.security.core.userdetails.User(u.getUsername(),
                        u.getPassword(),grantedAuthorities

                );



        return userDetails;
    }


    @Override
    public void afterPropertiesSet() throws Exception {

      User user=  findUserByUsername("admin");
     if(user==null){
         user = new User();

     }

            Set<Role> roleSet = new HashSet<>();
            Role role = new Role();
            role.setId(1);
            roleSet.add(role);
            user.setRoleSet(roleSet);
            user.setUsername("admin");
            user.setPassword("$2a$10$18ylFrKTEdmElmU2O6DO0ODEln2wBddUKMgLhXo6JDcZbhsHGan1y");
         userRepository.save(user);



     }
    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return         userRepository.save(user);

    }

    @Override
    public User updateUser(User user) {
        return         userRepository.save(user);
    }

}
