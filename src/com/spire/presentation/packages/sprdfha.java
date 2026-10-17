package com.spire.presentation.packages;

public class sprdfha extends sprxgha {
   public final sprzoha spr_u2031_;

   public sprdfha(sprzoha sprzoha, boolean i) {
      super((boolean)i, 1);
      this.spr_u2031_ = sprzoha;
   }

   public boolean spr_u253A__u21C7__uFEFF__u2014_/* $VF was: spr┺⇇﻿— */() {
      synchronized (this.spr_u00B6_) {
         super.spr_u2031_ = true;
         this.spr_u00B6_.notifyAll();
         this.spr_u00AE__u21C6__uFEFF__u2014_/* $VF was: spr®⇆﻿— */().countDown();
         return true;
      }
   }

   @Override
   public boolean spr_u2247__u21C7__uFEFF__u2014_/* $VF was: spr≇⇇﻿— */() {
      synchronized (this.spr_u00B6_) {
         super.spr_u2031_ = true;
         this.spr_u00B6_.notify();
         this.spr_u00AE__u21C6__uFEFF__u2014_/* $VF was: spr®⇆﻿— */().countDown();
         return true;
      }
   }
}
