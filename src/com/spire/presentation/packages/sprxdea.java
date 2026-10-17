package com.spire.presentation.packages;

import java.awt.color.ColorSpace;

public class sprxdea extends ColorSpace {
   @Override
   public float[] fromRGB(float[] afloat) {
      if (afloat.length < 3) {
         throw new ArrayIndexOutOfBoundsException(spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("G|WmTw@~\u001bwPuRo];\t;\u0006"));
      }

      float[] afloat2 = new float[this.getNumComponents()];
      boolean flag = true;
      float[] afloat1 = afloat2;
      System.arraycopy(afloat, 0, afloat1, 0, Math.min(3, afloat1.length));
      return afloat;
   }

   public sprxdea(int i) {
      super(spr_uFE34__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr︴﻿—﻿— */(i), i);
   }

   @Override
   public float[] toRGB(float[] afloat) {
      if (afloat.length < this.getNumComponents()) {
         throw new ArrayIndexOutOfBoundsException(
            sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002;\r;\u0013\"\u00008\u00141O8\u0004:\u0006 \tt]t\u00061\u0015\u001a\u00149\";\f$\u000e:\u0004:\u0015'I}")
         );
      }

      float[] afloat2 = new float[3];
      boolean flag = true;
      float[] afloat1 = afloat2;
      System.arraycopy(afloat, 0, afloat1, 0, Math.min(3, this.getNumComponents()));
      return afloat;
   }

   @Override
   public float[] toCIEXYZ(float[] afloat) {
      if (afloat.length < this.getNumComponents()) {
         throw new ArrayIndexOutOfBoundsException(spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("xZwZiCzYnP5Y~[|As\u0015'\u0015|Po{nXXZvEt[~[oF3\u001c"));
      }

      float[] afloat2 = new float[3];
      boolean flag = true;
      float[] afloat1 = afloat2;
      System.arraycopy(afloat, 0, afloat1, 0, Math.min(3, this.getNumComponents()));
      return afloat;
   }

   @Override
   public float[] fromCIEXYZ(float[] afloat) {
      if (afloat.length < 3) {
         throw new ArrayIndexOutOfBoundsException(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0018.\u00175\r!\u0004z\r1\u000f3\u0015<AhAg"));
      }

      float[] afloat2 = new float[this.getNumComponents()];
      boolean flag = true;
      float[] afloat1 = afloat2;
      System.arraycopy(afloat, 0, afloat1, 0, Math.min(3, afloat1.length));
      return afloat;
   }

   private static int spr_uFE34__uFEFF__u2014__uFEFF__u2014_(int arg0) {
      if (!(arg0 >= 1)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxxda.spr_u2156__u201C_((java.lang.String)(("\u000f!\f\u0017\u000e9\u0011;\u000f1\u000f \u0012t]tPu"))))));
         throw recoveredValue3;
      }
      switch (arg0) {
         case 1: {
         int recoveredValue4 = (int)(6);
         looprecoveredValue5: while (true) {
            if (0 != 0) {
               int recoveredValue6 = (int)(recoveredValue4);
               recoveredValue4 = recoveredValue6;
               continue looprecoveredValue5;
            } else {
               int recoveredValue7 = recoveredValue4;
               return (int)(recoveredValue4);
            }
         }
         }
         default: {
         int recoveredValue8 = (arg0 + 10);
         int recoveredValue9 = recoveredValue8;
         return (int)(recoveredValue8);
         }
      }
   }
}
