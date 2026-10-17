package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class sprcwg {
   private static final byte[] spr_u2031_ = sprfqe.spr_u250A__u201D_/* $VF was: spr┊” */(
      sprraz.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0013YgYdYgX\u001bYfYdX\u0017X\u0011]\u0012Z\u0011Y\u0017YgY\u0016Y\u0017X\u0010]\u0012]\u0012]\u0012]\u0012")
   );

   public static String spr_u251B__u2326_/* $VF was: spr┛⌦ */(sprifm sprifm) {
      sprvdm sprvdm;
      switch ((sprvdm = (sprvdm)sprifm.spr_u2447_/* $VF was: spr⑇ */()).spr_u2541__u2013_/* $VF was: spr╁– */()) {
         case 8:

            return sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0014a\u0013j K#J\u0004j\u0016\u0010b\u0014\u0014i\u0013d");
         case 9:
            return sprraz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g,a+j\u0018K\u001bJ<j.\u0011W\u0016,i+d");
         case 10:
            return sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0014a\u0013j K#J\u0004j\u0016\u0017f\u0010\u0014i\u0013d");
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0, sprraz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":L\u0004L\u0000U\u0001\u0002\u0007C\u001cJOC\u0003E\u0000P\u0006V\u0007OOQ\u001fG\fK\tK\nFU\u0002")
                  )
                  .append(sprvdm.spr_u2541__u2013_/* $VF was: spr╁– */())
                  .toString()
            );
      }
   }

   public static String spr_u2555__u2326_/* $VF was: spr╕⌦ */(sprifm sprifm) {
      sprvdm sprvdm;
      switch ((sprvdm = (sprvdm)sprifm.spr_u2447_/* $VF was: spr⑇ */()).spr_u2541__u2013_/* $VF was: spr╁– */()) {
         case 8:

            return sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0010b\u0017f\u001b K#J\u0004j\u0016\u0010b\u0014\u0014i\u0013d");
         case 9:
            return sprraz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0010Z\u0017^\u001b\u0018K\u001bJ<j.\u0011W\u0016,i+d");
         case 10:
            return sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0010b\u0017f\u001b K#J\u0004j\u0016\u0017f\u0010\u0014i\u0013d");
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0, sprraz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":L\u0004L\u0000U\u0001\u0002\u0007C\u001cJOC\u0003E\u0000P\u0006V\u0007OOQ\u001fG\fK\tK\nFU\u0002")
                  )
                  .append(sprvdm.spr_u2541__u2013_/* $VF was: spr╁– */())
                  .toString()
            );
      }
   }

   public static sprlem spr_u257D__u2326_/* $VF was: spr╽⌦ */(int i) throws sprtqg {
      switch (i) {
         case 7:

            return sprwr.spr_u250B_;
         case 8:
            return sprwr.spr_u224C_;
         case 9:
            return sprwr.spr_u201D_;
         default:
            throw new sprtqg(
               new StringBuilder()
                  .insert(0, sprqve.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"L<L8U9\u0002$[:O2V%K4\u00026N0M%K#J:\u0002\u001efm\u0002"))
                  .append(i)
                  .toString()
            );
      }
   }

   public static byte[] spr_u233B__u232B_/* $VF was: spr⌻⌫ */(sprifm sprifm, sprrk sprrk) throws IOException, sprtqg {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprvdm sprvdm;
      byte[] abyte = (sprvdm = (sprvdm)sprifm.spr_u2447_/* $VF was: spr⑇ */()).spr_u3027__u2476_/* $VF was: spr〧⑶ */().spr_u2018_/* $VF was: spr‘ */();
      bytearrayoutputstream.write(abyte, 1, abyte.length - 1);
      bytearrayoutputstream.write(sprifm.spr_u250F_/* $VF was: spr┏ */());
      bytearrayoutputstream.write(3);
      bytearrayoutputstream.write(1);
      bytearrayoutputstream.write(sprvdm.spr_u2541__u2013_/* $VF was: spr╁– */());
      bytearrayoutputstream.write(sprvdm.spr_u2019__u2476_/* $VF was: spr’⑶ */());
      bytearrayoutputstream.write(spr_u2031_);
      bytearrayoutputstream.write(sprrk.spr_u257E__u2013_/* $VF was: spr╾– */(sprifm));
      return bytearrayoutputstream.toByteArray();
   }
}
