package com.spire.presentation.packages;

import java.awt.Shape;
import java.awt.Stroke;
import java.awt.geom.GeneralPath;

public final class sprnfga implements Stroke {
   @Override
   public Shape createStrokedShape(Shape shape) {
      return new GeneralPath(1);
   }
}
