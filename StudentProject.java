/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentproject;

/**
 *
 * @author 24043837
 */
import javax.swing.*;
public class StudentProject {

    public static void main(String[] args) {
        
        JFrame frame = new JFrame();
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       
       Login Project = new Login();
       frame.add(Project);
       frame.setVisible(true);
    }
}
