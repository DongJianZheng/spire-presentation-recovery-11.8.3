package com.spire.presentation.packages;

public class sprwgd implements sprnk {
   private byte[] spr_u2026_;
   private sprlc spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprjkd, IllegalArgumentException {
      if (abyte.length - j < i) {
         throw new sprjkd(spramb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y%B C$\u00162C6P5DpB?YpE=W<Z"));
      }

      long k = j;
      int l = this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      if (k > 8589934591L) {
         throw new IllegalArgumentException(sprlaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00042?7>3k+.),3#g?($g'&9 ."));
      }

      int i1 = (int)((k + l - 1L) / l);
      byte[] abyte4 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      abyte4 = new byte[4];
      flag = true;
      byte[] abyte2 = abyte4;
      sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u201D_, abyte2, 0);
      int j1 = this.spr_u201D_ & -256;

      int k1;
      for (int l1 = k1 = 0; l1 < i1; l1 = ++k1) {
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2026_, 0, this.spr_u2026_.length);
         this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         if (this.spr_u2031_ != null) {
            this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
         }

         this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
         byte[] abyte3;
         if (j > l) {
            abyte3 = abyte2;
            System.arraycopy(abyte1, 0, abyte, i, l);
            i += l;
            j -= l;
         } else {
            System.arraycopy(abyte1, 0, abyte, i, j);
            abyte3 = abyte2;
         }

         if (++abyte3[3] == 0) {
            j1 += 256;
            sprtsa.spr_u2503__u2021_/* $VF was: spr┃‡ */(j1, abyte2, 0);
         }
      }

      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      return (int)k;
   }

   @Override
   public void spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(sprel sprel) {
      if (sprel instanceof sprxed) {
         sprxed sprxedx;
         sprxed sprxedx__local65_17 = sprxedx = (sprxed)sprel;
         this.spr_u2026_ = sprxedx__local65_17.spr_u2339__uFE3B_/* $VF was: spr⌹︻ */();
         this.spr_u2031_ = sprxedx__local65_17.spr_u252A_/* $VF was: spr┪ */();
      } else if (sprel instanceof sprafd) {
         sprafd sprafd = (sprafd)sprel;
         this.spr_u2026_ = sprafd.spr_u222E__u2031_/* $VF was: spr∮‱ */();
         this.spr_u2031_ = null;
      } else {
         throw new IllegalArgumentException(spramb.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0014ppF1D1[5B5D#\u0016\"S!C9D5RpP?Dp}\u0014pbq5X5D1B?D"));
      }
   }

   public sprwgd(int i, sprlc sprlc) {
      this.spr_u201D_ = i;
      this.spr_u203C_ = sprlc;
   }

   @Override
   public sprlc spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u203C_;
   }
}
