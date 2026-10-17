package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;

public class sprqsda extends sprnwda {
   private static final int spr_u201D_ = 4;
   private ColorSpace spr_u2031_ = sprbrfa.spr_u232C__u2527_/* $VF was: spr⌬┧ */();

   @Override
   public void spr_u252A__u2121_/* $VF was: spr┪℡ */(int i, sprdrda sprdrda) {
      float f = (i >> 16 & 0xFF) / 255.0F;
      float f1 = (i >> 8 & 0xFF) / 255.0F;
      float f2 = (i & 0xFF) / 255.0F;
      float[] afloat1 = new float[3];
      boolean flag = true;
      afloat1[0] = f;
      afloat1[1] = f1;
      afloat1[2] = f2;
      float[] afloat;
      afloat1 = afloat = this.spr_u2031_.fromRGB(afloat1);
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */((byte)(afloat[0] * 255.0F));
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */((byte)(afloat[1] * 255.0F));
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */((byte)(afloat[2] * 255.0F));
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */((byte)(afloat1[3] * 255.0F));
   }

   @Override
   public int spr_u2500__u2121_/* $VF was: spr─℡ */(int i) {
      return i;
   }

   @Override
   public void spr_u21AE__u2121_/* $VF was: spr↮℡ */(byte[] abyte) {
      byte[] abyte1 = ((DataBufferByte)this.spr_u2508__u2121_/* $VF was: spr┈℡ */()).getData();
      BufferedImage bufferedimage = this.spr_u2514__u2121_/* $VF was: spr└℡ */();
      if (this.spr_u00B6_ == 0 && this.spr_u203C_ == 0 && this.spr_u2026_ == bufferedimage.getWidth() && this.spr_u2018_ == bufferedimage.getHeight() && this.spr_u201C_ == 0) {
         System.arraycopy(abyte1, 0, abyte, 0, abyte1.length);
      } else {
         int i = bufferedimage.getWidth() * 4;
         int j = this.spr_u2026_ * 4;
         int k = this.spr_u00B6_ * 4 + this.spr_u203C_ * i;
         int l = 0;

         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2018_; j1 = i1) {
            System.arraycopy(abyte1, k, abyte, l, j);
            k += i;
            i1++;
            l += this.spr_u201C_ + j;
         }
      }
   }

   public sprqsda(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      throw new spreica(sprttn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cX!Ch]-D _,\u0010%E;Dh^'DhR-\u0010+Q$\\-Ti"));
   }
}
