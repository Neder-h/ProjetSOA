package com.university.course.service;

import com.university.course.model.Course;
import com.university.course.model.Schedule;
import jakarta.annotation.PostConstruct;
import jakarta.jws.WebService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@WebService(endpointInterface = "com.university.course.service.CourseService",
        serviceName = "CourseService",
        targetNamespace = "http://service.course.university.com/")
public class CourseServiceImpl implements CourseService {

    private final AtomicLong courseIdCounter = new AtomicLong(100);
    private final AtomicLong scheduleIdCounter = new AtomicLong(1);
    private final List<Course> courses = new ArrayList<>();
    private final List<Schedule> schedules = new ArrayList<>();

    public CourseServiceImpl() {
        courses.add(new Course(courseIdCounter.incrementAndGet(), "GL3-SOA", "Service-Oriented Architecture", "Overview of microservices.", 6));
        courses.add(new Course(courseIdCounter.incrementAndGet(), "M1-SEC", "Security Engineering", "App security fundamentals.", 5));

        schedules.add(new Schedule(scheduleIdCounter.incrementAndGet(), 101L, "MONDAY", "08:30", "10:00", "B-203"));
        schedules.add(new Schedule(scheduleIdCounter.incrementAndGet(), 102L, "TUESDAY", "10:15", "12:15", "A-101"));
    }

    @PostConstruct
    private void init() {
        System.out.println("CourseServiceImpl initialized with " + courses.size() + " courses.");
    }

    @Override
    public Course getCourseById(Long id) {
        System.out.println("getCourseById(" + id + ")");
        return courses.stream().filter(course -> course.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<Course> getAllCourses() {
        System.out.println("getAllCourses()");
        return new ArrayList<>(courses);
    }

    @Override
    public Course createCourse(Course course) {
        System.out.println("createCourse(" + course + ")");
        course.setId(courseIdCounter.incrementAndGet());
        courses.add(course);
        return course;
    }

    @Override
    public Course updateCourse(Course course) {
        System.out.println("updateCourse(" + course + ")");
        Optional<Course> existing = courses.stream().filter(c -> c.getId().equals(course.getId())).findFirst();
        if (existing.isEmpty()) {
            return null;
        }
        Course target = existing.get();
        target.setCode(course.getCode());
        target.setTitle(course.getTitle());
        target.setDescription(course.getDescription());
        target.setCredits(course.getCredits());
        return target;
    }

    @Override
    public boolean deleteCourse(Long id) {
        System.out.println("deleteCourse(" + id + ")");
        return courses.removeIf(course -> course.getId().equals(id));
    }

    @Override
    public List<Schedule> getScheduleForCourse(Long courseId) {
        System.out.println("getScheduleForCourse(" + courseId + ")");
        return schedules.stream().filter(schedule -> schedule.getCourseId().equals(courseId)).collect(Collectors.toList());
    }

    @Override
    public Schedule addSchedule(Schedule schedule) {
        System.out.println("addSchedule(" + schedule + ")");
        schedule.setId(scheduleIdCounter.incrementAndGet());
        schedules.add(schedule);
        return schedule;
    }
}