package com.spire.presentation.packages;

public class sprqmz {
   private int spr_u201D_;
   private sprlqz[] spr_u2031_;

   private sprqmz() {
      this.spr_u2031_ = new sprlqz[8];
   }

   public sprqmz(sprwiz ignored) {
      this();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_ = 0;
   }

   public int spr_u257E__u2591_/* $VF was: spr╾░ */(String s, String s1, String s2, int i, int j, sprwuy sprwuy, boolean k) {
      int a;
      if (k) {
         for (int k1 = a = 0; k1 < this.spr_u201D_; k1 = ++a) {
            sprlqz sprlqz = this.spr_u2031_[a];
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, sprlqz.spr_u203C_) && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s1, sprlqz.spr_u2020_)) {
               sprwuy.spr_u2523__u2510_/* $VF was: spr┣┐ */(i, j - i);
               return -1;
            }
         }
      }

      if (this.spr_u201D_ + 1 > this.spr_u2031_.length) {
         sprlqz[] asprlqz1 = new sprlqz[this.spr_u2031_.length + this.spr_u2031_.length / 2 + 8];
         boolean flag = true;
         sprlqz[] asprlqz = asprlqz1;

         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2031_.length; j1 = i1) {
            int l1 = i1;
            sprlqz sprlqz = this.spr_u2031_[i1];
            i1++;
            asprlqz[l1] = sprlqz;
         }

         this.spr_u2031_ = asprlqz;
      }

      this.spr_u2031_[this.spr_u201D_] = new sprlqz(s, s1, s2, i, j);
      return this.spr_u201D_++;
   }

   public sprlqz spr_u2534_/* $VF was: spr┴ */(int i) {
      if (i >= 0 && i < this.spr_u201D_) {
         return this.spr_u2031_[i];
      } else {
         throw new IndexOutOfBoundsException("");
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_;
   }
}
