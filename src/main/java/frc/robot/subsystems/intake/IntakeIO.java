package frc.robot.subsystems.intake;

import frc.lib.subsystem.BaseIO;
import frc.lib.subsystem.BaseInputClass;
import frc.lib.subsystem.IORefresher;
import org.littletonrobotics.junction.AutoLog;

public interface IntakeIO extends BaseIO<IntakeIO.IntakeIOInputs>, IORefresher {
    @AutoLog
    public static class IntakeIOInputs extends BaseInputClass {  
        public double motorRps = 0.0; 

    }

    void setSpeed(double rps;)

-