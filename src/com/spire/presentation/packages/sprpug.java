package com.spire.presentation.packages;

import java.io.IOException;

public class sprpug {
   private spruim spr_u2031_;

   public sprpug(sprmam sprmam) throws IOException {
      sprtzl sprtzl;
      if (!((sprtzl = sprmam.spr_u2446__u2476_/* $VF was: spr⑆⑶ */()) instanceof spruim)) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZJJ\\_ALPJ@\u000fTNGDA[\u0004FJ\u000fW[VJEB\u001e\u000f"))
               .append(sprtzl)
               .toString()
         );
      }

      this.spr_u2031_ = (spruim)sprtzl;
   }

   public byte[] spr_u322C__u20DD__u222F_/* $VF was: spr㈬⃝∯ */() {
      return this.spr_u2031_.spr_u322C__u20DD__u222F_/* $VF was: spr㈬⃝∯ */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3;
      int l1 = 5 << 3;
      int i2 = (2 ^ 5) << 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
