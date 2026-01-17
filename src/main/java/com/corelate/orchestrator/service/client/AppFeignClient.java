package com.corelate.orchestrator.service.client;

import com.corelate.orchestrator.dto.PublishDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "app") // Name must match the registered name in Eureka
public interface AppFeignClient {
	@GetMapping("/data/fetch/all/published")
	List<PublishDto> getAllPublished();
}