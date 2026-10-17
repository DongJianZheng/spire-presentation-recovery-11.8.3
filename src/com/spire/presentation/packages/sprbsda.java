package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;

public class sprbsda extends sprgrda {
   private static final int spr_u201D_ = 4;
   private ColorSpace spr_u2031_ = sprbrfa.spr_u232C__u2527_/* $VF was: spr⌬┧ */();

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      throw new spreica(
         sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\\\u0015G\\Y\u0019@\u0014[\u0018\u0014\u0011A\u000f@\\Z\u0013@\\V\u0019\u0014\u001fU\u0010X\u0019P]")
      );
   }

   @Override
   public int spr_u2533__u2121_/* $VF was: spr┳℡ */(sprdrda sprdrda) {
      float f = (sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 0xFF) / 255.0F;
      float f1 = (sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 0xFF) / 255.0F;
      float f2 = (sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 0xFF) / 255.0F;
      float f3 = (sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 0xFF) / 255.0F;
      float[] afloat1 = new float[4];
      boolean flag = true;
      afloat1[0] = f;
      afloat1[1] = f1;
      afloat1[2] = f2;
      afloat1[3] = f3;
      float[] afloat = this.spr_u2031_.toRGB(afloat1);
      int i = (int)(afloat[0] * 255.0F);
      int j = (int)(afloat[1] * 255.0F);
      int k = (int)(afloat[2] * 255.0F);
      return 0xFF000000 | i << 16 | j << 8 | k;
   }

   public sprbsda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      byte[] abyte1 = ((DataBufferByte)this.spr_u2508__u2121_/* $VF was: spr┈℡ */()).getData();
      BufferedImage bufferedimage = this.spr_u2514__u2121_/* $VF was: spr└℡ */();
      if (this.spr_u00B6_ == 0 && this.spr_u203C_ == 0 && this.spr_u2026_ == bufferedimage.getWidth() && this.spr_u2018_ == bufferedimage.getHeight() && this.spr_u201C_ == 0) {
         System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);
      } else {
         int i = bufferedimage.getWidth() * 4;
         int j = this.spr_u2026_ * 4;
         int k = this.spr_u00B6_ * 4 + this.spr_u203C_ * i;
         int l = 0;

         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2018_; j1 = i1) {
            System.arraycopy(abyte, l, abyte1, k, j);
            k += i;
            i1++;
            l += this.spr_u201C_ + j;
         }
      }
   }
}
