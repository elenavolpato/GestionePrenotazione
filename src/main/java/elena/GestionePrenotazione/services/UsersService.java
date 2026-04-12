package elena.GestionePrenotazione.services;

import elena.GestionePrenotazione.entities.User;
import elena.GestionePrenotazione.exceptions.NotFoundException;
import elena.GestionePrenotazione.exceptions.ValidationException;
import elena.GestionePrenotazione.repositories.UsersRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.print.PrinterJob;

@Service
@Slf4j
public class UsersService {
    private final UsersRepository usersRepository;

    @Autowired
    public UsersService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }


    public void saveNewUser(User newUser) {
        if (this.usersRepository.existsUserByEmail(newUser.getEmail()))
            throw new ValidationException("Email " + newUser.getEmail() + " already in use");
        if (this.usersRepository.existsUserByUsername((newUser.getUsername())))
            throw new ValidationException("Username " + newUser.getUsername() + " already in use. Choose another one.");
        this.usersRepository.save(newUser);
        log.info("User " + newUser.getUsername() + " was saved succesfully");
    }

    public User findById(long userId) {
        return this.usersRepository.findById(userId).orElseThrow(() -> new NotFoundException(userId));
    }

    public void findByIdAndDelete(long userId) {
        User found = this.findById(userId);
        this.usersRepository.delete(found);
        log.info("User " + found.getId() + " was deleted.");

    }

    public void findByIdAndUpdate(long userId, User updatedUser) {
        User found = this.findById(userId);
        found.setFullName(updatedUser.getFullName());
        found.setEmail(updatedUser.getEmail());
        found.setUsername(updatedUser.getUsername());

        this.usersRepository.save(found);

        log.info("User " + found.getId() + " was deleted");
    }

}


