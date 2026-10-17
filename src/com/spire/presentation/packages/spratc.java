package com.spire.presentation.packages;

public class spratc {
   private final sprrlb spr_u2026_;
   private final int spr_u203C_;
   private final sprrlb spr_u201D_;
   private final int spr_u2031_;

   public int spr_u322F__u20E0__uFE34_/* $VF was: spr㈯⃠︴ */() {
      return this.spr_u2026_.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2588_/* $VF was: spr█ */();
   }

   public int spr_u322D__u20DF__u203C_/* $VF was: spr㈭⃟‼ */() {
      return this.spr_u2031_;
   }

   public sprrlb spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u2026_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 3;
      int k1 = 5 << 4 ^ (3 ^ 5) << 1;
      int l1 = (3 ^ 5) << 4 ^ 1;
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

      public spratc(int arg0, com.spire.presentation.packages.sprrlb arg1, com.spire.presentation.packages.sprrlb arg2, int arg3) {
      super();
      com.spire.presentation.packages.sprpib recoveredValue0 = ((com.spire.presentation.packages.sprrlb)(arg1)).spr_u00AC__u203C_();
      com.spire.presentation.packages.sprpib recoveredValue1 = ((com.spire.presentation.packages.sprrlb)(arg2)).spr_u00AC__u203C_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprpib)(recoveredValue0)).spr_u3181__u203C_((com.spire.presentation.packages.sprpib)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgkj.spr_u2156__u201C_((java.lang.String)(("1z({5fa{$p%55zaw$5.{aa)paf x$5\"`3c$"))))));
         throw recoveredValue6;
      }
      this.spr_u203C_ = arg0;
      this.spr_u2026_ = arg1;
      this.spr_u201D_ = arg2;
      this.spr_u2031_ = arg3;
      return;
   }


   public sprrlb spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u201D_;
   }

   public int spr_u2503__uFE3B_/* $VF was: spr┃︻ */() {
      return (this.spr_u2026_.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2588_/* $VF was: spr█ */() - (13 + spr_u2339__u2046_/* $VF was: spr⌹⁆ */(this.spr_u2031_))) / 8 * 8;
   }

   public int spr_u00AE__uFE3B_/* $VF was: spr®︻ */() {
      return this.spr_u203C_;
   }


    private static  int spr_u2339__u2046_(int arg0) {
        int n = 0;
        int n2 = arg0;
        while ((arg0 = n2 >> 1) != 0) {
            n2 = arg0;
            ++n;
        }
        return n;
    }
}
