package farit.dev.repository;

import farit.dev.model.User;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    public List<User> findAll(Session session) {
        return session.createQuery("from User", User.class).list();
    }

    public void save(Session session, User user) {
        session.save(user);
    }
}
