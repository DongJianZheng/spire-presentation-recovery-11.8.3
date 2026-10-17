package com.spire.presentation.packages;

@sprtea
public class sprlfo {
   private sprxln spr_u201D_;
   private sprhbja spr_u2031_;

   public sprhbja spr_u2120__u2513_/* $VF was: spr℠┓ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() : null;
   }

   public sprxln spr_u201C__u2518_/* $VF was: spr“┘ */() {
      return this.spr_u201D_;
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.dispose();
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (3 ^ 5) << 1;
      int k1 = 5 << 4 ^ 5;
      int l1 = 2 << 3 ^ 2;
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

   public sprlfo(sprhbja sprhbja, sprxln sprxln) {
      this.spr_u2031_ = sprhbja != null ? sprhbja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() : null;
      this.spr_u201D_ = sprxln;
   }
}
