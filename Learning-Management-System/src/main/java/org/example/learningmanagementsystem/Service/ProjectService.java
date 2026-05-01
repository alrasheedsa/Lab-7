package org.example.learningmanagementsystem.Service;

import org.example.learningmanagementsystem.Model.ProjectModel;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class ProjectService {
    ArrayList<ProjectModel> projects = new ArrayList<>();

    public ArrayList<ProjectModel> getProjects() { return projects; }

    public void addProject(ProjectModel projectModel) { projects.add(projectModel); }

    public boolean updateProject(String id, ProjectModel projectModel) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equals(id)) {
                projects.set(i, projectModel);
                return true;
            }
        }return false;
    }

    public boolean deleteProject(String id) {
        return projects.removeIf(p -> p.getId().equals(id));
    }

    // 4 Endpoints إضافية
    public boolean addVote(String id) {
        for (ProjectModel p : projects) {
            if (p.getId().equals(id)) {
                p.setVotes(p.getVotes() + 1);
                return true;
            }
        }return false;
    }

    public boolean extendDeadline(String id, LocalDate newDate) {
        for (ProjectModel p : projects) {
            if (p.getId().equals(id)) {
                p.setSubmissionDate(newDate);
                return true;
            }
        }
        return false;
    }

    public boolean markFeatured(String id) {
        for (ProjectModel p : projects) {
            if (p.getId().equals(id)) {
                p.setFeatured(true);
                return true;
            }
        }
        return false;
    }

    public boolean resetProject(String id) {
        for (ProjectModel p : projects) {
            if (p.getId().equals(id)) {
                p.setVotes(0);
                p.setFeatured(false);
                return true;
            }
        }return false;
    }
}
