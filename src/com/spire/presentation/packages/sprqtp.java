package com.spire.presentation.packages;

@sprtea
public class sprqtp {
   public int spr_u203C_;
   public int spr_u201D_;
   public sprasp spr_u2031_;

   public void spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u201D_++;
      this.spr_u203C_ = this.spr_u2031_.spr_u2586__u2522_/* $VF was: spr▆┢ */(this.spr_u201D_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 5 << 4 ^ 2 << 2 ^ 1;
      int i2 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 1;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         k1 = s.charAt(j);
         j--;
         achar[i1] = (char)(k1 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public boolean spr_u21A0__u2507_/* $VF was: spr↠┇ */() {
      return this.spr_u2031_.spr_u253B__u2529_/* $VF was: spr┻┩ */() <= this.spr_u201D_;
   }

   public sprqtp(sprasp sprasp, int i, int j) {
      this.spr_u2031_ = sprasp;
      this.spr_u201D_ = i;
      this.spr_u203C_ = j;
   }
}
