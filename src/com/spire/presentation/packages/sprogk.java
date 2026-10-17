package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprogk {
   public static sprarg spr_u257A__u2440_/* $VF was: spr╺⑀ */(InputStream inputstream, int i) throws IOException {
      sprcbh sprcbhx = sprarg.spr_u244A__u232C_/* $VF was: spr⑊⌬ */();
      sprcbh sprcbhx__local10_14 = sprcbhx;
      if (spr_u2243__u2440_/* $VF was: spr≃⑀ */(inputstream)) {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         String s = null;

         do {
            spr_u2153__u2440_/* $VF was: spr⅓⑀ */(inputstream, ':', bytearrayoutputstream);
            String s1;
            int j;
            if ((j = spr_u2511__u2444_/* $VF was: spr┑⑄ */(s1 = sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(bytearrayoutputstream.toByteArray()).trim())) == -1) {
               s = s1;
            } else {
               sprcbhx__local10_14.spr_u2593__u232C_/* $VF was: spr▓⌬ */(new spruvg(s, s1.substring(0, j)));
               s = s1.substring(j).trim();
            }
         } while (!s.equalsIgnoreCase("Key"));

      } else {
      }

      sprcbhx__local10_14.spr_u2109__u232B_/* $VF was: spr℉⌫ */(spronk.spr_u257A__u2440_/* $VF was: spr╺⑀ */(inputstream, i));
      return sprcbhx__local10_14.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public static boolean spr_u2243__u2440_/* $VF was: spr≃⑀ */(InputStream inputstream) throws IOException {
      if (!inputstream.markSupported()) {
         throw new IOException(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("TpMkI>NjO{\\s\u001dsHmI>NkMnRlI>P\u007fOu"));
      }

      inputstream.mark(1);
      int i = inputstream.read();
      inputstream.reset();
      return i != 40;
   }

   private static int spr_u2511__u2444_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (recoveredValue0 != 0) {
         int recoveredValue1 = ((java.lang.String)(arg0)).length();
         int recoveredValue2 = (recoveredValue1 - 1);
         int recoveredValue3 = recoveredValue2;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(recoveredValue2);
         looprecoveredValue6: while (true) {
            if (recoveredValue5 < 0) {
               return (int)(-1);
            } else {
               char recoveredValue7 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue4));
               if (recoveredValue7 > 32) {
                  int recoveredValue8 = recoveredValue4 + (-1);
                  int recoveredValue9 = (int)(recoveredValue8);
                  int recoveredValue10 = (int)(recoveredValue8);
                  recoveredValue4 = recoveredValue9;
                  recoveredValue5 = recoveredValue10;
                  continue looprecoveredValue6;
               } else {
                  return (int)(recoveredValue4);
               }
            }
         }
      } else {
         return (int)(-1);
      }
   }

   private static void spr_u2153__u2440_(java.io.InputStream arg0, char arg1, java.io.ByteArrayOutputStream arg2) throws java.io.IOException {
      ((java.io.ByteArrayOutputStream)(arg2)).reset();
      java.io.InputStream recoveredValue0 = (java.io.InputStream)(arg0);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = ((java.io.InputStream)(recoveredValue0)).read();
         int recoveredValue3 = recoveredValue2;
         if (recoveredValue2 <= -1) {
            return;
         } else {
            if (recoveredValue3 != arg1) {
               ((java.io.ByteArrayOutputStream)(arg2)).write((int)(recoveredValue3));
               java.io.InputStream recoveredValue4 = (java.io.InputStream)(arg0);
               recoveredValue0 = recoveredValue4;
               continue looprecoveredValue1;
            } else {
               return;
            }
         }
      }
   }
}
