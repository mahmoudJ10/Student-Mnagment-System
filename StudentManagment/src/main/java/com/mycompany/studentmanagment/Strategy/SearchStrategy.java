/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.studentmanagment.Strategy;

import com.mycompany.studentmanagment.model.Student;
import java.util.List;

import com.mycompany.studentmanagment.model.Student;
import java.util.List;

public interface SearchStrategy {
    List<Student> search(String keyword, List<Student> students);
}

