
package com.example.orderservice.client;

import com.example.orderservice.dto.MenuItemResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@Component
public class MenuClient {

    // Khởi tạo Logger cho MenuClient
    private static final Logger log =
            LoggerFactory.getLogger(MenuClient.class);

    private final RestClient restClient;

    public MenuClient(
            RestClient.Builder builder,
            @Value("${services.menu.url}") String url
    ) {
        this.restClient = builder
                .baseUrl(url)
                .build();

        log.info("MenuClient da khoi tao voi URL: {}", url);
    }

    // Goi API Menu Service de lay thong tin mon an theo ID
    public MenuItemResponse getMenuItem(Long id) {

        log.debug("Bat dau goi Menu Service voi menu item ID: {}", id);

        try {
            MenuItemResponse response = restClient.get()
                    .uri("/api/menu-items/{id}", id)
                    .retrieve()
                    .body(MenuItemResponse.class);

            if (response == null) {
                log.error("Menu Service tra ve du lieu rong cho ID: {}", id);

                throw new ResponseStatusException(
                        HttpStatus.BAD_GATEWAY,
                        "Menu Service tra ve du lieu rong"
                );
            }

            log.debug("Lay thong tin mon an thanh cong, ID: {}", id);

            return response;

        } catch (HttpClientErrorException.NotFound ex) {

            log.warn("Khong tim thay mon an voi ID: {}", id);

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Mon an khong ton tai voi ID: " + id,
                    ex
            );

        } catch (ResourceAccessException ex) {

            log.error("Khong the ket noi Menu Service: {}", ex.getMessage(), ex);

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Menu Service hien khong kha dung",
                    ex
            );

        } catch (RestClientException ex) {

            log.error("Loi khi nhan phan hoi tu Menu Service: {}",
                    ex.getMessage(), ex);

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Khong the xu ly phan hoi tu Menu Service",
                    ex
            );
        }
    }
}
