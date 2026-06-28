package com.neu.stonepuzzle;

import javax.swing.*;

public class Test {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(514,595);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setTitle("Stone Puzzles V1.0");
        frame.setAlwaysOnTop(true);
        frame.setLocationRelativeTo(null);

        int[][] image = {{1, 2, 3, 4},
                        {5, 6, 7, 8},
                        {9, 10, 11, 12},
                        {13, 14, 15, 0},
        };


        //添加图片素材
        //添加小格子素材
        frame.setLayout(null);
        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 4; i++) {
                JLabel jl1 = new JLabel(new ImageIcon("/Users/shenglan/Desktop/15Puzzle-master/picture/"+ image[j][i]+".png"));
                jl1.setBounds(50+100 * i,90 + 100 * j,100,100);
                frame.getContentPane().add(jl1);
            }
        }

        //添加背景图片素材
        JLabel background = new JLabel(new ImageIcon("/Users/shenglan/Desktop/15Puzzle-master/picture/background.png"));
        background.setBounds(26,30,450,484);
        frame.getContentPane().add(background);

        frame.setVisible(true);
    }
}
