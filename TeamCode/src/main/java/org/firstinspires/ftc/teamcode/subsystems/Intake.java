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
    public double intakeSpeed = 0.8;

    @Override
    public void initialize() {
        intake = new MotorEx("intake");
        intake.setPower(0);
        intakeSpeed = 0.8;
    }

    public Command speedUp() {
        return new Command() {
            @Override
            public void start() {
                intakeSpeed += 0.1;
            }
            @Override
            public boolean isDone() {
                return true;
            }
        };
    }
    public Command speedDown() {
        return new Command() {
            @Override
            public void start() {
                intakeSpeed -= 0.1;
            }
            @Override
            public boolean isDone() {
                return true;
            }
        };
    }
    public Command toggleOn() {
        return new Command() {
            @Override
            public void start() {
                if (intakeState == intakeStates.ON) {
                    intakeState = intakeStates.OFF;
                } else {
                    intakeState = intakeStates.ON;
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
                    intakeState = intakeStates.OFF;
                } else {
                    intakeState = intakeStates.REVERSE;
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
        if (intakeState ==  intakeStates.ON) {
            intake.setPower(intakeSpeed);
        } else if (intakeState == intakeStates.OFF) {
            intake.setPower(0);
        } else if (intakeState == intakeStates.REVERSE) {
            intake.setPower(-intakeSpeed);
        }
    }
}
