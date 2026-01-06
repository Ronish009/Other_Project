package com.boot.ron.controller;

import com.boot.ron.excpetions.ErrorResponse;
import com.boot.ron.excpetions.ProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class OrderController {

    @RequestMapping("/getOrderById/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable("id") String id){
      /*  try{
        throw new ProductNotFoundException(
                "Product for the Order is not found"
        );
        }catch (ProductNotFoundException e) {
            ErrorResponse error = new ErrorResponse(LocalDateTime.now(),e.getMessage(),"Product not found with Id: " + id);
            return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
        }
    }*/
        throw new ProductNotFoundException(
                "Product for the Order is not found"
        );
}
}
