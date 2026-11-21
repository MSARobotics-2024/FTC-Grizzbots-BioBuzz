package org.firstinspires.ftc.teamcode.subsystems;

import com.rowanmcalpin.nextftc.core.Subsystem;
import com.rowanmcalpin.nextftc.core.command.Command;
import com.rowanmcalpin.nextftc.ftc.hardware.controllables.MotorEx;

public class Catapult extends Subsystem {
    public static final Catapult CATAPULT = new Catapult();
    private Catapult() {}

    private MotorEx leftCatapult;
    private MotorEx rightCatapult;

    @Override
    public void initialize() {
        leftCatapult = new MotorEx("leftCatapultMotor");
        rightCatapult = new MotorEx("rightCatapultMotor");
        leftCatapult.setPower(0);
        rightCatapult.setPower(0);
    }

    public Command setLeftCatapultPower(double power) {
        return new Command() {
            @Override
            public void start() {
                leftCatapult.setPower(power);
            }
            @Override
            public boolean isDone() {
                return true;
            }
        };
    }
    public Command setRightCatapultPower(double power) {
        return new Command() {
            @Override
            public void start() {
                rightCatapult.setPower(power);
            }
            @Override
            public boolean isDone() {
                return true;
            }
        };
    }
}
