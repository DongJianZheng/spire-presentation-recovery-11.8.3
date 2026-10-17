package com.spire.presentation.packages;

import java.security.SecureRandom;

public abstract class sprlya {
   private SecureRandom spr_u2026_;
   private sprije spr_u203C_;
   public sprva spr_u201D_;
   private sprije spr_u2031_;

      public sprlya(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2031_ = arg1;
      com.spire.presentation.packages.sprva recoveredValue0 = com.spire.presentation.packages.sprudb.spr_u2031_;
      this.spr_u201D_ = recoveredValue0;
      return;
   }


   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = (3 ^ 5) << 3 ^ 4;
      int i2 = 3 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 2;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprqa spr_u2511__u203B_/* $VF was: spr┑※ */(sprhgb sprhgb) throws sprfya {
      sprta sprta = this.spr_u2511__u2042_/* $VF was: spr┑⁂ */(this.spr_u203C_, this.spr_u2031_);
      if (this.spr_u2026_ != null) {
         boolean flag = true;
         sprta.spr_u2510_/* $VF was: spr┐ */(true, new spraed(sprhgb, this.spr_u2026_));
      } else {
         sprta.spr_u2510_/* $VF was: spr┐ */(true, sprhgb);
      }

      return new sprzfb(this, sprta);
   }

   public abstract sprta spr_u2511__u2042_/* $VF was: spr┑⁂ */(sprije sprije, sprije sprije2) throws sprfya;

   public sprlya spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2026_ = securerandom;
      return this;
   }

   public static com.spire.presentation.packages.sprije spr_u252C__u2042_(com.spire.presentation.packages.sprlya arg0) {
      com.spire.presentation.packages.sprije recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }
}
