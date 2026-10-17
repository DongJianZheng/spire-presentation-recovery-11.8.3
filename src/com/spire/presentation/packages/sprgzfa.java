package com.spire.presentation.packages;

import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.spi.ImageReaderWriterSpi;

public class sprgzfa extends sprgwfa {
   @Override
   public ImageReaderWriterSpi spr_u2553__u2046__uFEFF__u2014_/* $VF was: spr╓⁆﻿— */(Iterator iterator) {
      return ((ImageReader)iterator.next()).getOriginatingProvider();
   }

   @Override
   public Iterator spr_u2444__u2046__uFEFF__u2014_/* $VF was: spr⑄⁆﻿— */(String s) {
      return ImageIO.getImageReadersByMIMEType(s);
   }

   public sprgzfa(com.spire.presentation.packages.sprccga arg0) {
      this();
   }

   private sprgzfa() {
      super();
   }
}
