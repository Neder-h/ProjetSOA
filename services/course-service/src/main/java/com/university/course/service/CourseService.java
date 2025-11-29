package com.university.course.service;

import com.university.course.model.Course;
import com.university.course.model.Schedule;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

@WebService
public interface CourseService {

    @WebMethod
    Course getCourseById(@WebParam(name = "id") Long id);

    @WebMethod
    List<Course> getAllCourses();

    @WebMethod
    Course createCourse(@WebParam(name = "course") Course course);

    @WebMethod
    Course updateCourse(@WebParam(name = "course") Course course);

    @WebMethod
    boolean deleteCourse(@WebParam(name = "id") Long id);

    @WebMethod
    List<Schedule> getScheduleForCourse(@WebParam(name = "courseId") Long courseId);

    @WebMethod
    Schedule addSchedule(@WebParam(name = "schedule") Schedule schedule);
}