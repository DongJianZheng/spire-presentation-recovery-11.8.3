package com.spire.presentation.packages;

import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriter;
import javax.imageio.spi.ImageReaderWriterSpi;

public class sprvega extends sprgwfa {
   @Override
   public Iterator spr_u2444__u2046__uFEFF__u2014_/* $VF was: spr⑄⁆﻿— */(String s) {
      return ImageIO.getImageWritersByMIMEType(s);
   }

   @Override
   public ImageReaderWriterSpi spr_u2553__u2046__uFEFF__u2014_/* $VF was: spr╓⁆﻿— */(Iterator iterator) {
      return ((ImageWriter)iterator.next()).getOriginatingProvider();
   }

   private sprvega() {
      super();
   }

   public sprvega(com.spire.presentation.packages.sprccga arg0) {
      this();
   }
}
