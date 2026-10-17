package com.spire.presentation.packages;

public class spryafa {
   private int spr_u2026_;
   private int spr_u203C_;
   private final sprvsea spr_u201D_;
   private static final byte[] spr_u2031_ = new byte[]{1, 3, 7, 15, 31, 63, 127, -1};

   public int spr_u253F__u2122_/* $VF was: spr┿™ */(byte[] abyte, int i, int j) {
      this.spr_u2158__u2019__uFEFF__u2014_/* $VF was: spr⅘’﻿— */();
      return this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
   }

   public int spr_u21AE__u2504_/* $VF was: spr↮┄ */(int i) {
      int j = 0;
      int k = 0;
      int i1 = i;

      while (i1 > 0) {
         if (this.spr_u2026_ < 0 || 8 <= this.spr_u2026_) {
            this.spr_u203C_ = this.spr_u201D_.spr_u2501__u00A9_/* $VF was: spr━© */();
            this.spr_u2026_ = 0;
            if (this.spr_u203C_ == -1) {
               throw new sprmdja();
            }
         }

         int l;
         if (this.spr_u2026_ + i - 8 > 0) {
            l = 8 - this.spr_u2026_;
            i1 = j;
         } else {
            l = i;
            i1 = j;
         }

         j = i1 | (this.spr_u203C_ & spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spr_u2031_[l - 1], 6)) << k;
         k += l;
         this.spr_u2026_ += l;
         if (this.spr_u2026_ < 8) {
            this.spr_u203C_ >>= l;
         }

         i1 = i -= l;
      }

      return j;
   }

   public spryafa(sprvsea sprvsea) {
      this.spr_u201D_ = sprvsea;
      this.spr_u2026_ = -1;
   }

   public void spr_u2158__u2019__uFEFF__u2014_/* $VF was: spr⅘’﻿— */() {
      this.spr_u2026_ = -1;
   }
}
