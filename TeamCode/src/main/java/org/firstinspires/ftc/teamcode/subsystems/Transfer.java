package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.pedropathing.ivy.Command;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextCRServo;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;
import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.*;


public class Transfer implements Mechanism {
    public Transfer(){}
    public final NextCRServo transferPusher = new NextCRServo(RobotController.controlHub(), 3);
    public final NextMotor transferRoller = new NextMotor(RobotController.controlHub(), 2);

    public void init(){
        transferRoller.setDirection(NextMotor.Direction.FORWARD);
        transferRoller.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.BRAKE);
    }

    @NonNull
    public Command getDefaultCommand() {
        return infinite(() -> {
            transferRoller.setThrottle(0);
        });
    }

    public Command spinTransferForward() {
        return sequential(
                Command.build()
                        .requiring(this)
                        .setStart(() -> transferPusher.setPower(1)),
                waitMs(500),
                Command.build()
                        .requiring(this)
                        .setStart(() -> transferRoller.setThrottle(1))
        );
    }

    public Command spinTransferBackward(){
        return Command.build().requiring(this).setStart(() -> {
            transferRoller.setThrottle(-1);
            transferPusher.setPower(-1);
        });
    }
}
