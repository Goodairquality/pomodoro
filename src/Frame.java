
 //import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import javax.swing.Timer;

public class Frame { /* implements actions listener allows us to do stuff with the buttons */
    JFrame frame = new JFrame("Pomodoro"); // makes frame + Title -- Main frame where everythings gnna be
    JLabel pomodoroLabel = new JLabel("POMODORO");
    JLabel timeLabel = new JLabel("25:00");
    JLabel loopsLabel = new JLabel("#1");
    JPanel buttonPanel = new JPanel();

    JButton startTimer = new JButton("Start");
    //JButton pauseTimer = new JButton("Pause");
    JButton endTimer = new JButton("End");

    Color redMain= new Color(0x842A3B);
    Color redText= new Color(0x491818);
    Color redBlock= new Color(0xA3485A);

    Color greenMain= new Color(0x91AC8F);
    Color greenText= new Color(0x4B5945);
    Color greenBlock= new Color(0xB2C9AD);

    /* Fonts Here! */
    Font titleFont =  new Font("Arial", Font.BOLD, 40 );
    Font defFont =  new Font("Arial", Font.BOLD, 100 );
    Font buttonFont = new Font("Arial", Font.PLAIN, 40);

    final int defTimeWork = 1500;
    final int defTimeRest = 300;
    int secsLeft = 5; // set to def time 
    boolean ended = true;
    boolean workPhase = true;
    int loops = 0;

    Timer timer;

    public Frame() {

        
        /* ESTABLISHING FRAME STUFF -- START */
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // makes frame ACTUALLY close instead of hide
        frame.setSize(500,400); // sets x and y dimension for frame
        frame.setResizable(false); // cant be resized EVER
        frame.getContentPane().setBackground(redMain); /* settign BG color to red :DD */
        frame.setLayout(null); //  with a null layout manager, you have to set the bounds of everyuthing you add </3
        frame.setAlwaysOnTop(true);
        

        ImageIcon img = new ImageIcon(getClass().getResource("/pomodoro.png")); // loads image -- just "CAT.png" doesnt work </3
        frame.setIconImage(img.getImage()); // sets image as the icon
        /* ESTABLISHING FRAME STUFF -- END */

        /* LABEL STUFFFF */
        frame.add(pomodoroLabel);
        pomodoroLabel.setForeground(redText); // Sets text color rto yellow
        pomodoroLabel.setVerticalAlignment(JLabel.TOP); /* These set position */
        pomodoroLabel.setHorizontalAlignment(JLabel.CENTER);
        pomodoroLabel.setFont(titleFont);

        pomodoroLabel.setBounds(0,20,500, 50); // setting where the label will be visible
        
        frame.add(timeLabel);
        timeLabel.setForeground(Color.WHITE);
        timeLabel.setFont(defFont);
        timeLabel.setVerticalAlignment(JLabel.BOTTOM);
        timeLabel.setHorizontalAlignment(JLabel.CENTER);
        timeLabel.setBounds(0, 100, 500, 150);


        frame.add(loopsLabel);
        loopsLabel.setBounds(200,60,100,100);
        loopsLabel.setHorizontalAlignment(JLabel.CENTER);
        loopsLabel.setForeground(redText);
        loopsLabel.setFont(titleFont);
        /* LABEL STUFFFF -- END*/

        /* PANEL STUFFFF */
        buttonPanel.setBackground(redBlock);
        buttonPanel.setBounds(0, 280, 500, 100);
        frame.add(buttonPanel);
        /* PANEL STUFFFF */
        
        buttonPanel.add(startTimer);
        buttonPanel.add(endTimer);
        startTimer.setFocusable(false); // gets rid of lil box
        startTimer.setFont(buttonFont);
        startTimer.setBorder(BorderFactory.createEmptyBorder(10,0,10,10));
        startTimer.setContentAreaFilled(false);
        startTimer.setForeground(redText);
        endTimer.setFocusable(false); // gets rid of lil box
        endTimer.setFont(buttonFont);
        endTimer.setFont(buttonFont);
        endTimer.setBorder(BorderFactory.createEmptyBorder(10,10,10,0));
        endTimer.setContentAreaFilled(false);
        endTimer.setForeground(redText);
        
        endTimer.setEnabled(false);
        // ended starts out as true. If the timer was ended/started for the first time, it will start a new timer and make ended false. Make the button read pause
        //if the timer was not ended but rather paused, resume the timer instead of restarting it. Make the button read pause.
        //pause the timer. Make the button read start

        startTimer.addActionListener(e -> {
            if (startTimer.getText().equalsIgnoreCase("Start") && ended == true) {
                this.reset();
                System.out.println("Starting Timer");
                startTimer.setText("Pause");
                timer.start();

            } else if (startTimer.getText().equalsIgnoreCase("Start") && ended == false){
                System.out.println("resuming Timer");
                startTimer.setText("Pause");
                timer.start();

            }else if (startTimer.getText().equalsIgnoreCase("Pause")){
                System.out.println("Pausing Timer");
                startTimer.setText("Start");
                timer.stop();
            }
            
        }); 
        // makes the button funcitonal w LAMBDA Expressions!!

        // EndTimer button instructions
        endTimer.addActionListener(e -> {
            ended = true;
            System.err.println("Ending Timer!" + ended);
            startTimer.setText("Start");
            startTimer.setEnabled(true); // Disables a button
            endTimer.setEnabled(false);
            timer.stop();
            secsLeft = 0;
            loopsLabel.setText("#1");
            timeLabel.setText("00:00");
        });

        frame.setVisible(true); // Create frame

        // Timer functionality
        timer = new Timer(1000, e->{
            if (secsLeft > 0 ) {
                int mins = (secsLeft-1)/60;
                int secs = (secsLeft-1)%60;
                String newTimeLabel = String.format("%02d:%02d", mins, secs);
                timeLabel.setText(newTimeLabel);
                secsLeft--;
            } else {
                // IF we're working and we still have another round, play the timer again.
                if (workPhase && loops+1 < 3) {
                    System.out.println("Breaktime!! We got another tho" + loops);
                    workPhase = false;
                    loops++;
                    timeLabel.setText("05:00");
                    this.setGreen();
                    // loops--;
                    secsLeft=defTimeRest;
                // IF we're working and we dont have another round, end the timer.
                } else if (workPhase) {
                    System.out.println("All done!" + loops);
                    timer.stop();
                    startTimer.setText("Start");
                    this.reset();
                    ended = true;
                    this.setGreen();
                }else if (!workPhase && loops < 3) {
                    System.out.println("Time to work again!!"+ loops);
                    this.setRed();
                    loopsLabel.setText("#" + (loops+1));
                    workPhase = true;
                    secsLeft= defTimeWork;
                    //timer.stop();
                } else {
                    System.out.println(workPhase);
                    ended=true;
                    startTimer.setText("Start");
                    endTimer.setEnabled(false);
                    timer.stop();
                }
            }
                
        });
    }

