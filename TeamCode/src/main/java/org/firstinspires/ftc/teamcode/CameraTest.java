package org.firstinspires.ftc
  import org.firstinspires.ftc.autoBot.Camera;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;

public class CameraTest extends LinearOpMode{
  Camera cameraTest = new Camera(hardwareMap, new Position(0,0,0), new YawPitchRollAngles(0,0,Math.toRadians(90)));
  waitForStart();
  while(opModeIsActive()){
    Position robotPos = cameraTest.getPosition();
    
  }
  }
