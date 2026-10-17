package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbnja;
import com.spire.presentation.packages.sprcmja;
import com.spire.presentation.packages.sprehea;
import com.spire.presentation.packages.sprqiea;
import com.spire.presentation.packages.sprvkja;
@Deprecated
public class sprykea extends sprqiea {
   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      int[] aint = this.spr_u2534__u2121_/* $VF was: spr┴℡ */(false);
      this.spr_u2327__u2120_/* $VF was: spr⌧℠ */().setSamples(this.spr_u00B6_, this.spr_u203C_, this.spr_u2026_, this.spr_u2018_, 0, aint);
   }

   @Override
   public void spr_u233C__u2120_/* $VF was: spr⌼℠ */() {
      int[] aint = this.spr_u2534__u2121_/* $VF was: spr┴℡ */(true);
      this.spr_u2514__u2121_/* $VF was: spr└℡ */().setRGB(this.spr_u00B6_, this.spr_u203C_, this.spr_u2026_, this.spr_u2018_, aint, 0, this.spr_u2026_);
   }

   public sprykea(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   private /* synthetic */ int[] spr_u2534__u2121_(boolean arg0) {
        int n;
        sprykea sprykea2 = this;
        byte[] byArray = sprykea2.spr_u2557__u2121_();
        int n2 = 0;
        int n3 = 4;
        int[] nArray = new int[sprykea2.spr_u2026_ * this.spr_u2018_];
        int n4 = n = 0;
        while (n4 < nArray.length) {
            int n5 = byArray[n2] >> n3 & 0xF;
            int n6 = nArray[n] = arg0 ? this.spr_u00B6__u2121_(n5) : n5;
            if ((n + 1) % this.spr_u2026_ == 0) {
                n3 = 4;
                n2 += this.spr_u201C_ + 1;
            } else if (n3 == 0) {
                ++n2;
                n3 = 4;
            } else if (n3 == 4) {
                n3 = 0;
            }
            n4 = ++n;
        }
        return nArray;
    }

   private int spr_u00B6__u2121_(int arg0) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprcmja.spr_u201D_;
      int recoveredValue1 = recoveredValue0[arg0];
      return (int)(recoveredValue1);
   }
}
