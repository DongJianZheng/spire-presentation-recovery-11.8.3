package com.spire.presentation.packages;

public class sprehea {
   private int spr_u203C_;
   private int spr_u201D_;
   private sprpeja spr_u2031_;

   public sprehea(sprpeja sprpeja, int i, int j) {
      this.spr_u2031_ = sprpeja;
      this.spr_u203C_ = i;
      this.spr_u201D_ = j;
   }

   public int spr_u322D__u20DF__u2121_/* $VF was: spr㈭⃟℡ */() {
      return this.spr_u201D_;
   }

   public sprpeja spr_u2553__u2121_/* $VF was: spr╓℡ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 3;
      int k1 = 1 << 3;
      int l1 = (3 ^ 5) << 4 ^ 2 << 1;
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

   public int spr_u257D__u2121_/* $VF was: spr╽℡ */() {
      return this.spr_u203C_;
   }
}
