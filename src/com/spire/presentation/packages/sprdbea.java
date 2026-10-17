package com.spire.presentation.packages;

import java.awt.image.WritableRaster;

public class sprdbea extends sprzaea {
   private final double spr_u2018_ = 0.212655;
   private static final int spr_u2020_ = 127;
   private static final byte spr_u2026_ = 1;
   private final double spr_u203C_;
   private final double spr_u201D_ = 0.715158;
   private static final byte spr_u2031_ = 0;

   @Override
   public sprdrda spr_u2504__u2121_/* $VF was: spr┄℡ */(byte[] abyte) {
      return new sprttda(this.spr_u2026_, this.spr_u201C_, abyte);
   }

   @Override
   public int spr_u2500__u2121_/* $VF was: spr─℡ */(int i) {
      return this.spr_u2022__u2120_/* $VF was: spr•℠ */(i) > 127.0F ? 1 : 0;
   }

   @Override
   public void spr_u21AE__u2121_(byte[] arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
      int recoveredValue1 = (recoveredValue0 % 8);
      if (recoveredValue1 != 0) {
         java.awt.image.WritableRaster recoveredValue2 = ((com.spire.presentation.packages.sprdbea)(this)).spr_u2327__u2120_();
         java.awt.image.WritableRaster recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.spruxda recoveredValue4 = ((com.spire.presentation.packages.sprdbea)(this)).spr_u232B__u2121_((byte[])(arg0));
         com.spire.presentation.packages.spruxda recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.spruzda recoveredValue7 = new com.spire.presentation.packages.spruzda((com.spire.presentation.packages.sprdbea)(this), (java.awt.image.Raster)(recoveredValue3));
         ((com.spire.presentation.packages.spruxda)(recoveredValue5)).spr_u21C6__u2120_((com.spire.presentation.packages.sprgka)(recoveredValue7));
         return;
      } else {
         int recoveredValue8 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
         int recoveredValue9 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
         int recoveredValue10 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2026_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2018_;
         this.spr_u2542__u2121_((byte[])(arg0), (int)(recoveredValue8), (int)(recoveredValue9), (int)(recoveredValue10), (int)(recoveredValue11));
         return;
      }
   }

   @Override
   public void spr_u252A__u2121_/* $VF was: spr┪℡ */(int i, sprdrda sprdrda) {
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */((byte)i);
   }

