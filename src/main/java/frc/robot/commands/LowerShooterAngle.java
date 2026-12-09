package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ShooterSubsystem;

public class LowerShooterAngle extends Command {
  private final ShooterSubsystem m_shooterSubsystem;

  public LowerShooterAngle(ShooterSubsystem shooterSubsystem) {
    m_shooterSubsystem = shooterSubsystem;
    addRequirements(shooterSubsystem);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    m_shooterSubsystem.moveAngleDown();
  }

  @Override
  public void end(boolean interrupted) {
    m_shooterSubsystem.stopAngle();
  }

  @Override
  //press to move,release to stop
  public boolean isFinished() {
    return false;
  }
}