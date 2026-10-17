package com.spire.presentation.packages;

import java.util.Locale;

public class sprmcd {
   public static final int spr_u00A9_ = 0;
   public final sprktc spr_u2019_;
   public int[] spr_u00B6_;
   public Object[] spr_u201C_;
   public Object[] spr_u2018_;
   public static final int spr_u2020_ = 2;
   public Object[] spr_u2026_;
   public boolean[] spr_u203C_;
   public static final int spr_u201D_ = 1;
   public sprqc spr_u2031_;

   public sprqc spr_u2523__u2022_/* $VF was: spr┣• */() {
      return this.spr_u2031_;
   }

   public void spr_u25A8__u2031_/* $VF was: spr▨‱ */(sprqc sprqc) {
      int i;
      if (sprqc != this.spr_u2031_) {
         for (int j = i = 0; j < this.spr_u201C_.length; j = i) {
            this.spr_u2018_[i++] = null;
         }
      }

      this.spr_u2031_ = sprqc;
   }

   public Object[] spr_u2592__u2031_/* $VF was: spr▒‱ */(Locale locale) {
      Object[] aobject1 = new Object[this.spr_u201C_.length];
      boolean flag = true;
      Object[] aobject = aobject1;

      int i;
      for (int j = i = 0; j < this.spr_u201C_.length; j = i) {
         Object object;
         if (this.spr_u2018_[i] != null) {
            object = this.spr_u2018_[i];
            aobject1 = aobject;
         } else {
            object = this.spr_u201C_[i];
            if (this.spr_u203C_[i]) {
               object = ((sprsxc)object).spr_u2121__u2031_/* $VF was: spr℡‱ */(locale);
               object = this.spr_u2581__u2031_/* $VF was: spr▁‱ */(this.spr_u00B6_[i], object);
               aobject1 = aobject;
            } else {
               object = this.spr_u2581__u2031_/* $VF was: spr▁‱ */(this.spr_u00B6_[i], object);
               this.spr_u2018_[i] = object;
               aobject1 = aobject;
            }
         }

         aobject1[i++] = object;
      }

      return aobject;
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201C_.length == 0;
   }

   public sprmcd(sprktc sprktc, Object[] aobject) {
      this.spr_u2019_ = sprktc;
      this.spr_u2031_ = null;
      this.spr_u2026_ = aobject;
      Object[] values = new Object[aobject.length];
      this.spr_u201C_ = values;
      Object[] cachedValues = new Object[aobject.length];
      this.spr_u2018_ = cachedValues;
      boolean[] localized = new boolean[aobject.length];
      this.spr_u203C_ = localized;
      int[] valueKinds = new int[aobject.length];
      this.spr_u00B6_ = valueKinds;

      int i;
      for (int k = i = 0; k < aobject.length; k = i) {
         sprmcd sprmcd;
         if (aobject[i] instanceof sprjxc) {
            this.spr_u201C_[i] = ((sprjxc)aobject[i]).spr_u253D__u2031_/* $VF was: spr┽‱ */();
            sprmcd = this;
            this.spr_u00B6_[i] = 0;
         } else if (aobject[i] instanceof sprhzc) {
            this.spr_u201C_[i] = ((sprhzc)aobject[i]).spr_u253D__u2031_/* $VF was: spr┽‱ */();
            if (aobject[i] instanceof sprztc) {
               sprmcd = this;
               this.spr_u00B6_[i] = 2;
            } else {
               sprmcd = this;
               this.spr_u00B6_[i] = 1;
            }
         } else {
            sprmcd = this;
            this.spr_u201C_[i] = aobject[i];
            this.spr_u00B6_[i] = 1;
         }

         int j = i;
         boolean flag = this.spr_u201C_[i] instanceof sprsxc;
         i++;
         sprmcd.spr_u203C_[j] = flag;
      }
   }

   public Object[] spr_u2538__u2022_/* $VF was: spr┸• */() {
      return this.spr_u2026_;
   }


   private Object spr_u2581__u2031_(int kind, Object value) {
      if (this.spr_u2031_ == null) {
         return value;
      }

      Object normalized = value == null ? "null" : value;
      switch (kind) {
         case 0:
            return normalized;
         case 1:
            return this.spr_u2031_.spr_u25CF__uFEFF__u2014_(normalized.toString());
         case 2:
            return this.spr_u2031_.spr_u322B__u20E1_(normalized.toString());
         default:
            return null;
      }
   }

   public sprmcd(sprktc sprktc) {
      this(sprktc, new Object[0]);
   }
}
