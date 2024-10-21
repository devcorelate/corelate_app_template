package com.corelate.orchestrator.mapper;


import com.corelate.orchestrator.dto.ProcessDto;
import com.corelate.orchestrator.entity.Process;

public class ProcessMapper {

    public static ProcessDto mapToProcessDto(Process process, ProcessDto processDto){
        processDto.setTemplateId(process.getTemplateId());
        processDto.setProcessName(process.getProcessName());
        processDto.setProcessTypeId(process.getProcessTypeId());
        processDto.setProcessDescription(processDto.getProcessDescription());
        return processDto;
    }

    public static Process mapToProcess(ProcessDto processDto, Process process){
        process.setTemplateId(processDto.getTemplateId());
        process.setProcessName(processDto.getProcessName());
        process.setProcessTypeId(processDto.getProcessTypeId());
        process.setProcessDescription(processDto.getProcessDescription());
        return process;
    }

}
