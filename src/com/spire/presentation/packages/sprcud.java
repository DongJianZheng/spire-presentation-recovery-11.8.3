package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Set;

public class sprcud implements sprrj {
   private int spr_u2026_;
   private Set spr_u203C_ = new HashSet();
   private Set spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u2542__u21A0_/* $VF was: spr╂↠ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public sprcud(Set set) {
      this.spr_u201D_ = set;
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
   }

   public void spr_u246B__u21A0_/* $VF was: spr⑫↠ */(sprtzd sprtzd) {
      this.spr_u203C_.add(sprtzd);
   }

   public Set spr_u2526__u21A0_/* $VF was: spr┦↠ */() {
      HashSet hashset = new HashSet(this.spr_u201D_);
      hashset.removeAll(this.spr_u203C_);
      return hashset;
   }

   public boolean spr_u2102__u21A1_/* $VF was: sprℂ↡ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return null;
   }
}
