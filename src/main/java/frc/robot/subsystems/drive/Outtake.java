package frc.robot.subsystems.drive;

import org.littletonrobotics.junction.Logger;

import com.ctre.phoenix6.hardware.TalonFX;
import java.util.concurrent.TimeUnit;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Outtake extends SubsystemBase {

/*     
    final TalonFX ShootMotor;
    public boolean shooting;
    double shootSpd;
        */ 
    private Shooter Skooter;
    private Indexer Indie;
        
    public Outtake(Shooter shooter, Indexer indexer) {
        Skooter = shooter;
        Indie = indexer;
    }

    public Command doOuttake() {

        return Commands.sequence(
            Commands.runOnce(() -> Skooter.toggle()),
            Commands.waitSeconds(1.0),

            Commands.runOnce(() -> Indie.toggle()),
            Commands.waitSeconds(5.0),

            Commands.runOnce(() -> Indie.toggle()),
            Commands.runOnce(() -> Skooter.toggle())
        );
    }

  /*       
//Spamton mining sim -Snow
//... -Roman
    public InstantCommand toggle() {
        return new InstantCommand(
        () -> {shooting = !shooting;}
        );
    }

    @Override
    public void periodic() {
    Logger.recordOutput("Shooting Variable: ", shooting);  
    
    if (shooting == true)
    {
        ShootMotor.set(shootSpd);
    } else
    {
        ShootMotor.stopMotor();
    }
*/
}
/* 

    }

} */
