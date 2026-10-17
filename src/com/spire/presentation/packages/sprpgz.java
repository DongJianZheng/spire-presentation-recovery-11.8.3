package com.spire.presentation.packages;

public class sprpgz {
   private int spr_u201D_;
   private sprrmz[] spr_u2031_;

   private sprpgz() {
      this.spr_u2031_ = new sprrmz[64];
   }

   public sprpgz(sprwiz ignored) {
      this();
   }

   public boolean spr_u254B__u2591_/* $VF was: spr╋░ */(String s) {
      String s1 = this.spr_u250E__u2591_/* $VF was: spr┎░ */(s);

      int a;
      for (int k = a = 0; k < sprkyq.spr_u00A7_.length; k = ++a) {
         if (s1 == sprkyq.spr_u00A7_[a] || s1 != null && s1.equalsIgnoreCase(sprkyq.spr_u00A7_[a])) {
            return false;
         }
      }

      if (s1 != "http://schemas.openxmlformats.org/markup-compatibility/2006"
         && (s1 == null || !s1.equalsIgnoreCase("http://schemas.openxmlformats.org/markup-compatibility/2006"))) {
         for (int j = a = this.spr_u201D_ - 1; j >= 0; j = --a) {
            if (this.spr_u2031_[a].spr_u21C7__u2592_/* $VF was: spr⇇▒ */(s1)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public boolean spr_u25D1__u2590_/* $VF was: spr◑▐ */(String s) {
      String s1 = this.spr_u250E__u2591_/* $VF was: spr┎░ */(s);

      int a;
      for (int j = a = 0; j < sprkyq.spr_u00A7_.length; j = ++a) {
         if (sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(s1, sprkyq.spr_u00A7_[a], true) == 0) {
            return true;
         }
      }

      return false;
   }

   public boolean spr_u2326__u2591_/* $VF was: spr⌦░ */(String s, String s1) {
      String a = this.spr_u250E__u2591_/* $VF was: spr┎░ */(s);

      int ax;
      int axx;
      for (int l = ax = this.spr_u201D_ - 1; l >= 0; l = --ax) {
         for (int k = axx = 0; k < this.spr_u2031_[ax].spr_u258D__u2591_/* $VF was: spr▍░ */(); k = ++axx) {
            if (this.spr_u2031_[ax].spr_u2550__u2591_/* $VF was: spr═░ */(a, s1)) {
               return true;
            }
         }
      }

      return "http://schemas.openxmlformats.org/markup-compatibility/2006".equals(a)
         && ("AlternateContent".equals(s1) || "Choice".equals(s1) || "Fallback".equals(s1));
   }

   public sprrmz spr_u253F__u2591_/* $VF was: spr┿░ */(int i) {
      return this.spr_u2031_[this.spr_u201D_ - 1 - i];
   }

   public void spr_u2153__u2506_/* $VF was: spr⅓┆ */() {
      this.spr_u201D_--;
   }

   public void spr_u25A4__u2590_/* $VF was: spr▤▐ */(sprrmz sprrmz) {
      if (this.spr_u201D_ >= this.spr_u2031_.length) {
         sprrmz[] asprrmz1 = new sprrmz[this.spr_u2031_.length + this.spr_u2031_.length / 2 + 8];
         boolean flag = true;
         sprrmz[] asprrmz = asprrmz1;

         int a;
         for (int j = a = 0; j < this.spr_u2031_.length; j = a) {
            int k = a;
            sprrmz sprrmzx = this.spr_u2031_[a];
            a++;
            asprrmz[k] = sprrmzx;
         }

         this.spr_u2031_ = asprrmz;
      }

      this.spr_u2031_[this.spr_u201D_++] = sprrmz;
   }

   public sprrmz spr_u2579__u2506_/* $VF was: spr╹┆ */() {
      return this.spr_u2031_[this.spr_u201D_ - 1];
   }

   public String spr_u250E__u2591_/* $VF was: spr┎░ */(String s) {
      int a;
      for (int j = a = this.spr_u201D_ - 1; j >= 0; j = --a) {
         String ax;
         if ((ax = this.spr_u2031_[a].spr_u250E__u2591_/* $VF was: spr┎░ */(s)) != null) {
            return ax;
         }
      }

      return null;
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_ = 0;
   }

   public boolean spr_u2022__u2592_/* $VF was: spr•▒ */(String s) {
      String a;
      if (sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(a = this.spr_u250E__u2591_/* $VF was: spr┎░ */(s), "http://schemas.openxmlformats.org/markup-compatibility/2006", true)
         == 0) {
         return true;
      }

      int ax;
      int axx;
      for (int l = ax = this.spr_u201D_ - 1; l >= 0; l = --ax) {
         for (int k = axx = 0; k < this.spr_u2031_[ax].spr_u258D__u2591_/* $VF was: spr▍░ */(); k = ++axx) {
            if (this.spr_u2031_[ax].spr_u21C7__u2592_/* $VF was: spr⇇▒ */(a)) {
               return true;
            }
         }
      }

      return false;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_;
   }
}
