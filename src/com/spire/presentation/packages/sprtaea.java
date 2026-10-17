package com.spire.presentation.packages;

import java.awt.image.DataBufferByte;

public class sprtaea extends sprftda {
   @Override
   public int spr_u00B6__u2121_/* $VF was: spr¶℡ */(int i) {
      return sprcmja.spr_u00AE_[i & 0xFF];
   }

   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      byte[] abyte1 = ((DataBufferByte)this.spr_u2508__u2121_/* $VF was: spr┈℡ */()).getData();
      int i = this.spr_u2514__u2121_/* $VF was: spr└℡ */().getWidth();
      int j = this.spr_u2026_;
      int k = this.spr_u00B6_ + this.spr_u203C_ * i;
      int l = 0;

      int i1;
      for (int j1 = i1 = 0; j1 < this.spr_u2018_; j1 = i1) {
         System.arraycopy(abyte, l, abyte1, k, j);
         k += i;
         i1++;
         l += this.spr_u201C_ + j;
      }
   }

   public sprtaea(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }
}
