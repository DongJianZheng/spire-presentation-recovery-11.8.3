package com.spire.presentation.packages;

public class sprove {
   private sprlre spr_u203C_;
   private sprlre spr_u201D_;
   private sprlre spr_u2031_ = new sprlre();

   public sprjqe spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprpse(this.spr_u2031_));
      if (this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */() != 0) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, new sprpse(this.spr_u201D_)));
      }

      if (this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */() != 0) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 1, new sprpse(this.spr_u203C_)));
      }

      return sprjqe.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprpse(sprlre));
   }

   public sprove spr_u2544__u222B_/* $VF was: spr╄∫ */(sproje sproje) {
      this.spr_u203C_.spr_u2557__u222B_/* $VF was: spr╗∫ */(sproje);
      return this;
   }

   public sprove() {
      this.spr_u201D_ = new sprlre();
      this.spr_u203C_ = new sprlre();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 4;
      int i2 = 4 << 4 ^ 3 << 1;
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

   public sprove spr_u2511__u222B_/* $VF was: spr┑∫ */(sprkme sprkme, sprsve sprsve) {
      if (this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */() != this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()) {
         throw new IllegalStateException(spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("hAzAnF;TuQ;G~CXPiAh\u0015hPj@~[xP;XnFo\u0015yP;\\u\u0015xZvXt[;ZiQ~G"));
      }

      this.spr_u2031_.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprkme);
      this.spr_u201D_.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprsve);
      return this;
   }

   public sprove spr_u257B__u21C6_/* $VF was: spr╻⇆ */(sprkme sprkme) {
      this.spr_u2031_.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprkme);
      return this;
   }
}
