package com.spire.presentation.packages;

public class sprusy extends sprrys {
   public static final int spr_u201D_ = 5000;

   public void spr_u252D__u2587_/* $VF was: spr┭▇ */(String s) {
      sprqpy a = this.spr_u258D__u2587_/* $VF was: spr▍▇ */(s);
      this.spr_u2031_.remove(a);
   }

   public sprets spr_u2121__u2587_/* $VF was: spr℡▇ */() {
      sprqpy a;
      return (a = this.spr_u258D__u2587_/* $VF was: spr▍▇ */(sprrmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u000e\u0001\u0001\u000e\u0005oa"))) == null
         ? null
         : a.spr_u2530__u258F_/* $VF was: spr┰▏ */();
   }

   public sprqpy spr_u258D__u2587_/* $VF was: spr▍▇ */(String s) {
      int i = 0;

      for (sprusy sprusy = this; sprusy.spr_u2031_ != null && i < this.spr_u2031_.size(); sprusy = this) {
         sprqpy a;
         if (((sprtwr)this.spr_u2031_.get(i)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 5002
            && (a = (sprqpy)this.spr_u2031_.get(i)).spr_u2031_.size() > 0
            && ((sprtwr)a.spr_u2031_.get(0)).spr_u2339__u2543_/* $VF was: spr⌹╃ */() == 4026
            && ((sprxez)a.spr_u2031_.get(0)).spr_u2327_/* $VF was: spr⌧ */().equals(s)) {
            return (sprqpy)this.spr_u2031_.get(i);
         }

         i++;
      }

      return null;
   }

   public sprusy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u2527__u258F_/* $VF was: spr┧▏ */(sprqpy sprqpy) {
      sprxez a;
      if ((a = (sprxez)sprqpy.spr_u232D__u2556_/* $VF was: spr⌭╖ */(4026)) != null) {
         this.spr_u252D__u2587_/* $VF was: spr┭▇ */(a.spr_u2327_/* $VF was: spr⌧ */());
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprqpy);
      }
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 5000;
   }

   public sprusy() {
      this.spr_u2026_ = 5000;
   }
}
