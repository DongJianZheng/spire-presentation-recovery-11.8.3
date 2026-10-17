package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Hashtable;

public class sprpzc {
   public static final Integer spr_u2031_ = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(14);

   public static byte[] spr_u258F__u2023_/* $VF was: spr▏‣ */(spraad spraad) throws IOException {
      if (spraad == null) {
         throw new IllegalArgumentException(sprwob.spr_u2156__u201C_/* $VF was: spr⅖“ */("gC3S\u0013d\u0014f\u0004W4Wg\u0016#W.X/B`T%\u0016.C,Z"));
      }

      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprzsc.spr_uFE34__u2023_/* $VF was: spr︴‣ */(spraad.spr_u2518__u2023_/* $VF was: spr┘‣ */(), bytearrayoutputstream);
      sprzsc.spr_u2243__uFE34_/* $VF was: spr≃︴ */(spraad.spr_u201C__uFE34_/* $VF was: spr“︴ */(), bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public static com.spire.presentation.packages.spraad spr_u2555__u2023_(byte[] arg0) throws java.io.IOException {
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjyy.spr_u2156__u201C_((java.lang.String)(("n21#,9:>&9\r6=6nw*6'9&#i5,w'\"%;"))))));
         throw recoveredValue3;
      }
      java.io.ByteArrayInputStream recoveredValue5 = new java.io.ByteArrayInputStream((byte[])(arg0));
      java.io.ByteArrayInputStream recoveredValue6 = recoveredValue5;
      int recoveredValue7 = com.spire.presentation.packages.sprzsc.spr_u2339__uFE34_((java.io.InputStream)(recoveredValue5));
      int recoveredValue8 = recoveredValue7;
      if (recoveredValue7 < 2) {
         com.spire.presentation.packages.spryad recoveredValue10 = new com.spire.presentation.packages.spryad((short)((short)(50)));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = (recoveredValue8 & 1);
         if (!(recoveredValue11 == 0)) {
            com.spire.presentation.packages.spryad recoveredValue13 = new com.spire.presentation.packages.spryad((short)((short)(50)));
            throw recoveredValue13;
         }
         int recoveredValue14 = (recoveredValue8 / 2);
         int[] recoveredValue15 = com.spire.presentation.packages.sprzsc.spr_u2524__u2023_((int)(recoveredValue14), (java.io.InputStream)(recoveredValue6));
         int[] recoveredValue16 = recoveredValue15;
         byte[] recoveredValue17 = com.spire.presentation.packages.sprzsc.spr_u25A5__u2022_((java.io.InputStream)(recoveredValue6));
         byte[] recoveredValue18 = recoveredValue17;
         com.spire.presentation.packages.sprkxc.spr_uFE3B__uFE34_((java.io.ByteArrayInputStream)(recoveredValue6));
         com.spire.presentation.packages.spraad recoveredValue20 = new com.spire.presentation.packages.spraad((int[])(recoveredValue16), (byte[])(recoveredValue18));
         return (com.spire.presentation.packages.spraad)(recoveredValue20);
      }
   }

   public static void spr_u224C__uFE34_/* $VF was: spr≌︴ */(Hashtable hashtable, spraad spraad) throws IOException {
      hashtable.put(spr_u2031_, spr_u258F__u2023_/* $VF was: spr▏‣ */(spraad));
   }

   public static spraad spr_u215B__u2023_/* $VF was: spr⅛‣ */(Hashtable hashtable) throws IOException {
      byte[] abyte;
      return (abyte = sprzsc.spr_u2120__u2022_/* $VF was: spr℠• */(hashtable, spr_u2031_)) == null ? null : spr_u2555__u2023_/* $VF was: spr╕‣ */(abyte);
   }
}
