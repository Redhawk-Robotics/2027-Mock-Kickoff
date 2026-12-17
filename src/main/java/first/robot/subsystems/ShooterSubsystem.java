package first.robot.subsystems;

import org.wpilib.command2.Command;
import org.wpilib.command2.SubsystemBase;

import first.robot.subsystems.io.FlyWheel.FlyWheelIO;
import first.robot.subsystems.io.FlyWheel.FlyWheelIOInputsAutoLogged;
import first.robot.subsystems.io.Servo.ServoIO;
import first.robot.subsystems.io.Servo.ServoIOInputsAutoLogged;

public class ShooterSubsystem extends SubsystemBase {
    private final ServoIO hoodServo;
    private final ServoIOInputsAutoLogged hoodServoInputs = new ServoIOInputsAutoLogged();
    
    private final FlyWheelIO shooterMotor;
    private final FlyWheelIOInputsAutoLogged shooterMotorInputs = new FlyWheelIOInputsAutoLogged();

    private final double kShooterVelocity = 3000;


    public ShooterSubsystem(ServoIO hoodServo, FlyWheelIO shooterMotor) {
        this.hoodServo = hoodServo;
        this.shooterMotor = shooterMotor;
    }

    public Command spinupShooter() {
        return runOnce(() -> {
            shooterMotor.setRPM(kShooterVelocity);
        });
    }

    public Command stopShooter() {
        return runOnce(() -> {
            shooterMotor.setVoltage(0);
        });
    }
}