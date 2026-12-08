package first.robot.mechanisms;
 
import org.wpilib.math.system.DCMotor;
import org.wpilib.math.system.Models;
import org.wpilib.simulation.DCMotorSim;
 
public class MotorIOSim implements MotorIO {
    private static final double kLoopSeconds = 0.02;
    private static final double kMaxVolts = 12.0;
    private static final double kP = 0.1; // same gain as MotorIOReal, in duty cycle per rotation
 
    private final DCMotor gearbox = DCMotor.getNEO(1);
    // Plant: one NEO, 0.004 kg*m^2 of inertia, 1:1 gearing
    private final DCMotorSim sim = new DCMotorSim(
            Models.singleJointedArmFromPhysicalConstants(gearbox, 0.004, 1.0), gearbox);
 
    private boolean closedLoop = false;
    private double appliedVolts = 0;
 
    private double targetVoltage = 0;
    private double targetPower = 0;
    private double targetAngle = -1;
 
    @Override
    public void setPower(double power) {
        closedLoop = false;
        targetPower = power;
        targetAngle = -1;
        appliedVolts = clampVolts(power * kMaxVolts);
    }
 
    @Override
    public void setVoltage(double volts) {
        closedLoop = false;
        targetVoltage = volts;
        targetAngle = -1;
        appliedVolts = clampVolts(volts);
    }
 
    @Override
    public void setTargetAngle(double degrees) {
        closedLoop = true;
        targetAngle = degrees;
    }
 
    @Override
    public void updateInputs(MotorIOInputsAutoLogged inputs) {
        if (closedLoop) {
            appliedVolts = clampVolts(kP * kMaxVolts * (targetAngle - rotations()));
        }
 
        sim.setInputVoltage(appliedVolts);
        sim.update(kLoopSeconds);
 
        inputs.targetVoltage = targetVoltage;
        inputs.voltage = appliedVolts;
 
        inputs.targetAngle = targetAngle;
        inputs.angle = rotations();
 
        inputs.targetPower = targetPower;
        inputs.power = appliedVolts / kMaxVolts;
    }
 
    // DCMotorSim reports radians; the inputs use rotations
    private double rotations() {
        return sim.getAngularPosition() / (2 * Math.PI);
    }
 
    private static double clampVolts(double volts) {
        return Math.max(-kMaxVolts, Math.min(kMaxVolts, volts));
    }
}
 