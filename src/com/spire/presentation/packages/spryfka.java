package com.spire.presentation.packages;

public abstract class spryfka {
   private static final int spr_u2020_ = 1;
   private long spr_u2026_ = 2L;
   public spryfka spr_u203C_;
   public spryfka spr_u201D_;
   private static final long spr_u2031_ = 1L;

   public boolean spr_u2590__u2446__uFEFF__u2014_/* $VF was: spr▐⑆﻿— */() {
      return (this.spr_u2026_ & 4294967295L & 1L) == 1L;
   }

   public long spr_u2543__u2447__uFEFF__u2014_/* $VF was: spr╃⑇﻿— */() {
      this.spr_u2541__u258A_/* $VF was: spr╁▊ */(1L);
      if (this.spr_u201D_ != null) {
         this.spr_u2541__u258A_/* $VF was: spr╁▊ */(this.spr_u252F__u2013_/* $VF was: spr┯– */() + this.spr_u201D_.spr_u252F__u2013_/* $VF was: spr┯– */());
      }

      if (this.spr_u203C_ != null) {
         this.spr_u2541__u258A_/* $VF was: spr╁▊ */(this.spr_u252F__u2013_/* $VF was: spr┯– */() + this.spr_u203C_.spr_u252F__u2013_/* $VF was: spr┯– */());
      }

      return this.spr_u252F__u2013_/* $VF was: spr┯– */();
   }

   public long spr_u252F__u2013_/* $VF was: spr┯– */() {
      return (this.spr_u2026_ & 4294967295L) >> 1;
   }

   public abstract void spr_u253F__u2446__uFEFF__u2014_/* $VF was: spr┿⑆﻿— */(spryfka spryfka);

   public void spr_u215A__u2446__uFEFF__u2014_/* $VF was: spr⅚⑆﻿— */(boolean i) {
      this.spr_u2026_ = i ? this.spr_u2026_ & 4294967295L | 1L : this.spr_u2026_ & 4294967295L & -2L;
   }

   public void spr_u2541__u258A_/* $VF was: spr╁▊ */(long i) {
      this.spr_u2026_ = i << 1 & 4294967295L | this.spr_u2026_ & 4294967295L & 1L;
   }
}
