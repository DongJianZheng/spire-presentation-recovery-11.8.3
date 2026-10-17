package com.spire.presentation.packages;

public class sprehr {
   private String spr_u201D_;
   private spralq spr_u2031_;

   public sprklr spr_u3180__u251C_/* $VF was: sprㆀ├ */(int i, boolean j) {
      sprklr a;
      if ((a = (sprklr)this.spr_u2031_.get(i)) != null) {
         return a;
      }

      if (j) {
         return null;
      }

      int k = i & -5;
      if ((a = (sprklr)this.spr_u2031_.get(k)) != null) {
         return a;
      }

      k = i & -9;
      if ((a = (sprklr)this.spr_u2031_.get(k)) != null) {
         return a;
      }

      k = i & -3;
      if ((a = (sprklr)this.spr_u2031_.get(k)) != null) {
         return a;
      }

      k = i & -2;
      if ((a = (sprklr)this.spr_u2031_.get(k)) != null) {
         return a;
      }

      int b0 = 1;
      if ((a = (sprklr)this.spr_u2031_.get(Integer.valueOf(b0))) != null) {
         return a;
      }

      b0 = 2;
      return (a = (sprklr)this.spr_u2031_.get(Integer.valueOf(b0))) != null ? a : (sprklr)this.spr_u2031_.get(0);
   }

   public String spr_u2543__u250E_/* $VF was: spr╃┎ */() {
      return this.spr_u201D_;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u2547__u2540_/* $VF was: spr╇╀ */(sprklr sprklr) {
      if (sprklr == null) {
         throw new NullPointerException("font");
      }

      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprklr.spr_u2543__u250E_/* $VF was: spr╃┎ */(), this.spr_u201D_)) {
      }

      this.spr_u2031_.put(sprklr.spr_u2156__u00AE_/* $VF was: spr⅖® */(), sprklr);
   }

   public sprehr(String s) {
      this.spr_u201D_ = s;
      this.spr_u2031_ = new spralq();
   }
}
