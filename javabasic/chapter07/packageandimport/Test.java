package javabasic.chapter07.packageandimport;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Vector;

import javax.swing.Action;

import java.awt.*;
import java.awt.event.*;

class InnerEx7 {
    public static void main(String[] args) {
        Button b = new Button("start");
        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.out.println("ActionEvent occured!");
            }
        });
    }
}