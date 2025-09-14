package se.digg.persistance.repository;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import se.digg.models.Pagination;
import se.digg.persistance.entity.UserEntity;

import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@ApplicationScoped
//In-memory repository simulating a jpa repository-ish, could be replaced with a real database implementation later
public class UserRepository {
    private static Map<Long, UserEntity> userStore;
    // Simulate auto-incrementing primary key and thread-safety
    private static AtomicLong idCounter = new AtomicLong(0);

    @PostConstruct
    void init() {
        //In case another instance of the repository is created, we want to keep the same userStore
        if(userStore == null) {
            userStore = new java.util.concurrent.ConcurrentHashMap<>();
        }
    }

    public UserEntity save(UserEntity userEntity) {
        userEntity.setId(idCounter.incrementAndGet());
        userStore.put(userEntity.getId(), userEntity);
        return userEntity;
    }

    public UserEntity findById(Long id) {
        return userStore.get(id);
    }

    public Pagination<UserEntity> findAll(int page, int size) {
        Pagination<UserEntity> pagination = new Pagination<>();
        pagination.setPage(page);
        pagination.setSize(size);
        pagination.setTotalElements(userStore.size());
        pagination.setContent(userStore.values().stream()
                .skip((long) (page - 1) * size)
                .limit(size)
                .toList());
        return pagination;
    }

    public void deleteById(Long id) {
        userStore.remove(id);
    }

    public UserEntity update(Long id, UserEntity userEntity) {
        if(userStore.containsKey(id)) {
            userEntity.setId(id);
            userStore.put(id, userEntity);
            return userEntity;
        }
        return null;
    }
}
