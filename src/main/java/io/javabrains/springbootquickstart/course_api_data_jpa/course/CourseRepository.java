package io.javabrains.springbootquickstart.course_api_data_jpa.course;

import io.javabrains.springbootquickstart.course_api_data_jpa.topic.Topic;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CourseRepository extends CrudRepository<Course, String> {
    //spring data jpa automatically implements this methods
    public List<Course> findByTopicId(String topicId);
}
