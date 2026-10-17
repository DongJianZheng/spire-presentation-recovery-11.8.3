package com.spire.presentation.packages;

@sprtea
public class sprmgp {
   private sprwvn spr_u2031_ = new sprwvn();

   public sprcmp spr_u2021__u251F_/* $VF was: spr‡┟ */(int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2031_.size(); k = ++j) {
         if (this.spr_u2534_/* $VF was: spr┴ */(j).spr_u2031_ == i) {
            return this.spr_u2534_/* $VF was: spr┴ */(j);
         }
      }

      return null;
   }

   public boolean spr_u2030__u2527_/* $VF was: spr‰┧ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.size(); j = ++i) {
         if (this.spr_u2534_/* $VF was: spr┴ */(i).spr_u2514__u251F_/* $VF was: spr└┟ */()) {
            return true;
         }
      }

      return false;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public int spr_u232E__u251F_/* $VF was: spr⌮┟ */() {
      int i = 0;

      int j;
      for (int k = j = 0; k < this.spr_u2031_.size(); k = ++j) {
         if (this.spr_u2534_/* $VF was: spr┴ */(j).spr_u2514__u251F_/* $VF was: spr└┟ */()) {
            i++;
         }
      }

      return i;
   }

   public void spr_u233B__u2527_/* $VF was: spr⌻┧ */(int i, sprcmp sprcmp) {
      this.spr_u2031_.set(i, sprcmp);
   }

   public sprcmp spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprcmp)this.spr_u2031_.get(i);
   }

   public sprcmp spr_u2507__u06E9_/* $VF was: spr┇۩ */(String s) {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.size(); j = ++i) {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2534_/* $VF was: spr┴ */(i).spr_u203C_, s)) {
            return this.spr_u2534_/* $VF was: spr┴ */(i);
         }
      }

      return null;
   }

   public void spr_u215E__u251F_/* $VF was: spr⅞┟ */(sprcmp sprcmp) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprcmp);
   }
}
