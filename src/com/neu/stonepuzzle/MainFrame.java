package com.neu.stonepuzzle;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.net.URL;
import java.util.Random;

public class MainFrame extends JFrame implements KeyListener {
    int[][] image = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 0}
    };
    int[][] win = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 0}
    };
    int row;
    int column;
    int count; //统计移动的步数

    // ✅ 构造方法（自动执行）
    public MainFrame() {
        //调用窗口对象进行监听
        //窗体对象.addKeyListener(实现类对象)
        this.addKeyListener(this);

        initData();
        initFrame();
        paintView();
        setVisible(true);  // 必须显示窗口
    }

    private ImageIcon loadImage(String fileName) {
        // 拼接资源路径
        String path = "/pictures/" + fileName;

        // 从 resources 目录中查找图片
        URL imageUrl = MainFrame.class.getResource(path);

        // 如果找不到图片，抛出清晰的错误信息
        if (imageUrl == null) {
            throw new IllegalArgumentException("找不到图片资源：" + path);
        }

        // 返回图片对象
        return new ImageIcon(imageUrl);
    }

    //打乱二维数组
    public void initData() {
        Random r = new Random();
        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 4; i++) {
                int x = r.nextInt(4);
                int y = r.nextInt(4);
                //替换数字
                //image[j][i] 。A
                //image[x][y] 。B
                // C = A; A= B； B= C；
                int temp = image[j][i];
                image[j][i] = image[x][y];
                image[x][y] = temp;
            }
        }

        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 4; i++) {
                if(image[j][i] == 0){
                    row = j;
                    column = i;
                }
            }
        }
    }

    public void initFrame() {
        setSize(514, 595);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("Stone Puzzles V1.0");
        setAlwaysOnTop(true);
        setLocationRelativeTo(null);
    }

    /**
     * 此方法用于绘制面板
     */
    public void paintView() {
        setLayout(null);
        super.getContentPane().removeAll();
        //统计步数
        JLabel scoreLabel = new JLabel("累计移动步数：" + count);
        scoreLabel.setBounds(50,20,150,20);
        getContentPane().add(scoreLabel);

        if(victory()){
            //加载胜利图片，添加到窗体中
            JLabel winLabel = new JLabel(loadImage("win.png"));
            winLabel.setBounds(124,230,266,88);
            getContentPane().add(winLabel);
        }
        //设置重新开始按键
        JButton restart = new JButton("重新游戏");
         restart.setBounds(350,20,100,20);
         getContentPane().add(restart);
         restart.setFocusable(false);
         restart.addActionListener(e -> {
             count = 0;
             initData();
             paintView();
         });{};

        // 添加小格子（会显示在上面）
        for (int j = 0; j < 4; j++) {
            for (int i = 0; i < 4; i++) {
                JLabel jl1 = new JLabel(
                        loadImage(image[j][i] + ".png")
                );

                jl1.setBounds(50 + 100 * i, 90 + 100 * j, 100, 100);
                getContentPane().add(jl1);
            }
        }

        // 再添加背景（放最底层）
        JLabel background = new JLabel(loadImage("background.png"));
        background.setBounds(26, 30, 450, 484);
        getContentPane().add(background);
        //通知面板做刷新
        super.getContentPane().repaint();
    }

    public boolean victory(){
        for (int i = 0; i < image.length; i++) {
            for (int j = 0; j < image.length; j++) {
                if(image[i][j] != win[i][j]){
                    return false;
                }
            }
        }

        return true;
    }

    // ✅ main 方法（程序入口）
    public static void main(String[] args) {
        new MainFrame();
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        move(keyCode);
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    /**
     * 此方法用于移动图片
     * @param keyCode
     */
    private void move(int keyCode) {
        if(victory()){
            return;
        }
        if (keyCode == 39) {
            int temp = image[row][column];
            //空白块和右侧的数据交换
            //image[row][column]   image[row][column+1]
            if (column > 0) {
                image[row][column] = image[row][column - 1];
                image[row][column - 1] = temp;
                column--;
                count++;
            }
        } else if (keyCode == 40) {
            if (row > 0) {
                int temp = image[row][column];
                image[row][column] = image[row - 1][column];
                image[row - 1][column] = temp;
                row--;
                count++;
            }
        } else if (keyCode == 37) {
            if (column < 3) {
                int temp = image[row][column];
                image[row][column] = image[row][column + 1];
                image[row][column + 1] = temp;
                column++;   // 空白块向右移动
                count++;
            }
        } else if (keyCode == 38) {
            if (row < 3) {
                int temp = image[row][column];
                image[row][column] = image[row + 1][column];
                image[row + 1][column] = temp;
                row++;
                count++;
            }
        }else if (keyCode ==90){
            image = new int[][]{
                    {1, 2, 3, 4},
                    {5, 6, 7, 8},
                    {9, 10, 11, 12},
                    {13, 14, 15, 0}
            };
        }
        paintView();
    }
}