package com.spire.presentation.packages;

public class sprzkb implements sprib {
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private sprlc spr_u2031_;

   public sprzkb(sprlc sprlc) {
      this.spr_u2031_ = sprlc;
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprjkd, IllegalArgumentException {
      if (abyte.length - j < i) {
         throw new sprjkd(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("X^C[B_\u0017IBMQNE\u000bCDX\u000bDFVG["));
      }

      long k;
      if ((k = j * 8) > this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 8 * 29L) {
         new IllegalArgumentException(sprgida.spr_u2156__u201C_/* $VF was: spr⅖“ */("k&P#Q'\u0004?A=C'LsP<\u0004?E!C6"));
      }

      int l = (int)(k / this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
      byte[] abyte1 = null;
      byte[] abyte2 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      abyte1 = abyte2;

      int i1;
      for (int j1 = i1 = 1; j1 <= l; j1 = ++i1) {
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
         this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)(i1 & 0xFF));
         this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)(i1 >> 8 & 0xFF));
         this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)(i1 >> 16 & 0xFF));
         this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)(i1 >> 24 & 0xFF));
         this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u203C_, 0, this.spr_u203C_.length);
         this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         if (j - i > abyte1.length) {
            System.arraycopy(abyte1, 0, abyte, i, abyte1.length);
            i += abyte1.length;
         } else {
            System.arraycopy(abyte1, 0, abyte, i, j - i);
         }
      }

      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   public sprlc spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(sprel sprel) {
      if (!(sprel instanceof sprxed)) {
         throw new IllegalArgumentException(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("|oq\u000bGJEJZNCNEX\u0017YRZBBENS\u000bQDE\u000b|oq\u0019pNYNEJCDE"));
      }

      sprxed sprxedx;
      sprxed sprxedx__local61_14 = sprxedx = (sprxed)sprel;
      this.spr_u201D_ = sprxedx__local61_14.spr_u2339__uFE3B_/* $VF was: spr⌹︻ */();
      this.spr_u203C_ = sprxedx__local61_14.spr_u252A_/* $VF was: spr┪ */();
   }
}
