package first.robot.subsystems.io.Servo;

import org.littletonrobotics.junction.AutoLog;
import org.wpilib.units.AngleUnit;

public interface ServoIO {

    @AutoLog
    public class ServoIOInputs {
        public double servoAngle;
        public double appliedVoltage;
        public double statorCurrent;
        public double supplyCurrent;
        public double temperatureC;
        public boolean aiming;
    }

    public void setAngle(double angle, AngleUnit unit);
    public void updateInputs(ServoIOInputsAutoLogged inputs);
}
