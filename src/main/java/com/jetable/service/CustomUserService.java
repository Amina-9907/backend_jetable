//package com.jetable.service;
//
//import com.jetable.model.DBuser;
//import com.jetable.repository.DBUserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Service
//public class CustomUserService implements UserDetailsService {
//    @Autowired
//    private DBUserRepository userRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        DBuser user = userRepository.findByUsername(username);
//
//        return new User(user.getUsername(), user.getPassword(), getGranteAuthorities(user.getRole())) ;
//
//    }
//
//    private List<GrantedAuthority> getGranteAuthorities(String role) {
//        List<GrantedAuthority> authorities = new ArrayList<GrantedAuthority>();
//        authorities.add(new SimpleGrantedAuthority("ROLE_"+role));
//        return authorities;
//    }
//}
