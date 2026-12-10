package first.robot.subsystems;

import org.littletonrobotics.junction.Logger;
import org.wpilib.command2.Command;
import org.wpilib.command2.SubsystemBase;

import first.robot.subsystems.io.FlyWheel.FlyWheelIO;
import first.robot.subsystems.io.FlyWheel.FlyWheelIOInputsAutoLogged;

public class IntakeSubsystem extends SubsystemBase {
    private final FlyWheelIO rollerMotor;
    private final FlyWheelIOInputsAutoLogged inputs;
    private static final double kInputRollerVolts = 6;


    public IntakeSubsystem(FlyWheelIO rollerMotor) {
        this.rollerMotor = rollerMotor;
        this.inputs = new FlyWheelIOInputsAutoLogged();
    }

    public double getRotationsPerMinute() {
        return inputs.velocityRPM;
    }

    private void setRPM(double rotationsPerMinute) {
        rollerMotor.setRPM(rotationsPerMinute);
    }

    private void setVoltage(double volts) {
        rollerMotor.setVoltage(volts);
    }

    @Override
    public void periodic() {
        rollerMotor.updateInputs(inputs);
        Logger.processInputs("Intake", inputs);
    }

    public Command start() {
        // Really, there are two ways you could do this.
        // The naive way is to make your motor run at a constant voltage,
        // hoping that it's fast enough to intake your ball.

        // The other way is to define a target rotationsPerMinute
        // the roller should be at, so you know that it's running at a constant rate.

        // The final way is to combine the first and second method, 
        // running at a steady voltage, but not caring about the actual RPM.
        return runOnce(() -> {
            // setVoltage(kInputRollerVolts);
            setRPM(6000);
        });
    }

    public Command stop() {
        return run(() -> {
            // We don't want the roller to move at all.
            setVoltage(0);
            
        });
    }
}
