package com.dailycode.product.commandApi.controller;

import com.dailycode.product.commandApi.commands.CreateProductCommand;
import com.dailycode.product.commandApi.model.Product;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductCommandController {

    @Autowired
    private CommandGateway commandGateway;

    @PostMapping
    public String addProduct(@RequestBody Product product){
        CreateProductCommand createProductCommand=
                CreateProductCommand.builder()
                        .productId(UUID.randomUUID().toString())
                        .name(product.getName())
                        .value(product.getValue())
                        .quantity(product.getQuantity())
                        .build();
        String result=commandGateway.sendAndWait(createProductCommand);
        return result;
    }
}
