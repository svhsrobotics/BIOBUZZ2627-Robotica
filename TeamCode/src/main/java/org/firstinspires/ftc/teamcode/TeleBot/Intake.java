package org.firstinspires.ftc.teamcode.TeleBot;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private final DcMotor intake;
    public Intake(HardwareMap hardwareMap){
        intake = hardwareMap.get(DcMotor.class, "intake");
    }

    /**
     * sets the power to the given value
     * @param power
     */
    public void setPower(double power){
        intake.setPower(power);
    }

    /**
     * sets the power to -1
     */
    public void zoom(){
        intake.setPower(-1);
    }

    public boolean isRunning(){
        if(intake.getPower() != 0){//i know  that the ide wants to simplify it but i think this is easier to read so ¯\_(ツ)_/¯
            return true;
        }
        else{
            return false;
        }
    }
}
