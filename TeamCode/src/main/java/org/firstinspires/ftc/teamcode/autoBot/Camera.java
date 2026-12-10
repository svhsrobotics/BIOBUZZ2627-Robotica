package org.firstinspires.ftc.teamcode.autoBot;



import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

public class Camera {
    private AprilTagProcessor myAprilTagProcessor;
    private AprilTagProcessor.Builder myAprilTagProcesorBuilder;
    private VisionPortal visionPortal;



    public Camera(HardwareMap hardwareMap, Position cameraPosition, YawPitchRollAngles yawPitchRollAngles){
       //custom builder settings
        myAprilTagProcesorBuilder = new AprilTagProcessor.Builder()
                .setDrawCubeProjection(true);
        myAprilTagProcessor = myAprilTagProcesorBuilder
                .setCameraPose(cameraPosition, yawPitchRollAngles)
                .build();

        visionPortal = new VisionPortal.Builder()
                .setCamera(hardwareMap.get(WebcamName.class, "Webcam 1"))
                .addProcessor(myAprilTagProcessor)
                .build();



    }

    /**
     * uses the april tags to find the robot's position
     * @return Position robotPose;
     *  null if no tag is present
     */
    public Position getPos(){
        for(AprilTagDetection detection : myAprilTagProcessor.getDetections()){
            if(detection.robotPose != null){
                return detection.robotPose.getPosition();
            }

        }
        return null; //make sure to handle this so we dont get any mid-match exceptions!

    }

    public YawPitchRollAngles getAngle(){
        for(AprilTagDetection detection : myAprilTagProcessor.getDetections()){
            if(detection.robotPose != null){
                return detection.robotPose.getOrientation();
            }

        }
        return null; //make sure to handle this so we dont get any mid-match exceptions!
    }



}
