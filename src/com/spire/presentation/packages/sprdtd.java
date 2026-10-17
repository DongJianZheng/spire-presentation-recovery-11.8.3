package com.spire.presentation.packages;

public class sprdtd {
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   public sprdsd spr_u2586__u21A1_/* $VF was: spr▆↡ */(int i) {
      return new sprdsd(i, this.spr_u2031_, this.spr_u201D_, this.spr_u203C_);
   }

   public void spr_u253A__u21A1_/* $VF was: spr┺↡ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u252B__u21A1_/* $VF was: spr┫↡ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public void spr_u2588__u21A1_/* $VF was: spr█↡ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public sprdsd spr_u2159__u21A1_/* $VF was: spr⅙↡ */(sprqsd sprqsd) {
      return this.spr_u2586__u21A1_/* $VF was: spr▆↡ */(sprqsd.spr_u2026__u21A0_/* $VF was: spr…↠ */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int k1 = 5 << 3 ^ 3;
      int l1 = 1 << 3;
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
}
