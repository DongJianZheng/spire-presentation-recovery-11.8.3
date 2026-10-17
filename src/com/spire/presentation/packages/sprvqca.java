package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Locale;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriter;
import javax.imageio.spi.ImageWriterSpi;

public class sprvqca extends ImageWriterSpi {
   public sprvqca() {
      String[] astring1 = new String[2];
      boolean flag = true;
      astring1[0] = sprwlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001K\u0000");
      astring1[1] = sprwjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@*A");
      String[] astring2 = new String[1];
      boolean flag1 = true;
      astring2[0] = sprwlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001K\u0000");
      String[] astring = new String[1];
      boolean flag2 = true;
      astring[0] = "image/gif";
      String s = sprfmea.class.getName();
      Class[] aclass = new Class[1];
      boolean flag3 = true;
      aclass[0] = spreen.class;
      String[] astring3 = new String[1];
      boolean flag4 = true;
      astring3[0] = sprajca.class.getName();
      super("", "1.0", astring1, astring2, astring, s, aclass, astring3, false, null, null, null, null, false, null, null, null, null);
   }

   @Override
   public boolean canEncodeImage(ImageTypeSpecifier imagetypespecifier) {
      if (imagetypespecifier == null) {
         throw new IllegalArgumentException(sprwjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u001aw\u0006'^:Ci\u0016k\u000f&"));
      } else {
         return true;
      }
   }

   @Override
   public String getDescription(Locale locale) {
      return sprwlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0016K\u0014GFe/dFK\u000bC\u0001GFU\u0014K\u0012G\u0014");
   }

   @Override
   public ImageWriter createWriterInstance(Object object) throws IOException {
      return new sprfmea(this);
   }
}
