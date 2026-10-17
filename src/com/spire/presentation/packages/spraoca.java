package com.spire.presentation.packages;

import com.sun.imageio.plugins.png.PNGImageWriterSpi;
import java.util.Locale;
import javax.imageio.ImageWriter;

public class spraoca extends PNGImageWriterSpi {
   @Override
   public String getDescription(Locale locale) {
      return spruwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("pQjSf\u0001SoD\u0001JLbFf\u0001TSjUfS");
   }

   @Override
   public ImageWriter createWriterInstance(Object object) {
      return new sprmeea(this);
   }
}
