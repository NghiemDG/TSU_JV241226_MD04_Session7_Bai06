package ra.md4_ss07_ex06.model.repository.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.md4_ss07_ex06.model.entity.Task;
import ra.md4_ss07_ex06.model.repository.iTaskRepository;

import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class TaskRepository implements iTaskRepository {
    @Autowired
    SessionFactory sessionFactory;

    @Override
    public List<Task> getTasks() {
        Session session = sessionFactory.openSession();
        TypedQuery<Task> query = session.createQuery("select t from Task t ", Task.class);
        List<Task> tasks = query.getResultList();
        session.close();
        return tasks;
    }

    @Override
    public void save(Task task) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.save(task);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            session.close();
        }
    }

    @Override
    public void update(Task task) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.update(task);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            session.close();
        }
    }

    @Override
    public void delete(long id) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try {
            Task task = session.get(Task.class, id);
            session.delete(task);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            session.close();
        }
    }

    @Override
    public boolean isExist(String name) {
        Session session = sessionFactory.openSession();
        TypedQuery<Task> query = session.createQuery("select t from Task t where t.taskName = :name", Task.class);
        query.setParameter("name", name);
        List<Task> tasks = query.getResultList();
        session.close();
        return !tasks.isEmpty();
    }

    @Override
    public Task getTaskById(long id) {
        Session session = sessionFactory.openSession();
        Task task = session.get(Task.class, id);
        session.close();
        return task;
    }
}
