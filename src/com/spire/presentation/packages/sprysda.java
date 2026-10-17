package com.spire.presentation.packages;


import com.spire.presentation.packages.sprehea;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.spriaa;
import com.spire.presentation.packages.sprkaea;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprvzb;
import java.awt.image.DataBufferByte;

public class sprysda extends sprkaea {
   public sprysda(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public void spr_u21AE__u2121_/* $VF was: spr↮℡ */(byte[] abyte) {
      byte[] abyte1 = ((DataBufferByte)this.spr_u2508__u2121_/* $VF was: spr┈℡ */()).getData();
      if (this.spr_u00B6_ == 0
         && this.spr_u203C_ == 0
         && this.spr_u2026_ == this.spr_u2514__u2121_/* $VF was: spr└℡ */().getWidth()
         && this.spr_u2018_ == this.spr_u2514__u2121_/* $VF was: spr└℡ */().getHeight()) {
         this.spr_u2535__u2121_/* $VF was: spr┵℡ */(abyte1, abyte, 0, 0, this.spr_u2026_ * this.spr_u2018_);
      } else {
         int i = this.spr_u2514__u2121_/* $VF was: spr└℡ */().getWidth() * 4;
         int j = this.spr_u2026_ * 4;
         int k = this.spr_u00B6_ * 4 + this.spr_u203C_ * i;
         int l = 0;

         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2018_; j1 = i1) {
            this.spr_u2535__u2121_/* $VF was: spr┵℡ */(abyte1, abyte, k, l, this.spr_u2026_);
            k += i;
            i1++;
            l += this.spr_u201C_ + j;
         }
      }
   }

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      throw new spreica(sprvzb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0010d\u000b-\u0015h\fe\u0017iX`\r~\f-\u0016b\f-\u001ahXn\u0019a\u0014h\u001c,"));
   }

   private /* synthetic */ void spr_u2535__u2121_(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
        int n;
        int n2 = n = 0;
        while (n2 < arg4) {
            int n3 = arg3;
            arg1[arg3] = arg0[arg2 + 1];
            arg1[n3 + 1] = arg0[arg2 + 2];
            arg1[n3 + 2] = arg0[arg2 + 3];
            byte by = arg0[arg2];
            arg2 += 4;
            arg1[arg3 + 3] = by;
            arg3 += 4;
            n2 = ++n;
        }
    }
}
