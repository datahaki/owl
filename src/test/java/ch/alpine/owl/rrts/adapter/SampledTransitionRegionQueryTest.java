// code by jph
package ch.alpine.owl.rrts.adapter;

import org.junit.jupiter.api.Test;

import ch.alpine.extern.Serialization;
import ch.alpine.owlets.rrts.adapter.SampledTransitionRegionQuery;
import ch.alpine.owlets.rrts.core.TransitionRegionQuery;
import ch.alpine.sophis.reg.Regions;
import ch.alpine.tensor.RealScalar;

class SampledTransitionRegionQueryTest {
  @Test
  void testSimple() {
    TransitionRegionQuery trq = new SampledTransitionRegionQuery( //
        Regions.emptyRegion(), RealScalar.of(0.1));
    Serialization.copy(trq);
  }
}
