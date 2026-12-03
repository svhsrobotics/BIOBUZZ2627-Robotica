package org.firstinspires.ftc.teamcode.autoBot;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;


public class Shooter {

    private DcMotorEx shootMotor;
    private DcMotorEx reversedMotor;
    public Shooter(HardwareMap hardwareMap) {
        shootMotor = hardwareMap.get(DcMotorEx.class, "shoot1");
        reversedMotor = hardwareMap.get(DcMotorEx.class, "shoot2");
        reversedMotor.setDirection(DcMotorSimple.Direction.REVERSE);

    }

    public class ShootGood implements Action {
        private boolean initialized = false;

        @Override
        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            if(!initialized) {
            shootMotor.setPower(-.3);
            reversedMotor.setPower(-0.3);
           initialized = true;
            }
            double velocity = shootMotor.getVelocity();
            telemetryPacket.put("shooterVelocity: ", velocity);
            return velocity < 10_000; //return true to keep looping the action, return false to stop

        }
    }

    public Action doShootGood(){
        return new ShootGood();
    }
}
