package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprtsg extends sprdah {
   public sprtsg(char[] achar, sprsm sprsm, int i) {
      super(achar, sprsm, i);
   }

   @Override
   public byte[] spr_u2508__u232B_/* $VF was: spr┈⌫ */(int i, byte[] abyte, byte[] abyte1) throws sprtqg {
      try {
         sprmr sprmr = sprczg.spr_u233A__u2326_/* $VF was: spr⌺⌦ */(i);
         byte[] abyte4 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
         boolean flag1 = true;
         sprirk sprirk = sprrxg.spr_u222F__u232B_/* $VF was: spr∯⌫ */(true, sprmr, abyte, abyte4);
         byte[] abyte3 = new byte[abyte1.length];
         boolean flag = true;
         byte[] abyte2 = abyte3;
         int j = sprirk.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte1, 0, abyte1.length, abyte2, 0);
         j += sprirk.spr_u257E_/* $VF was: spr╾ */(abyte2, j);
         return abyte2;
      } catch (sprull sprull) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprkro.spr_u2156__u201C_/* $VF was: spr⅖“ */("FN@RZPWILN\u0003FBIOEG\u001a\u0003")).append(sprull.getMessage()).toString(),
            sprull
         );
      }
   }

   public sprtsg(char[] achar, sprmjm sprmjm) {
      super(achar, sprmjm);
   }

   public sprtsg(char[] achar, int i) {
      super(achar, new sprzvg(), i);
   }

   public sprtsg(char[] achar, sprsm sprsm) {
      super(achar, sprsm);
   }

   public sprtsg(char[] achar) {
      this(achar, new sprzvg());
   }

   @Override
   public sprdah spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      super.spr_u2159__u2042_/* $VF was: spr⅙⁂ */(securerandom);
      return this;
   }
}
