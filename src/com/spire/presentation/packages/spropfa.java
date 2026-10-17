package com.spire.presentation.packages;

public class spropfa extends sprbvfa {
   private static final float spr_u2030_ = -226.816F;
   private static final float spr_uFE3C_ = 0.0F;
   private static final float spr_u2023_ = 1.0F;
   private static final float spr_u2013_ = -0.34414F;
   private static final float spr_uFEFF__u2014_ = 128.0F;
   private static final float spr_u00AC_ = 0.5F;
   private static final float spr_uFE3B_ = 0.587F;
   private static final float spr_u203B_ = -0.33126F;
   private static final float spr_u00A7_ = 135.45984F;
   private static final float spr_u2046_ = -0.71414F;
   private static final float spr_u2122_ = 0.0F;
   private static final float spr_u2021_ = 0.114F;
   private static final float spr_u2022_ = 1.402F;
   private static final float spr_u00AE_ = 0.299F;
   private static final float spr_u00A9_ = 128.0F;
   private static final float spr_u2019_ = 0.5F;
   private static final float spr_u00B6_ = -179.456F;
   private static final float spr_u201C_ = -0.16874F;
   private static final float spr_u2018_ = 1.0F;
   private static final float spr_u2020_ = -0.41869F;
   private static final float spr_u2026_ = 1.0F;
   private static final float spr_u203C_ = 1.7718F;
   private static final float spr_u201D_ = 0.0F;
   private static final float spr_u2031_ = -0.08131F;

   public void spr_u2449__u201D__uFEFF__u2014_/* $VF was: spr⑉”﻿— */(byte[] abyte, int i, byte[] abyte1, int j) {
      int k = abyte[i] & 255;
      int l = abyte[i + 1] & 255;
      int i1 = abyte[i + 2] & 255;
      abyte1[j] = (byte)(
         255.0F - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(255.0F, 0.299F * k + 0.587F * l + 0.114F * i1 + 0.0F))
      );
      abyte1[j + 1] = (byte)(
         255.0F
            - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(255.0F, -0.16874F * k + -0.33126F * l + 0.5F * i1 + 128.0F))
      );
      abyte1[j + 2] = (byte)(
         255.0F
            - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(255.0F, 0.5F * k + -0.41869F * l + -0.08131F * i1 + 128.0F))
      );
      abyte1[j + 3] = abyte[i + 3];
   }

   public void spr_u00A9__u201D__uFEFF__u2014_/* $VF was: spr©”﻿— */(byte[] abyte, int i, byte[] abyte1, int j) {
      int k = abyte[i] & 255;
      int l = abyte[i + 1] & 255;
      int i1 = abyte[i + 2] & 255;
      abyte1[j] = (byte)(
         255.0F - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(255.0F, 1.0F * k + 0.0F * l + 1.402F * i1 + -179.456F))
      );
      abyte1[j + 1] = (byte)(
         255.0F
            - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(255.0F, 1.0F * k + -0.34414F * l + -0.71414F * i1 + 135.45984F))
      );
      abyte1[j + 2] = (byte)(
         255.0F - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(255.0F, 1.0F * k + 1.7718F * l + 0.0F * i1 + -226.816F))
      );
      abyte1[j + 3] = abyte[i + 3];
   }

   public void spr_u201C__u201D__uFEFF__u2014_/* $VF was: spr“”﻿— */(byte[] abyte, int i, byte[] abyte1, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int j1 = i;
         i += 4;
         l++;
         this.spr_u00A9__u201D__uFEFF__u2014_/* $VF was: spr©”﻿— */(abyte, j1, abyte1, j);
         j += 4;
      }
   }

   public void spr_u254B__u201D__uFEFF__u2014_/* $VF was: spr╋”﻿— */(byte[] abyte, int i, byte[] abyte1, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int j1 = i;
         i += 4;
         l++;
         this.spr_u2449__u201D__uFEFF__u2014_/* $VF was: spr⑉”﻿— */(abyte, j1, abyte1, j);
         j += 4;
      }
   }

   @Override
   public float[] toRGB(float[] afloat) {
      float f = afloat[0];
      float f1 = afloat[1];
      float f2 = afloat[2];
      float f3 = afloat[3];
      float[] afloat2 = new float[4];
      boolean flag = true;
      float[] afloat1 = afloat2;
      afloat1[0] = 1.0F
         - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(1.0F, 1.0F * f + 0.0F * f1 + 1.402F * f2 + -0.703749F));
      afloat1[1] = 1.0F
         - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(1.0F, 1.0F * f + -0.34414F * f1 + -0.71414F * f2 + 0.5312151F));
      afloat1[2] = 1.0F
         - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(1.0F, 1.0F * f + 1.7718F * f1 + 0.0F * f2 + -0.8894745F));
      afloat1[3] = f3;
      return super.toRGB(afloat1);
   }

   public void spr_u2581__u201D__uFEFF__u2014_/* $VF was: spr▁”﻿— */(byte[] abyte, byte[] abyte1) {
      this.spr_u00A9__u201D__uFEFF__u2014_/* $VF was: spr©”﻿— */(abyte, 0, abyte1, 0);
   }

   public spropfa() {
      super(sprpmfa.spr_u2522__u201C__uFEFF__u2014_/* $VF was: spr┢“﻿— */(), sprpmfa.spr_u2013__u201C__uFEFF__u2014_/* $VF was: spr–“﻿— */());
   }

   public void spr_u25A0__u201D__uFEFF__u2014_/* $VF was: spr■”﻿— */(byte[] abyte, byte[] abyte1) {
      this.spr_u2449__u201D__uFEFF__u2014_/* $VF was: spr⑉”﻿— */(abyte, 0, abyte1, 0);
   }

   @Override
   public float[] fromRGB(float[] afloat) {
      float[] afloat1;
      float[] afloat3 = afloat1 = super.fromRGB(afloat);
      float f = afloat3[0];
      float f1 = afloat3[1];
      float f2 = afloat3[2];
      float f3 = afloat3[3];
      afloat3 = new float[4];
      boolean flag = true;
      float[] afloat2 = afloat3;
      afloat2[0] = 1.0F
         - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(1.0F, 0.299F * f + 0.587F * f1 + 0.114F * f2 + 0.0F));
      afloat2[1] = 1.0F
         - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(1.0F, -0.16874F * f + -0.33126F * f1 + 0.5F * f2 + 0.5019608F));
      afloat2[2] = 1.0F
         - sprrgga.spr_u2019__u203B__uFEFF__u2014_/* $VF was: spr’※﻿— */(0.0F, sprrgga.spr_u2042__u2042__uFEFF__u2014_/* $VF was: spr⁂⁂﻿— */(1.0F, 0.5F * f + -0.41869F * f1 + -0.08131F * f2 + 0.5019608F));
      afloat2[3] = afloat1[3];
      return afloat2;
   }
}
