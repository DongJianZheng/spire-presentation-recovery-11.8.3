package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Set;

public class sprxwl implements sprhx {
   private boolean spr_u2026_;
   private int spr_u203C_;
   private Set spr_u201D_;
   private Set spr_u2031_ = new HashSet();

   public boolean spr_u2102__u21A1_/* $VF was: sprℂ↡ */() {
      return this.spr_u2026_;
   }

   public Set spr_u2526__u21A0_/* $VF was: spr┦↠ */() {
      HashSet hashset = new HashSet(this.spr_u201D_);
      hashset.removeAll(this.spr_u2031_);
      return hashset;
   }

   public void spr_u21C6__u2500_/* $VF was: spr⇆─ */(sprlem sprlem) {
      this.spr_u2031_.add(sprlem);
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return null;
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
   }

   public void spr_u2542__u21A0_/* $VF was: spr╂↠ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public sprxwl(Set set) {
      this.spr_u201D_ = set;
   }
}
