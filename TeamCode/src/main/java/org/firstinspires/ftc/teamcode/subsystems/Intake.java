package org.firstinspires.ftc.teamcode.subsystems;

import com.rowanmcalpin.nextftc.core.Subsystem;
import com.rowanmcalpin.nextftc.core.command.Command;
import com.rowanmcalpin.nextftc.ftc.hardware.controllables.MotorEx;

public class Intake extends Subsystem {
    public static final Intake INTAKE = new Intake();
    private Intake() {}

    private MotorEx intake;
    private enum intakeStates {ON, OFF, REVERSE}
    private intakeStates intakeState;

    @Override
    public void initialize() {
        intake = new MotorEx("intake");
        intake.setPower(0);
    }

    public Command toggleOn() {
        return new Command() {
            @Override
            public void start() {
                if (intakeState == intakeStates.ON) {
                    intake.setPower(0);
                } else {
                    intake.setPower(1);
                }
            }
            @Override
            public boolean isDone() {
                return true;
            }
        };
    }
    public Command toggleReverse() {
        return new Command() {
            @Override
            public void start() {
                if (intakeState == intakeStates.REVERSE) {
                    intake.setPower(0);
                } else {
                    intake.setPower(-1);
                }
            }
            @Override
            public boolean isDone() {
                return true;
            }
        };
    }

    @Override
    public void periodic() {
        if (intake.getPower() == 0) {
            intakeState = intakeStates.OFF;
        } else if (intake.getPower() >0) {
            intakeState = intakeStates.ON;
        } else if (intake.getPower() < 0) {
            intakeState = intakeStates.REVERSE;
        }
    }
}
