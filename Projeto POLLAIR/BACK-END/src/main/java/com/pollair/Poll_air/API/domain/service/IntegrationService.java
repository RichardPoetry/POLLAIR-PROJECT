package com.pollair.Poll_air.API.domain.service;

import com.pollair.Poll_air.API.domain.model.request.LocationRequest;
import com.pollair.Poll_air.API.domain.model.response.ResponseApi;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class IntegrationService {

    private final APIAirService apiAirService;

    @Value("${api.key}")
    private  String key;

    @Value("${api.url}")
    private String url;

    public ResponseApi getPollution(String city, String state, String country)  {

        LocationRequest locationRequest = LocationRequest.builder()
                .city(city)
                .state(state)
                .country(country)
                .build();

        String toUrl = this.getUrl(locationRequest);

        ResponseApi responseApi = apiAirService.getApi(toUrl);

         return responseApi;
    }


    private String getUrl(LocationRequest locationRequest){
        String urlFormat = String.format("%s/city?city=%s&state=%s&country=%s&key=%s",
                this.url,
                URLEncoder.encode(locationRequest.getCity(), StandardCharsets.UTF_8),
                URLEncoder.encode(locationRequest.getState(), StandardCharsets.UTF_8),
                URLEncoder.encode(locationRequest.getCountry(), StandardCharsets.UTF_8),
                this.key);

    return urlFormat;
    }
}
