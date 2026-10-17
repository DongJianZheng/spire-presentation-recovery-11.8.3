package com.spire.presentation.packages;

public final class sprpcba {
   private int spr_u201D_;
   private int spr_u2031_;

   public int spr_u222E__u322D__u20DF_/* $VF was: spr∮㈭⃟ */(int i) {
      return i & this.spr_u2031_ | this.spr_u201D_;
   }

   public sprpcba(int i, int j) {
      this.spr_u2031_ = ~i;
      this.spr_u201D_ = j;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 2;
      int l1 = 2 ^ 5;
      int i2 = 4 << 4 ^ 1 << 1;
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
}
