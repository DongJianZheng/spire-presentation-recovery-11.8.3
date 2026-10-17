package com.spire.presentation.packages;

public class sprjog {
   private final byte[] spr_u201D_;
   private final spryye spr_u2031_;

   public spryye spr_u2157_/* $VF was: spr⅗ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 ^ 5;
      int l1 = 3 << 3 ^ 3 ^ 5;
      int i2 = 3 << 3 ^ 1;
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

   public byte[] spr_u2539__u2327_/* $VF was: spr┹⌧ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public sprjog(spryye spryye, byte[] abyte) {
      this.spr_u2031_ = spryye;
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }
}
