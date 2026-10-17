package com.spire.presentation.packages;

@sprtea
public class sprgho {
   private sprpeja spr_u201D_;
   private int spr_u2031_;

   public sprpeja spr_u2122__u2013_/* $VF was: spr™– */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 4;
      int i2 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l1 = 2;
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

   public sprgho(int i, sprpeja sprpeja) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = sprpeja;
   }

   public int spr_u2517__u21C6_/* $VF was: spr┗⇆ */() {
      return this.spr_u2031_;
   }
}
