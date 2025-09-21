package ra.md4_ss07_ex06.model.repository;

import org.springframework.stereotype.Repository;
import ra.md4_ss07_ex06.model.entity.Task;

import java.util.List;

@Repository
public interface iTaskRepository {
    List<Task> getTasks();
    void save(Task task);
    void update(Task task);
    void delete(long id);
    boolean isExist(String name);
    Task getTaskById(long id);
}
