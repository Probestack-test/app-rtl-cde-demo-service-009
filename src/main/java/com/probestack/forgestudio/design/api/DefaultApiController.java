package com.probestack.forgestudio.design.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import jakarta.validation.constraints.*;
import java.util.List;
import jakarta.annotation.Generated;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.probestack.forgestudio.design.service.DefaultService;
import com.probestack.forgestudio.design.validation.GeneratedRequestValidator;

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-12-23T09:26:00.548419191Z[GMT]")
@Controller
@RequestMapping("${openapi.demoService009.base-path:/demo9}")
public class DefaultApiController implements DefaultApi {

    private static final Logger log = LoggerFactory.getLogger(DefaultApiController.class);

    private final DefaultService defaultService;

    private final GeneratedRequestValidator generatedRequestValidator;

    @Autowired()
    public DefaultApiController(DefaultService defaultService, GeneratedRequestValidator generatedRequestValidator) {
        this.defaultService = defaultService;
        this.generatedRequestValidator = generatedRequestValidator;
    }

    @Override()
    public ResponseEntity<List<String>> listItems() {
        log.info("Processing listItems request");
        try {
            var response = defaultService.listItems();
            log.info("listItems completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process listItems: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> getProducts() {
        log.info("Processing getProducts request");
        try {
            var response = defaultService.getProducts();
            log.info("getProducts completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getProducts: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> getUsers() {
        log.info("Processing getUsers request");
        try {
            var response = defaultService.getUsers();
            log.info("getUsers completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getUsers: {}", e.getMessage(), e);
            throw e;
        }
    }

    @Override()
    public ResponseEntity<Void> getOrders() {
        log.info("Processing getOrders request");
        try {
            var response = defaultService.getOrders();
            log.info("getOrders completed successfully");
            return response;
        } catch (Exception e) {
            log.error("Failed to process getOrders: {}", e.getMessage(), e);
            throw e;
        }
    }
}
