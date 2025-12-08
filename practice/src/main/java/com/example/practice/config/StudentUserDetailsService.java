package com.example.practice.config;

import com.example.practice.model.Student;
import com.example.practice.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentUserDetailsService implements UserDetailsService { // if userdetails are prrsent in DB then we can login with those credentials by using the service
    @Autowired
    StudentRepository repository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Student student = repository.findByName(username);
        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_"+student.getRole()));
        return new User(student.getName(),student.getPassword(),authorities);
    }
}
