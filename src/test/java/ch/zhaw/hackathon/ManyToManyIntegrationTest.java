package ch.zhaw.hackathon;

import ch.zhaw.hackathon.model.Course;
import ch.zhaw.hackathon.model.Student;
import ch.zhaw.hackathon.repository.CourseRepository;
import ch.zhaw.hackathon.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ManyToManyIntegrationTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    @Transactional
    void testManyToManyPersistence() {
        // create
        Course math = new Course("Mathematics");
        Course physics = new Course("Physics");

        Student alice = new Student("Alice");
        alice.enroll(math);
        alice.enroll(physics);

        studentRepository.save(alice);

        // verify student persisted and courses are linked
        Optional<Student> maybe = studentRepository.findById(alice.getId());
        assertThat(maybe).isPresent();
        Student saved = maybe.get();
        assertThat(saved.getCourses()).hasSize(2);

        // verify course side
        Course savedMath = courseRepository.findAll().stream()
                .filter(c -> "Mathematics".equals(c.getTitle()))
                .findFirst().orElseThrow();
        assertThat(savedMath.getStudents()).isNotEmpty();
        assertThat(savedMath.getStudents()).anyMatch(s -> "Alice".equals(s.getName()));
    }
}

