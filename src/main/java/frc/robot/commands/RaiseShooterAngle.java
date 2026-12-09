package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ShooterSubsystem;

public class RaiseShooterAngle extends Command {
  private final ShooterSubsystem m_shooterSubsystem;

  public RaiseShooterAngle(ShooterSubsystem shooterSubsystem) {
    m_shooterSubsystem = shooterSubsystem;
    addRequirements(shooterSubsystem);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    m_shooterSubsystem.moveAngleUp();
  }

  @Override
  public void end(boolean interrupted) {
    m_shooterSubsystem.stopAngle();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}