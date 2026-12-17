package frc.robot;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import frc.robot.commands.IntakeIn;
import frc.robot.commands.IntakeMove_F;
import frc.robot.commands.LowerShooterAngle;
import frc.robot.commands.RaiseShooterAngle;
import frc.robot.commands.Shoot;
import frc.robot.commands.Transpots;
import frc.robot.subsystems.Intake;
import frc.robot.subsystems.ShooterSubsystem;
import frc.robot.subsystems.SwerveSubsystem;
import frc.robot.subsystems.Transfer;
import frc.robot.commands.SwerveCommands;

public class RobotContainer {
  private final ShooterSubsystem m_ShooterSubsystem = new ShooterSubsystem();
  private final Intake m_Intake = new Intake();
  private final Transfer m_Transfer = new Transfer();
  private final Joystick joystick_1 = new Joystick(0);

  private final Joystick mController = new Joystick(Constants.kcontroller1Port);
  private final SwerveSubsystem mSwerve = new SwerveSubsystem();
  private final SwerveCommands mManuSwerveCommands = new SwerveCommands(mSwerve, mController);

  public RobotContainer() {
    configureBindings();
    Intake();
    Transfer();

    mSwerve.setDefaultCommand(mManuSwerveCommands);
  }

private void configureBindings() {
   new JoystickButton(joystick_1, 1).whileTrue(
    new RaiseShooterAngle(m_ShooterSubsystem)
    );

   new JoystickButton(joystick_1, 2).whileTrue(
    new LowerShooterAngle(m_ShooterSubsystem)
    );

   new JoystickButton(joystick_1, 3).whileTrue(
    new Shoot(m_ShooterSubsystem)
    );

   new JoystickButton(joystick_1, 3).onFalse(
    new LowerShooterAngle(m_ShooterSubsystem)
    );
}

  private void Intake() {
    new JoystickButton(joystick_1, 0).onTrue(new IntakeIn(m_Intake));
    new JoystickButton(joystick_1, 0).onTrue(new IntakeMove_F(m_Intake));
  }

  private void Transfer() {
    new JoystickButton(joystick_1, 0).onTrue(new Transpots(m_Transfer));
  }

  public Command getAutonomousCommand() {
    return null;
  }




}
