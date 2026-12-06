/*
 * Name: Jose Andres Leal
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/05/2026
 * File Name: TestPreflightCheck.java
 * Description: JUnit tests for the Chain of Responsibility
 * pre-flight checks.
 */

package edu.bu.met.cs665;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import edu.bu.met.cs665.drone.AirspaceCheck;
import edu.bu.met.cs665.drone.BatteryCheck;
import edu.bu.met.cs665.drone.CheckResult;
import edu.bu.met.cs665.drone.DroneStatus;
import edu.bu.met.cs665.drone.DroneType;
import edu.bu.met.cs665.drone.GpsCheck;
import edu.bu.met.cs665.drone.PreflightCheck;
import edu.bu.met.cs665.drone.WindCheck;
import org.junit.Before;
import org.junit.Test;

/**
 * Tests the pre-flight check chain.
 * Battery, GPS, Wind, and Airspace in that order.
 */
public class TestPreflightCheck {

    private PreflightCheck chain;

    /**
     * Builds a new chain for each new test.
     */
    @Before
        public void setUp() {
      chain = PreflightCheck.chain(
          new BatteryCheck(), new GpsCheck(), new WindCheck(),
          new AirspaceCheck());
    }

    @Test
        public void testDronePassesAllChecks() {
      // Given: Cinematic drone
    DroneStatus status = new DroneStatus.Builder(DroneType.CINEMATIC)
        .batteryPercent(90)
        .gpsSatellites(4)
        .windSpeedMph(9)
        .build();

    // When: chain runs
    CheckResult result = chain.check(status);

    // Then: drone is cleared for takeoff
    assertTrue(result.isPassed());
    assertNull(result.getFailedCheck());
    }

    @Test
        public void testLowBatteryFailsBatteryCheck() {
      // Given: a drone with battery less than 30%
    DroneStatus status = new DroneStatus.Builder(DroneType.CINEMATIC)
        .batteryPercent(29)
        .gpsSatellites(5)
        .build();

    // When: chain runs
    CheckResult result = chain.check(status);

    // Then: battery check restricts takeoff
    assertFalse(result.isPassed());
    assertEquals("Battery", result.getFailedCheck());
    }

    @Test
        public void testBatteryAtMinimumPasses() {
      // Given: battery exactly at minimum allowed for takeoff
    DroneStatus status = new DroneStatus.Builder(DroneType.FPV)
        .batteryPercent(BatteryCheck.MIN_BATTERY_PERCENT)
        .build();

    // Then: the minimum is allowed
    assertTrue(chain.check(status).isPassed());
    }

    @Test
        public void testCinematicDroneWeakGpsFailsGpsCheck() {
      // Given: a cinematic drone with little satellites connection
    DroneStatus status = new DroneStatus.Builder(DroneType.CINEMATIC)
        .gpsSatellites(1)
        .build();

    // When: chain runs
    CheckResult result = chain.check(status);

    // Then: GPS check restricts takeoff
    assertFalse(result.isPassed());
    assertEquals("GPS", result.getFailedCheck());
    }

    @Test
        public void testFpvDroneWithoutGpsPasses() {
      // Given: FPV drone with no GPS
    DroneStatus status = new DroneStatus.Builder(DroneType.FPV)
        .gpsSatellites(0)
        .build();

        // Then: FPV drones skip GPS requirement and pass
    assertTrue(chain.check(status).isPassed());
    }

    @Test
        public void testChainStopsAtFirstFail() {
      // Given: drone that fails wind speed check, and the airspace check after
    DroneStatus status = new DroneStatus.Builder(DroneType.FPV)
        .windSpeedMph(35)
        .inNoFlyZone(true)
        .build();

    // When: chain runs
    CheckResult result = chain.check(status);

    // Then: wind check fails, airspace check is not reached
    assertEquals("Wind", result.getFailedCheck());
    }

    @Test
        public void testNoFlyZoneFailsCheck() {
      // Given: drone is in a no-fly zone, restricted takeoff
    DroneStatus status = new DroneStatus.Builder(DroneType.FPV)
        .inNoFlyZone(true)
        .build();

    // When: chain runs
    CheckResult result = chain.check(status);

    // Then: airspace check restricts takeoff
    assertFalse(result.isPassed());
    assertEquals("Airspace", result.getFailedCheck());
    }
  }
