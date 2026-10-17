package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class spruln {
   private sprvrx spr_u201D_ = null;
   @sprtea
   public sprywq spr_u2031_;

   @sprtea
   public void spr_u246B__u2506_/* $VF was: spr⑫┆ */(sprbin sprbin) {
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2527__u00AC_/* $VF was: spr┧¬ */(sprbin);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.size();
   }

   public sprbin spr_u2534_/* $VF was: spr┴ */(int i) {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i), sprbin.class);
   }

   @sprtea
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      spruln spruln = this;

      while (spruln.spr_u2546__u2506_/* $VF was: spr╆┆ */().size() > 0) {
         spruln = this;
         this.spr_u246B__u2506_/* $VF was: spr⑫┆ */(this.spr_u2534_/* $VF was: spr┴ */(this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size() - 1));
      }
   }

   @sprtea
   public spruln() {
      this.spr_u201D_ = new sprvrx();
   }

   @sprtea
   public void spr_u201C__u2506_/* $VF was: spr“┆ */(sprbin sprbin) {
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprbin);
      sprbin.spr_u2509__u2507_/* $VF was: spr┉┇ */(this);
   }

   public sprbin spr_u257D__u2506_/* $VF was: spr╽┆ */(String s) {
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         sprbin sprbin;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprbin = (sprbin)iterator.next()).spr_u2022__u2506_/* $VF was: spr•┆ */(), s)) {
            return sprbin;
         }
      }

      return null;
   }

   @sprtea
   public sprdz spr_u2546__u2506_/* $VF was: spr╆┆ */() {
      return this.spr_u201D_;
   }
}
