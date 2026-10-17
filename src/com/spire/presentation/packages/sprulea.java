package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.image.DataBuffer;
import java.awt.image.SampleModel;
import java.awt.image.WritableRaster;

public final class sprulea extends WritableRaster {
   public sprulea(SampleModel samplemodel, DataBuffer databuffer, Point point) {
      super(samplemodel, databuffer, point);
   }
}
