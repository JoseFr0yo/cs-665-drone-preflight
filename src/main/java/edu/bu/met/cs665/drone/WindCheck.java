/*
 * Name: Jose Andres Leal
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/05/2026
 * File Name: WindCheck.java
 * Description: Pre-flight check that restricts takeoff
 * in strong wind conditions
 */

package edu.bu.met.cs665.drone;

/**
 * Restricts takeoff if the wind is stronger than what's
 * safely allowed.
 */
public class WindCheck extends PreflightCheck {

  /**
   * Strongest wind in mph allowed for takeoff.
   */
  public static final double MAX_WIND_MPH = 20.0;

  @Override
  protected CheckResult inspect(DroneStatus status) {
    if (status.getWindSpeedMph() > MAX_WIND_MPH) {
      return CheckResult.fail(
          "Wind",
          "Wind at " + status.getWindSpeedMph() + " mph, maximum"
              + "is " + MAX_WIND_MPH + " mph.");
    }
    return CheckResult.pass();
  }
}
