package com.spire.presentation.packages;

public class sprdfea extends sprtmea {
   private int spr_u203C_ = 0;
   private int[] spr_u201D_;
   public static final String spr_u2031_ = "PLTE";

   public sprdfea(sprndea sprndea) {
      super("PLTE", sprndea);
   }

   public void spr_u322D__u20DF__u2013__uFEFF__u2014_/* $VF was: spr㈭⃟–﻿— */(int[] aint) {
      this.spr_u201D_ = aint;
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      int i = 3 * this.spr_u203C_;
      int[] aint1 = new int[3];
      byte b0 = 1;
      int[] aint = aint1;
      sprpfea sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(i, true);
      int j = 0;
      int k = 0;

      for (int l = j; l < this.spr_u203C_; l = j) {
         this.spr_u2589__u2013__uFEFF__u2014_/* $VF was: spr▉–﻿— */(j, aint);
         sprpfea.spr_u2031_[k++] = (byte)aint[0];
         sprpfea.spr_u2031_[k++] = (byte)aint[1];
         int i1 = k++;
         b0 = (byte)aint[2];
         j++;
         sprpfea.spr_u2031_[i1] = b0;
      }

      return sprpfea;
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprdfea sprdfea = (sprdfea)sprwkea;
      this.spr_u257C__u2013__uFEFF__u2014_/* $VF was: spr╼–﻿— */(sprdfea.spr_u2582__u2013__uFEFF__u2014_/* $VF was: spr▂–﻿— */());
      System.arraycopy(sprdfea.spr_u201D_, 0, this.spr_u201D_, 0, this.spr_u203C_);
   }

   public int spr_u252A__u2013__uFEFF__u2014_/* $VF was: spr┪–﻿— */(int i) {
      return this.spr_u201D_[i];
   }

   public byte[][] spr_u2020__u250D_/* $VF was: spr†┍ */() {
      int[] aint1 = new int[3];
      byte b0 = 1;
      int[] aint = aint1;
      byte[][] abyte = new byte[3][this.spr_u203C_];
      int i = 0;
      boolean flag = false;

      for (int j = i; j < this.spr_u203C_; j = i) {
         this.spr_u2589__u2013__uFEFF__u2014_/* $VF was: spr▉–﻿— */(i, aint);
         abyte[0][i] = (byte)aint[0];
         abyte[1][i] = (byte)aint[1];
         byte[] abyte1 = abyte[2];
         int k = i;
         b0 = (byte)aint[2];
         i++;
         abyte1[k] = b0;
      }

      return abyte;
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u2026_;
   }

   public int spr_u2582__u2013__uFEFF__u2014_/* $VF was: spr▂–﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u2583__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▃﻿—﻿— */(int i, int[] aint, int j) {
      int k = this.spr_u201D_[i];
      aint[j + 0] = (k & 0xFF0000) >> 16;
      aint[j + 1] = (k & 0xFF00) >> 8;
      aint[j + 2] = k & 0xFF;
   }

   public int spr_u2579__u2013__uFEFF__u2014_/* $VF was: spr╹–﻿— */() {
      if (this.spr_u203C_ <= 2) {
         return 1;
      } else if (this.spr_u203C_ <= 4) {
         return 2;
      } else {
         return this.spr_u203C_ <= 16 ? 4 : 8;
      }
   }

   public void spr_u2592__u2013__uFEFF__u2014_/* $VF was: spr▒–﻿— */(int i, int j, int k, int l) {
      this.spr_u201D_[i] = j << 16 | k << 8 | l;
   }

   public void spr_u2589__u2013__uFEFF__u2014_/* $VF was: spr▉–﻿— */(int i, int[] aint) {
      this.spr_u2583__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▃﻿—﻿— */(i, aint, 0);
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      this.spr_u257C__u2013__uFEFF__u2014_/* $VF was: spr╼–﻿— */(sprpfea.spr_u203C_ / 3);
      int i = 0;
      int j = 0;

      for (int k = i; k < this.spr_u203C_; k = i) {
         int l = i;
         int i1 = sprpfea.spr_u2031_[j] & 255;
         int j1 = sprpfea.spr_u2031_[++j] & 255;
         int k1 = sprpfea.spr_u2031_[++j];
         i++;
         k1 &= 255;
         j++;
         this.spr_u2592__u2013__uFEFF__u2014_/* $VF was: spr▒–﻿— */(l, i1, j1, k1);
      }
   }

   public void spr_u257C__u2013__uFEFF__u2014_/* $VF was: spr╼–﻿— */(int i) {
      this.spr_u203C_ = i;
      if (this.spr_u203C_ >= 1 && this.spr_u203C_ <= 256) {
         if (this.spr_u201D_ == null || this.spr_u201D_.length != this.spr_u203C_) {
            int[] aint = new int[this.spr_u203C_];
            boolean flag = true;
            this.spr_u201D_ = aint;
         }
      } else {
         throw new sprseea(
            new StringBuilder().insert(0, sprmcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("IuVzLrD;PzLwEoT~\u00006\u0000uEuTiI~S&")).append(this.spr_u203C_).toString()
         );
      }
   }

   public boolean equals(java.lang.Object arg0) {
      boolean recoveredValue0 = super.equals((java.lang.Object)(arg0));
      return recoveredValue0;
   }

   public int hashCode() {
      int recoveredValue0 = super.hashCode();
      return (int)(recoveredValue0);
   }

}
