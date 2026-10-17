package com.spire.presentation.packages;

@sprtea
public abstract class sprhcaa {
   @sprtea
   public Integer spr_u2026_;
   @sprtea
   public int spr_u203C_;
   @sprtea
   public sprjdaa spr_u201D_;
   @sprtea
   public sprtyo<Integer, sprska> spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 4;
      int k1 = 5 << 4 ^ 3 << 1;
      int l1 = 4 << 3 ^ 5;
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

   public int spr_u232D__u25D0_/* $VF was: spr⌭◐ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public sprhcaa(sprjdaa sprjdaa, int i, int j, sprtyo sprtyo) {
      this.spr_u201D_ = sprjdaa;
      this.spr_u2026_ = i;
      this.spr_u203C_ = j;
      this.spr_u2031_ = sprtyo;
   }

   public boolean spr_u2449__u25CF_/* $VF was: spr⑉● */(int... aint) {
      if (this.spr_u2031_ == null) {
         return false;
      }

      int[] a = aint;
      int i = aint.length;

      int ax;
      for (int l = ax = 0; l < i; l = ++ax) {
         int axx = a[ax];
         if (this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(axx)) {
            return true;
         }
      }

      return false;
   }

   @sprtea
   public sprhcaa(sprjdaa sprjdaa, int i, int j, sprska... asprska) {
      this.spr_u201D_ = sprjdaa;
      this.spr_u2026_ = i;
      this.spr_u203C_ = j;
      this.spr_u2031_ = sprtnaa.spr_u2243__u25CD_/* $VF was: spr≃◍ */(asprska);
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2026_;
   }

   @Override
   public String toString() {
      return sprlvz.spr_u252F__u25D0_/* $VF was: spr┯◐ */(this);
   }

   public boolean spr_u250F__u25CF_/* $VF was: spr┏● */(sproeaa sproeaa) {
      return this instanceof sprnbaa && ((sprnbaa)this).spr_u2247__u25D0_/* $VF was: spr≇◐ */() == sproeaa;
   }

   public sprjdaa spr_u25D0__u25D0_/* $VF was: spr◐◐ */() {
      return this.spr_u201D_;
   }

   public sprska spr_u2530__u25D0_/* $VF was: spr┰◐ */(int i) {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(i) : null;
   }

   public sprtyo spr_u2504__u25D0_/* $VF was: spr┄◐ */() {
      return this.spr_u2031_;
   }
}
