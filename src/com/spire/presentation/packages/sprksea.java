package com.spire.presentation.packages;

public class sprksea extends sprloea {
   private byte spr_u203C_;
   private final byte spr_u201D_;
   private final int[] spr_u2031_;

   @Override
   public void spr_u2556__u00B6__uFEFF__u2014_/* $VF was: spr╖¶﻿— */() {
      this.spr_u203C_ = 0;
   }

   @Override
   public void spr_u25A0__u00A7__uFEFF__u2014_/* $VF was: spr■§﻿— */(byte[] abyte, int i, int j, int k) {
      int l = this.spr_u250F__u00A7__uFEFF__u2014_/* $VF was: spr┏§﻿— */();
      int l1 = k;

      while (l1 > 0) {
         int i1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(k, (8 - j) / l);
         byte b0 = abyte[i];

         int j1;
         for (int k1 = j1 = 1; k1 <= i1; k1 = j1) {
            byte b1 = (byte)((b0 & 255) >> 8 - j - j1 * l & this.spr_u201D_ & 0xFF);
            this.spr_u203C_ = (byte)((this.spr_u203C_ & 255) + (b1 & 255));
            j1++;
            this.spr_u203C_ = (byte)(this.spr_u203C_ & this.spr_u201D_);
         }

         if ((j += i1 * l) == 8) {
            i++;
            j = 0;
         }

         l1 = k -= i1;
      }
   }

   public sprksea(int i, int j, int k, int[] aint, sprcrfa sprcrfa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u201D_ = (byte)((1 << i) - 1);
      this.spr_u2031_ = aint;
   }

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l = this.spr_u250F__u00A7__uFEFF__u2014_/* $VF was: spr┏§﻿— */();
      int l1 = k;

      while (l1 > 0) {
         int i1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(k, (8 - j) / l);
         byte b0 = abyte[i];

         int j1;
         for (int k1 = j1 = 1; k1 <= i1; k1 = j1) {
            byte b1 = (byte)((b0 & 255) >> 8 - j - j1 * l & this.spr_u201D_ & 0xFF);
            this.spr_u203C_ = (byte)((this.spr_u203C_ & 255) + (b1 & 255));
            this.spr_u203C_ = (byte)(this.spr_u203C_ & this.spr_u201D_);
            int object = aint1[0]++;
            int i2 = this.spr_u2031_[this.spr_u203C_ & 0xFF];
            j1++;
            aint[object] = i2;
         }

         if ((j += i1 * l) == 8) {
            i++;
            j = 0;
         }

         l1 = k -= i1;
      }
   }
}
