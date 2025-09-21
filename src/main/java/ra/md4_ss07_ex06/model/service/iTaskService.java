package ra.md4_ss07_ex06.model.service;

import org.springframework.stereotype.Service;
import ra.md4_ss07_ex06.model.entity.Task;

import java.util.List;

@Service
public interface iTaskService {
    List<Task> getTasks();
    void save(Task task);
    void initData();
    void edit(Task task);
    void delete(long id);
    boolean isExist(String name);
    Task getTaskById(long id);
}
