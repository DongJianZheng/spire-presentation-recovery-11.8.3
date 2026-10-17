package com.spire.presentation.packages;

public class sprrqr {
   private sprxbca spr_u2026_ = new sprxbca(null);
   private sprckr spr_u203C_;
   public sprwvn spr_u201D_ = new sprwvn();
   public sprair spr_u2031_;

   public void spr_u2506__u253F_/* $VF was: spr┆┿ */(sprxbca sprxbca) {
      this.spr_u2026_ = sprxbca;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 3 << 1;
      int i2 = (3 ^ 5) << 4 ^ 1;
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

   public sprxbca spr_u322B__u20E1__u253E_/* $VF was: spr㈫⃡┾ */() {
      return this.spr_u2026_;
   }

   public sprrqr(sprckr sprckr) {
      this.spr_u203C_ = sprckr;
   }
}
