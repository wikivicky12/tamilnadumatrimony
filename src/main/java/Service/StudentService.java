package Service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import Repo.StudentRepository;
import model.Student;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public List<Student> listAll() { return (List<Student>) repo.findAll(); }

    public void save(Student s) { repo.save(s); }

    public Student get(int id) { return repo.findById(id).orElse(null); }

    public void delete(int id) { repo.deleteById(id); }
}
