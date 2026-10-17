package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprgxg extends sprysg {
   public final spryxg spr_u2031_;

   private byte[] spr_u201D_;

   @Override
   public byte[] spr_u2580__u2326_/* $VF was: spr▀⌦ */(byte[] abyte, byte[] abyte1, byte[] abyte2, int i, int j) throws sprtqg {
      try {
         sprmr sprmr = sprczg.spr_u233A__u2326_/* $VF was: spr⌺⌦ */(this.spr_u2026_);
         if (abyte1 != null) {
            this.spr_u201D_ = abyte1;
         } else {
            if (this.spr_u203C_ == null) {
               this.spr_u203C_ = new SecureRandom();
            }

            byte[] abyte5 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
            boolean flag1 = true;
            abyte1 = abyte5;
            this.spr_u201D_ = abyte5;
            this.spr_u203C_.nextBytes(abyte1);
         }

         sprirk sprirk = sprrxg.spr_u222F__u232B_/* $VF was: spr∯⌫ */(true, sprmr, abyte, abyte1);
         byte[] abyte4 = new byte[j];
         boolean flag = true;
         byte[] abyte3 = abyte4;
         int k = sprirk.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte2, i, j, abyte3, 0);
         k += sprirk.spr_u257E_/* $VF was: spr╾ */(abyte3, k);
         return abyte3;
      } catch (sprull sprull) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprhnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0006\u007f\u0011e\u0013h\ns\r<\u0005}\np\u0006xY<"))
               .append(sprull.getMessage())
               .toString(),
            sprull
         );
      }
   }

   @Override
   public byte[] spr_u232E__u2326_/* $VF was: spr⌮⌦ */(byte[] abyte, byte[] abyte1, int i, int j) throws sprtqg {
      return this.spr_u2580__u2326_/* $VF was: spr▀⌦ */(abyte, null, abyte1, i, j);
   }

   public sprgxg(spryxg spryxg, int i, sprsm sprsm, int j, SecureRandom securerandom, char[] achar) {
      super(i, sprsm, j, securerandom, achar);
      this.spr_u2031_ = spryxg;
   }

   @Override
   public byte[] spr_u2508__u2326_/* $VF was: spr┈⌦ */() {
      return this.spr_u201D_;
   }
}
