package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferInt;
import java.awt.image.Raster;
import java.awt.image.RasterFormatException;
import java.awt.image.SampleModel;
import java.awt.image.SinglePixelPackedSampleModel;

public final class spragga {
   private Raster spr_u00A9_ = null;
   public int spr_u2019_;
   public int spr_u00B6_;
   public int spr_u201C_;
   public static final int spr_u2018_ = 10;
   public int[] spr_u2020_;
   public int spr_u2026_;
   public int[] spr_u203C_;
   public int spr_u201D_;
   public static final int spr_u2031_ = 9;

   public int[] spr_u2543__u2046__uFEFF__u2014_/* $VF was: spr╃⁆﻿— */() {
      return (int[])this.spr_u203C_.clone();
   }

   public int spr_u2584__u2020__uFEFF__u2014_/* $VF was: spr▄†﻿— */() {
      return this.spr_u201C_;
   }

   public int spr_u2556__u2046__uFEFF__u2014_/* $VF was: spr╖⁆﻿— */(int i) {
      return this.spr_u203C_[i];
   }

   public spragga(SampleModel samplemodel, DataBuffer databuffer, Point point) {
      this(samplemodel, databuffer, new Rectangle(point.x, point.y, samplemodel.getWidth(), samplemodel.getHeight()), point, null);
   }

   public int spr_u257B__u2020__uFEFF__u2014_/* $VF was: spr╻†﻿— */() {
      return this.spr_u2019_;
   }

   public spragga(SampleModel samplemodel, DataBuffer databuffer, Rectangle rectangle, Point point, Raster raster) {
      this.spr_u00A9_ = raster;
      if (!(databuffer instanceof DataBufferInt)) {
         throw new RasterFormatException(
            sprnra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "x\u0000E\u000bV\u000bC-^\u0003A\u0001_\u000b_\u001ac\u000fB\u001aT\u001cBN\\\u001bB\u001a\u0011\u0006P\u0018T\u0007_\u001aT\tT\u001c\u0011*P\u001aP,D\bW\u000bC\u001d"
            )
         );
      }

