package com.spire.presentation.packages;

public class spraie {
   private sprcae spr_u2031_;

   public spraie(sprcae sprcae) {
      this.spr_u2031_ = sprcae;
   }

   public sprcae spr_u250A__u21C7_/* $VF was: spr┊⇇ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 5 << 1;
      int l1 = 1 << 3 ^ 3 ^ 5;
      int i2 = 5 << 4 ^ 2 << 2 ^ 3;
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

   public static spraie spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof spraie) {
         return (spraie)object;
      } else {
         return object instanceof sprcae ? new spraie(sprcae.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }
}
