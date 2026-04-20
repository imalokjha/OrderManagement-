package com.alok.orderService.Controller;

import com.alok.orderService.Entity.Customer;
import com.alok.orderService.dto.LoginDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.alok.orderService.Service.CustomerService;
import com.alok.orderService.dto.CustomerDto;
@RestController
@RequiredArgsConstructor
public class CustomerController {
    @Autowired
    private final CustomerService custSer;
    @PostMapping(path = "/auth/register")
    public void registerCustomer(
            @RequestBody CustomerDto customer
    ) {
        custSer.registerNewCust(customer);
    }

    @PostMapping(path = "/auth/login")
    public String loginCustomer(@RequestBody LoginDto req){
        return custSer.loginExCustomer(req);
    }

}
