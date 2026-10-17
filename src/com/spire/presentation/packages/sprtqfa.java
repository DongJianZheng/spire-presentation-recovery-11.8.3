package com.spire.presentation.packages;

import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;

public class sprtqfa extends sprrufa {
   @Override
   public ColorModel coerceData(WritableRaster writableraster, boolean i) {
      return this;
   }

   public sprtqfa() {
      super(true);
   }
}
