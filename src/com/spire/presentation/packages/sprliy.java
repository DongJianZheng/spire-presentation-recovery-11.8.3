package com.spire.presentation.packages;

public abstract class sprliy {
   public abstract void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception;

   public abstract long spr_u252F__u2013_/* $VF was: spr┯– */();

   public abstract sprlzia spr_u257B__u2588_/* $VF was: spr╻█ */();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 4 << 1;
      int k1 = 4 << 3 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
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

   public abstract void spr_u322B__u20E1__u2515_/* $VF was: spr㈫⃡┕ */(sprujo sprujo) throws Exception;

   public abstract String spr_u2022__u2506_/* $VF was: spr•┆ */();
}
