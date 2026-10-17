package com.spire.presentation.packages;

@sprtea
public final class sprsdn {
   @sprtea
   public long spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (!this.spr_u2120__u2502_/* $VF was: spr℠│ */()) {
         return object == null;
      } else {
         return object == null ? false : this.spr_u201D_ == (Long)object;
      }
   }

   @Override
   public int hashCode() {
      return !this.spr_u2120__u2502_/* $VF was: spr℠│ */() ? 0 : sprraja.spr_u25A4__u21A0__uFEFF__u2014_/* $VF was: spr▤↠﻿— */(this.spr_u201D_);
   }

   public boolean spr_u2120__u2502_/* $VF was: spr℠│ */() {
      return this.spr_u2031_;
   }

   public long spr_u2512__u2502_/* $VF was: spr┒│ */(long i) {
      return !this.spr_u2120__u2502_/* $VF was: spr℠│ */() ? i : this.spr_u201D_;
   }

   public long spr_u2540_/* $VF was: spr╀ */() {
      if (!this.spr_u2120__u2502_/* $VF was: spr℠│ */()) {
         throw new IllegalStateException(
            sprvws.spr_u2156__u201C_/* $VF was: spr⅖“ */("4w\u0016n\u001b`\u0016g3l\u000e4N\"\u001em\u001fq\u0014%\u000e\"\u0012c\fgZcZt\u001bn\u000fgT")
         );
      } else {
         return this.spr_u201D_;
      }
   }

   public sprsdn() {
   }

   @Override
   public String toString() {
      return !this.spr_u2120__u2502_/* $VF was: spr℠│ */() ? "" : Long.toString(this.spr_u201D_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 2 ^ 5;
      int l1 = 4 << 4 ^ 2 << 1;
      int i2 = (2 ^ 5) << 4 ^ 2 ^ 5;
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

   public sprsdn(long i) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = true;
   }

   public long spr_u2157__u2502_/* $VF was: spr⅗│ */() {
      return this.spr_u201D_;
   }
}
