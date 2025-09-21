package ra.md4_ss07_ex06.model.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.md4_ss07_ex06.model.entity.Task;
import ra.md4_ss07_ex06.model.repository.impl.TaskRepository;
import ra.md4_ss07_ex06.model.service.iTaskService;

import java.util.List;

@Service
public class TaskService implements iTaskService {
    @Autowired
    private TaskRepository taskRepo;

    @Override
    public List<Task> getTasks() {
        return taskRepo.getTasks();
    }

    @Override
    public void save(Task task) {
        taskRepo.save(task);
    }

    @Override
    public void initData() {
        taskRepo.save(new Task(null, "Mua đồ ăn", "Mua rau, thịt và cá ngoài chợ", true));
        taskRepo.save(new Task(null, "Học Java", "Làm bài tập Hibernate tối nay", false));
        taskRepo.save(new Task(null, "Tập thể dục", "Chạy bộ 30 phút buổi sáng", true));
        taskRepo.save(new Task(null, "Đọc sách", "Đọc 20 trang sách lập trình", false));
        taskRepo.save(new Task(null, "Dọn dẹp nhà", "Quét và lau phòng khách", true));
    }

    @Override
    public void edit(Task task) {
        taskRepo.update(task);
    }

    @Override
    public void delete(long id) {
        taskRepo.delete(id);
    }

    @Override
    public boolean isExist(String name) {
        return taskRepo.isExist(name);
    }

    @Override
    public Task getTaskById(long id) {
        return taskRepo.getTaskById(id);
    }
}
