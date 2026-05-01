package org.example.learningmanagementsystem.Service;
import org.example.learningmanagementsystem.Model.CourseModel;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class CourseService {
    ArrayList<CourseModel> courses = new ArrayList<>();

    public ArrayList<CourseModel> getCourses() { return courses; }

    public void addCourse(CourseModel courseModel) { courses.add(courseModel); }

    public boolean updateCourse(String id, CourseModel courseModel) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                courses.set(i, courseModel);
                return true;
            }
        }return false;
    }

    public boolean deleteCourse(String id) {
        return courses.removeIf(c -> c.getId().equals(id));
    }

    public boolean increaseCapacity(String id, int extra) {
        for (CourseModel c : courses) {
            if (c.getId().equals(id)) {
                c.setCapacity(c.getCapacity() + extra);
                return true;
            }
        }return false;
    }

    public boolean toggleStatus(String id) {
        for (CourseModel c : courses) {
            if (c.getId().equals(id)) {
                c.setStatus(c.getStatus().equals("Active") ? "Closed" : "Active");
                return true;
            }
        }
        return false;
    }

    public boolean assignInstructor(String id, String name) {
        for (CourseModel c : courses) {
            if (c.getId().equals(id)) {
                c.setDescription(c.getDescription() + " | Instructor: " + name);
                return true;
            }
        }
        return false;
    }

    public ArrayList<CourseModel> searchByTime(LocalDateTime time) {
        ArrayList<CourseModel> result = new ArrayList<>();
        for (CourseModel c : courses) {
            if (c.getCourseTime().equals(time)) result.add(c);
        }
        return result;
    }
}
