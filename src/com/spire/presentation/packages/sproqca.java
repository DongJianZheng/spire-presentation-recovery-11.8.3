package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Locale;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriter;
import javax.imageio.spi.ImageWriterSpi;

public class sproqca extends ImageWriterSpi {
   private static final String[] spr_u2020_;
   private static final String spr_u2026_ = sprgkea.class.getName();
   private static final String[] spr_u203C_;
   private static final String[] spr_u201D_;
   private static final String[] spr_u2031_;

   @Override
   public ImageWriter createWriterInstance(Object object) throws IOException {
      return new sprgkea(this);
   }

   public sproqca() {
      String[] astring = spr_u2031_;
      String[] astring1 = spr_u203C_;
      String[] astring2 = spr_u201D_;
      String s = spr_u2026_;
      Class[] aclass = new Class[1];
      boolean flag = true;
      aclass[0] = spreen.class;
      super("", "1.0", astring, astring1, astring2, s, aclass, spr_u2020_, false, null, null, null, null, false, null, null, null, null);
   }

   @Override
   public boolean canEncodeImage(ImageTypeSpecifier imagetypespecifier) {
      return true;
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = sprvqfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011;\u0003");
      astring[1] = sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */(">N,");
      astring[2] = sprvqfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\f4\u0003");
      astring[3] = sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("S#A,");
      spr_u2031_ = astring;
      astring = new String[2];
      flag = true;
      astring[0] = sprvqfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011;\u0003");
      astring[1] = sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0003a\f");
      spr_u203C_ = astring;
      astring = new String[1];
      flag = true;
      astring[0] = "image/tiff";
      spr_u201D_ = astring;
      astring = new String[1];
      flag = true;
      astring[0] = sprwpca.class.getName();
      spr_u2020_ = astring;
   }

   @Override
   public String getDescription(Locale locale) {
      return sprvqfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\"\f \u0000r1\u001b#\u0014E\u001b\b3\u00027E\u0005\u0017;\u00117\u0017");
   }
}
