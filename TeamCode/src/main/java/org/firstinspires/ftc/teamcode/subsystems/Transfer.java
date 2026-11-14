package org.firstinspires.ftc.teamcode.subsystems;

import androidx.annotation.NonNull;

import com.pedropathing.ivy.Command;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextCRServo;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;

public class Transfer implements Mechanism {
    public Transfer(){}
    public final NextCRServo transferRollerBottom = new NextCRServo(RobotController.expansionHub(), 2);
    public final NextCRServo transferRollerTop = new NextCRServo(RobotController.expansionHub(), 3);


    public void init(){
        transferRollerTop.setDirection(NextMotor.Direction.FORWARD);
        transferRollerBottom.setDirection(NextMotor.Direction.FORWARD);
    }

    public Command spinTransferForward(){
        return Command.build().requiring(this).setStart(() -> {
            transferRollerBottom.setPower(1);
            transferRollerTop.setPower(1);
        }).setEnd(endCondition -> {
            transferRollerBottom.setPower(0);
            transferRollerTop.setPower(0);
        });
    }

    public Command spinTransferBackward(){
        return Command.build().requiring(this).setStart(() -> {
            transferRollerBottom.setPower(-1);
            transferRollerTop.setPower(-1);
        }).setEnd(endCondition -> {
            transferRollerBottom.setPower(0);
            transferRollerTop.setPower(0);
        });
    }
}
