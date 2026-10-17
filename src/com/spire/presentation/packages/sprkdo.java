package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprkdo {
   public int spr_u00B6_;
   public static sprkdo spr_u201C_ = new sprkdo(sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z0"), 1, 4);
   private int spr_u2018_;
   private static int spr_u2020_ = 0;
   private static sprdz spr_u2026_ = new sprvrx();
   public static sprkdo spr_u203C_ = new sprkdo(sprtma.spr_u2156__u201C_/* $VF was: spr⅖“ */("{k"), 0, 1);
   private String spr_u201D_;
   private int spr_u2031_;

   static {
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u203C_);
      spr_u2026_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spr_u201C_);
   }

   @sprtea
   public sprkdo(String s, int i, int j) {
      this.spr_u2018_ = j;
      this.spr_u201D_ = s;
      this.spr_u2031_ = spr_u2020_++;
      this.spr_u00B6_ = i;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2018_;
   }

   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return this.spr_u201D_;
   }

   public static sprdz spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u2026_;
   }

   public static sprkdo spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u2026_.iterator();

      while (iterator.hasNext()) {
         sprkdo sprkdo;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprkdo = (sprkdo)iterator.next()).spr_u201D_, s)) {
            return sprkdo;
         }
      }

      throw new IllegalArgumentException(s);
   }
}
