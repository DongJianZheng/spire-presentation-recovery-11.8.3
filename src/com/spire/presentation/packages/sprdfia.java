package com.spire.presentation.packages;

public class sprdfia {
   private String spr_u201D_;
   private int spr_u2031_;

   public sprdfia(String s, int i) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = s;
   }

   public boolean spr_u215A__u21C6__uFEFF__u2014_/* $VF was: spr⅚⇆﻿— */(String s) {
      if (this.spr_u2031_ != 1) {
         return this.spr_u2031_ == 2 ? sprraia.spr_uFE34__u222B__uFEFF__u2014_/* $VF was: spr︴∫﻿— */(this.spr_u201D_, s, (short)3) : true;
      } else {
         return this.spr_u201D_ == null && s != null || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201D_, s);
      }
   }
}
