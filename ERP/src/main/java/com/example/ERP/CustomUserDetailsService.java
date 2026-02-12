//package com.example.ERP;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//@Service
//public class CustomUserDetailsService implements UserDetailsService {
// 
//    @Autowired
//    private StudentRepository studentRepository;
// 
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        Student student = studentRepository.findById(Integer.parseInt(username))
//                .orElseThrow(() -> new UsernameNotFoundException("Student not found"));
// 
//        return org.springframework.security.core.userdetails.User.builder()
//                .username(student.getStudentId().toString())
//                .password(student.getPassword())
//                .authorities(student.getRole()) // e.g., "ROLE_STUDENT"
//                .build();
//    }
//}
// 
