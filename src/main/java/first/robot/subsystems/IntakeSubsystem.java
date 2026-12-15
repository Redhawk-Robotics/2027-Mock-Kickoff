package first.robot.subsystems;

import org.littletonrobotics.junction.Logger;
import org.wpilib.command2.Command;
import org.wpilib.command2.SubsystemBase;
import org.wpilib.math.system.DCMotor;

import first.robot.subsystems.io.FlyWheel.FlyWheelIO;
import first.robot.subsystems.io.FlyWheel.FlyWheelIOInputsAutoLogged;

public class IntakeSubsystem extends SubsystemBase {

    // Voltage is set to 6 
    private static final double kRollerIntakeVelocity = 5000;

    private final FlyWheelIO rollerMotor;
    private final FlyWheelIOInputsAutoLogged inputs = new FlyWheelIOInputsAutoLogged();
    

    public IntakeSubsystem(FlyWheelIO motor) {
        rollerMotor = motor;
    }

    @Override
    public void periodic() {
        rollerMotor.updateInputs(inputs);
        Logger.processInputs("Inputs/rollerMotorInputs", inputs);
    }

    public Command startIntake() {
        return runOnce(() -> {
            rollerMotor.setRPM(kRollerIntakeVelocity);
        });
    }

    public Command stopIntake() {
        return runOnce(() -> {
            rollerMotor.setVoltage(0);
        });
    }

}
