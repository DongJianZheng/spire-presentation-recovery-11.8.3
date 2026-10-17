package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprhym implements Iterable {
   private sprjeka spr_u2031_ = new sprjeka();

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.spr_u222D_/* $VF was: spr∭ */();
   }

   public sprru spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      return this.spr_u2031_.size() == 0 ? null : (sprru)this.spr_u2031_.spr_u2579__u2506_/* $VF was: spr╹┆ */();
   }

   public sprru spr_u2153__u2506_/* $VF was: spr⅓┆ */() {
      return this.spr_u2031_.size() == 0 ? null : (sprru)this.spr_u2031_.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
   }

   public void spr_u2476__u2507_/* $VF was: spr⑶┇ */(sprru sprru) {
      this.spr_u2031_.spr_u252A__u2522_/* $VF was: spr┪┢ */(sprru);
   }

   @Override
   public Iterator iterator() {
      return this.spr_u2031_.iterator();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3;
      int k1 = 5 << 4 ^ 2 << 2 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ 4 << 1;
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
