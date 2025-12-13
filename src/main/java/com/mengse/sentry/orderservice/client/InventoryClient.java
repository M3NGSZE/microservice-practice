package com.mengse.sentry.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = "inventory", url = "http://localhost:8084")
public interface InventoryClient {

//    @RequestMapping(method = RequestMethod.GET, value = "/api/v1/inventory")
    @GetMapping("/api/v1/inventory")
    Boolean isInStock(@RequestParam String skuCode, @RequestParam Integer quantity);
}
