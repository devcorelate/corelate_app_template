package com.corelate.accounts.service.client;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient("bpmn")
interface dockeBPMNFeignClient {
    //Fetch for BPNM microservice Data
}
