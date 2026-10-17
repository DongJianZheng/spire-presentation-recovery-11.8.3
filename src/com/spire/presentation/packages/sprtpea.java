package com.spire.presentation.packages;

public class sprtpea extends sproqea {
   private byte spr_u2026_;
   private byte spr_u203C_;
   private byte spr_u201D_;
   private byte spr_u2031_;

   @Override
   public void spr_u2556__u00B6__uFEFF__u2014_/* $VF was: spr╖¶﻿— */() {
      this.spr_u201D_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2026_ = 0;
      this.spr_u2031_ = 0;
   }

   @Override
   public void spr_u25A0__u00A7__uFEFF__u2014_/* $VF was: spr■§﻿— */(byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         this.spr_u201D_ = (byte)((abyte[i + 3] & 255) + (this.spr_u201D_ & 255));
         this.spr_u203C_ = (byte)((abyte[i] & 255) + (this.spr_u203C_ & 255));
         this.spr_u2026_ = (byte)((abyte[i + 1] & 255) + (this.spr_u2026_ & 255));
         this.spr_u2031_ = (byte)((abyte[i + 2] & 255) + (this.spr_u2031_ & 255));
         l++;
         i += this.spr_u2031_;
      }
   }

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int l1 = l = 0; l1 < k; l1 = l) {
         this.spr_u201D_ = (byte)((abyte[i + 3] & 255) + (this.spr_u201D_ & 255));
         this.spr_u203C_ = (byte)((abyte[i] & 255) + (this.spr_u203C_ & 255));
         this.spr_u2026_ = (byte)((abyte[i + 1] & 255) + (this.spr_u2026_ & 255));
         this.spr_u2031_ = (byte)((abyte[i + 2] & 255) + (this.spr_u2031_ & 255));
         double d0 = 0.0;
         if (this.spr_u201D_ != 0) {
            d0 = 255.0 / (this.spr_u201D_ & 0xFF);
         }

         int i1 = (int)((this.spr_u203C_ & 0xFF) * d0 + 0.5);
         int j1 = (int)((this.spr_u2026_ & 0xFF) * d0 + 0.5);
         int k1 = (int)((this.spr_u2031_ & 0xFF) * d0 + 0.5);
         if (i1 > 255) {
            i1 = 255;
         }

         if (j1 > 255) {
            j1 = 255;
         }

         if (k1 > 255) {
            k1 = 255;
         }

         aint[aint1[0]++] = (this.spr_u201D_ & 255) << 24 | i1 << 16 | j1 << 8 | k1;
         l++;
         i += this.spr_u2031_;
      }
   }

   public sprtpea(int i, int j, int k, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }
}
