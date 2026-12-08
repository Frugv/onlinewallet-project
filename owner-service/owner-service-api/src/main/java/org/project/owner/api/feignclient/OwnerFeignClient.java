package org.project.owner.api.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "owner-service", url = "${integration.owner.url:http://localhost:8084}")
public interface OwnerFeignClient {

    @GetMapping("/owners/internal/{ownerId}")
    boolean existsByOwnerId(@PathVariable("ownerId") UUID id);
}
