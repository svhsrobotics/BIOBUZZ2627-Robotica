package org.firstinspires.ftc.teamcode.TeleBot;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    private final DcMotorEx shoot1;
    private final DcMotorEx shoot2;
   public enum MOTORS {
            SHOOT1, SHOOT2
    }
    public Shooter(HardwareMap hardwareMap){
        shoot1 = hardwareMap.get(DcMotorEx.class, "shoot1");
        shoot2 = hardwareMap.get(DcMotorEx.class, "shoot2");
        shoot2.setDirection(DcMotorSimple.Direction.REVERSE);

    }

    /**
     * sets the power of the shooter motors
     * @param power
     */
    public void setPower(double power){
        shoot1.setPower(power);
        shoot2.setPower(power);
    }

    /**
     * returns the motor power for the provided motor
     * @param motor
     * @return
     */
    public double getPower (MOTORS motor){
       switch(motor){
           case SHOOT1: return shoot1.getPower();
           case SHOOT2: return  shoot2.getPower();
           default: throw new IllegalArgumentException();
       }
    }
}
