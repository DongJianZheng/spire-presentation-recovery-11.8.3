package com.spire.presentation.packages;

public class sprlql {
   private final sprjx spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      byte b0 = 3;
      int j1 = l;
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

   public sprlql(sprjx sprjx) {
      this.spr_u2031_ = sprjx;
   }

   public spreol spr_u250D__u2013_/* $VF was: spr┍– */(String s) throws sprixl {
      return new spreol(this.spr_u2031_.spr_u250D__u2013_/* $VF was: spr┍– */(s).spr_u2510__u2013_/* $VF was: spr┐– */());
   }
}
