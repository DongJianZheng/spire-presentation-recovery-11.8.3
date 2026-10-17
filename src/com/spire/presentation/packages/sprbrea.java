package com.spire.presentation.packages;

public class sprbrea extends sprmyea {
   public sprbrea(byte i, byte j, byte k, byte l) {
      super((byte)i, (byte)j, (byte)k, (byte)l);
   }

   @Override
   public void spr_u2531__u00AE__uFEFF__u2014_/* $VF was: spr┱®﻿— */() {
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u2018_ = aint;
      this.spr_u2018_[0] = 0;
      this.spr_u2018_[1] = (this.spr_u201D_ & 255) * (this.spr_u2020_ & 255) * (this.spr_u2020_ & 255) * (this.spr_u2020_ & 255);
      this.spr_u2018_[2] = (this.spr_u201D_ & 255) * (this.spr_u2020_ & 255) * (this.spr_u2020_ & 255);
      this.spr_u2018_[3] = this.spr_u2018_[2] + this.spr_u2018_[1];
      this.spr_u2018_[4] = (this.spr_u201D_ & 255) * (this.spr_u2020_ & 255);
      this.spr_u2018_[5] = this.spr_u2018_[4] + this.spr_u2018_[1];
      this.spr_u2018_[6] = this.spr_u2018_[4] + this.spr_u2018_[2];
      this.spr_u2018_[7] = this.spr_u2018_[4] + this.spr_u2018_[3];
      this.spr_u2018_[8] = this.spr_u201D_ & 255;
      this.spr_u2018_[9] = this.spr_u2018_[8] + this.spr_u2018_[1];
      this.spr_u2018_[10] = this.spr_u2018_[8] + this.spr_u2018_[2];
      this.spr_u2018_[11] = this.spr_u2018_[8] + this.spr_u2018_[3];
      this.spr_u2018_[12] = this.spr_u2018_[8] + this.spr_u2018_[4];
      this.spr_u2018_[13] = this.spr_u2018_[8] + this.spr_u2018_[5];
      this.spr_u2018_[14] = this.spr_u2018_[8] + this.spr_u2018_[6];
      this.spr_u2018_[15] = this.spr_u2018_[8] + this.spr_u2018_[7];
   }

   @Override
   public void spr_u2120__u00A9__uFEFF__u2014_/* $VF was: spr℠©﻿— */(float[] afloat) {
      byte b0 = (byte)((this.spr_u2020_ & 255) - 1);
      byte b1 = (byte)((this.spr_u2020_ & 255) - 1);
      byte b2 = (byte)((this.spr_u2020_ & 255) - 1);
      byte b3 = (byte)((this.spr_u2020_ & 255) - 1);
      float f = afloat[0] * (b0 & 0xFF);
      float f1 = afloat[1] * (b1 & 0xFF);
      float f2 = afloat[2] * (b2 & 0xFF);
      float f3 = afloat[3] * (b3 & 0xFF);
      int i = (int)f;
      int j = (int)f1;
      int k = (int)f2;
      int l = (int)f3;
      float f4 = f - i;
      float f5 = f1 - j;
      float f6 = f2 - k;
      float f7 = f3 - l;
      int[] aint4 = new int[1];
      boolean flag = true;
      aint4[0] = i;
      int[] aint = aint4;
      float[] afloat6 = new float[1];
      flag = true;
      afloat6[0] = f4;
      float[] afloat1 = afloat6;
      spr_u2544__u00A9__uFEFF__u2014_/* $VF was: spr╄©﻿— */(b0, aint, afloat1);
      i = aint[0];
      f4 = afloat1[0];
      aint4 = new int[1];
      flag = true;
      aint4[0] = j;
      int[] aint1 = aint4;
      float[] afloat7 = new float[1];
      flag = true;
      afloat7[0] = f5;
      float[] afloat2 = afloat7;
      spr_u2544__u00A9__uFEFF__u2014_/* $VF was: spr╄©﻿— */(b1, aint1, afloat2);
      j = aint1[0];
      f5 = afloat2[0];
      aint4 = new int[1];
      flag = true;
      aint4[0] = k;
      int[] aint2 = aint4;
      float[] afloat8 = new float[1];
      flag = true;
      afloat8[0] = f6;
      float[] afloat3 = afloat8;
      spr_u2544__u00A9__uFEFF__u2014_/* $VF was: spr╄©﻿— */(b2, aint2, afloat3);
      k = aint2[0];
      f6 = afloat3[0];
      aint4 = new int[1];
      flag = true;
      aint4[0] = l;
      int[] aint3 = aint4;
      float[] afloat9 = new float[1];
      flag = true;
      afloat9[0] = f7;
      float[] afloat4 = afloat9;
      spr_u2544__u00A9__uFEFF__u2014_/* $VF was: spr╄©﻿— */(b3, aint3, afloat4);
      l = aint3[0];
      f7 = afloat4[0];
      float f8 = 1.0F - f7;
      float f9 = 1.0F - f6;
      float f10 = 1.0F - f5;
      float f11 = 1.0F - f4;
      int i1 = i * this.spr_u2018_[1] + j * this.spr_u2018_[2] + k * this.spr_u2018_[4] + l * this.spr_u2018_[8];
      float[] afloat10 = new float[16];
      flag = true;
      float[] afloat5 = afloat10;
      int l1 = 0;
      afloat5[0] = f8 * f9 * f10 * f11;
      afloat5[1] = f8 * f9 * f10 * f4;
      afloat5[2] = f8 * f9 * f5 * f11;
      afloat5[3] = f8 * f9 * f5 * f4;
      afloat5[4] = f8 * f6 * f10 * f11;
      afloat5[5] = f8 * f6 * f10 * f4;
      afloat5[6] = f8 * f6 * f5 * f11;
      afloat5[7] = f8 * f6 * f5 * f4;
      afloat5[8] = f7 * f9 * f10 * f11;
      afloat5[9] = f7 * f9 * f10 * f4;
      afloat5[10] = f7 * f9 * f5 * f11;
      afloat5[11] = f7 * f9 * f5 * f4;
      afloat5[12] = f7 * f6 * f10 * f11;
      afloat5[13] = f7 * f6 * f10 * f4;
      afloat5[14] = f7 * f6 * f5 * f11;
      afloat5[15] = f7 * f6 * f5 * f4;

      for (int j1 = 0; l1 < (this.spr_u201D_ & 255); l1 = j1) {
         float f12 = 0.0F;

         int k1;
         for (int i2 = k1 = 0; i2 < 16; i2 = k1) {
            float f15 = this.spr_u2031_[i1 + this.spr_u2018_[k1] + j1];
            float f13 = afloat5[k1];
            k1++;
            f12 += f15 * f13;
         }

         int j2 = j1;
         float f14 = sprzeea.spr_u2547__u00AE__uFEFF__u2014_/* $VF was: spr╇®﻿— */(f12);
         j1++;
         afloat[j2] = f14;
      }
   }
}
