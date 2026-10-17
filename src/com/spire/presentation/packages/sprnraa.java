package com.spire.presentation.packages;

public class sprnraa implements Comparable {
   public sprdzaa spr_u2018_;
   public sprdzaa spr_u2020_;
   public sprmqja spr_u2026_;
   private boolean spr_u203C_;
   public sprdzaa[] spr_u201D_;
   public sprdzaa spr_u2031_;

   @Override
   public int compareTo(Object object) {
      float f = ((sprnraa)object).spr_u2031_.spr_u2031_;
      if (this.spr_u2031_.spr_u2031_ < f) {
         return 1;
      } else {
         return this.spr_u2031_.spr_u2031_ > f ? -1 : 0;
      }
   }

   public sprnraa(sprdzaa[] asprdzaa, boolean i) {
      this.spr_u201D_ = (sprdzaa[])asprdzaa.clone();
      this.spr_u203C_ = (boolean)i;
      this.spr_u2031_ = null;
      this.spr_u2018_ = null;
   }

   public void spr_u253F__u25A2_/* $VF was: spr┿▢ */() {
      this.spr_u2031_ = new sprdzaa(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
      this.spr_u2018_ = new sprdzaa(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
      sprdzaa[] a = this.spr_u201D_;
      int i = this.spr_u201D_.length;

      int ax;
      for (int k = ax = 0; k < i; k = ++ax) {
         sprdzaa sprdzaa = a[ax];
         if (this.spr_u2031_.spr_u201D_ > sprdzaa.spr_u201D_) {
            this.spr_u2031_.spr_u201D_ = sprdzaa.spr_u201D_;
         }

         if (this.spr_u2031_.spr_u203C_ > sprdzaa.spr_u203C_) {
            this.spr_u2031_.spr_u203C_ = sprdzaa.spr_u203C_;
         }

         if (this.spr_u2031_.spr_u2031_ > sprdzaa.spr_u2031_) {
            this.spr_u2031_.spr_u2031_ = sprdzaa.spr_u2031_;
         }

         if (this.spr_u2018_.spr_u201D_ < sprdzaa.spr_u201D_) {
            this.spr_u2018_.spr_u201D_ = sprdzaa.spr_u201D_;
         }

         if (this.spr_u2018_.spr_u203C_ < sprdzaa.spr_u203C_) {
            this.spr_u2018_.spr_u203C_ = sprdzaa.spr_u203C_;
         }

         if (this.spr_u2018_.spr_u2031_ < sprdzaa.spr_u2031_) {
            this.spr_u2018_.spr_u2031_ = sprdzaa.spr_u2031_;
         }
      }
   }

   public void spr_u25CF__u25A4_/* $VF was: spr●▤ */() {
      sprdzaa a = sprdzaa.spr_u2501__u25A2_/* $VF was: spr━▢ */(this.spr_u201D_[1], this.spr_u201D_[0]);
      sprdzaa sprdzaax = sprdzaa.spr_u2501__u25A2_/* $VF was: spr━▢ */(this.spr_u201D_[this.spr_u201D_.length - 1], this.spr_u201D_[0]);
      this.spr_u2020_ = this.spr_u203C_ ? sprdzaa.spr_u252D__u25A2_/* $VF was: spr┭▢ */(a, sprdzaax) : sprdzaa.spr_u252D__u25A2_/* $VF was: spr┭▢ */(sprdzaax, a);
      this.spr_u2020_.spr_u253D__u203C_/* $VF was: spr┽‼ */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ (2 ^ 5) << 1;
      int l1 = 4 << 4 ^ 1;
      int i2 = (2 ^ 5) << 3 ^ 3 ^ 5;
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
}
