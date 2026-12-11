package first.robot.subsystems;

import org.wpilib.command2.Command;
import org.wpilib.command2.SubsystemBase;

import first.robot.subsystems.io.FlyWheel.FlyWheelIO;
import first.robot.subsystems.io.FlyWheel.FlyWheelIOInputsAutoLogged;

public class IntakeSubsystem extends SubsystemBase {

    // Voltage is set to 6 
    private static final double kRollerIntakeVolts = 6.0;

    private final FlyWheelIO rollerMotor;
    private final FlyWheelIOInputsAutoLogged inputs = new FlyWheelIOInputsAutoLogged();
    

    public IntakeSubsystem(FlyWheelIO motor) {
        rollerMotor = motor;
        // IntakeSubsystem intake = new IntakeSubsystem(new FlywheelIOSim);
    }



    public Command startIntake() {
        return runOnce(() -> {
            rollerMotor.setVoltage(kRollerIntakeVolts);
        });
    }

    public Command stopIntake() {
        return runOnce(() -> {
            rollerMotor.setVoltage(0);
        });
    }

}
