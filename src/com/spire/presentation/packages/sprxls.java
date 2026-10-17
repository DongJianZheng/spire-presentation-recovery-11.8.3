package com.spire.presentation.packages;

public final class sprxls implements sproq<sprfcs> {
   private boolean spr_u2026_;
   private sprpis spr_u203C_;
   private boolean spr_u201D_;
   private sprwvn spr_u2031_;

   public void spr_u25A4__u2546_/* $VF was: spr▤╆ */(int i, sprfcs sprfcs) {
      this.spr_u2031_.set(i, sprfcs);
   }

   public sprxls(sprpis sprpis) {
      this(sprpis, true);
   }

   public boolean spr_u250E__u250F_/* $VF was: spr┎┏ */() {
      return this.spr_u2026_;
   }

   public sprbbs spr_u2122__u2013_/* $VF was: spr™– */() {
      if (this.spr_u2031_.size() == 0) {
         return new sprbbs();
      }

      double d0 = Double.MAX_VALUE;
      double d1 = -Double.MAX_VALUE;
      double d2 = Double.MAX_VALUE;
      double d3 = -Double.MAX_VALUE;
      int i = this.spr_u2031_.size();

      int a;
      for (int k = a = 0; k < i; k = ++a) {
         sprfcs ax;
         if ((ax = (sprfcs)this.spr_u2031_.get(a)).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < d0) {
            d0 = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         }

         if (ax.spr_u3181_() < d2) {
            d2 = ax.spr_u3181_();
         }

         if (ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > d1) {
            d1 = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         }

         if (ax.spr_u3181_() > d3) {
            d3 = ax.spr_u3181_();
         }
      }

      return new sprbbs(d0, d2, d1, d3);
   }

   public void spr_u2153__u2547_/* $VF was: spr⅓╇ */(sprfcs sprfcs) {
      this.spr_u2031_.add(sprfcs);
   }

   public int spr_uFEFF__u2014__u2557_/* $VF was: spr﻿—╗ */() {
      return this.spr_u2031_.size();
   }

   public sprpis spr_u21C7__u00AC_/* $VF was: spr⇇¬ */() {
      return this.spr_u203C_;
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u201D_ = true;
      this.spr_u2031_.spr_u00A7__u250D_/* $VF was: spr§┍ */();
   }

   public boolean spr_u21C6__u2509_/* $VF was: spr⇆┉ */() {
      return this.spr_u201D_;
   }

   public sprxls(sprpis sprpis, boolean i) {
      this.spr_u203C_ = sprpis;
      this.spr_u2031_ = new sprwvn();
      this.spr_u201D_ = false;
      this.spr_u2026_ = (boolean)i;
   }

   public sprfcs spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprfcs)this.spr_u2031_.get(i);
   }

   @Override
   public sprtca<sprfcs> iterator() {
      return null;
   }
}
