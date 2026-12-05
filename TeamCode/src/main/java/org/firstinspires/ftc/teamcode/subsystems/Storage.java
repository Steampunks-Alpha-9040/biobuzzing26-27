package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.pedropathing.ivy.Command;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextCRServo;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;

public class Storage implements Mechanism {

    public Storage(){}
    public final NextMotor storageRoller = new NextMotor(RobotController.controlHub(), 2);

    public void init(){
        storageRoller.setDirection(NextMotor.Direction.REVERSE);
        storageRoller.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
    }
    @NonNull
    @Override
    public Command getDefaultCommand() {
        return stop();
    }
    

    public Command spinStorageForward(){
        return Command.build().requiring(this).setStart(() -> {
            storageRoller.setThrottle(0.5);
        }).setEnd(
                endCondition -> {
                    storageRoller.setThrottle(0);
                }
        );
    }

    public Command spinStorageBackward(){
        return Command.build().requiring(this).setStart(() -> {
            storageRoller.setThrottle(-1);
        }).setEnd(
                endCondition -> {
                    storageRoller.setThrottle(0);
                }
        );
    }

    public Command stop(){
        return Command.build().requiring(this).setStart(() ->{
            storageRoller.setThrottle(0);
        });
    }

}
