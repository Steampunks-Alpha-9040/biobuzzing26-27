package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.pedropathing.ivy.Command;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextCRServo;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;

public class Storage implements Mechanism {

    public Storage(){}
    public final NextCRServo leftStorageRoller = new NextCRServo(RobotController.expansionHub(), 1);
    public final NextCRServo rightStorageRoller = new NextCRServo(RobotController.controlHub(), 0);


    public void init(){
        leftStorageRoller.enable();
        rightStorageRoller.enable();
        leftStorageRoller.setDirection(NextMotor.Direction.FORWARD);
        rightStorageRoller.setDirection(NextMotor.Direction.REVERSE);
    }
    @NonNull
    @Override
    public Command getDefaultCommand() {
        return stop();
    }
    

    public Command spinStorageForward(){
        return Command.build().requiring(this).setStart(() -> {
            leftStorageRoller.setPower(1);
            rightStorageRoller.setPower(1);
        }).setEnd(endCondition -> {
            leftStorageRoller.setPower(0);
            rightStorageRoller.setPower(0);
        });
    }

    public Command spinStorageBackward(){
        return Command.build().requiring(this).setStart(() -> {
            leftStorageRoller.setPower(-1);
            rightStorageRoller.setPower(-1);
        }).setEnd(endCondition -> {
            leftStorageRoller.setPower(0);
            rightStorageRoller.setPower(0);
        });
    }

    public Command stop(){
        return Command.build().requiring(this).setStart(() ->{
            leftStorageRoller.setPower(0);
            rightStorageRoller.setPower(0);
        });
    }

}
