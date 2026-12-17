package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ShooterSubsystem;

public class Shoot extends Command {
  private final ShooterSubsystem m_ShooterSubsystem;

  public Shoot(ShooterSubsystem ShooterSubsystem) {
    m_ShooterSubsystem = ShooterSubsystem;
    addRequirements(ShooterSubsystem);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    m_ShooterSubsystem.runShooter();
  }

  @Override
  public void end(boolean interrupted) {
    m_ShooterSubsystem.stopShooter();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}