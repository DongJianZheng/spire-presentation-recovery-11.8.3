package com.spire.presentation;

public class SaveToHtmlOption {
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   public void setCenter(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public void setPureHtml(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public boolean isPureHtml() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int l1 = 4 << 4 ^ (2 ^ 5) << 1;
      int i2 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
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

   public boolean isCenter() {
      return this.spr_u201D_;
   }
}
