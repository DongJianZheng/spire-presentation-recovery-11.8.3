package com.spire.presentation.packages;

@sprrsa
public class sprbjq {
   public boolean spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private String spr_u2031_;

   @Override
   public String toString() {
      String s = sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "?<\u0005\u001c\u0001\u001e7\u0005\u001e\tD\u0017T\u0011D'\r\u0002\u0000Q\u001f]\u0019L,\t\r\u000b\f\u0018Y\u0017V\u0011D;\r\b\u0010\u0004Y\u0017W\u00119"
      );
      Object[] aobject = new Object[4];
      boolean flag = true;
      aobject[0] = this.spr_u25D0__u252F_/* $VF was: spr◐┯ */();
      aobject[1] = this.spr_u25A5__u2530_/* $VF was: spr▥┰ */();
      aobject[2] = this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      aobject[3] = this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2026_;
   }

   public void setWidth(int i) {
      if (this.spr_u203C_ != 0) {
         throw new sprquha();
      }

      this.spr_u201D_ = i;
   }

   public sprbjq(String s, int i, int j) {
      this.spr_u201D_ = i;
      this.spr_u2026_ = j;
      this.spr_u2031_ = s;
   }

   public sprbjq() {
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object != null && this.getClass() == object.getClass()) {
         sprbjq sprbjq = (sprbjq)object;
         if (this.spr_u2026_ != sprbjq.spr_u2026_) {
            return false;
         } else if (this.spr_u2020_ != sprbjq.spr_u2020_) {
            return false;
         } else if (this.spr_u203C_ != sprbjq.spr_u203C_) {
            return false;
         } else if (this.spr_u201D_ != sprbjq.spr_u201D_) {
            return false;
         } else {
            return this.spr_u2031_ != null ? this.spr_u2031_.equals(sprbjq.spr_u2031_) : sprbjq.spr_u2031_ == null;
         }
      } else {
         return false;
      }
   }

   public void setHeight(int i) {
      if (this.spr_u203C_ != 0) {
         throw new sprquha();
      }

      this.spr_u2026_ = i;
   }

   public void spr_u257E__u2530_/* $VF was: spr╾┰ */(int i) {
      this.spr_u203C_ = i;
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u250D__u2018_/* $VF was: spr┍‘ */() {
      return this.spr_u2020_;
   }

   public int spr_u252E__u252F_/* $VF was: spr┮┯ */() {
      return this.spr_u203C_;
   }

   public String spr_u25D0__u252F_/* $VF was: spr◐┯ */() {
      return this.spr_u2031_;
   }

   public void spr_u21C6__u252F_/* $VF was: spr⇆┯ */(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u322D__u20DF__u252F_/* $VF was: spr㈭⃟┯ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public int spr_u25A5__u2530_/* $VF was: spr▥┰ */() {
      return this.spr_u203C_ > 118 ? 0 : this.spr_u203C_;
   }

   public sprbjq(String s, int i, int j, int k, boolean l) {
      this.spr_u201D_ = i;
      this.spr_u2026_ = j;
      this.spr_u2031_ = s;
      this.spr_u203C_ = k;
      this.spr_u2020_ = (boolean)l;
   }

   public void spr_u2589__u252F_/* $VF was: spr▉┯ */(String s) {
      if (this.spr_u203C_ != 0) {
         throw new sprquha();
      }

      this.spr_u2031_ = s;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2031_ != null ? this.spr_u2031_.hashCode() : 0;
      i = 31 * i + this.spr_u201D_;
      i = 31 * i + this.spr_u2026_;
      i = 31 * i + this.spr_u203C_;
      return 31 * i + (this.spr_u2020_ ? 1 : 0);
   }
}
