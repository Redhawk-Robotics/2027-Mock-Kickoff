package first.robot.mechanisms;

import org.littletonrobotics.junction.AutoLog;

public interface MotorIO {

    @AutoLog 
    public class MotorIOInputs {
        public double targetVoltage = 0;
        public double voltage = 0;

        public double targetAngle = -1;
        public double angle;

        public double targetPower = 0;
        public double power = 0;
    }

    public void setPower(double power);
    public void setVoltage(double volts);
    public void setTargetAngle(double degrees);
    public void updateInputs(MotorIOInputsAutoLogged inputs);
}