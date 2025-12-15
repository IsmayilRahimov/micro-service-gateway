package az.company.microserviceaccount.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    @GetMapping("/getAll")
    public String getAll() {
        return "Account Service";
    }

    @GetMapping
    public List<String> allAccounts() {
        List<String> list = new ArrayList<>();
        list.add("This is Micro Service Account to register Eureka Server");
        System.out.println(list.add("This is Micro Service Account to register Eureka Server"));
        return list;
    }
}
