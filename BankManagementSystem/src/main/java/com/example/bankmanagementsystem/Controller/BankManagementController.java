package com.example.bankmanagementsystem.Controller;


import com.example.bankmanagementsystem.Api.ApiResponse;
import com.example.bankmanagementsystem.Model.BankManagement;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/bank")

public class BankManagementController
{

    ArrayList<BankManagement> bk = new ArrayList<>();


    @GetMapping("/get")
    public ArrayList<BankManagement> getCustomers()
    {
        return bk ;
    }


    @PostMapping("/post")
    public ApiResponse addCustomer(@RequestBody BankManagement bank)
    {
        bk.add(bank);
        return new ApiResponse("added");
    }




    @PutMapping("/put/{index}")
    public ApiResponse updateCustomer(@PathVariable int index,
                                      @RequestBody BankManagement bank)
    {
        bk.set(index, bank);
        return new ApiResponse("updated");
    }




    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteCustomer(@PathVariable int index)
    {
        bk.remove(index);
        return new ApiResponse("deleted");
    }



    @PutMapping("/deposit/{index}/{amount}")
    public ApiResponse deposit(@PathVariable int index,
                               @PathVariable double amount)
    {
        if (amount > 0)
        {
            BankManagement customer = bk.get(index);
            customer.setBalance(customer.getBalance() + amount);
        }

        return new ApiResponse("Invalid amount");
    }

    @PutMapping("/withdraw/{index}/{amount}")
    public ApiResponse withdraw(@PathVariable int index,
                                @PathVariable double amount)
    {
        BankManagement customer = bk.get(index);

        if (amount > 0 && customer.getBalance() >= amount)
        {
            customer.setBalance(customer.getBalance() - amount);
        }

        return new ApiResponse("Withdraw failed");
    }



}
