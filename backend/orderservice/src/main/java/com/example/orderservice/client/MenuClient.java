
package com.example.orderservice.client;

import com.example.orderservice.dto.response.MenuItemResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class MenuClient {

    private final RestClient restClient;

    // Lay dia chi Menu Service tu application.properties
    public MenuClient(@Value("${services.menu.url}") String menuServiceUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(menuServiceUrl)
                .build();
    }

    // Goi API Menu Service de lay thong tin mon an theo ID
    public MenuItemResponse getMenuItem(Long id) {
        return restClient.get()
                .uri("/api/menu-items/{id}", id)
                .retrieve()
                .body(MenuItemResponse.class);
    }
}
