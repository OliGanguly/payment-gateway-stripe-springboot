package com.example.PaymentGateway.Controller;

import com.example.PaymentGateway.DTO.ProductRequest;
import com.example.PaymentGateway.DTO.StripeResponse;
import com.example.PaymentGateway.Service.StripService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product/v1")
public class ProductController {

    private StripService stripService;
    public ProductController(StripService stripService){
        this.stripService = stripService;
    }
    @PostMapping("/checkout")
    public ResponseEntity<StripeResponse> checkoutProducts(@RequestBody ProductRequest productRequest){
        StripeResponse checkproduct = stripService.checkproduct(productRequest);
        return ResponseEntity.status(HttpStatus.OK).body(checkproduct);

    }
}
