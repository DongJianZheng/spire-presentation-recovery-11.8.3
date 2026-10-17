package com.spire.presentation.packages;

public class spreqm {
   private final sprrvm spr_u203C_;
   private final sprrvm spr_u201D_ = new sprrvm();
   private final sprrvm spr_u2031_ = new sprrvm();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 1;
      int k1 = 2 << 3 ^ 3 ^ 5;
      int l1 = 3 << 3 ^ 1;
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

   public spreqm() {
      this.spr_u203C_ = new sprrvm();
   }

   public sprlnm spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(this.spr_u201D_));
      if (this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */() != 0) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, new sprcen(this.spr_u2031_)));
      }

      if (this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */() != 0) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 1, new sprcen(this.spr_u203C_)));
      }

      return sprlnm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(sprrvm));
   }

   public spreqm spr_u253F__u2500_/* $VF was: spr┿─ */(sprhmm sprhmm, sprjsm sprjsm) {
      if (this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */() != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()) {
         throw new IllegalStateException(
            sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0017'\u0005'\u0011 D2\n7D!\u0001%'6\u0016'\u0017s\u00176\u0015&\u0001=\u00076D>\u0011 \u0010s\u00066D:\ns\u0007<\t>\u000b=D<\u00167\u0001!"
            )
         );
      }

      this.spr_u201D_.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprhmm);
      this.spr_u2031_.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprjsm);
      return this;
   }

   public spreqm spr_u2589__u2501_/* $VF was: spr▉━ */(sprhmm sprhmm) {
      this.spr_u201D_.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprhmm);
      return this;
   }

   public spreqm spr_u2550__u2501_/* $VF was: spr═━ */(sprffm sprffm) {
      this.spr_u203C_.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprffm);
      return this;
   }
}
