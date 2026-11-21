package org.firstinspires.ftc.teamcode.opModes;

import static org.firstinspires.ftc.teamcode.subsystems.Catapult.CATAPULT;
import static org.firstinspires.ftc.teamcode.subsystems.DriveTrain.DRIVE_TRAIN;
import static org.firstinspires.ftc.teamcode.subsystems.Intake.INTAKE;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.rowanmcalpin.nextftc.core.command.Command;
import com.rowanmcalpin.nextftc.core.command.groups.CommandGroup;
import com.rowanmcalpin.nextftc.core.command.groups.SequentialGroup;
import com.rowanmcalpin.nextftc.ftc.NextFTCOpMode;

@Autonomous(group="OpModes", name="MainAuto")
public class MainAuto extends NextFTCOpMode {
    public MainAuto() {
        super(DRIVE_TRAIN, INTAKE, CATAPULT);
    }
    @Override
    public void onInit() {
        DRIVE_TRAIN.hardwareMap = this.hardwareMap;
        DRIVE_TRAIN.init().invoke();
    }
    @Override
    public void onStartButtonPressed() {
        new SequentialGroup(CATAPULT.setLeftCatapultPower(1).and(CATAPULT.setRightCatapultPower(1))
                .thenWait(2)
                .then(CATAPULT.setLeftCatapultPower(0).and(CATAPULT.setRightCatapultPower(0)))
                .then(DRIVE_TRAIN.autoPath())
        ).start();
    }
    @Override
    public void onUpdate() {
        telemetry.addData("Positon", DRIVE_TRAIN.currentPosition);
        telemetry.update();
    }
}
