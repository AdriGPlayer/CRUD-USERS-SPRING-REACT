package usuarios.user.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import usuarios.user.models.User;
import usuarios.user.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    // listar
    public List<User> listUser() {
        return repository.findAll();
    }

    // listar por id
    public Optional<User> getUserById(Long id) {
        return repository.findById(id);
    }

    // listar por email
    public User getUserByEmail(String emailRequest) {
        return repository.findByEmail(emailRequest);
    }

    // Guardar
    public User saveUser(User userRequest) {
        return repository.save(userRequest);
    }

    public Optional<User> updateUser(Long id, User userRequest) {
        return repository.findById(id).map(userActual -> {

            userActual.setNombre(userRequest.getNombre());
            userActual.setEmail(userRequest.getEmail());
            userActual.setApellidoMaterno(userRequest.getApellidoMaterno());
            userActual.setApellidoPaterno(userRequest.getApellidoPaterno());

            return repository.save(userActual);
        });
    }

    // Eliminar
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}
