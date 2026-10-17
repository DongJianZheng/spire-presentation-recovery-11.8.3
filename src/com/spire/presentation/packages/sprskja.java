package com.spire.presentation.packages;

import java.awt.geom.PathIterator;

public final class sprskja implements PathIterator {
   private float spr_u201C_;
   private float spr_u2018_;
   private static final float spr_u2020_ = 0.5F;
   private float spr_u2026_;
   private float spr_u203C_ = 0.0F;
   private static final float spr_u201D_ = 0.0F;
   public PathIterator spr_u2031_;

   @Override
   public boolean isDone() {
      return this.spr_u2031_.isDone();
   }

   public sprskja(PathIterator pathiterator) {
      this.spr_u201C_ = 0.0F;
      this.spr_u2026_ = 0.0F;
      this.spr_u2018_ = 0.0F;
      this.spr_u2031_ = pathiterator;
   }

   @Override
   public int currentSegment(double[] adouble) {
      int i;
      int j;
      if ((j = spr_u2533__u203B_/* $VF was: spr┳※ */(i = this.spr_u2031_.currentSegment(adouble))) < 0) {
         this.spr_u203C_ = this.spr_u2026_;
         this.spr_u201C_ = this.spr_u2018_;
         return i;
      }

      float f = (float)adouble[j];
      float f1 = (float)adouble[j + 1];
      float f2 = (float)Math.floor(f + 0.0F) + 0.5F;
      float f3 = (float)Math.floor(f1 + 0.0F) + 0.5F;
      adouble[j] = f2;
      adouble[j + 1] = f3;
      adouble[j] = Math.round(adouble[j]);
      adouble[j + 1] = Math.round(adouble[j + 1]);
      f2 -= f;
      f3 -= f1;
      sprskja sprskja;
      switch (i) {
         case 0:
            sprskja = this;


            this.spr_u2026_ = f2;
            this.spr_u2018_ = f3;
            break;
         case 1:
         case 4:
         default:
            sprskja = this;
            break;
         case 2:
            adouble[0] += (f2 + this.spr_u203C_) / 2.0F;
            adouble[1] += (f3 + this.spr_u201C_) / 2.0F;
            sprskja = this;
            break;
         case 3:
            adouble[0] += this.spr_u203C_;
            adouble[1] += this.spr_u201C_;
            adouble[2] += f2;
            adouble[3] += f3;
            sprskja = this;
      }

      sprskja.spr_u203C_ = f2;
      this.spr_u201C_ = f3;
      return i;
   }

   @Override
   public int currentSegment(float[] afloat) {
      double[] adouble1 = new double[afloat.length];
      boolean flag = true;
      double[] adouble = adouble1;
      int i = this.currentSegment(adouble);
      sprhbga.spr_u2579__u2042__uFEFF__u2014_/* $VF was: spr╹⁂﻿— */(adouble, afloat);
      return i;
   }

   public static int spr_u2533__u203B_/* $VF was: spr┳※ */(int i) {
      switch (i) {
         case 0:
         case 1:

            boolean flag = false;
            return 0;
         case 2:
            byte b2 = 2;
            return 2;
         case 3:
            byte b1 = 4;
            return 4;
         case 4:
         default:
            byte b0 = -1;
            return -1;
      }
   }

   @Override
   public int getWindingRule() {
      return this.spr_u2031_.getWindingRule();
   }

   @Override
   public void next() {
      this.spr_u2031_.next();
   }
}
