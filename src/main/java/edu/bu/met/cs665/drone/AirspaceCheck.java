/*
 * Name: Jose Andres Leal
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/05/2026
 * File Name: AirspaceCheck.java
 * Description: Pre-flight check that restricts takeoff inside a
 * no-fly zone.
 */

package edu.bu.met.cs665.drone;

/**
 * Restricts takeoff if the drone is in a no-fly zone.
 */
public class AirspaceCheck extends PreflightCheck {

  @Override
  protected CheckResult inspect(DroneStatus status) {
    if (status.isInNoFlyZone()) {
      return CheckResult.fail("Airspace", "Drone is inside a"
          + "restricted no-fly zone.");
    }
    return CheckResult.pass();
  }
}
