package com.spire.presentation.packages;

public class sprsoy {
   private int spr_u201D_;
   private int spr_u2031_;

   public sprsoy(int i, int j) {
      this.spr_u253E__u2122_/* $VF was: spr┾™ */(i);
      this.spr_u2122__u00A7_/* $VF was: spr™§ */(j);
   }

   public long spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u3181_() << 16 & 4294967295L & 4294967295L | this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() & 65535 & 4294967295L;
   }

   public int spr_u3181_() {
      return this.spr_u2031_;
   }

   public long spr_u2109__u258B_/* $VF was: spr℉▋ */() {
      return (long)this.spr_u3181_() << 32 | this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() & 4294967295L;
   }

   public int spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u201D_;
   }

   private void spr_u2122__u00A7_(int arg0) {
      this.spr_u2031_ = arg0;
      return;
   }

   private void spr_u253E__u2122_(int arg0) {
      this.spr_u201D_ = arg0;
      return;
   }
}
