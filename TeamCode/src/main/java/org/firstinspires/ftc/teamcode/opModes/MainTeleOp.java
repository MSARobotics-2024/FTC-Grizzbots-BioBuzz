package org.firstinspires.ftc.teamcode.opModes;

import static org.firstinspires.ftc.teamcode.subsystems.Catapult.CATAPULT;
import static org.firstinspires.ftc.teamcode.subsystems.DriveTrain.DRIVE_TRAIN;
import static org.firstinspires.ftc.teamcode.subsystems.Intake.INTAKE;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.rowanmcalpin.nextftc.ftc.NextFTCOpMode;

@TeleOp(group="OpModes", name="MainTeleOp")
public class MainTeleOp extends NextFTCOpMode {
    public MainTeleOp() {
        super(DRIVE_TRAIN, INTAKE, CATAPULT);
    }
    @Override
    public void onInit() {
        DRIVE_TRAIN.hardwareMap = this.hardwareMap;
        DRIVE_TRAIN.init().invoke();
    }
    @Override
    public void onStartButtonPressed() {
        DRIVE_TRAIN.teleOpDrive(()->-gamepad1.left_stick_y, ()->-gamepad1.left_stick_x, ()->-gamepad1.right_stick_x).invoke();
        gamepadManager.getGamepad1().getCircle().setPressedCommand(INTAKE::toggleOn);
        gamepadManager.getGamepad1().getTriangle().setPressedCommand(INTAKE::toggleReverse);
        gamepadManager.getGamepad1().getDpadUp().setPressedCommand(INTAKE::speedUp);
        gamepadManager.getGamepad1().getDpadDown().setPressedCommand(INTAKE::speedDown);
    }
    @Override
    public void onUpdate() {
        CATAPULT.setLeftCatapultPower(gamepad2.left_trigger).invoke();
        CATAPULT.setRightCatapultPower(gamepad2.right_trigger).invoke();
        telemetry.addData("Positon", DRIVE_TRAIN.currentPosition);
        telemetry.addData("Intake Power", INTAKE.intakeSpeed);
        telemetry.update();
    }
}