    public void setRed() {
        frame.getContentPane().setBackground(redMain);
        pomodoroLabel.setForeground(redText);
        loopsLabel.setForeground(redText);
        buttonPanel.setBackground(redBlock);
        startTimer.setForeground(redText);
        endTimer.setForeground(redText);
    }

    public void setGreen() {
        frame.getContentPane().setBackground(greenMain);
        pomodoroLabel.setForeground(greenText);
        loopsLabel.setForeground(greenText);
        buttonPanel.setBackground(greenBlock);
        startTimer.setForeground(greenText);
        endTimer.setForeground(greenText);
    }

    public void reset() {
        ended = false;
        workPhase = true;

        loops = 0;
        loopsLabel.setText("#" + (loops+1));
                
        secsLeft = defTimeWork;

        endTimer.setEnabled(true);

        this.setRed();

    }
}
/*
 * Learned:
 * -    How to create attributes like Labels, Panels, Frames, Icons/Images
 * -    How to set up a frame
 *          frame.setSize(x, y); -- to set the size of the frame
 *          frame.setDefaultCloseOperation(JFrame.CLOSE_ON_EXIT) -- to make its actually close
 *          Setting up BG color, frame icon, etc.
 * -    How to edit labels       
 *          JLabel.setVerticalAlignment/setHorizontalAlignment to set alignment on page
 *          adjust icons and text within a label
 *          adjust the text color (foreground) and font within a label
 *          + icon size is adjusted by text Size
 * 
 */
