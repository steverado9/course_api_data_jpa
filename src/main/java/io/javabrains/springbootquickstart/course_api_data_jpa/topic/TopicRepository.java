package io.javabrains.springbootquickstart.course_api_data_jpa.topic;

import org.springframework.data.repository.CrudRepository;

public interface TopicRepository extends CrudRepository<Topic, String> {
}
