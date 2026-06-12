package com.example.PaymentGateway.Service;

import com.example.PaymentGateway.DTO.ProductRequest;
import com.example.PaymentGateway.DTO.StripeResponse;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class StripService {
    /*
    strip API
    input :
    product Name, Amount , quantity, currency

    return : session Id , url
    */
    @Value("${stripe.secrectKey}")
    private String stripeApKey;
    /*
    * {
  "line_items": [
    {
      "quantity": 1,
      "price_data": {
        "currency": "USD",
        "unit_amount": 10000,
        "product_data": {
          "name": "Java Course"
        }
      }
    }
  ],
  "mode": "payment",
  "success_url": "http://localhost:8080/success",
  "cancel_url": "http://localhost:8080/cancel"
}
    * */

    public StripeResponse checkproduct(ProductRequest productRequest){
        Stripe.apiKey = stripeApKey; // To connect to Stripe
        /*
        * {
          "name": "Java Course"
           }
        * */
        SessionCreateParams.LineItem.PriceData.ProductData productData =
                SessionCreateParams.LineItem.PriceData.ProductData.builder()
                        .setName(productRequest.getName())
                        .build();
       /*
       *
       * */
        SessionCreateParams.LineItem.PriceData priceData =
                SessionCreateParams.LineItem.PriceData.builder()
                        .setCurrency(productRequest.getCurrency()==null?"USD":productRequest.getCurrency())
                        .setUnitAmount(productRequest.getAmount()) // amount in cents
                        .setProductData(productData)
                        .build();

        SessionCreateParams.LineItem lineItem =
                SessionCreateParams.LineItem.builder()
                        .setQuantity(productRequest.getQuantity())
                        .setPriceData(priceData)
                        .build();


        SessionCreateParams params =
                SessionCreateParams.builder()
                        .setMode(SessionCreateParams.Mode.PAYMENT)
                        .setSuccessUrl("http://localhost:8080/success")
                        .setCancelUrl("http://localhost:8080/cancel")
                        .addLineItem(lineItem)
                        .build();
        //make Call
        Session session = null;
        try{
            session = Session.create(params);
        } catch (StripeException e) {
            throw new RuntimeException(e);
        }
        //Map response
        StripeResponse stripeResponse = StripeResponse.builder()
                .status("SUCCESS")
                .msg("Payment Session Created")
                .sessionUrl(session.getUrl())
                .sessionId(session.getId())
                .build();
        return stripeResponse;

    }

}
