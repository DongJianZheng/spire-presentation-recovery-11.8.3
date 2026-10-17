package com.spire.presentation.packages;

public class sprnaka {
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public long spr_u233A__u244A__uFEFF__u2014_/* $VF was: spr⌺⑊﻿— */() {
      return this.spr_u2535__u2449__uFEFF__u2014_/* $VF was: spr┵⑉﻿— */() + this.spr_u2500__u2449__uFEFF__u2014_/* $VF was: spr─⑉﻿— */() + this.spr_u2582__u2449__uFEFF__u2014_/* $VF was: spr▂⑉﻿— */();
   }

   public sprkwja spr_u252F__u2449__uFEFF__u2014_/* $VF was: spr┯⑉﻿— */() {
      if (this.spr_u2582__u2449__uFEFF__u2014_/* $VF was: spr▂⑉﻿— */() > 0) {
         return sprkwja.spr_u2018_;
      } else if (this.spr_u2535__u2449__uFEFF__u2014_/* $VF was: spr┵⑉﻿— */() == 1 && this.spr_u2500__u2449__uFEFF__u2014_/* $VF was: spr─⑉﻿— */() == 1) {
         return sprkwja.spr_u2026_;
      } else if (this.spr_u2535__u2449__uFEFF__u2014_/* $VF was: spr┵⑉﻿— */() >= 1
         && this.spr_u2535__u2449__uFEFF__u2014_/* $VF was: spr┵⑉﻿— */() <= 9
         && this.spr_u2500__u2449__uFEFF__u2014_/* $VF was: spr─⑉﻿— */() == Integer.MAX_VALUE) {
         return sprkwja.spr_u00B6_;
      } else if (this.spr_u2535__u2449__uFEFF__u2014_/* $VF was: spr┵⑉﻿— */() == 10 && this.spr_u2500__u2449__uFEFF__u2014_/* $VF was: spr─⑉﻿— */() == 10) {
         return sprkwja.spr_u2031_;
      } else {
         return (this.spr_u2535__u2449__uFEFF__u2014_/* $VF was: spr┵⑉﻿— */() == 10 || this.spr_u2535__u2449__uFEFF__u2014_/* $VF was: spr┵⑉﻿— */() == 50)
               && this.spr_u2500__u2449__uFEFF__u2014_/* $VF was: spr─⑉﻿— */() == Integer.MAX_VALUE
            ? sprkwja.spr_u2019_
            : sprkwja.spr_u2026_;
      }
   }

   public int spr_u2500__u2449__uFEFF__u2014_/* $VF was: spr─⑉﻿— */() {
      return this.spr_u203C_;
   }

   public int spr_u2582__u2449__uFEFF__u2014_/* $VF was: spr▂⑉﻿— */() {
      return this.spr_u2535__u2449__uFEFF__u2014_/* $VF was: spr┵⑉﻿— */() + this.spr_u2500__u2449__uFEFF__u2014_/* $VF was: spr─⑉﻿— */() > 0 ? 0 : this.spr_u201D_;
   }

   public void spr_u2446__u244A__uFEFF__u2014_/* $VF was: spr⑆⑊﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   public void spr_u25A7__u2449__uFEFF__u2014_/* $VF was: spr▧⑉﻿— */(int i) {
      this.spr_u203C_ = i;
   }

   public int spr_u2535__u2449__uFEFF__u2014_/* $VF was: spr┵⑉﻿— */() {
      return this.spr_u2031_;
   }

   public Boolean spr_u2532__u2449__uFEFF__u2014_/* $VF was: spr┲⑉﻿— */() {
      sprkwja sprkwja;
      return (sprkwja = this.spr_u252F__u2449__uFEFF__u2014_/* $VF was: spr┯⑉﻿— */()) == sprkwja.spr_u00B6_
         || sprkwja == sprkwja.spr_u2019_
         || this.spr_u2500__u2449__uFEFF__u2014_/* $VF was: spr─⑉﻿— */() == Integer.MAX_VALUE;
   }

   public void spr_u2550__u2449__uFEFF__u2014_/* $VF was: spr═⑉﻿— */(int i) {
      this.spr_u201D_ = i;
   }
}
