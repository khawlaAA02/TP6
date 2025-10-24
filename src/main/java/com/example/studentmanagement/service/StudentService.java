package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;


import java.util.Collection;
import java.util.List;
import java.util.Optional;   // ✅ très important

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // ✅ Ajouter / Modifier un étudiant
    public Student save(Student s) {
        return studentRepository.save(s);
    }

    // ✅ Supprimer un étudiant
    public boolean delete(int id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // ✅ Récupérer tous les étudiants
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    // ✅ Compter les étudiants
    public long countStudents() {
        return studentRepository.count();
    }

    // ✅ Compter par année
    public Collection<Object[]> countByYear() {
        return studentRepository.findNbrStudentByYear();
    }

    // ✅ Trouver un étudiant par ID
    public Optional<Student> findById(int id) {
        return studentRepository.findById(id);
    }
}
