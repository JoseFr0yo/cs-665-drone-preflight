/*
 * Name: Jose Andres Leal
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/05/2026
 * File Name: PreflightCheck.java
 * Description: Abstract handler for the Chain of Responsibility
 * for the pre-flight safety checks.
 */

package edu.bu.met.cs665.drone;

/**
 * This is a chain of pre-flight safety checks.
 *
 * <p>This class is the handler for the Chain of Responsibility pattern,
 * each check has a reference to the next.
 * When a status is checked it either stops the chain returning
 * a fail, or passes to the next check if it passes. When the last
 * check passes, then the drone is cleared for takeoff.
 *
 * <p>The chain does not need to know many checks there are, or how they run,
 * any new check can be implemented by creating a new subclass, and adding a link,
 *
 * <p>The DroneStatus handles how the chain moves forward, and
 * the subclasses implement the rules.
 */
public abstract class PreflightCheck {

  private PreflightCheck next;

  /**
   * Links checks together in a given order.
   *
   * @param first the first check to run
   * @param rest the remaining checks
   * @return the first check
   */
  public static PreflightCheck chain(PreflightCheck first, PreflightCheck... rest) {
    PreflightCheck current = first;
    for (PreflightCheck check : rest) {
      current = current.linkWith(check);
    }
    return first;
  }

  /**
   * Sets the check that runs after current check.
   *
   * @param next the next check in the chain
   * @return the next check, so links can chain
   */
  public PreflightCheck linkWith(PreflightCheck next) {
    this.next = next;
    return next;
  }

  /**
   * Runs the check, if it passes, rest of chain.
   *
   * @param status the drone's current condition
   * @return the first failing result, or passing
   *     result if all checks cleared
   */
  public final CheckResult check(DroneStatus status) {
    CheckResult result = inspect(status);
    if (!result.isPassed() || next == null) {
      return result;
    }
    return next.check(status);
  }

  /**
   * Applies check's own safety rule.
   *
   * @param status the drone's current condition
   * @return CheckResult's pass() if the rule is met,
   *     otherwise it's a failing result
   */
  protected abstract CheckResult inspect(DroneStatus status);
}
