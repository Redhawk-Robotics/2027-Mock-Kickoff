package first.robot.subsystems.io.FlyWheel;

import org.littletonrobotics.junction.AutoLog;

public interface FlyWheelIO {

    @AutoLog
    public class FlyWheelIOInputs {
        public double appliedVoltage;
        public double velocityRPM;
        public double statorCurrent;
        public double supplyCurrent;
        public double tempCelsius;
    }

    public void setVoltage(double volts);
    public void setRPM(double rotationsPerMinute);
    
    public void updateInputs(FlyWheelIOInputsAutoLogged inputs);

    default public void configurePID(double kP, double kI, double kD) {};
}
