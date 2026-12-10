package first.robot.subsystems.io.FlyWheel;

import org.littletonrobotics.junction.Logger;
import org.wpilib.math.controller.PIDController;
import org.wpilib.math.system.DCMotor;
import org.wpilib.math.system.Models;
import org.wpilib.simulation.FlywheelSim;

public class FlywheelIOSim implements FlyWheelIO {
    private static final DCMotor gearbox = DCMotor.getKrakenX60(1);
    private static final double momentOfInteria = 0.0038;
    private static final double gearRatio = 1;

    private final PIDController controller = new PIDController(.15, .05, 0);

    private final FlywheelSim motor;
    private boolean closedLoopControl = false;
    private double targetVoltage = 0;
    private double targetRPM = 0;

    public FlywheelIOSim(DCMotor gearbox, double momentOfInteria, double gearRatio) {
        motor = new FlywheelSim(Models.flywheelFromPhysicalConstants(gearbox, momentOfInteria, gearRatio), gearbox);
    }

    public FlywheelIOSim() {
        this(gearbox, momentOfInteria, gearRatio);
    }

    @Override
    public void updateInputs(FlyWheelIOInputsAutoLogged inputs) {
        Logger.recordOutput("Intake/closedLoopControl", closedLoopControl);

        if (closedLoopControl) {
            double outputVoltage = controller.calculate(inputs.velocityRPM);
            double appliedVoltage = Math.clamp(outputVoltage, -12, 12);
            motor.setInputVoltage(appliedVoltage);
        } else {
            motor.setInputVoltage(targetVoltage);
        }

        motor.update(0.02);


        inputs.velocityRPM = (motor.getAngularVelocity() / (2 * Math.PI)) * 60; // convert rad / s -> rotations / per minute
        inputs.appliedVoltage = motor.getInputVoltage();
        inputs.statorCurrent = motor.getCurrentDraw();        

        inputs.supplyCurrent = inputs.statorCurrent; // todo: make accurate
        inputs.tempCelsius = 0;
    }

    @Override
    public void setRPM(double rotationsPerMinute) {
    
        targetRPM = rotationsPerMinute;
        closedLoopControl = true;
        targetVoltage = 0;

        controller.setSetpoint(rotationsPerMinute);
    }

    @Override
    public void setVoltage(double volts) {
        closedLoopControl = false;
        targetVoltage = volts;
    }

    @Override
    public void configurePID(double kP, double kI, double kD) {
        controller.setPID(kP, kI, kD);
    }
}