      DataBufferInt databufferint;
      if ((databufferint = (DataBufferInt)databuffer).getNumBanks() != 1) {
         throw new RasterFormatException(
            sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "=\t\r\t;\u001d\u001f\u000e\u001c\u001aY\u000e\u0016\u001aY!\u0017\u001c\u001c\u000f\u001c\u001a:\u0007\u0014\u0018\u0016\u0006\u001c\u0006\r:\u0018\u001b\r\r\u000b\u001bY\u0005\f\u001b\rH\u0016\u0006\u0015\u0011Y\u0000\u0018\u001e\u001cHHH\u001b\t\u0017\u0003W"
            )
         );
      }

      this.spr_u2020_ = databufferint.getData(0);
      if (samplemodel instanceof SinglePixelPackedSampleModel) {
         SinglePixelPackedSampleModel singlepixelpackedsamplemodel;
         int[] aint = (singlepixelpackedsamplemodel = (SinglePixelPackedSampleModel)samplemodel).getBitOffsets();
         boolean flag = false;

         int i;
         for (int k = i = 1; k < aint.length; k = ++i) {
            if (aint[i] % 8 != 0) {
               flag = true;
            }
         }

         this.spr_u00B6_ = flag ? 9 : 10;
         this.spr_u201C_ = singlepixelpackedsamplemodel.getScanlineStride();
         this.spr_u2019_ = 1;
         int[] aint1 = new int[1];
         boolean flag1 = true;
         this.spr_u203C_ = aint1;
         this.spr_u203C_[0] = databufferint.getOffset();
         this.spr_u2026_ = this.spr_u203C_[0];
         i = rectangle.x - point.x;
         int j = rectangle.y - point.y;
         this.spr_u203C_[0] = this.spr_u203C_[0] + i + j * this.spr_u201C_;
         this.spr_u201D_ = singlepixelpackedsamplemodel.getNumDataElements();
         this.spr_u251B__u2046__uFEFF__u2014_/* $VF was: spr┛⁆﻿— */(false);
      } else {
         throw new RasterFormatException(
            sprnra.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "x\u0000E\u000bV\u000bC-^\u0003A\u0001_\u000b_\u001ac\u000fB\u001aT\u001cBN\\\u001bB\u001a\u0011\u0006P\u0018TNb\u0007_\t]\u000ba\u0007I\u000b]>P\rZ\u000bU=P\u0003A\u0002T#^\nT\u0002"
            )
         );
      }
   }

   public int[] spr_u257E__u2540_/* $VF was: spr╾╀ */() {
      return this.spr_u2020_;
   }

   private void spr_u251B__u2046__uFEFF__u2014_(boolean arg0) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.spragga)(this)).spr_u203C_;
      int recoveredValue1 = recoveredValue0[0];
      if (!(recoveredValue1 >= 0)) {
         java.awt.image.RasterFormatException recoveredValue15 = new java.awt.image.RasterFormatException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("=\t\r\tY\u0007\u001f\u000e\n\r\rHQ"))))))))).append((int)(((((com.spire.presentation.packages.spragga)(this)).spr_u203C_)[0])))))).append((java.lang.String)((com.spire.presentation.packages.sprnra.spr_u2156__u201C_((java.lang.String)(("\u0018N\\\u001bB\u001a\u0011\fTN\u000fS\u0011^"))))))))).toString())));
         throw recoveredValue15;
      }
      int recoveredValue16 = 0;
      java.awt.image.Raster recoveredValue17 = ((com.spire.presentation.packages.spragga)(this)).spr_u00A9_;
      if (recoveredValue17 == null) {
         int[] recoveredValue18 = ((com.spire.presentation.packages.spragga)(this)).spr_u2020_;
         int recoveredValue19 = recoveredValue18.length;
         if (!(recoveredValue19 >= recoveredValue16)) {
            java.awt.image.RasterFormatException recoveredValue37 = new java.awt.image.RasterFormatException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)((",\u0018\u001c\u0018H\u0018\u001a\u000b\t\u0000H\r\u0007\u0016H\n\u0005\u0018\u0004\u0015HQ\u001b\u0011\u0007\f\u0004\u001dH\u001b\rY"))))))))).append((int)(recoveredValue16))))).append((java.lang.String)((com.spire.presentation.packages.sprnra.spr_u2156__u201C_((java.lang.String)(("\u0011\fD\u001a\u0011\u0007BN"))))))))).append((int)(((((com.spire.presentation.packages.spragga)(this)).spr_u2020_).length)))))).append((java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("HP"))))))))).toString())));
            throw recoveredValue37;
         }
         return;
      } else {
         int recoveredValue38 = 0;
         int recoveredValue39 = (int)(recoveredValue16);
         int recoveredValue40 = (int)(recoveredValue38);
         int recoveredValue41 = (int)(0);
         looprecoveredValue42: while (true) {
            java.awt.image.Raster recoveredValue43 = ((com.spire.presentation.packages.spragga)(this)).spr_u00A9_;
            int recoveredValue44 = ((java.awt.image.Raster)(recoveredValue43)).getNumDataElements();
            if (recoveredValue41 >= recoveredValue44) {
               int[] recoveredValue45 = ((com.spire.presentation.packages.spragga)(this)).spr_u2020_;
               int recoveredValue46 = recoveredValue45.length;
               if (!(recoveredValue46 >= recoveredValue39)) {
                  java.awt.image.RasterFormatException recoveredValue64 = new java.awt.image.RasterFormatException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)((",\u0018\u001c\u0018H\u0018\u001a\u000b\t\u0000H\r\u0007\u0016H\n\u0005\u0018\u0004\u0015HQ\u001b\u0011\u0007\f\u0004\u001dH\u001b\rY"))))))))).append((int)(recoveredValue39))))).append((java.lang.String)((com.spire.presentation.packages.sprnra.spr_u2156__u201C_((java.lang.String)(("\u0011\fD\u001a\u0011\u0007BN"))))))))).append((int)(((((com.spire.presentation.packages.spragga)(this)).spr_u2020_).length)))))).append((java.lang.String)((com.spire.presentation.packages.sprlhs.spr_u2156__u201C_((java.lang.String)(("HP"))))))))).toString())));
                  throw recoveredValue64;
               }
               return;
            } else {
               java.awt.image.Raster recoveredValue65 = ((com.spire.presentation.packages.spragga)(this)).spr_u00A9_;
               int recoveredValue66 = ((java.awt.image.Raster)(recoveredValue65)).getHeight();
               int recoveredValue67 = (recoveredValue66 - 1);
               int recoveredValue68 = ((com.spire.presentation.packages.spragga)(this)).spr_u201C_;
               int recoveredValue69 = (recoveredValue67 * recoveredValue68);
               java.awt.image.Raster recoveredValue70 = ((com.spire.presentation.packages.spragga)(this)).spr_u00A9_;
               int recoveredValue71 = ((java.awt.image.Raster)(recoveredValue70)).getWidth();
               int recoveredValue72 = (recoveredValue71 - 1);
               int recoveredValue73 = ((com.spire.presentation.packages.spragga)(this)).spr_u2019_;
               int recoveredValue74 = (recoveredValue72 * recoveredValue73);
               int recoveredValue75 = (recoveredValue69 + recoveredValue74);
               int[] recoveredValue76 = ((com.spire.presentation.packages.spragga)(this)).spr_u203C_;
               int recoveredValue77 = recoveredValue76[recoveredValue40];
               int recoveredValue78 = (recoveredValue75 + recoveredValue77);
               int recoveredValue79 = recoveredValue78;
               if (recoveredValue78 <= recoveredValue39) {
                  int recoveredValue80 = recoveredValue40 + (1);
                  int recoveredValue81 = (int)(recoveredValue39);
                  int recoveredValue82 = (int)(recoveredValue80);
                  int recoveredValue83 = (int)(recoveredValue80);
                  recoveredValue39 = recoveredValue81;
                  recoveredValue40 = recoveredValue82;
                  recoveredValue41 = recoveredValue83;
                  continue looprecoveredValue42;
               } else {
                  int recoveredValue84 = recoveredValue79;
                  int recoveredValue85 = recoveredValue40 + (1);
                  int recoveredValue86 = (int)(recoveredValue84);
                  int recoveredValue87 = (int)(recoveredValue85);
                  int recoveredValue88 = (int)(recoveredValue85);
                  recoveredValue39 = recoveredValue86;
                  recoveredValue40 = recoveredValue87;
                  recoveredValue41 = recoveredValue88;
                  continue looprecoveredValue42;
               }
            }
         }
      }
   }
}
