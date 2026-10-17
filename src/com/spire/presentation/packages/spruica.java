package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Locale;
import javax.imageio.ImageReader;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class spruica extends ImageReaderSpi {
   private static String[] spr_u203C_;
   private static String[] spr_u201D_;
   private static String[] spr_u2031_;

   public spruica() {
      String[] astring = spr_u2031_;
      String[] astring1 = spr_u203C_;
      String[] astring2 = spr_u201D_;
      String s = sprkeea.class.getName();
      Class[] aclass = new Class[1];
      boolean flag = true;
      aclass[0] = ImageInputStream.class;
      String[] astring3 = new String[1];
      boolean flag1 = true;
      astring3[0] = spretca.class.getName();
      super("", "1.0", astring, astring1, astring2, s, aclass, astring3, false, null, null, null, null, false, null, null, null, null);
   }

   @Override
   public boolean canDecodeInput(Object object) throws IOException {
      if (!(object instanceof ImageInputStream)) {
         return false;
      }

      short short1 = ((ImageInputStream)object).readShort();
      short short2 = ((ImageInputStream)object).readShort();
      short short3 = ((ImageInputStream)object).readShort();
      return short1 == 0 && (short2 == 1 || short2 == 2) && short3 > 0;
   }

   @Override
   public ImageReader createReaderInstance(Object object) throws IOException {
      return new sprkeea(this);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002Q\u0004");
      astring[1] = sprdaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("WuQ");
      spr_u2031_ = astring;
      astring = new String[1];
      flag = true;
      astring[0] = sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002Q\u0004");
      spr_u203C_ = astring;
      astring = new String[2];
      flag = true;
      astring[0] = sprdaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("_sWyS1@pR0[wUlYmYxB0_}Yp");
      astring[1] = sprhig.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0006S\fWDJF[\b]\u0005");
      spr_u201D_ = astring;
   }

   @Override
   public String getDescription(Locale locale) {
      return sprdaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("En_lS>\u007f]y>\u007fsWyS>d{WzSl");
   }
}
