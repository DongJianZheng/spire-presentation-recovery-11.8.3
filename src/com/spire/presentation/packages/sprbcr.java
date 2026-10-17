package com.spire.presentation.packages;

public class sprbcr implements sproq {
   private spralq spr_u201D_ = new spralq();
   private boolean spr_u2031_;

   public void spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      this.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, s);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_.clear();
   }

   public void spr_u2122__u2539_/* $VF was: spr™┹ */() {
      this.spr_u2031_ = false;
   }

   public void spr_u21C7__u2538_/* $VF was: spr⇇┸ */() {
      this.spr_u2031_ = true;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.keySet().size();
   }

   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return this.spr_u2031_;
   }

   public void spr_u252A__u00A9_/* $VF was: spr┪© */(String s) {
      this.spr_u201D_.remove(s);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u201D_.spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator();
   }

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      return this.spr_u201D_.containsKey(s);
   }
}
