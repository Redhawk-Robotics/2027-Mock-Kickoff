package first.robot.subsystems.io.Servo;

import static org.wpilib.units.Units.Degrees;

import org.wpilib.math.controller.PIDController;
import org.wpilib.math.system.DCMotor;
import org.wpilib.math.system.Models;
import org.wpilib.simulation.DCMotorSim;
import org.wpilib.units.AngleUnit;

public class ServoIOSim implements ServoIO {
    private final static DCMotor gearBox = DCMotor.getKrakenX60(1);
    private final static double momentOfInteria = 0.038;
    private final static double gearRatio = 1;

    private final PIDController controller = new PIDController(.1, .0, 0);

    private final DCMotorSim motor;

    // Stored in degrees
    private boolean aiming = false;

    
    public ServoIOSim() {
        this(gearBox, momentOfInteria, gearRatio);
    }
    
    public ServoIOSim(DCMotor gearBox, double momentOfInteria, double gearRatio) {
        motor = new DCMotorSim(Models.singleJointedArmFromPhysicalConstants(gearBox, momentOfInteria, gearRatio), gearBox);
    }


    @Override
    public void setAngle(double angle, AngleUnit unit) {
        aiming = true;
        controller.setSetpoint(Degrees.convertFrom(angle, unit));
    }

    @Override
    public void updateInputs(ServoIOInputsAutoLogged inputs) {
        if (aiming) {
            double targetVoltage = Math.clamp(controller.calculate(inputs.servoAngle), -12, 12);
            motor.setInputVoltage(targetVoltage);
        }

        motor.update(0.02);

        inputs.aiming = aiming;
        inputs.appliedVoltage = motor.getInputVoltage();
        inputs.servoAngle = Math.toDegrees(motor.getAngularPosition());
        inputs.statorCurrent = motor.getCurrentDraw();
        inputs.supplyCurrent = motor.getCurrentDraw(); // forgot how to get
        inputs.temperatureC = 0; // cannot get
    }
}

