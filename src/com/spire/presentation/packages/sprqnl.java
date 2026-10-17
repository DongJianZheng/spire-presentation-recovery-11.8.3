package com.spire.presentation.packages;

import java.io.IOException;

public class sprqnl {
   private sprmwl spr_u201D_;
   private spraql spr_u2031_;

   public sprqnl spr_u2120__u246B_/* $VF was: spr℠⑫ */(sprfz sprfz) {
      this.spr_u201D_.spr_u257C__u233A_/* $VF was: spr╼⌺ */(sprfz);
      return this;
   }

   public sprfol spr_u2542__u2327_/* $VF was: spr╂⌧ */(sprmh sprmh) throws sprlyl {
      sprjtm sprjtm = com.spire.presentation.packages.sprjtm.spr_u2531__u201C_/* $VF was: spr┱“ */(
         this.spr_u201D_.spr_u2594__u244A_/* $VF was: spr▔⑊ */(this.spr_u2031_, sprmh).spr_u2509__u201D_/* $VF was: spr┉” */().spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()
      );
      return new sprfol(new sprmum(new sprdtm(sprjtm)));
   }

   public sprqnl(sprcom sprcom, sprigm sprigm) {
      sprgtm sprgtm = new sprgtm(sprcom, sprigm);

      try {
         this.spr_u2031_ = new spraql(sprxs.spr_u2031_, sprgtm.spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "2\u001b&\u0017+\u0010g\u0001(U\"\u001b$\u001a#\u0010g\u001e\"\fg\u0014)\u0011g\u0012\"\u001b\"\u0007&\u0019g\u001b&\u0018\"U.\u001b!\u001a"
            )
         );
      }

      this.spr_u201D_ = new sprmwl();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 4 << 4 ^ 4 << 1;
      int i2 = (2 ^ 5) << 3 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 5;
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
}
