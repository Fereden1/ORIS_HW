package farit.dev.service;

import farit.dev.dto.UserDto;
import farit.dev.model.User;
import farit.dev.repository.UserRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final SessionFactory sessionFactory;

    public UserService(UserRepository userRepository, SessionFactory sessionFactory) {
        this.userRepository = userRepository;
        this.sessionFactory = sessionFactory;
    }

    @Transactional(readOnly = true)
    public List<UserDto> getAllUsers() {
        Session session = sessionFactory.getCurrentSession();
        List<User> users = userRepository.findAll(session);
        return users.stream()
                .map(u -> new UserDto(u.getId(), u.getUsername()))
                .collect(Collectors.toList());
    }

    @Transactional
    public UserDto createUser(String username) {
        Session session = sessionFactory.getCurrentSession();
        User user = new User();
        user.setUsername(username);
        userRepository.save(session, user);
        return new UserDto(user.getId(), user.getUsername());
    }
}