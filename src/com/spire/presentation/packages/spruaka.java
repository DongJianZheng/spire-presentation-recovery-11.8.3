package com.spire.presentation.packages;

public class spruaka {
   private sprtca spr_u2031_;

   public spruaka(sprtcka sprtcka) {
      this.spr_u2031_ = sprtcka.iterator();
   }

   public String spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      return (String)this.spr_u2031_.next();
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   public void spr_u2042__u2540_/* $VF was: spr⁂╀ */() {
      throw new sprrdia();
   }

   public boolean spr_u2505__u00AC_/* $VF was: spr┅¬ */() {
      return this.spr_u2031_.hasNext();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 1;
      int k1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 3;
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
