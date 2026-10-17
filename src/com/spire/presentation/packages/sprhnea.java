package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbnja;
import com.spire.presentation.packages.sprehea;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprqiea;
import com.spire.presentation.packages.sprvkja;
@Deprecated
public class sprhnea extends sprqiea {
   private static final int spr_u2020_ = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 255, 255).spr_u2447__u2528_/* $VF was: spr⑇┨ */();
   private static final int spr_u201D_ = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 0, 0, 0).spr_u2447__u2528_/* $VF was: spr⑇┨ */();

   public sprhnea(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   @Override
   public void spr_u233C__u2120_/* $VF was: spr⌼℠ */() {
      int[] aint = this.spr_u2534__u2121_/* $VF was: spr┴℡ */(true);
      this.spr_u2514__u2121_/* $VF was: spr└℡ */().setRGB(this.spr_u00B6_, this.spr_u203C_, this.spr_u2026_, this.spr_u2018_, aint, 0, this.spr_u2026_);
   }

   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      int[] aint = this.spr_u2534__u2121_/* $VF was: spr┴℡ */(false);
      this.spr_u2327__u2120_/* $VF was: spr⌧℠ */().setSamples(this.spr_u00B6_, this.spr_u203C_, this.spr_u2026_, this.spr_u2018_, 0, aint);
   }

   private /* synthetic */ int[] spr_u2534__u2121_(boolean arg0) {
        int n;
        sprhnea sprhnea2 = this;
        byte[] byArray = sprhnea2.spr_u2557__u2121_();
        int n2 = 0;
        int n3 = 7;
        int[] nArray = new int[sprhnea2.spr_u2026_ * this.spr_u2018_];
        int n4 = n = 0;
        while (n4 < nArray.length) {
            int n5 = byArray[n2] >> n3 & 1;
            nArray[n] = arg0 ? this.spr_u00B6__u2121_(n5) : n5;
            --n3;
            if ((n + 1) % this.spr_u2026_ == 0) {
                n3 = 7;
                n2 += this.spr_u201C_ + 1;
            } else if (n3 == -1) {
                ++n2;
                n3 = 7;
            }
            n4 = ++n;
        }
        return nArray;
    }

   private int spr_u00B6__u2121_(int arg0) {
      if (arg0 != 0) {
         int recoveredValue0 = com.spire.presentation.packages.sprhnea.spr_u2020_;
         return (int)(recoveredValue0);
      } else {
         int recoveredValue1 = com.spire.presentation.packages.sprhnea.spr_u201D_;
         return (int)(recoveredValue1);
      }
   }
}
