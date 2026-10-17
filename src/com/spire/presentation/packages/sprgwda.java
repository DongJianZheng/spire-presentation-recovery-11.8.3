package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public abstract class sprgwda {
   public int spr_u00B6_;
   public int spr_u201C_;
   public int spr_u2018_;
   public sprehea spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public sprvkja spr_u201D_;
   public int spr_u2031_;

   public int spr_u322B__u20E1__u2121_/* $VF was: spr㈫⃡℡ */() {
      return sprgmja.spr_u2581__u00AC__uFEFF__u2014_/* $VF was: spr▁¬﻿— */(this.spr_u215E__u2121_/* $VF was: spr⅞℡ */());
   }

   public int spr_u257D__u2121_/* $VF was: spr╽℡ */() {
      return this.spr_u2020_.spr_u257D__u2121_/* $VF was: spr╽℡ */();
   }

   public int spr_u215E__u2121_/* $VF was: spr⅞℡ */() {
      return this.spr_u2020_.spr_u322D__u20DF__u2121_/* $VF was: spr㈭⃟℡ */();
   }

   public WritableRaster spr_u2327__u2120_/* $VF was: spr⌧℠ */() {
      return this.spr_u2514__u2121_/* $VF was: spr└℡ */().getRaster();
   }

   public Object spr_u2339__u2120_/* $VF was: spr⌹℠ */(Raster raster) {
      int i = raster.getNumBands();
      int j;
      switch (j = raster.getDataBuffer().getDataType()) {
         case 0:

            byte[] abyte = new byte[i];
            boolean flag3 = true;
            return abyte;
         case 1:
            short[] ashort = new short[i];
            boolean flag2 = true;
            return ashort;
         case 2:
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        ",\u0013\u0012\u0013\u0016\n\u0017]\u001d\u001c\r\u001cY\u001f\f\u001b\u001f\u0018\u000b]\r\u0004\t\u0018C]"
                     )
                  )
                  .append(j)
                  .toString()
            );
         case 3:
            int[] aint = new int[i];
            boolean flag1 = true;
            return aint;
         case 4:
            float[] afloat = new float[i];
            boolean flag = true;
            return afloat;
         case 5:
            double[] adouble = new double[i];
            boolean flag4 = true;
            return adouble;
      }
   }

   public DataBuffer spr_u2508__u2121_/* $VF was: spr┈℡ */() {
      return this.spr_u2514__u2121_/* $VF was: spr└℡ */().getRaster().getDataBuffer();
   }

   public boolean spr_u2476__u2121_/* $VF was: spr⑶℡ */(int i) {
      return (i & 1) != 0;
   }

   @Deprecated
   public int spr_u2536__u2121_/* $VF was: spr┶℡ */() {
      return (this.spr_u2514__u2121_/* $VF was: spr└℡ */().getWidth() - this.spr_u2026_) * this.spr_u2327__u2120_/* $VF was: spr⌧℠ */().getNumDataElements();
   }

   public BufferedImage spr_u2514__u2121_/* $VF was: spr└℡ */() {
      return this.spr_u201D_.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */();
   }

   public final int spr_u232D__u2120_/* $VF was: spr⌭℠ */() {
      return this.spr_u322B__u20E1__u2121_/* $VF was: spr㈫⃡℡ */() >> 3;
   }

   @Deprecated
   public int spr_u258F__u2121_/* $VF was: spr▏℡ */() {
      return (this.spr_u00B6_ + this.spr_u203C_ * this.spr_u2514__u2121_/* $VF was: spr└℡ */().getWidth()) * this.spr_u2327__u2120_/* $VF was: spr⌧℠ */().getNumDataElements();
   }

   public sprgwda(sprvkja sprvkja, sprehea sprehea) {
      this.spr_u201D_ = sprvkja;
      this.spr_u2020_ = sprehea;
      this.spr_u00B6_ = sprehea.spr_u2553__u2121_/* $VF was: spr╓℡ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u203C_ = sprehea.spr_u2553__u2121_/* $VF was: spr╓℡ */().spr_u3181_();
      this.spr_u2026_ = sprehea.spr_u2553__u2121_/* $VF was: spr╓℡ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      this.spr_u2018_ = sprehea.spr_u2553__u2121_/* $VF was: spr╓℡ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (this.spr_u2511__u2121_/* $VF was: spr┑℡ */(this.spr_u201C__u2121_/* $VF was: spr“℡ */(), this.spr_u215E__u2121_/* $VF was: spr⅞℡ */(), this.spr_u00B6_)) {
         this.spr_u00B6_ = 0;
         this.spr_u2026_ = this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      this.spr_u2031_ = sprbnja.spr_u00A9__u233B__uFEFF__u2014_/* $VF was: spr©⌻﻿— */(this.spr_u2026_, this.spr_u322B__u20E1__u2121_/* $VF was: spr㈫⃡℡ */());
      this.spr_u201C_ = sprbnja.spr_u2500__u233B__uFEFF__u2014_/* $VF was: spr─⌻﻿— */(this.spr_u2026_, this.spr_u322B__u20E1__u2121_/* $VF was: spr㈫⃡℡ */(), this.spr_u2031_);
   }

   public sprdrda spr_u2504__u2121_/* $VF was: spr┄℡ */(byte[] abyte) {
      return new sprdrda(this.spr_u2026_, this.spr_u201C_, abyte);
   }

   public boolean spr_u2046__u2120_/* $VF was: spr⁆℠ */(int i) {
      return (i & 2) != 0;
   }

   public spruxda spr_u232B__u2121_/* $VF was: spr⌫℡ */(byte[] abyte) {
      return new spruxda(this.spr_u00B6_, this.spr_u203C_, this.spr_u2026_, this.spr_u2018_, this.spr_u2504__u2121_/* $VF was: spr┄℡ */(abyte));
   }

   public int spr_u201C__u2121_/* $VF was: spr“℡ */() {
      return this.spr_u201D_.spr_u2582__u2517_/* $VF was: spr▂┗ */();
   }

   private boolean spr_u2511__u2121_(int arg0, int arg1, int arg2) {
      if (arg0 != arg1) {
         return ((0 & 1) != 0);
      } else {
         if (arg2 != 0) {
            if (arg1 != 196865) {
               if (arg1 != 197634) {
                  return ((0 & 1) != 0);
               } else {
                  int recoveredValue0 = (arg2 % 2);
                  if (recoveredValue0 != 0) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               int recoveredValue1 = (arg2 % 8);
               if (recoveredValue1 != 0) {
                  if (arg1 != 197634) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue2 = (arg2 % 2);
                     if (recoveredValue2 != 0) {
                        return ((0 & 1) != 0);
                     } else {
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  return ((1 & 1) != 0);
               }
            }
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
