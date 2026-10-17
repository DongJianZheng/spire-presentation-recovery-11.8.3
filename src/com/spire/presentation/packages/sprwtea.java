package com.spire.presentation.packages;

public class sprwtea extends spryqea {
   @Override
   public sprhrea spr_u2554__u00A7__uFEFF__u2014_/* $VF was: spr╔§﻿— */(sprgpea sprgpea) {
      if (this.spr_u201D_ % 3 != 0) {
         throw new sprxifa(
            sprmoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("6L\u0007Q\u0000S\u0001F\u0011\u0003\u0005B\u0019F\u0001W\u0010\u0003\u0006F\u0012N\u0010M\u0001\r")
         );
      }

      int[] aint1 = new int[this.spr_u201D_ / 3];
      boolean flag1 = true;
      int[] aint = aint1;
      byte[] abyte1 = new byte[this.spr_u201D_];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (sprgpea.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length) < this.spr_u201D_) {
         throw new sprlbfa(sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cG-Z*X+M;\b,\\-M>E"));
      }

      int i = 0;

      byte b0;
      for (byte b1 = b0 = 0; b1 < this.spr_u201D_; b1 = b0) {
         int j = 0xFF000000
            | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[b0], 6) << 16
            | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[b0 + 1], 6) << 8
            | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[b0 + 2], 6);
         aint[i++] = j;
         b0 += 3;
      }

      return new sprwrea(new spriofa(aint));
   }

   @Override
   public int spr_u2583_/* $VF was: spr▃ */() {
      return 1347179589;
   }
}
