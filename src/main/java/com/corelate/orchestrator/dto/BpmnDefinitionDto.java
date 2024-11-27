package com.corelate.orchestrator.dto;

import lombok.Data;

import javax.xml.bind.annotation.*;
import java.util.List;

@XmlRootElement(name = "definitions", namespace = "http://www.omg.org/spec/BPMN/20100524/MODEL")
@XmlAccessorType(XmlAccessType.FIELD)
@Data
public class BpmnDefinitionDto {

    @XmlElement(name = "process")
    private Process process;

    @XmlElement(name = "bpmndi:BPMNDiagram")
    private BPMNDiagram bpmnDiagram;

    // Getters and Setters
    @Data
    public static class Process {

        @XmlAttribute
        private String id;

        @XmlAttribute
        private String name;

        @XmlElement(name = "startEvent")
        private StartEvent startEvent;

        @XmlElement(name = "task")
        private List<Task> tasks;

        @XmlElement(name = "endEvent")
        private EndEvent endEvent;

        @XmlElement(name = "exclusiveGateway")
        private ExclusiveGateway exclusiveGateway;

        @XmlElement(name = "sequenceFlow")
        private List<SequenceFlow> sequenceFlows;

        // Getters and Setters

    }
    @Data
    public static class StartEvent {

        @XmlAttribute
        private String id;

        @XmlElement
        private String outgoing;

        // Getters and Setters
    }
    @Data
    public static class Task {

        @XmlAttribute
        private String id;

        @XmlElement
        private String name;

        @XmlElement
        private String incoming;

        @XmlElement
        private String outgoing;

        // Getters and Setters
    }
    @Data
    public static class EndEvent {

        @XmlAttribute
        private String id;

        @XmlElement
        private String incoming;

        // Getters and Setters
    }
    @Data
    public static class ExclusiveGateway {

        @XmlAttribute
        private String id;

        @XmlElement
        private List<String> incoming;

        @XmlElement
        private List<String> outgoing;

        // Getters and Setters
    }
    @Data
    public static class SequenceFlow {

        @XmlAttribute
        private String id;

        @XmlElement
        private String sourceRef;

        @XmlElement
        private String targetRef;

        // Getters and Setters
    }
    @Data
    public static class BPMNDiagram {

        @XmlElement(name = "bpmndi:BPMNPlane")
        private BPMNPlane bpmnPlane;

        // Getters and Setters
    }
    @Data
    public static class BPMNPlane {

        @XmlElement(name = "bpmndi:BPMNShape")
        private List<BPMNShape> bpmnShapes;

        @XmlElement(name = "bpmndi:BPMNEdge")
        private List<BPMNEdge> bpmnEdges;

        // Getters and Setters
    }
    @Data
    public static class BPMNShape {

        @XmlAttribute
        private String id;

        @XmlElement
        private Bounds bounds;

        // Getters and Setters
    }
    @Data
    public static class BPMNEdge {

        @XmlAttribute
        private String id;

        @XmlElement
        private List<Waypoint> waypoints;

        // Getters and Setters
    }
    @Data
    public static class Bounds {

        @XmlAttribute
        private int x;

        @XmlAttribute
        private int y;

        @XmlAttribute
        private int width;

        @XmlAttribute
        private int height;

        // Getters and Setters
    }
    @Data
    public static class Waypoint {

        @XmlAttribute
        private int x;

        @XmlAttribute
        private int y;

        // Getters and Setters
    }
}

