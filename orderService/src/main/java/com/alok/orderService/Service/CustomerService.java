package com.alok.orderService.Service;

import com.alok.orderService.Config.JwtTokenMngr;
import com.alok.orderService.Entity.Customer;
import com.alok.orderService.Repository.CustomerRepo;
import com.alok.orderService.dto.CustomerDto;
import com.alok.orderService.dto.LoginDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerService {
    private final CustomerRepo custRepo;
    private final BCryptPasswordEncoder passwordEncoder= new BCryptPasswordEncoder();
    private final JwtTokenMngr jwtMgr;
    public void registerNewCust(CustomerDto customer){
        Customer newCustomer = Customer.builder().email(customer.getEmail()).name(customer.getName()).password(passwordEncoder.encode(customer.getPassword())).build();
        custRepo.save(newCustomer);
    }

    public String loginExCustomer(LoginDto req) {
        Customer customer= custRepo.findByEmail(req.getEmail()).orElseThrow(() -> new RuntimeException("User not found."));

        if(!passwordEncoder.matches(req.getPassword(), customer.getPassword())){
            throw new RuntimeException("Incorrect password");
        }
        return jwtMgr.generateToken(req.getEmail());
    }
}
