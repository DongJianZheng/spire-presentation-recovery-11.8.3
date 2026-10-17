package com.spire.presentation.packages;

public class sprsqr {
   public sprsuja spr_u201D_;
   public String spr_u2031_;

   public sprsuja spr_u25A8__u21A0_/* $VF was: spr▨↠ */() {
      return this.spr_u201D_;
   }

   public String spr_u2514__u2022_/* $VF was: spr└• */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 3 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int i2 = (3 ^ 5) << 4 ^ 1 << 1;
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

   public void spr_u2546__u2540_/* $VF was: spr╆╀ */(String s) {
      this.spr_u2031_ = s;
   }

   public sprsqr(sprsuja sprsuja, String s) {
      this.spr_u201D_ = sprsuja;
      this.spr_u2031_ = s;
   }

   public void spr_u2540__u250A_/* $VF was: spr╀┊ */(sprsuja sprsuja) {
      this.spr_u201D_ = sprsuja;
   }
}
