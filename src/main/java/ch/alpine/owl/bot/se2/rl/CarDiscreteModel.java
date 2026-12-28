// code by jph
package ch.alpine.owl.bot.se2.rl;

import java.util.Collection;

import ch.alpine.extern.Integers;
import ch.alpine.owl.bot.se2.glc.Se2CarFlows;
import ch.alpine.owl.util.bot.FlowsInterface;
import ch.alpine.subare.api.DiscreteModel;
import ch.alpine.subare.api.StepRecord;
import ch.alpine.tensor.Rational;
import ch.alpine.tensor.RealScalar;
import ch.alpine.tensor.Scalar;
import ch.alpine.tensor.Scalars;
import ch.alpine.tensor.Tensor;
import ch.alpine.tensor.Tensors;
import ch.alpine.tensor.alg.Array;
import ch.alpine.tensor.alg.Range;
import ch.alpine.tensor.api.ScalarUnaryOperator;
import ch.alpine.tensor.lie.Permutations;
import ch.alpine.tensor.num.Rationalize;
import ch.alpine.tensor.sca.gam.Factorial;

class CarDiscreteModel implements DiscreteModel {
  // TODO ALG should depend on time!
  private static final Scalar DISCOUNT_FACTOR = RealScalar.of(0.98);
  // ---
  private final Tensor states;
  private final Tensor actions;
  public final int resolution;

  /** Hint: the model will have (resolution!)/2 + 1 states
   * 
   * @param scans */
  public CarDiscreteModel(int scans, int flows) {
    Integers.requirePositive(scans);
    states = Tensors.reserve(Scalars.intValueExact(Factorial.of(scans).multiply(Rational.HALF)) + 1);
    for (Tensor perm : Permutations.of(Range.of(0, scans))) { // for instance perm = {2, 0, 1, 4, 3}
      Tensor pair = ScanToState.of(perm);
      if (pair.Get(1).equals(RealScalar.ONE))
        states.append(pair.get(0));
    }
    states.append(ScanToState.COLLISION);
    FlowsInterface flowsInterface = Se2CarFlows.forward(RealScalar.of(1), RealScalar.of(3));
    Collection<Tensor> collection = flowsInterface.getFlows(flows);
    ScalarUnaryOperator suo = Rationalize.withDenominatorLessEquals(100);
    actions = Tensor.of(collection.stream() //
        .map(u -> u.maps(suo)) //
    ).unmodifiable();
    System.out.println(actions);
    this.resolution = scans;
  }

  @Override // from DiscreteModel
  public Tensor allStates() {
    return states;
  }

  @Override // from DiscreteModel
  public Tensor actions(Tensor state) {
    return isTerminal(state) //
        ? Array.zeros(1, 3)
        : actions;
  }

  @Override // from DiscreteModel
  public Scalar gamma() {
    return DISCOUNT_FACTOR;
  }

  public static boolean isTerminal(Tensor state) {
    return state.equals(ScanToState.COLLISION);
  }

  @Override
  public StepRecord sample(Tensor state, Tensor action) {
    throw new UnsupportedOperationException();
  }

  @Override
  public Tensor startStates() {
    throw new UnsupportedOperationException();
  }
}
