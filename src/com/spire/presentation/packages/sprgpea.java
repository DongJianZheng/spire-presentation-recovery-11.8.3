package com.spire.presentation.packages;

import com.spire.presentation.ShapeAlignmentEnum;

public class sprgpea extends sprvsea {
   public sprgpea(spreen spreen, boolean i) {
      super(spreen, (boolean)i);
   }

   public int spr_u251D__u00A7__uFEFF__u2014_/* $VF was: spr┝§﻿— */() {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length) < abyte.length) {
         throw new sprlbfa(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("udCgR+XdB+DnWo\u0016oW\u007fW%"));
      } else {
         return (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[0], 6) << 24)
            + (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[1], 6) << 16)
            + (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[2], 6) << 8)
            + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[3], 6);
      }
   }

   public sprgpea(spreen spreen) {
      super(spreen);
   }

   public void spr_u253F__u00B6__uFEFF__u2014_/* $VF was: spr┿¶﻿— */(long i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 24, 10) & 255L, 10), 10
      );
      abyte[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 16, 10) & 255L, 10), 10
      );
      abyte[2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 8, 10) & 255L, 10), 10
      );
      abyte[3] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) & 255L, 10), 10);
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
   }

   public void spr_u2122__u00A7__uFEFF__u2014_/* $VF was: spr™§﻿— */(int i) {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */(i, 8) >> 8 & 0xFF, 9);
      abyte[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i, 8) & 0xFF, 9);
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
   }

   public int spr_u2510__u00B6__uFEFF__u2014_/* $VF was: spr┐¶﻿— */() {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length) < abyte.length) {
         throw new sprlbfa(sprtada.spr_u2156__u201C_/* $VF was: spr⅖“ */("w/A,P`Z/@`F%U$\u0014$U4Un"));
      } else {
         return spresca.spr_u3181__u2157_/* $VF was: sprㆁ⅗ */((spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[0], 6) << 8) + spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[1], 6), 9);
      }
   }
}
