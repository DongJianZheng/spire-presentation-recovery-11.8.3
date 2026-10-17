package com.spire.presentation.packages;

import java.awt.image.DataBufferByte;

public class sprlzda extends sprkaea {
   @Override
   public void spr_u21AE__u2121_/* $VF was: spr↮℡ */(byte[] abyte) {
      byte[] abyte1 = ((DataBufferByte)this.spr_u2508__u2121_/* $VF was: spr┈℡ */()).getData();
      if (this.spr_u00B6_ == 0
         && this.spr_u203C_ == 0
         && this.spr_u2026_ == this.spr_u2514__u2121_/* $VF was: spr└℡ */().getWidth()
         && this.spr_u2018_ == this.spr_u2514__u2121_/* $VF was: spr└℡ */().getHeight()) {
         System.arraycopy(abyte1, 0, abyte, 0, abyte1.length);
      } else {
         int i = this.spr_u2514__u2121_/* $VF was: spr└℡ */().getWidth() * 4;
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

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      throw new spreica(sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003!>:w$2=?&3i:<$=w'8=w+2i4(;%2-v"));
   }

   public sprlzda(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }
}
