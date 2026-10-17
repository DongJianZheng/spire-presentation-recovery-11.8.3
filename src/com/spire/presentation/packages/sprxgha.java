package com.spire.presentation.packages;

public class sprxgha extends sprojha {
   public boolean spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */() {
      synchronized (this.spr_u00B6_) {
         this.spr_u2031_ = true;
         this.spr_u00B6_.notifyAll();
         this.spr_u00AE__u21C6__uFEFF__u2014_/* $VF was: spr®⇆﻿— */().countDown();
         return true;
      }
   }

   public sprxgha(boolean i, int j) {
      this.spr_u2031_ = (boolean)i;
      this.spr_u2020_ = j;
   }

   public boolean spr_u2504_/* $VF was: spr┄ */() {
      synchronized (this.spr_u00B6_) {
         this.spr_u2031_ = false;
         return true;
      }
   }

   public sprxgha(boolean i, int j, String s, boolean[] aboolean) {
      this((boolean)i, j);
   }

   public sprxgha(boolean i, int j, String s) {
      this((boolean)i, j);
   }

   public static boolean spr_u252C__u21C7__uFEFF__u2014_/* $VF was: spr┬⇇﻿— */(int i) {
      if (i < 0 || i > 1) {
         throw new sprquha(sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("I@@J"));
      } else {
         return i == 1;
      }
   }
}
