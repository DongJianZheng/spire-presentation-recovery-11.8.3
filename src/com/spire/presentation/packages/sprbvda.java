package com.spire.presentation.packages;

import java.awt.image.DataBufferByte;

public class sprbvda extends sprxvda {
   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      throw new spreica(sprssp.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u001f`\u0004)\u001al\u0003a\u0018mWd\u0002z\u0003)\u0019f\u0003)\u0015lWj\u0016e\u001bl\u0013("));
   }

   public sprbvda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      byte[] abyte1 = ((DataBufferByte)this.spr_u2508__u2121_/* $VF was: spr┈℡ */()).getData();
      if (this.spr_u00B6_ == 0
         && this.spr_u203C_ == 0
         && this.spr_u2026_ == this.spr_u2514__u2121_/* $VF was: spr└℡ */().getWidth()
         && this.spr_u2018_ == this.spr_u2514__u2121_/* $VF was: spr└℡ */().getHeight()) {
         System.arraycopy(abyte, 0, abyte1, 0, abyte.length);
      } else {
         int i = this.spr_u2514__u2121_/* $VF was: spr└℡ */().getWidth() * 4;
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
