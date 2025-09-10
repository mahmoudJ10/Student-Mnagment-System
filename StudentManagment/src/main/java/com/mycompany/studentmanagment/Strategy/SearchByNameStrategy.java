package com.mycompany.studentmanagment.Strategy;

import com.mycompany.studentmanagment.model.Student;
import java.util.List;
import java.util.stream.Collectors;

public class SearchByNameStrategy implements SearchStrategy {
    @Override
    public List<Student> search(String keyword, List<Student> students) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}

