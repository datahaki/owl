// code by jph
package ch.alpine.owl.bot.r2;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

import ch.alpine.extern.Serialization;
import ch.alpine.sophis.reg.ImplicitFunctionRegion;
import ch.alpine.tensor.Tensors;

class R2BubblesTest {
  @Test
  void testSerializable() {
    ImplicitFunctionRegion copy = Serialization.copy(R2Bubbles.INSTANCE);
    assertFalse(copy.test(Tensors.vector(1, 2)));
  }
}
