/*
 * Name: Jose Andres Leal
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/05/2026
 * File Name: BatteryCheck.java
 * Description: Abstract handler for the Chain of Responsibility
 * for the pre-flight safety checks.
 */

package edu.bu.met.cs665.drone;

/**
 * If drone's battery is beneath a safe minimum, takeoff is restricted.
 */
public class BatteryCheck extends PreflightCheck {

  /**
   * Lowest battery charge allowed for takeoff.
   */
  public static final int MIN_BATTERY_PERCENT = 30;

  @Override
  protected CheckResult inspect(DroneStatus status) {
    if (status.getBatteryPercent() < MIN_BATTERY_PERCENT) {
      return CheckResult.fail(
          "Battery",
          "Battery at " + status.getBatteryPercent() + "%, minimum is"
          + MIN_BATTERY_PERCENT + "%.");
    }
    return CheckResult.pass();
  }
}
