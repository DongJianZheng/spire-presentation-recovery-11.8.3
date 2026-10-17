package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprcsk implements spryy {
   private sprkpk spr_u2026_;
   private SecureRandom spr_u203C_;
   private sprhqk spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u201D_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */())
         .append(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */(":@SQ& $#B`tb"))
         .toString();
   }

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0000[O\\\n[OI\u0000]OX\u001dN\u001f_\u0006A\b"));
      }

      if (j <= 255 && j >= 0) {
         this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, this.spr_u2026_);
         int k = this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
         byte[] abyte1;
         byte[] abyte3;
         if (j + 4 < k * 2) {
            abyte3 = new byte[k * 2];
            boolean flag2 = true;
            abyte1 = abyte3;
         } else {
            abyte3 = new byte[(j + 4) % k == 0 ? j + 4 : ((j + 4) / k + 1) * k];
            boolean flag = true;
            abyte1 = abyte3;
         }

         abyte3[0] = (byte)j;
         System.arraycopy(abyte, i, abyte1, 4, j);
         abyte3 = new byte[abyte1.length - (j + 4)];
         boolean flag1 = true;
         byte[] abyte2 = abyte3;
         this.spr_u203C_.nextBytes(abyte2);
         System.arraycopy(abyte2, 0, abyte1, j + 4, abyte2.length);
         int j1 = 0;
         abyte1[1] = (byte)(~abyte1[4]);
         abyte1[2] = (byte)(~abyte1[5]);
         abyte1[3] = (byte)(~abyte1[6]);

         for (int l = 0; j1 < abyte1.length; j1 = l) {
            this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte1, l, abyte1, l);
            l += k;
         }

         int i1;
         for (int k1 = i1 = 0; k1 < abyte1.length; k1 = i1) {
            this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte1, i1, abyte1, i1);
            i1 += k;
         }

         return abyte1;
      } else {
         throw new IllegalArgumentException(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("{{b`f5\u007f`aa2ww5tg}x2%2a}5  '5plfpa"));
      }
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u2031_ = (boolean)i;
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk = (sprbgk)sprbj;
         this.spr_u203C_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         if (!(sprbgk.spr_u25D1_/* $VF was: spr◑ */() instanceof sprkpk)) {
            throw new IllegalArgumentException(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("})l\\\u001d^\u001e8]\u000e_O]\n^\u001aF\u001dJ\u001c\u000f\u000eAOf9"));
         }

         this.spr_u2026_ = (sprkpk)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
      } else {
         if (i) {
            this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         }

         if (!(sprbj instanceof sprkpk)) {
            throw new IllegalArgumentException(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("GTV!'#$Egse2gwdg|`pa5s{2\\D"));
         }

         this.spr_u2026_ = (sprkpk)sprbj;
      }
   }

   public sprcsk(sprmr sprmr) {
      this.spr_u201D_ = new sprhqk(sprmr);
   }

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) throws sprull {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0000[O\\\n[OI\u0000]OZ\u0001X\u001dN\u001f_\u0006A\b"));
      }

      int k = this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
      if (j < 2 * k) {
         throw new sprull(sprtks.spr_u2156__u201C_/* $VF was: spr⅖“ */("{{b`f5fz}5a}}gf"));
      }

      byte[] abyte4 = new byte[j];
      byte b1 = 1;
      byte[] abyte1 = abyte4;
      abyte4 = new byte[k];
      b1 = 1;
      byte[] abyte2 = abyte4;
      System.arraycopy(abyte, i, abyte1, 0, j);
      System.arraycopy(abyte, i, abyte2, 0, abyte2.length);
      int l1 = k;
      boolean flag3 = false;
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, new sprkpk(this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */(), abyte2));

      for (int l = k; l1 < abyte1.length; l1 = l) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte1, l, abyte1, l);
         l += k;
      }

      System.arraycopy(abyte1, abyte1.length - abyte2.length, abyte2, 0, abyte2.length);
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, new sprkpk(this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */(), abyte2));
      this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte1, 0);
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, this.spr_u2026_);
      int k1 = 0;

      for (int i2 = k1; i2 < abyte1.length; i2 = k1) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte1, k1, abyte1, k1);
         k1 += k;
      }

      boolean flag = (abyte1[0] & 255) > abyte1.length - 4;
      byte[] abyte3;
      if (flag) {
         abyte4 = new byte[abyte1.length - 4];
         b1 = 1;
         abyte3 = abyte4;
         abyte4 = abyte1;
      } else {
         abyte4 = new byte[abyte1[0] & 0xFF];
         b1 = 1;
         abyte3 = abyte4;
         abyte4 = abyte1;
      }

      System.arraycopy(abyte4, 4, abyte3, 0, abyte3.length);
      int i1 = 0;

      int j1;
      for (int j2 = j1 = 0; j2 != 3; j2 = j1) {
         byte b0 = (byte)(~abyte1[1 + j1]);
         b1 = abyte1[4 + j1];
         j1++;
         i1 |= b0 ^ b1;
      }

      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte1);
      boolean flag1;
      boolean flag2;
      if (i1 != 0) {
         flag1 = true;
         flag2 = flag;
      } else {
         flag1 = false;
         flag2 = flag;
      }

      if (flag1 | flag2) {
         throw new sprull(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018]\u000e_\u001fJ\u000b\u000f\u0004J\u0016\u000f\f@\u001d]\u001a_\u001bJ\u000b"));
      } else {
         return abyte3;
      }
   }
}
