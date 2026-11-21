package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

// This class stores tuned data from our drivetrain to use in pathing logic - Jason
public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("frontL");
        c.frontRightName.set("frontR");
        c.backLeftName.set("backL");
        c.backRightName.set("backR");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("odometry");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-3.939719012403113);
        c.yPodOffset.set(-4.2323861910602245);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.23642172537752265);
                Controller secondaryTranslationalForward = Controller.proportional(0.08735151022214506);
                Controller primaryTranslationalLateral = Controller.proportional(0.32647363572099625);
                Controller secondaryTranslationalLateral = Controller.proportional(0.120623284862698);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.0185641962133453));
                c.brake.set(Controller.proportionalFeedforward(0.015779566781343506));

                c.headingFeedback.set(Controller.proportional(6.727520248643406));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.05841003329500955, 4.795640380992786E-4));

                c.linearBrakeCoefficients.set(Matrix.diag(0.0664888049345072, 0.05410747234204807));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0014741150817442858, 0.0015375508616435136));

                c.maxAchievableForwardVelocity.set(56.269305649482625);
                c.maxAchievableStrafeVelocity.set(48.439427792315136);
                c.naturalForwardDeceleration.set(29.495927570431824);
                c.naturalStrafeDeceleration.set(62.14630127738733);
            }
    );
    public static Follower create(HardwareMap h) {
        // return new Follower(Drivetrain, Localizer, Foresight);
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}