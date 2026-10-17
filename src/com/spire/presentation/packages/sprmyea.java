package com.spire.presentation.packages;

public class sprmyea {
   public byte spr_u201C_;
   public int[] spr_u2018_;
   public byte spr_u2020_;
   public byte spr_u2026_;
   public byte[] spr_u203C_ = null;
   public byte spr_u201D_;
   public float[] spr_u2031_;

   public sprmyea(byte i, byte j, byte k, byte l) {
      this.spr_u201C_ = (byte)i;
      this.spr_u201D_ = (byte)j;
      this.spr_u2020_ = (byte)k;
      this.spr_u2026_ = (byte)l;
      this.spr_u2031_ = null;
      this.spr_u2018_ = null;
   }

   public void spr_u2555__u00A9__uFEFF__u2014_/* $VF was: spr╕©﻿— */(sprywea sprywea) {
      byte[] abyte = sprywea.spr_u2046__u2514_/* $VF was: spr⁆└ */(16);
      this.spr_u2026_ = sprywea.spr_u2541__u00A9__uFEFF__u2014_/* $VF was: spr╁©﻿— */();
      this.spr_u203C_ = sprywea.spr_u2046__u2514_/* $VF was: spr⁆└ */(3);
      this.spr_u2020_ = abyte[0];
      this.spr_u2511__u00AE__uFEFF__u2014_/* $VF was: spr┑®﻿— */(sprywea);
   }

   public static sprmyea spr_u2501__u00AE__uFEFF__u2014_/* $VF was: spr━®﻿— */(byte i, byte j, byte k, byte l) {
      return spritea.spr_u2512__u00AE__uFEFF__u2014_/* $VF was: spr┒®﻿— */((byte)i, (byte)j, (byte)k, (byte)l);
   }

   public void spr_u2531__u00AE__uFEFF__u2014_/* $VF was: spr┱®﻿— */() {
      int[] aint = new int[8];
      boolean flag = true;
      this.spr_u2018_ = aint;
      this.spr_u2018_[0] = 0;
      this.spr_u2018_[1] = (this.spr_u201D_ & 255) * (this.spr_u2020_ & 255) * (this.spr_u2020_ & 255);
      this.spr_u2018_[2] = (this.spr_u201D_ & 255) * (this.spr_u2020_ & 255);
      this.spr_u2018_[3] = this.spr_u2018_[1] + this.spr_u2018_[2];
      this.spr_u2018_[4] = this.spr_u201D_ & 255;
      this.spr_u2018_[5] = this.spr_u2018_[4] + this.spr_u2018_[1];
      this.spr_u2018_[6] = this.spr_u2018_[4] + this.spr_u2018_[2];
      this.spr_u2018_[7] = this.spr_u2018_[6] + this.spr_u2018_[1];
   }

   public void spr_u2120__u00A9__uFEFF__u2014_/* $VF was: spr℠©﻿— */(float[] afloat) {
      int i;
      for (int k2 = i = 0; k2 < (this.spr_u201C_ & 255); k2 = i) {
         int l2 = i;
         float f11 = sprzeea.spr_u2547__u00AE__uFEFF__u2014_/* $VF was: spr╇®﻿— */(afloat[i]);
         i++;
         afloat[l2] = f11;
      }

      byte b2 = (byte)((this.spr_u2020_ & 255) - 1);
      byte b0 = (byte)((this.spr_u2020_ & 255) - 1);
      byte b1 = (byte)((this.spr_u2020_ & 255) - 1);
      float f = afloat[0] * (b2 & 0xFF);
      float f1 = afloat[1] * (b0 & 0xFF);
      float f2 = afloat[2] * (b1 & 0xFF);
      int j = (int)f;
      int k = (int)f1;
      int l = (int)f2;
      float f3 = f - j;
      float f4 = f1 - k;
      float f5 = f2 - l;
      int[] aint3 = new int[1];
      boolean flag = true;
      aint3[0] = j;
      int[] aint = aint3;
      float[] afloat5 = new float[1];
      flag = true;
      afloat5[0] = f3;
      float[] afloat1 = afloat5;
      spr_u2544__u00A9__uFEFF__u2014_/* $VF was: spr╄©﻿— */(b2, aint, afloat1);
      j = aint[0];
      f3 = afloat1[0];
      aint3 = new int[1];
      flag = true;
      aint3[0] = k;
      int[] aint1 = aint3;
      float[] afloat6 = new float[1];
      flag = true;
      afloat6[0] = f4;
      float[] afloat2 = afloat6;
      spr_u2544__u00A9__uFEFF__u2014_/* $VF was: spr╄©﻿— */(b0, aint1, afloat2);
      k = aint1[0];
      f4 = afloat2[0];
      aint3 = new int[1];
      flag = true;
      aint3[0] = l;
      int[] aint2 = aint3;
      float[] afloat7 = new float[1];
      flag = true;
      afloat7[0] = f5;
      float[] afloat3 = afloat7;
      spr_u2544__u00A9__uFEFF__u2014_/* $VF was: spr╄©﻿— */(b1, aint2, afloat3);
      l = aint2[0];
      f5 = afloat3[0];
      float f6 = 1.0F - f5;
      float f7 = 1.0F - f4;
      float f8 = 1.0F - f3;
      int i1 = j * this.spr_u2018_[1] + k * this.spr_u2018_[2] + l * this.spr_u2018_[4];
      float[] afloat8 = new float[8];
      flag = true;
      float[] afloat4 = afloat8;
      int l1 = 0;
      afloat4[0] = f6 * f7 * f8;
      afloat4[1] = f6 * f7 * f3;
      afloat4[2] = f6 * f4 * f8;
      afloat4[3] = f6 * f4 * f3;
      afloat4[4] = f5 * f7 * f8;
      afloat4[5] = f5 * f7 * f3;
      afloat4[6] = f5 * f4 * f8;
      afloat4[7] = f5 * f4 * f3;

      for (int j1 = 0; l1 < (this.spr_u201D_ & 255); l1 = j1) {
         double d0 = 0.0;

         int k1;
         for (int i2 = k1 = 0; i2 < 8; i2 = k1) {
            float f9 = this.spr_u2031_[i1 + this.spr_u2018_[k1] + j1] * afloat4[k1];
            k1++;
            d0 += f9;
         }

         int j2 = j1;
         float f10 = sprzeea.spr_u2547__u00AE__uFEFF__u2014_/* $VF was: spr╇®﻿— */((float)d0);
         j1++;
         afloat[j2] = f10;
      }
   }

   public static void spr_u2544__u00A9__uFEFF__u2014_/* $VF was: spr╄©﻿— */(byte i, int[] aint, float[] afloat) {
      if (aint[0] == (i & 0xFF)) {
         aint[0]--;
         afloat[0] = 1.0F;
      }
   }

   public void spr_u2511__u00AE__uFEFF__u2014_/* $VF was: spr┑®﻿— */(sprywea sprywea) {
      int i = (int)sprrgga.spr_u258C__u2042__uFEFF__u2014_/* $VF was: spr▌⁂﻿— */(this.spr_u2020_, this.spr_u201C_) * (this.spr_u201D_ & 255);
      switch (this.spr_u2026_) {
         case 1:

            this.spr_u2031_ = sprywea.spr_u2030__u00AE__uFEFF__u2014_/* $VF was: spr‰®﻿— */(i);
            return;
         case 2:
            this.spr_u2031_ = sprywea.spr_u2553__u00AE__uFEFF__u2014_/* $VF was: spr╓®﻿— */(i);
      }
   }
}
