package frc.robot;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc.robot.commands.LowerShooterAngle;
import frc.robot.commands.RaiseShooterAngle;
//import frc.robot.commands.Shoot;
import frc.robot.commands.SwerveCommands;
//import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.subsystems.SwerveSubsystem;

public class RobotContainer {
  private final SwerveSubsystem m_swerveSubsystem = new SwerveSubsystem();
  //private final ShooterSubsystem m_shooterSubsystem = new ShooterSubsystem();
  private final Joystick joystick_1 = new Joystick(0);

  public RobotContainer() {
    configureDefaults();
    //configureBindings();
  }

  private  void configureDefaults() {
    m_swerveSubsystem.setDefaultCommand(new SwerveCommands(m_swerveSubsystem, joystick_1));
  }

  /*
  private void configureBindings() {
    new JoystickButton(joystick_1, 1).whileTrue(new Shoot(m_shooterSubsystem));//1...
    new JoystickButton(joystick_1, 2).whileTrue(new RaiseShooterAngle(m_shooterSubsystem));//raise
    new JoystickButton(joystick_1, 3).whileTrue(new LowerShooterAngle(m_shooterSubsystem));
  }
  */

  public Command getAutonomousCommand() {
    return null;
  }
}