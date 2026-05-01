package org.example.learningmanagementsystem.Service;
import org.example.learningmanagementsystem.Model.StudentModel;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
public class StudentService {
    ArrayList<StudentModel> studentsArray = new ArrayList<>();

    public void addStudent(StudentModel studentModel){
        studentsArray.add(studentModel);
    }

    public ArrayList<StudentModel> getAllStudents(){
        return studentsArray;
    }

    public boolean updateStudent(String id, StudentModel studentModel){
        for (int i=0; i<studentsArray.size(); i++){
            if(studentsArray.get(i).getId().equals(id)){
                studentsArray.set(i,studentModel);
                return true;
            }
        }return false;
    }

    public boolean deleteStudent(String id){
        for (int i=0; i<studentsArray.size();i++){
            if (studentsArray.get(i).getId().equals(id)){
                studentsArray.remove(i);
                return true;
            }
        }return false;
    }


    public boolean updateGPA(String id, Double newGpa) {
        for (StudentModel s : studentsArray) {
            if (s.getId().equals(id)) {
                s.setGpa(newGpa);
                return true;
            }
        }return false;
    }

    public boolean changeMajor(String id, String newMajor) {
        for (StudentModel s : studentsArray) {
            if (s.getId().equals(id)) {
                s.setMajor(newMajor);
                return true;
            }
        }return false;
    }

    public boolean graduate(String id) {
        for (StudentModel s : studentsArray) {
            if (s.getId().equals(id)) {
                return true;
            }
        }return false;
    }

    public ArrayList<StudentModel> getTopPerformers() {
        ArrayList<StudentModel> top = new ArrayList<>();
        for (StudentModel s : studentsArray) {
            if (s.getGpa() >= 3.75) top.add(s);
        }return top;
    }
}
