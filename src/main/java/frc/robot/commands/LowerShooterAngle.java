package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ShooterSubsystem;

public class LowerShooterAngle extends Command {
  private final ShooterSubsystem m_ShooterSubsystem;

  public LowerShooterAngle(ShooterSubsystem ShooterSubsystem) {
    m_ShooterSubsystem = ShooterSubsystem;
    addRequirements(ShooterSubsystem);
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    m_ShooterSubsystem.moveAngleDown();
  }

  @Override
  public void end(boolean interrupted) {
    m_ShooterSubsystem.stopAngle();
  }

  @Override
  //press to move,release to stop
  public boolean isFinished() {
    return false;
  }
}