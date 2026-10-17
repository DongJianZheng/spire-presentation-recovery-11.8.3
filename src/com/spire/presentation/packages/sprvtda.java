package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbnja;
import com.spire.presentation.packages.sprehea;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.spriaa;
import com.spire.presentation.packages.sprrbz;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprxvda;
import java.awt.image.DataBufferByte;

public class sprvtda extends sprxvda {
   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      throw new spreica(
         sprrbz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "8\u0000\u0005\u001bL\u0005\t\u001c\u0004\u0007\bH\u0001\u001d\u001f\u001cL\u0006\u0003\u001cL\n\tH\u000f\t\u0000\u0004\t\fM"
         )
      );
   }

   public sprvtda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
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
         this.spr_uFE34__u2120_/* $VF was: spr︴℠ */(abyte, abyte1, 0, 0, this.spr_u2026_ * this.spr_u2018_);
      } else {
         int i = this.spr_u2514__u2121_/* $VF was: spr└℡ */().getWidth() * 4;
         int j = this.spr_u2026_ * 4;
         int k = this.spr_u00B6_ * 4 + this.spr_u203C_ * i;
         int l = 0;

         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2018_; j1 = i1) {
            this.spr_uFE34__u2120_/* $VF was: spr︴℠ */(abyte, abyte1, l, k, this.spr_u2026_);
            k += i;
            i1++;
            l += this.spr_u201C_ + j;
         }
      }
   }

   private /* synthetic */ void spr_uFE34__u2120_(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
        int n;
        int n2 = n = 0;
        while (n2 < arg4) {
            int n3 = arg3;
            arg1[arg3] = arg0[arg2 + 3];
            arg1[n3 + 1] = arg0[arg2];
            arg1[n3 + 2] = arg0[arg2 + 1];
            byte by = arg0[arg2 + 2];
            arg2 += 4;
            arg1[arg3 + 3] = by;
            arg3 += 4;
            n2 = ++n;
        }
    }
}
