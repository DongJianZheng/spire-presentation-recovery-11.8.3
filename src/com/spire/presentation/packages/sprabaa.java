package com.spire.presentation.packages;

public final class sprabaa {
   public final sprzaaa spr_u203C_;
   public final int spr_u201D_;
   public final sprfcaa spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i1 = 3 << 3 ^ 4;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public sprabaa() {
      this(sprfcaa.spr_u2031_, sprzaaa.spr_u201D_, 15);
   }

   public sprabaa(sprfcaa sprfcaa, sprzaaa sprzaaa, int i) {
      this.spr_u2031_ = sprfcaa;
      this.spr_u203C_ = sprzaaa;
      this.spr_u201D_ = i;
   }
}
