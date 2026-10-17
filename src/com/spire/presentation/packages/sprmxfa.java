package com.spire.presentation.packages;

import java.io.IOException;

public class sprmxfa extends spridga {
   private int spr_u252E__uFEFF__u2014_;
   private byte[] spr_u2031_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j;
      for (int k = j = 0; k < this.spr_u2031_.length; k = j) {
         int l = i + j;
         byte b0 = this.spr_u2031_[j];
         j++;
         abyte[l] = b0;
      }

      return i + this.spr_u2031_.length;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int l = 0;
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      this.spr_u2031_ = abyte1;

      for (int k = 0; l < j; l = k) {
         int i1 = k;
         byte b0 = abyte[i + k];
         k++;
         this.spr_u2031_[i1] = b0;
      }
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u252E__uFEFF__u2014_;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return this.spr_u2031_.length;
   }

   public sprmxfa(int i) {
      this.spr_u252E__uFEFF__u2014_ = i;
      this.spr_u2031_ = null;
   }
}
