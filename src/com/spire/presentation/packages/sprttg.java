package com.spire.presentation.packages;

import java.io.IOException;

public class sprttg {
   private sprpyl spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 3;
      int k1 = 1 << 3 ^ 1;
      int l1 = 5 << 4;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprttg(sprmam sprmam) throws IOException {
      sprtzl sprtzl;
      if (!((sprtzl = sprmam.spr_u2446__u2476_/* $VF was: spr⑆⑶ */()) instanceof sprpyl)) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprmqfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0012c\u0004v\u0019e\bc\u0018&\fg\u001fm\u0019r\\o\u0012&\u000fr\u000ec\u001dkF&"))
               .append(sprtzl)
               .toString()
         );
      }

      this.spr_u2031_ = (sprpyl)sprtzl;
   }
}
