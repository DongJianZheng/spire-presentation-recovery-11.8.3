package com.spire.presentation.packages;

public class sprypk {
   public sprox spr_u203C_;
   public final String spr_u201D_;
   public String spr_u2031_;

   public sprypk spr_u2505__u2440_/* $VF was: spr┅⑀ */(String s) {
      this.spr_u2031_ = s;
      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 4;
      int k1 = 1 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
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

   public sprypk(String s) {
      this.spr_u201D_ = s;
   }

   public sprpmk spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprpmk(this.spr_u201D_, this.spr_u2031_, this.spr_u203C_);
   }

   public sprypk spr_u3020__u2440_/* $VF was: spr〠⑀ */(sprox sprox) {
      this.spr_u203C_ = sprox;
      return this;
   }
}
