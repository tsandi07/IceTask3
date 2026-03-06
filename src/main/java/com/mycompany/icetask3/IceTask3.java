/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.icetask3;

import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class IceTask3 {

    public static void main(String[] args) {
        String name = " ";
        String mark = " ";

        name = JOptionPane.showInputDialog("Please Enter your name ");
        mark = JOptionPane.showInputDialog("Please enter your mark");
        int newmark = Integer.parseInt(mark);
        if (newmark >= 50 && newmark <= 100) {
            JOptionPane.showMessageDialog(null, "Well done you have passed your mark is: " + mark);

        }else  if  (newmark < 50 && newmark >0) {
            JOptionPane.showMessageDialog(null, "Sorry try again next time you FAILED with a mark of : "+ mark);

        }else {
        
        JOptionPane.showMessageDialog(null, "PLEASE ENTER VALID MARKS");
        }

    }
}
