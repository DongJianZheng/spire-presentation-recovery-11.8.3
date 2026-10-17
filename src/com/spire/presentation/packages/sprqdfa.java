package com.spire.presentation.packages;

public class sprqdfa extends sprbbfa {
   @Override
   public boolean spr_u2583__u2018_/* $VF was: spr▃‘ */(sprvsea sprvsea) {
      if (sprvsea == null) {
         throw new sprkyja(sprwwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("~!\u007f0l8N:c!l<c0\u007f"));
      }

      boolean flag = false;
      byte[] abyte1 = new byte[2];
      boolean flag1 = true;
      byte[] abyte = abyte1;
      if (sprvsea.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte) == abyte.length) {
         flag = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[0], 6) == spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((byte)33, 6)
            && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[1], 6) == spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((byte)1, 6);
      }

      return flag;
   }

   @Override
   public sprnna spr_u215C__u2018_/* $VF was: spr⅜‘ */(sprvsea sprvsea, sprvna sprvna) {
      byte[] abyte;
      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((abyte = sprbifa.spr_u2587__u00B6__uFEFF__u2014_/* $VF was: spr▇¶﻿— */(sprvsea, spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprmdfa.spr_u2020_, 6)))[0], 6)
         != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((byte)33, 6)) {
         throw new sprfbfa(
            sprvgp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "+\u0012\u001a\u000f\u0000\u0019\u0007\u0005\u0000J\u0007\u0004\u001a\u0018\u0001\u000e\u001b\t\u000b\u0018N\u0003\u001dJ\u001b\u0004\u000b\u0012\u001e\u000f\r\u001e\u000b\u000eN\f\u0001\u0018N\u001a\u0002\u000b\u0007\u0004N\u001e\u000b\u0012\u001aJ\u000b\u0012\u001a\u000f\u0000\u0019\u0007\u0005\u0000J\f\u0006\u0001\t\u0005D"
            )
         );
      }

      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[1], 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((byte)1, 6)) {
         throw new sprfbfa(sprwwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("H-y0c&d:cua4o0aud&- c0u%h6y0iuk:\u007fu}9l<cuy0u!-0u!h;~<b;-7a:n>#"));
      }

      if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[2], 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((byte)12, 6)) {
         throw new sprfbfa(
            sprvgp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "+\u0012\u001a\u000f\u0000\u0019\u0007\u0005\u0000J\f\u0006\u0001\t\u0005J\u001d\u0003\u0014\u000fN\u0003\u001dJ\u001b\u0004\u000b\u0012\u001e\u000f\r\u001e\u000b\u000eN\f\u0001\u0018N\u001a\u0002\u000b\u0007\u0004N\u001e\u000b\u0012\u001aJ\u000b\u0012\u001a\u000f\u0000\u0019\u0007\u0005\u0000J\f\u0006\u0001\t\u0005D"
            )
         );
      }

      int i = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 3);
      int j = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 5);
      int k = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 7);
      int l = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 9);
      byte b0 = abyte[11];
      byte b1 = abyte[12];
      byte b2 = abyte[13];
      byte b3 = abyte[14];
      byte[] abyte1 = sprbifa.spr_u2157__u00B6__uFEFF__u2014_/* $VF was: spr⅗¶﻿— */(sprvsea);
      return new sprmdfa(i, j, k, l, b0, b1, b2, b3, abyte1);
   }
}
