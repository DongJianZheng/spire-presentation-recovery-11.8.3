package com.spire.presentation.packages;

public class sprvfba extends sprrzaa {
   private sprwvn spr_u2031_ = null;

   public sprvfba(String s) {
      this();
      this.spr_u251D__u322C__u20DD_/* $VF was: spr┝㈬⃝ */(s);
   }

   public sprwvn spr_u21C7__u2018_/* $VF was: spr⇇‘ */() {
      return this.spr_u2031_;
   }

   public sprvfba() {
      this.spr_u2031_ = new sprwvn();
      this.spr_u2026_ = 1;
   }

   public boolean spr_u246B__u322C__u20DD_/* $VF was: spr⑫㈬⃝ */(sprwvn sprwvn) {
      int a;
      for (int j = a = 0; j < sprwvn.size(); j = a) {
         this.spr_u2515__u322C__u20DD_/* $VF was: spr┕㈬⃝ */((sprrzaa)sprwvn.get(a++));
      }

      return true;
   }

   public boolean spr_u21C7__u322F__u20E0_/* $VF was: spr⇇㈯⃠ */(String s) {
      if (s != null) {
         int a;
         for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
            if (((sprrzaa)this.spr_u2031_.get(a)).spr_u2013__u322F__u20E0_/* $VF was: spr–㈯⃠ */().equals(s)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public boolean spr_u21A1__u322C__u20DD_/* $VF was: spr↡㈬⃝ */(sprrzaa sprrzaa) {
      this.spr_u2031_.remove(sprrzaa);
      return true;
   }

   public sprrzaa spr_u232E__u2504_/* $VF was: spr⌮┄ */(String s) {
      int a;
      if (s != null) {
         for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
            sprrzaa ax;
            if ((ax = (sprrzaa)this.spr_u2031_.get(a)).spr_u2013__u322F__u20E0_/* $VF was: spr–㈯⃠ */().equals(s)) {
               return ax;
            }
         }
      }

      return null;
   }

   public boolean spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      this.spr_u2031_.remove(this.spr_u232E__u2504_/* $VF was: spr⌮┄ */(s));
      return true;
   }

   public boolean spr_u2515__u322C__u20DD_/* $VF was: spr┕㈬⃝ */(sprrzaa sprrzaa) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprrzaa);
      return true;
   }
}
