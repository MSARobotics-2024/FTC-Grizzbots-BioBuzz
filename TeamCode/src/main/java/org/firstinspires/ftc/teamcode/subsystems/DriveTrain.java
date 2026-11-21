package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.api.Paths.curve;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.rowanmcalpin.nextftc.core.Subsystem;
import com.rowanmcalpin.nextftc.core.command.Command;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

import java.util.Set;
import java.util.function.DoubleSupplier;

public class DriveTrain extends Subsystem {
    public static final DriveTrain DRIVE_TRAIN = new DriveTrain();
    private DriveTrain() {}

    private Follower driveTrain;
    private final PoseFactory poseFactory = PoseFactory.degrees();
    public HardwareMap hardwareMap;
    public Pose currentPosition = new Pose(0,0,0);
    private final Pose startingPose = poseFactory.of(0,0,0);
    private final Pose endPose = poseFactory.of(96, 45, 0);
    private final Pose controlPose = poseFactory.of(32, 45, 0);
    public Command init() {
        return new Command() {
            @Override
            public void start() {
                driveTrain = Constants.create(hardwareMap);
                driveTrain.setPose(startingPose);
            }
            @Override
            public boolean isDone() {
                return true;
            }
            @Override
            public void stop(boolean interrupted) {
                driveTrain.stop();
            }
            @Override
            public Set<Subsystem> getSubsystems() {
                return Set.of(DriveTrain.this);
            }
        };
    }
    public Command teleOpDrive(DoubleSupplier forward, DoubleSupplier strafe, DoubleSupplier rotation) {
        return new Command() {
            @Override
            public void update() {
                driveTrain.manual(forward.getAsDouble(), strafe.getAsDouble(), rotation.getAsDouble());
            }
            @Override
            public boolean isDone() {
                return false;
            }
            @Override
            public void stop(boolean interrupted) {
                driveTrain.stop();
            }
            @Override
            public Set<Subsystem> getSubsystems() {
                return Set.of(DriveTrain.this);
            }
        };
    }
    public Command autoPath() {
        return new Command() {
            @Override
            public void start() {
                driveTrain.follow(curve(driveTrain.pose(),controlPose,endPose).constant(0));
            }
            @Override
            public boolean isDone() {
                return !driveTrain.following();
            }
            @Override
            public void stop(boolean interrupted) {
                driveTrain.stop();
            }
            @Override
            public Set<Subsystem> getSubsystems() {
                return Set.of(DriveTrain.this);
            }
        };
    }

    @Override
    public void periodic() {
        if (driveTrain != null) {
            driveTrain.update();
            currentPosition = driveTrain.pose();
        }
    }
}
