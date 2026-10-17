package com.spire.presentation.packages;

@sprtea
public class sprbwo implements sprew {
   private int spr_u2026_;
   private boolean spr_u203C_;
   private String spr_u201D_;
   private sprqnp spr_u2031_;

   @Override
   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      if (!this.spr_u203C_) {
         return false;
      }

      boolean flag = true;
      StringBuilder stringbuilder = new StringBuilder();

      do {
         int i;
         int j = spr_u2592__u2519_/* $VF was: spr▒┙ */(i = (Integer)this.spr_u2031_.spr_u2102__u2511_/* $VF was: sprℂ┑ */());
         if (flag) {
            this.spr_u2026_ = j;
            flag = false;
         }

         if (j != this.spr_u2026_) {
            this.spr_u201D_ = stringbuilder.toString();
            return true;
         }

         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprxsp.spr_u253A__u252A_/* $VF was: spr┺┪ */(i));
      } while (this.spr_u2031_.spr_u258A__u00AC_/* $VF was: spr▊¬ */());

      this.spr_u201D_ = stringbuilder.toString();
      this.spr_u203C_ = false;
      return true;
   }

   @Override
   public String spr_u2579__u00AC_/* $VF was: spr╹¬ */() {
      return this.spr_u201D_;
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      if (s == null) {
         s = "";
      }

      this.spr_u2031_ = new sprqnp(new sprcop(s));
      this.spr_u203C_ = this.spr_u2031_.spr_u258A__u00AC_/* $VF was: spr▊¬ */();
   }

   @Override
   public int spr_u2508__u00A9_/* $VF was: spr┈© */() {
      return this.spr_u2026_;
   }

   @Override
   public String toString() {
      return this.spr_u2579__u00AC_/* $VF was: spr╹¬ */();
   }


    private static  int spr_u2592__u2519_(int arg0) {
        if (sprbwo.spr_u2532__u2519_(arg0)) {
            return 1;
        }
        if (sprbwo.spr_u3180__u2515_(arg0)) {
            return 2;
        }
        if (sprytp.spr_u222B__u2523_((char)arg0)) {
            return 3;
        }
        return 0;
    }

   private static boolean spr_u3180__u2515_(int arg0) {
      return arg0 == 10 || arg0 == 13;
   }

   private static boolean spr_u2532__u2519_(int arg0) {
      return arg0 == 32 || arg0 == 9;
   }
}
