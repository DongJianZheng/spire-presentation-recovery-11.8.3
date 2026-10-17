package com.spire.presentation.packages;

import java.awt.Color;

public class sprxoea {
   public int[] spr_u2020_;
   public final int[] spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   private final int[] spr_u2031_;

   public int spr_u222B__u2122__uFEFF__u2014_/* $VF was: spr∫™﻿— */() {
      return this.spr_u201D_;
   }

   public int spr_u2154__u00AE__uFEFF__u2014_/* $VF was: spr⅔®﻿— */() {
      return this.spr_u2031_[this.spr_u201D_];
   }

   public sprxoea(int i, boolean j) {
      sprxoea sprxoea;
      if (j) {
         sprxoea = this;
         int[] aint4 = new int[2];
         boolean flag4 = true;
         aint4[0] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(Color.WHITE);
         aint4[1] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(Color.BLACK);
         this.spr_u2026_ = aint4;
         int[] aint3 = new int[2];
         boolean flag = true;
         aint3[0] = 25500;
         aint3[1] = 0;
         this.spr_u2031_ = aint3;
      } else {
         sprxoea = this;
         int[] aint1 = new int[2];
         boolean flag2 = true;
         aint1[0] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(Color.BLACK);
         aint1[1] = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(Color.WHITE);
         this.spr_u2026_ = aint1;
         int[] aint = new int[2];
         boolean flag1 = true;
         aint[0] = 0;
         aint[1] = 25500;
         this.spr_u2031_ = aint;
      }

      int[] aint2 = new int[i + 1];
      boolean flag3 = true;
      sprxoea.spr_u2020_ = aint2;
   }

   public int[] spr_u322E__u20DE__u00AE__uFEFF__u2014_/* $VF was: spr㈮⃞®﻿— */() {
      return this.spr_u2020_;
   }

   public void spr_u2520__u2122__uFEFF__u2014_/* $VF was: spr┠™﻿— */() {
      this.spr_u203C_++;
      this.spr_u201D_++;
      if (this.spr_u201D_ == 2) {
         this.spr_u201D_ = 0;
      }
   }

   public int spr_u25A9__u2122__uFEFF__u2014_/* $VF was: spr▩™﻿— */() {
      int i;
      if ((i = this.spr_u201D_ + 1) > 1) {
         i = 0;
      }

      return i;
   }

   public void spr_u322F__u20E0__u2122__uFEFF__u2014_/* $VF was: spr㈯⃠™﻿— */() {
      this.spr_u201D_ = 0;
   }
}
