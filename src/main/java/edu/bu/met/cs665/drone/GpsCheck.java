/*
 * Name: Jose Andres Leal
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/05/2026
 * File Name: GpsCheck.java
 * Description: Pre-flight check for drone type that requires
 * a GPS lock
 */

package edu.bu.met.cs665.drone;

/**
 * Prevents takeoff if the drones GPS signal is too low.
 *
 * <p>FPV drones are manual so they don't require GPS,
 * they always pass the test.
 */
public class GpsCheck extends PreflightCheck {

  /**
   * Least amount of GPS satellites needed.
   */
  public static final int MIN_SATELLITES = 2;

  @Override
  protected CheckResult inspect(DroneStatus status) {
    if (status.getDroneType() == DroneType.FPV) {
      return CheckResult.pass();
    }
    if (status.getGpsSatellites() < MIN_SATELLITES) {
      return CheckResult.fail(
          "GPS",
          "Only " + status.getGpsSatellites() + "GPS satellites,"
              + "minimum is " + MIN_SATELLITES + ".");
    }
    return CheckResult.pass();
  }
}
