package com.pollair.Poll_air.API.controller;

import com.pollair.Poll_air.API.domain.model.request.LocationRequest;
import com.pollair.Poll_air.API.domain.model.response.ResponseApi;
import com.pollair.Poll_air.API.domain.service.IntegrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequiredArgsConstructor
@RequestMapping
public class AirController {

    private final IntegrationService integrationService;

    @GetMapping("/pollution")
    public ResponseApi getPollution(@RequestParam String city,
                                    @RequestParam String state,
                                    @RequestParam String country)  {

        ResponseApi responseApi = integrationService.getPollution(city, state, country);

        return responseApi;
    }
}
