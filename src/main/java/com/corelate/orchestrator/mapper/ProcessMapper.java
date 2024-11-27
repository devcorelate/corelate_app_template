package com.corelate.orchestrator.mapper;


import com.corelate.orchestrator.dto.ProcessDto;
import com.corelate.orchestrator.entity.Process;

public class ProcessMapper {

    public static ProcessDto mapToProcessDto(Process process, ProcessDto processDto){
        processDto.setTemplateId(process.getTemplateId());
        processDto.setProcessName(process.getProcessName());
        processDto.setProcessType(process.getProcessType());
        processDto.setProcessDescription(processDto.getProcessDescription());
        return processDto;
    }

    public static Process mapToProcess(ProcessDto processDto, Process process){
        process.setTemplateId(processDto.getTemplateId());
        process.setProcessName(processDto.getProcessName());
        process.setProcessType(String.valueOf(processDto.getProcessType()));
        process.setProcessDescription(processDto.getProcessDescription());
        return process;
    }

}
