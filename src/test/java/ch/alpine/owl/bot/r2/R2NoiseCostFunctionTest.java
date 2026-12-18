// code by jph
package ch.alpine.owl.bot.r2;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

import ch.alpine.extern.Serialization;
import ch.alpine.owlets.glc.core.CostFunction;
import ch.alpine.owlets.glc.core.HeuristicQ;
import ch.alpine.tensor.RealScalar;

class R2NoiseCostFunctionTest {
  @Test
  void testSimple() {
    CostFunction costFunction = new R2NoiseCostFunction(RealScalar.of(0.2));
    assertFalse(HeuristicQ.of(costFunction));
  }

  @Test
  void testSerializable() throws Exception {
    CostFunction costFunction = new R2NoiseCostFunction(RealScalar.of(-0.5));
    Serialization.copy(costFunction);
  }
}
