package com.spire.presentation.packages;

import java.util.Locale;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriter;
import javax.imageio.spi.ImageWriterSpi;
import javax.imageio.stream.ImageOutputStream;

public class sprgrca extends ImageWriterSpi {
   @Override
   public ImageWriter createWriterInstance(Object object) {
      return new spryeea(this);
   }

   public sprgrca() {
      String[] astring1 = new String[4];
      boolean flag = true;
      astring1[0] = sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("qo~x");
      astring1[1] = sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!{.l");
      astring1[2] = sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("ukx");
      astring1[3] = sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("a;l");
      String[] astring2 = new String[2];
      boolean flag1 = true;
      astring2[0] = sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("UKX");
      astring2[1] = sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("!{.l");
      String[] astring = new String[1];
      boolean flag2 = true;
      astring[0] = "image/jpeg";
      String s = sprshea.class.getName();
      Class[] aclass = new Class[1];
      boolean flag3 = true;
      aclass[0] = ImageOutputStream.class;
      String[] astring3 = new String[1];
      boolean flag4 = true;
      astring3[0] = sprznca.class.getName();
      super("", "1.0", astring1, astring2, astring, s, aclass, astring3, false, null, null, null, null, false, null, null, null, null);
   }

   @Override
   public boolean canEncodeImage(ImageTypeSpecifier imagetypespecifier) {
      int[] aint;
      int i = (aint = imagetypespecifier.getSampleModel().getSampleSize())[0];

      int j;
      for (int k = j = 1; k < aint.length; k = ++j) {
         if (aint[j] > i) {
            i = aint[j];
         }
      }

      return i >= 1 && i <= 8;
   }

   @Override
   public String getDescription(Locale locale) {
      return sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("LKVIZ\u001bukz|\u001frRZX^\u001flMRK^M");
   }
}
