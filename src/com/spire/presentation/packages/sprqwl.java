package com.spire.presentation.packages;

public class sprqwl {
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   public sprzrl spr_u2586__u21A1_/* $VF was: spr▆↡ */(int i) {
      return new sprzrl(i, this.spr_u203C_, this.spr_u2031_, this.spr_u201D_);
   }

   public sprzrl spr_u2547__u2476_/* $VF was: spr╇⑶ */(sprupl sprupl) {
      return this.spr_u2586__u21A1_/* $VF was: spr▆↡ */(sprupl.spr_u2026__u21A0_/* $VF was: spr…↠ */());
   }

   public void spr_u253A__u21A1_/* $VF was: spr┺↡ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3;
      int l1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int i2 = (3 ^ 5) << 4;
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

   public void spr_u2588__u21A1_/* $VF was: spr█↡ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public void spr_u252B__u21A1_/* $VF was: spr┫↡ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }
}