   public sprdbea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
      this.spr_u203C_ = 0.072187;
   }

   private float spr_u2022__u2120_(int arg0) {
      int recoveredValue0 = (arg0 >> 16);
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg0 >> 8);
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (arg0 & 255);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue2 + recoveredValue5);
      int recoveredValue9 = (recoveredValue8 + recoveredValue7);
      float recoveredValue10 = (float)(recoveredValue9);
      float recoveredValue11 = (recoveredValue10 / 3.0F);
      return (float)(recoveredValue11);
   }

   private void spr_u2542__u2121_(byte[] arg0, int arg1, int arg2, int arg3, int arg4) {
      java.awt.image.DataBuffer recoveredValue0 = ((com.spire.presentation.packages.sprdbea)(this)).spr_u2508__u2121_();
      java.awt.image.DataBufferByte recoveredValue1 = (java.awt.image.DataBufferByte)(recoveredValue0);
      byte[] recoveredValue2 = ((java.awt.image.DataBufferByte)(recoveredValue1)).getData();
      byte[] recoveredValue3 = recoveredValue2;
      java.awt.image.BufferedImage recoveredValue4 = ((com.spire.presentation.packages.sprdbea)(this)).spr_u2514__u2121_();
      int recoveredValue5 = ((java.awt.image.BufferedImage)(recoveredValue4)).getWidth();
      float recoveredValue6 = (float)(recoveredValue5);
      float recoveredValue7 = (recoveredValue6 / 8.0F);
      double recoveredValue8 = (double)(recoveredValue7);
      double recoveredValue9 = java.lang.Math.ceil((double)(recoveredValue8));
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = recoveredValue10;
      float recoveredValue12 = (float)(arg3);
      float recoveredValue13 = (recoveredValue12 / 8.0F);
      double recoveredValue14 = (double)(recoveredValue13);
      double recoveredValue15 = java.lang.Math.ceil((double)(recoveredValue14));
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = recoveredValue16;
      int recoveredValue18 = (arg3 % 8);
      int recoveredValue19 = recoveredValue18;
      int recoveredValue20 = (arg1 / 8);
      int recoveredValue21 = (arg2 * recoveredValue11);
      int recoveredValue22 = (recoveredValue20 + recoveredValue21);
      int recoveredValue23 = recoveredValue22;
      int recoveredValue24 = 0;
      int recoveredValue25 = 0;
      int recoveredValue26 = (int)(recoveredValue23);
      int recoveredValue27 = (int)(recoveredValue24);
      int recoveredValue28 = (int)(recoveredValue25);
      int recoveredValue29 = (int)(0);
      looprecoveredValue30: while (true) {
         if (recoveredValue29 >= arg4) {
            return;
         } else {
            if (recoveredValue19 != 0) {
               int recoveredValue31 = (recoveredValue17 - 1);
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(recoveredValue26), (java.lang.Object)(arg0), (int)(recoveredValue27), (int)(recoveredValue31));
               int recoveredValue32 = (recoveredValue26 + recoveredValue17);
               int recoveredValue33 = (recoveredValue32 - 1);
               int recoveredValue34 = recoveredValue33;
               int recoveredValue35 = (recoveredValue27 + recoveredValue17);
               int recoveredValue36 = (recoveredValue35 - 1);
               int recoveredValue37 = recoveredValue36;
               byte recoveredValue38 = recoveredValue3[recoveredValue34];
               byte recoveredValue39 = recoveredValue38;
               int recoveredValue40 = (8 - recoveredValue19);
               int recoveredValue41 = (255 << recoveredValue40);
               int recoveredValue42 = (recoveredValue41 & 255);
               int recoveredValue43 = (recoveredValue39 & recoveredValue42);
               byte recoveredValue44 = (byte)(recoveredValue43);
               arg0[recoveredValue37] = recoveredValue44;
               int recoveredValue45 = (recoveredValue26 + recoveredValue11);
               int recoveredValue46 = recoveredValue45;
               int recoveredValue47 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
               int recoveredValue48 = recoveredValue28 + (1);
               int recoveredValue49 = (recoveredValue47 + recoveredValue17);
               int recoveredValue50 = (recoveredValue27 + recoveredValue49);
               int recoveredValue51 = recoveredValue50;
               int recoveredValue52 = (int)(recoveredValue46);
               int recoveredValue53 = (int)(recoveredValue51);
               int recoveredValue54 = (int)(recoveredValue48);
               int recoveredValue55 = (int)(recoveredValue48);
               recoveredValue26 = recoveredValue52;
               recoveredValue27 = recoveredValue53;
               recoveredValue28 = recoveredValue54;
               recoveredValue29 = recoveredValue55;
               continue looprecoveredValue30;
            } else {
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(recoveredValue26), (java.lang.Object)(arg0), (int)(recoveredValue27), (int)(recoveredValue17));
               int recoveredValue56 = (recoveredValue26 + recoveredValue11);
               int recoveredValue57 = recoveredValue56;
               int recoveredValue58 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
               int recoveredValue59 = recoveredValue28 + (1);
               int recoveredValue60 = (recoveredValue58 + recoveredValue17);
               int recoveredValue61 = (recoveredValue27 + recoveredValue60);
               int recoveredValue62 = recoveredValue61;
               int recoveredValue63 = (int)(recoveredValue57);
               int recoveredValue64 = (int)(recoveredValue62);
               int recoveredValue65 = (int)(recoveredValue59);
               int recoveredValue66 = (int)(recoveredValue59);
               recoveredValue26 = recoveredValue63;
               recoveredValue27 = recoveredValue64;
               recoveredValue28 = recoveredValue65;
               recoveredValue29 = recoveredValue66;
               continue looprecoveredValue30;
            }
         }
      }
   }
}
