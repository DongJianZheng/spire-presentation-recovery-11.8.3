package com.spire.presentation.packages;

public class sprnxe extends Exception {
   private sprqxe spr_u2031_;

   public sprnxe(String s, sprqxe sprqxe) {
      super(s);
      this.spr_u2031_ = sprqxe;
   }

   public sprqxe spr_u250A__u2021_/* $VF was: spr┊‡ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 1;
      int k1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int l1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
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
