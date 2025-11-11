package ch.zhaw.hackathon;

import ch.zhaw.hackathon.model.Course;
import ch.zhaw.hackathon.model.Student;
import ch.zhaw.hackathon.model.TimestampEntry;
import ch.zhaw.hackathon.repository.CourseRepository;
import ch.zhaw.hackathon.repository.StudentRepository;
import ch.zhaw.hackathon.repository.TimestampRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HackathonApplication {

    public static void main(String[] args) {
        SpringApplication.run(HackathonApplication.class, args);
    }

    /**
     * Original timestamp example
     */
    @Bean
    public CommandLineRunner run(TimestampRepository repository) {
        return (args) -> {

            System.out.println("Creating new timestamp entry...");
            TimestampEntry newEntry = new TimestampEntry();
            repository.save(newEntry);
            System.out.println("Entry saved successfully!");

            System.out.println("All entries in the database:");
            repository.findAll().forEach(entry -> {
                System.out.println(entry.toString());
            });
        };
    }

    // New bean to seed Students and Courses to demonstrate many-to-many
    @Bean
    public CommandLineRunner seedManyToMany(StudentRepository studentRepo, CourseRepository courseRepo) {
        return args -> {
            System.out.println("Seeding students and courses...");
            Student alice = new Student("Alice");
            Student bob   = new Student("Bob");

            Course math = new Course("MATH101");
            Course cs   = new Course("CS101");

            // establish relationships (both sides via convenience methods)
            math.addStudent(alice);
            cs.addStudent(alice);
            cs.addStudent(bob);

            // save owning side first (but thanks to cascade defaults we save all explicitly)
            studentRepo.save(alice);
            studentRepo.save(bob);
            courseRepo.save(math);
            courseRepo.save(cs);

            /*studentRepo.findAll().forEach(s -> {
                System.out.println("Student: " + s.getName() + " enrolled in courses: " + s.getCourses().stream().map(Course::getTitle).toList());
            });*/
        };
    }
}