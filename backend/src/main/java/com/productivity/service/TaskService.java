package com.productivity.service;

import com.productivity.model.Task;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {
    @PersistenceContext private EntityManager em;

    public Task saveTask(Task task) {
        em.persist(task);
        return task;
    }

    public List<Task> getAllTasks() {
        return em.createQuery("SELECT t FROM Task t", Task.class).getResultList();
    }

    public int getTaskCount() {
        return getAllTasks().size();
    }

    public void cleanupOldDoneTasks() {
        LocalDate threeDaysAgo = LocalDate.now().minusDays(3);
        em.createQuery("DELETE FROM Task t WHERE t.done = true AND t.completionDate < :date")
            .setParameter("date", threeDaysAgo)
            .executeUpdate();
    }
}
