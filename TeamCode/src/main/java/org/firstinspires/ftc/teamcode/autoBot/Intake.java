package org.firstinspires.ftc.teamcode.autoBot;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private DcMotorEx intake;

    public Intake(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotorEx.class, "intake");
    }


    public class SpinIn implements Action {
        private boolean init = false;

        public boolean run(@NonNull TelemetryPacket telemetryPacket) {
            if (!init) {
                init = true;
                intake.setPower(0.3);
            }
            return intake.getVelocity() < 10_000;
        }
    }
    public Action SpinIn(){ return new SpinIn();}
}