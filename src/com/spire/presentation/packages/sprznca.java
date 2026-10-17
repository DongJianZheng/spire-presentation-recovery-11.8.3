package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Locale;
import javax.imageio.ImageReader;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprznca extends ImageReaderSpi {
   private static final String[] spr_u201D_;
   private static final String[] spr_u2031_;

   @Override
   public String getDescription(Locale locale) {
      return sprejk.spr_u2156__u201C_/* $VF was: spr⅖“ */("lqvsz!UQZF?Hr`xd?Sz`{dm");
   }

   @Override
   public ImageReader createReaderInstance(Object object) {
      return new sprlcea(this);
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("agnp");
      astring[1] = sprejk.spr_u2156__u201C_/* $VF was: spr⅖“ */("kodx");
      astring[2] = sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("}{p");
      astring[3] = sprejk.spr_u2156__u201C_/* $VF was: spr⅖“ */("uqx");
      spr_u201D_ = astring;
      astring = new String[2];
      flag = true;
      astring[0] = sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("][P");
      astring[1] = sprejk.spr_u2156__u201C_/* $VF was: spr⅖“ */("kodx");
      spr_u2031_ = astring;
   }

   public sprznca() {
      String[] astring = spr_u201D_;
      String[] astring1 = spr_u2031_;
      String[] astring2 = new String[2];
      boolean flag = true;
      astring2[0] = "image/jpeg";
      astring2[1] = sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("^FVLR\u0004][P");
      String s = sprlcea.class.getName();
      Class[] aclass = new Class[1];
      boolean flag1 = true;
      aclass[0] = ImageInputStream.class;
      String[] astring3 = new String[1];
      boolean flag2 = true;
      astring3[0] = sprgrca.class.getName();
      super("", "1.0", astring, astring1, astring2, s, aclass, astring3, false, null, null, null, null, false, null, null, null, null);
   }

   @Override
   public boolean canDecodeInput(Object object) throws IOException {
      if (!(object instanceof ImageInputStream)) {
         return false;
      }

      ImageInputStream imageinputstream = (ImageInputStream)object;
      return this.spr_u2512__u2157_/* $VF was: spr┒⅗ */(imageinputstream) || this.spr_u2444__u2158_/* $VF was: spr⑄⅘ */(imageinputstream);
   }

   private boolean spr_u2444__u2158_(javax.imageio.stream.ImageInputStream arg0) throws java.io.IOException {
      ((javax.imageio.stream.ImageInputStream)(arg0)).mark();
      short recoveredValue0 = ((javax.imageio.stream.ImageInputStream)(arg0)).readShort();
      if (recoveredValue0 == -40) {
         ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
         return ((1 & 1) != 0);
      } else {
         ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
         return ((0 & 1) != 0);
      }
   }

   private boolean spr_u2512__u2157_(javax.imageio.stream.ImageInputStream arg0) throws java.io.IOException {
      ((javax.imageio.stream.ImageInputStream)(arg0)).mark();
      int recoveredValue0 = ((javax.imageio.stream.ImageInputStream)(arg0)).read();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((javax.imageio.stream.ImageInputStream)(arg0)).read();
      int recoveredValue3 = recoveredValue2;
      ((javax.imageio.stream.ImageInputStream)(arg0)).reset();
      if (recoveredValue1 != 255) {
         return ((0 & 1) != 0);
      } else {
         if (recoveredValue3 != 216) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
