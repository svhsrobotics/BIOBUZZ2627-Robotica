package org.firstinspires.ftc.teamcode.TeleBot;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Lift  {
    private final Servo piston1;
    private final Servo piston2;
    private final double interval;
    private double height;

    public Lift(HardwareMap hardwareMap, double interval) {
        piston1 = hardwareMap.get(Servo.class, "piston1");
        piston2 = hardwareMap.get(Servo.class, "piston2");
        this.interval = interval; //sets the class variable to
    }

    private void lift(){
        piston1.setPosition(height);
        piston2.setPosition(height);
    }

    /**
     * sets the position of the lift servos
     * @param height
     */
    public void setPos(double height){
        this.height = height;
        lift();


    }

    /**
     * getter method for height
     * @return height
     */

    public double getPos(){
        return height;
    }
    /**
     * getter method for interval
     * @return interval
     */
    public double getInterval(){
        return interval;
    }
    public void increase(){
        height += interval;
       lift();
    }

    public void decrease(){
        height -= interval;
        lift();
    }

}
