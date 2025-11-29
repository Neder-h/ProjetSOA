package com.university.course.publisher;

import com.university.course.service.CourseServiceImpl;
import jakarta.xml.ws.Endpoint;

public class CourseServicePublisher {

    public static void main(String[] args) {
        String url = "http://0.0.0.0:8082/course-service";
        CourseServiceImpl service = new CourseServiceImpl();
        Endpoint.publish(url, service);
        System.out.println("course-service SOAP endpoint running at " + url);
        System.out.println("WSDL available at " + url + "?wsdl");
    }
}