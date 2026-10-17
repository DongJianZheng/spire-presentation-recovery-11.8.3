package com.spire.presentation.packages;

import com.sun.imageio.plugins.png.PNGImageReaderSpi;
import java.util.Locale;
import javax.imageio.ImageReader;

public class sprimca extends PNGImageReaderSpi {
   @Override
   public String getDescription(Locale locale) {
      return spruns.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010?\n=\u0006o3\u0001$o*\"\u0002(\u0006o1*\u0002+\u0006=");
   }

   @Override
   public ImageReader createReaderInstance(Object object) {
      return new sprkjea(this);
   }
}
