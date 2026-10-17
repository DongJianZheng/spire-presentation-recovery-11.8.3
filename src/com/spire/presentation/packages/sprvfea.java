package com.spire.presentation.packages;

import java.io.IOException;
import javax.imageio.stream.ImageInputStream;

public final class sprvfea {
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   public ImageInputStream spr_u201D_;
   private long spr_u2031_;

   public int spr_u232E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌮﻿—﻿— */(int i) throws IOException {
      int j = 0;
      int k = i;

      while (true) {
         i--;
         if (k <= 0) {
            return j;
         }

         j = (j << 1) + this.spr_u2514__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr└﻿—﻿— */(128);
         k = i;
      }
   }

   public int spr_u2247__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr≇﻿—﻿— */(int[] aint, int[] aint1, int i) throws IOException {
      int j = i * 2;
      int[] aint2 = aint;

      while ((j = aint2[j + this.spr_u2514__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr└﻿—﻿— */(aint1[j >> 1])]) > 0) {
         aint2 = aint;
      }

      return -j;
   }

   public int spr_u2514__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr└﻿—﻿— */(int i) throws IOException {
      byte b0 = 0;
      int l = this.spr_u2026_;
      int i1 = this.spr_u203C_;
      int j;
      int k = (j = 1 + ((l - 1) * i >> 8)) << 8;
      l = j;
      if (i1 >= k) {
         l = this.spr_u2026_ - j;
         i1 -= k;
         b0 = 1;
      }

      int j1 = this.spr_u2020_;
      int k1 = sprbkea.spr_u233B_[l];
      l <<= k1;
      i1 <<= k1;
      if ((j1 = j1 - k1) <= 0) {
         i1 |= this.spr_u201D_.readUnsignedByte() << -j1;
         j1 += 8;
         this.spr_u2031_++;
      }

      this.spr_u2020_ = j1;
      this.spr_u203C_ = i1;
      this.spr_u2026_ = l;
      return b0;
   }

   public int spr_u2018__u2517_/* $VF was: spr‘┗ */() throws IOException {
      return this.spr_u2514__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr└﻿—﻿— */(128);
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u000bIH")).append(this.spr_u203C_).toString();
   }

   public sprvfea(ImageInputStream imageinputstream, long i) throws IOException {
      this.spr_u201D_ = imageinputstream;
      this.spr_u2031_ = i;
      this.spr_u2511__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┑﻿—﻿— */();
   }

   public void spr_u252E__u2120_/* $VF was: spr┮℠ */() throws IOException {
      this.spr_u201D_.seek(this.spr_u2031_);
   }

   private void spr_u2511__uFEFF__u2014__uFEFF__u2014_() throws java.io.IOException {
      this.spr_u203C_ = 0;
      javax.imageio.stream.ImageInputStream recoveredValue1 = this.spr_u201D_;
      long recoveredValue2 = this.spr_u2031_;
      ((javax.imageio.stream.ImageInputStream)(recoveredValue1)).seek((long)(recoveredValue2));
      javax.imageio.stream.ImageInputStream recoveredValue4 = this.spr_u201D_;
      int recoveredValue5 = ((javax.imageio.stream.ImageInputStream)(recoveredValue4)).readUnsignedByte();
      int recoveredValue6 = (recoveredValue5 << 8);
      this.spr_u203C_ = recoveredValue6;
      long recoveredValue8 = this.spr_u2031_;
      long recoveredValue9 = (recoveredValue8 + 1L);
      this.spr_u2031_ = recoveredValue9;
      this.spr_u2026_ = 255;
      this.spr_u2020_ = 0;
      return;
   }
}
