package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.pedropathing.ivy.Command;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextCRServo;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.commands.Commands;

import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.*;


public class Transfer implements Mechanism {
    public Transfer(){}
    public final NextCRServo transferPusher = new NextCRServo(RobotController.controlHub(), 0);
    public final NextMotor transferRoller = new NextMotor(RobotController.expansionHub(), 2);

    public void init(){
        transferRoller.setDirection(NextMotor.Direction.FORWARD);
        transferRoller.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.FLOAT);
        transferPusher.setDirection(NextMotor.Direction.REVERSE);
        transferPusher.enable();
    }

    public Command spinPusherForward() {
        return Command.build()
                        .requiring(this)
                        .setStart(() -> transferPusher.setPower(1))
                        .setEnd(endCondition -> {transferPusher.setPower(0);});
    }

    public Command spinRollersForward(){
        return instant(() -> transferRoller.setThrottle(1));
    }

    public void stopRollers(){
        transferRoller.setThrottle(0);
    }

    public Command waitSpinup(){
        return waitMs(500);
    }

    public Command spinTransferBackward(){
        return Command.build().requiring(this).setStart(() -> {
            transferRoller.setThrottle(-1);
            transferPusher.setPower(-1);
        });
    }
}
