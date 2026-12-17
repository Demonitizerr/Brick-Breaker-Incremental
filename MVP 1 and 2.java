//import java.awt.*;
//import java.awt.event.KeyEvent;
//import java.awt.event.KeyListener;
//import java.awt.event.MouseEvent;
//import java.awt.event.MouseListener;
//import java.awt.event.MouseMotionListener;
//import java.awt.image.*;
//import java.awt.geom.*;
//import javax.swing.*;
//
//
//public class Main extends Canvas implements KeyListener, MouseListener, MouseMotionListener {
//
//    // variables and constants
//    static final int WIDTH = 1280;
//    static final int HEIGHT = 720;
//    static int borderIndent = 10;
//    static final int BUFFER_COUNT = 3;
//    static final int FRAME_DELAY = 16;
//
//    static final int PADDLE_HEIGHT = 20;
//    static final int PADDLE_WIDTH = 200;
//    static Rectangle paddle = new Rectangle(WIDTH/2-PADDLE_WIDTH/2, HEIGHT-75, PADDLE_WIDTH, PADDLE_HEIGHT);
//    static int paddleSpeed = 25;
//
//
//    static final int BALL_DIAMETER = 25;
//    static final int ballSpeed = 25;
//    static double ballSpeedX = 0;
//    static double ballSpeedY = 0;
//    static double ballStartX = WIDTH/2-BALL_DIAMETER/2;
//    static int ballStartY = HEIGHT-120;
////    static double ballStartX = 627.5;
////    static int ballStartY = 600;
//    static Ellipse2D.Double ball = new Ellipse2D.Double(ballStartX, ballStartY, BALL_DIAMETER, BALL_DIAMETER);
//    static boolean ballAimable = true;
//
//
//    static int mouseX = WIDTH/2;
//    static int mouseY = HEIGHT/2;
//    static boolean leftButton = false;
//    static boolean rightButton = false;
//
//
//
//
//    public static void main(String[] args) {
//        // Creates the window
//        JFrame frame = new JFrame("My Game");
//        Main game = new Main();
//        game.setPreferredSize(new Dimension(WIDTH, HEIGHT));
//        frame.add(game);
//        frame.pack();
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setVisible(true);
//
//        //listeners
//        game.addKeyListener(game);
//        game.addMouseListener(game);
//        game.addMouseMotionListener(game);
//        game.requestFocus();
//
//        // Sets up the drawing buffer
//        game.createBufferStrategy(BUFFER_COUNT);
//        BufferStrategy bs = game.getBufferStrategy();
//
//
//        // Starts the game loop
//        while (true) {
//            Graphics g = bs.getDrawGraphics();
//            Graphics2D g2d = (Graphics2D) g;
//
//
//            //logic
//            game.paddleMovement();
//            game.ballMove();
//            game.ballBounce();
//
//            //draw
//            game.setBackground(g2d);
//            game.drawPaddle(g2d);
//            game.drawBall(g2d);
//
//
//            game.centeredLines(g2d);
//            game.crosshair(g2d);
//
//
//
//
//
//
//
//
//            g.dispose();
//            bs.show();
//
//            try {
//                Thread.sleep(FRAME_DELAY);
//            }
//            catch (Exception e) {
//            }
//        }
//    }
//
//    //////////////////// HANDLE KEYS //////////////////////////
//    public void keyPressed(KeyEvent e) {
//        if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT){
//            leftButton = true;
//        }
//        if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT){
//            rightButton = true;
//        }
//
//        if(e.getKeyCode() == KeyEvent.VK_SPACE){
//            ball.x = WIDTH/2-BALL_DIAMETER/2;
//            ball.y = HEIGHT-120;
//            ballSpeedY = 0;
//            ballSpeedX = 0;
//            ballAimable = true;
//        }
//    }
//
//    public void keyReleased(KeyEvent e) {
//        if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT){
//            leftButton = false;
//        }
//        if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT){
//            rightButton = false;
//        }
//    }
//
//    public void keyTyped(KeyEvent e) {}
//
//    //////////////////// HANDLE MOUSE //////////////////////////
//
//    public void mouseDragged(MouseEvent e) {}
//
//    public void mouseMoved(MouseEvent e) {
//        mouseX = e.getX();
//        mouseY = e.getY();
//    }
//
//    public void mouseClicked(MouseEvent e) {
//        ballAim();
//    }
//
//    public void mouseEntered(MouseEvent e) {}
//
//    public void mouseExited(MouseEvent e) {}
//
//    public void mousePressed(MouseEvent e) {}
//
//    public void mouseReleased(MouseEvent e) {}
//
//    public void setBackground(Graphics2D g2d){
//        g2d.setColor(new Color(50, 50, 50));
//        g2d.fillRect(0, 0, WIDTH, HEIGHT);
//    }
//
//    public void drawPaddle(Graphics2D g2d){
//        g2d.setColor(Color.WHITE);
//        g2d.fill(paddle);
//    }
//
//    public void paddleMovement(){
//        if (rightButton == true){
//            paddle.x += paddleSpeed;
//            if (paddle.x > WIDTH-borderIndent-paddle.width){
//                paddle.x = WIDTH-borderIndent-paddle.width;
//            }
//        }
//        if (leftButton == true){
//            paddle.x -= paddleSpeed;
//            if (paddle.x < borderIndent){
//                paddle.x = borderIndent;
//            }
//        }
//    }
//
//    public void drawBall(Graphics2D g2d){
//        g2d.setColor(Color.WHITE);
//        g2d.fill(ball);
//    }
//
//    public void ballMove(){
//        ball.x += ballSpeedX;
//        ball.y += ballSpeedY;
//    }
//
//    public void ballBounce(){
//        if (ball.x + ball.width >= WIDTH-borderIndent && ballSpeedX > 0){
//            ballSpeedX *= -1;
//        }
//        if (ball.x <= borderIndent && ballSpeedX < 0){
//            ballSpeedX *= -1;
//        }
//        if (ball.y <= borderIndent && ballSpeedY < 0){
//            ballSpeedY *= -1;
//        }
//        if (ball.y + ball.height >= HEIGHT-borderIndent && ballSpeedY > 0){
//            ballSpeedY *= -1;
//        }
//        if (paddle.intersects(ball.getBounds2D()) == true && ballSpeedY > 0){
//            ballSpeedY *= -1;
//            ball.y = paddle.y-ball.height;
//        }
//        if (paddle.intersects(ball.getBounds2D()) == true && ballSpeedY < 0){
//            ballSpeedY *= -1;
//            ball.y = paddle.y+paddle.height;
//        }
//    }
//
//    public void ballAim(){
////        System.out.println("--------------");
//        double distanceX = mouseX-ball.getCenterX();
//        double distanceY = mouseY - ball.getCenterY();
//
//        double distance = Math.sqrt(distanceX*distanceX+distanceY*distanceY);
//        if (ballAimable == true){
//            ballSpeedX = distanceX/distance * ballSpeed;
//            ballSpeedY = distanceY/distance * ballSpeed;
//            ballAimable = false;
//        }
////        ballSpeedX = -1 * ballSpeed;
////        ballSpeedY = -1 * ballSpeed;
//    }
//
//
//    public void centeredLines(Graphics2D g2d){
//        g2d.setColor(new Color(255,255,255, 100));
//        g2d.fillRect(WIDTH/2-5,0,10, HEIGHT);
//        g2d.fillRect(0,HEIGHT/2-5,WIDTH, 10);
//    }
//
//    public void crosshair(Graphics2D g2d){
//        g2d.setColor(new Color(255,255,255, 100));
//        g2d.fillRect(mouseX-5,0,10, HEIGHT);
//        g2d.fillRect(0,mouseY-5,WIDTH, 10);
//    }
//}
//
