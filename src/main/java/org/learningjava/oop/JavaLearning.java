/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.learningjava.oop;

/**
 *
 * @author Pedro Campos
 */
public class JavaLearning {

    public static void main(String[] args) {
        Person student = new Student("Pedro", 20, "Estudante", "SENAI", new String[] {"A", "B", "C+", "B+", "F"});
        student.showInfo();
    }
}
