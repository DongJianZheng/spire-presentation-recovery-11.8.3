package com.spire.presentation.packages;

@sprrsa
public class sprdaka {
   private String spr_u203C_;
   public boolean spr_u201D_;
   private int spr_u2031_;

   @Override
   public String toString() {
      String s = sprqufa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u000f\r/\t-?0\u0019-\u000f:L$\\\"L\u0014\u00051\bb\u0017n\u0011\u0002");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2503__u2449__uFEFF__u2014_/* $VF was: spr┃⑉﻿— */();
      aobject[1] = this.spr_u25A5__u2530_/* $VF was: spr▥┰ */();
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   public boolean spr_u250D__u2018_/* $VF was: spr┍‘ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 3 << 1;
      int k1 = 3 << 3 ^ 3 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 3 ^ 5;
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

   public void spr_u21C6__u252F_/* $VF was: spr⇆┯ */(int i) {
      this.spr_u2031_ = i;
   }

   public sprdaka() {
      this.spr_u2031_ = 257;
      this.spr_u203C_ = sprraia.spr_u201D_;
   }

   public int spr_u252E__u252F_/* $VF was: spr┮┯ */() {
      return this.spr_u2031_;
   }

   public sprdaka(String s, int i) {
      this.spr_u203C_ = s;
      this.spr_u2031_ = i;
   }

   public sprdaka(String s, int i, boolean j) {
      this.spr_u203C_ = s;
      this.spr_u2031_ = i;
      this.spr_u201D_ = this.spr_u250D__u2018_/* $VF was: spr┍‘ */();
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2031_;
      i = 31 * i + (this.spr_u203C_ != null ? this.spr_u203C_.hashCode() : 0);
      return 31 * i + (this.spr_u201D_ ? 1 : 0);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object != null && this.getClass() == object.getClass()) {
         sprdaka sprdaka = (sprdaka)object;
         if (this.spr_u201D_ != sprdaka.spr_u201D_) {
            return false;
         } else if (this.spr_u2031_ != sprdaka.spr_u2031_) {
            return false;
         } else {
            return this.spr_u203C_ != null ? this.spr_u203C_.equals(sprdaka.spr_u203C_) : sprdaka.spr_u203C_ == null;
         }
      } else {
         return false;
      }
   }

   public void spr_u322D__u20DF__u252F_/* $VF was: spr㈭⃟┯ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public String spr_u2503__u2449__uFEFF__u2014_/* $VF was: spr┃⑉﻿— */() {
      return this.spr_u203C_;
   }

   public int spr_u25A5__u2530_/* $VF was: spr▥┰ */() {
      return this.spr_u2031_ >= 256 ? 257 : this.spr_u2031_;
   }

   public void spr_u2327__u244A__uFEFF__u2014_/* $VF was: spr⌧⑊﻿— */(String s) {
      this.spr_u203C_ = s;
   }
}
