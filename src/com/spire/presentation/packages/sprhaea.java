package com.spire.presentation.packages;

import java.awt.image.WritableRaster;

public class sprhaea extends sprftda {
   private static final int spr_u2020_ = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 0, 0).spr_u2447__u2528_/* $VF was: spr⑇┨ */();
   private static final int spr_u201D_ = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 255, 255).spr_u2447__u2528_/* $VF was: spr⑇┨ */();

   @Override
   public int spr_u00B6__u2121_/* $VF was: spr¶℡ */(int i) {
      return i == 0 ? spr_u2020_ : spr_u201D_;
   }

   @Override
   public void spr_u2501__u2121_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprhaea)(this)).spr_u2557__u2121_();
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
      int recoveredValue3 = (recoveredValue2 % 8);
      if (recoveredValue3 != 0) {
         java.awt.image.WritableRaster recoveredValue4 = ((com.spire.presentation.packages.sprhaea)(this)).spr_u2327__u2120_();
         java.awt.image.WritableRaster recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprdrda recoveredValue6 = ((com.spire.presentation.packages.sprhaea)(this)).spr_u2504__u2121_((byte[])(recoveredValue1));
         com.spire.presentation.packages.sprdrda recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.spruxda recoveredValue13 = new com.spire.presentation.packages.spruxda((int)((((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_)), (int)((((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_)), (int)((((com.spire.presentation.packages.sprgwda)(this)).spr_u2026_)), (int)((((com.spire.presentation.packages.sprgwda)(this)).spr_u2018_)), (com.spire.presentation.packages.sprdrda)(recoveredValue7));
         com.spire.presentation.packages.spruxda recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprqxda recoveredValue16 = new com.spire.presentation.packages.sprqxda((com.spire.presentation.packages.sprhaea)(this), (java.awt.image.WritableRaster)(recoveredValue5));
         ((com.spire.presentation.packages.spruxda)(recoveredValue14)).spr_u21C6__u2120_((com.spire.presentation.packages.sprgka)(recoveredValue16));
         return;
      } else {
         this.spr_u3004__u2122_((byte[])(recoveredValue1));
         return;
      }
   }

   public sprhaea(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   @Override
   public sprdrda spr_u2504__u2121_/* $VF was: spr┄℡ */(byte[] abyte) {
      return new sprttda(this.spr_u2026_, this.spr_u201C_, abyte);
   }

   private void spr_u3004__u2122_(byte[] arg0) {
      java.awt.image.DataBuffer recoveredValue0 = ((com.spire.presentation.packages.sprhaea)(this)).spr_u2508__u2121_();
      java.awt.image.DataBufferByte recoveredValue1 = (java.awt.image.DataBufferByte)(recoveredValue0);
      byte[] recoveredValue2 = ((java.awt.image.DataBufferByte)(recoveredValue1)).getData();
      byte[] recoveredValue3 = recoveredValue2;
      java.awt.image.BufferedImage recoveredValue4 = ((com.spire.presentation.packages.sprhaea)(this)).spr_u2514__u2121_();
      int recoveredValue5 = ((java.awt.image.BufferedImage)(recoveredValue4)).getWidth();
      float recoveredValue6 = (float)(recoveredValue5);
      float recoveredValue7 = (recoveredValue6 / 8.0F);
      double recoveredValue8 = (double)(recoveredValue7);
      double recoveredValue9 = java.lang.Math.ceil((double)(recoveredValue8));
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2026_;
      float recoveredValue13 = (float)(recoveredValue12);
      float recoveredValue14 = (recoveredValue13 / 8.0F);
      double recoveredValue15 = (double)(recoveredValue14);
      double recoveredValue16 = java.lang.Math.ceil((double)(recoveredValue15));
      int recoveredValue17 = (int)(recoveredValue16);
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2026_;
      int recoveredValue20 = (recoveredValue19 % 8);
      int recoveredValue21 = recoveredValue20;
      int recoveredValue22 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u00B6_;
      int recoveredValue23 = (recoveredValue22 / 8);
      int recoveredValue24 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u203C_;
      int recoveredValue25 = (recoveredValue24 * recoveredValue11);
      int recoveredValue26 = (recoveredValue23 + recoveredValue25);
      int recoveredValue27 = recoveredValue26;
      int recoveredValue28 = 0;
      int recoveredValue29 = 0;
      int recoveredValue30 = (int)(recoveredValue27);
      int recoveredValue31 = (int)(recoveredValue28);
      int recoveredValue32 = (int)(recoveredValue29);
      int recoveredValue33 = (int)(0);
      looprecoveredValue34: while (true) {
         int recoveredValue35 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u2018_;
         if (recoveredValue33 >= recoveredValue35) {
            return;
         } else {
            if (recoveredValue21 != 0) {
               int recoveredValue36 = (recoveredValue18 - 1);
               java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue31), (java.lang.Object)(recoveredValue3), (int)(recoveredValue30), (int)(recoveredValue36));
               int recoveredValue37 = (recoveredValue30 + recoveredValue18);
               int recoveredValue38 = (recoveredValue37 - 1);
               int recoveredValue39 = recoveredValue38;
               int recoveredValue40 = (recoveredValue31 + recoveredValue18);
               int recoveredValue41 = (recoveredValue40 - 1);
               byte recoveredValue42 = arg0[recoveredValue41];
               byte recoveredValue43 = recoveredValue42;
               int recoveredValue44 = (8 - recoveredValue21);
               int recoveredValue45 = (255 << recoveredValue44);
               int recoveredValue46 = (recoveredValue45 & 255);
               int recoveredValue47 = (recoveredValue43 & recoveredValue46);
               byte recoveredValue48 = (byte)(recoveredValue47);
               recoveredValue3[recoveredValue39] = recoveredValue48;
               int recoveredValue49 = (recoveredValue30 + recoveredValue11);
               int recoveredValue50 = recoveredValue49;
               int recoveredValue51 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
               int recoveredValue52 = recoveredValue32 + (1);
               int recoveredValue53 = (recoveredValue51 + recoveredValue18);
               int recoveredValue54 = (recoveredValue31 + recoveredValue53);
               int recoveredValue55 = recoveredValue54;
               int recoveredValue56 = (int)(recoveredValue50);
               int recoveredValue57 = (int)(recoveredValue55);
               int recoveredValue58 = (int)(recoveredValue52);
               int recoveredValue59 = (int)(recoveredValue52);
               recoveredValue30 = recoveredValue56;
               recoveredValue31 = recoveredValue57;
               recoveredValue32 = recoveredValue58;
               recoveredValue33 = recoveredValue59;
               continue looprecoveredValue34;
            } else {
               java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue31), (java.lang.Object)(recoveredValue3), (int)(recoveredValue30), (int)(recoveredValue18));
               int recoveredValue60 = (recoveredValue30 + recoveredValue11);
               int recoveredValue61 = recoveredValue60;
               int recoveredValue62 = ((com.spire.presentation.packages.sprgwda)(this)).spr_u201C_;
               int recoveredValue63 = recoveredValue32 + (1);
               int recoveredValue64 = (recoveredValue62 + recoveredValue18);
               int recoveredValue65 = (recoveredValue31 + recoveredValue64);
               int recoveredValue66 = recoveredValue65;
               int recoveredValue67 = (int)(recoveredValue61);
               int recoveredValue68 = (int)(recoveredValue66);
               int recoveredValue69 = (int)(recoveredValue63);
               int recoveredValue70 = (int)(recoveredValue63);
               recoveredValue30 = recoveredValue67;
               recoveredValue31 = recoveredValue68;
               recoveredValue32 = recoveredValue69;
               recoveredValue33 = recoveredValue70;
               continue looprecoveredValue34;
            }
         }
      }
   }
}
