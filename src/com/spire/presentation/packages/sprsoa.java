package com.spire.presentation.packages;

public class sprsoa {
   public byte[] spr_u203C_;
   public sprp spr_u201D_;
   public int spr_u2031_;

   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (j < 0) {
         throw new IllegalArgumentException(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011!<g&`:!$%r!r.7'34;67`;.\"5&`>%<'&(s"));
      }

      int l = 0;
      int i1 = this.spr_u203C_.length - this.spr_u2031_;
      if (j > i1) {
         System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u2031_, i1);
         l += this.spr_u201D_.spr_u2031_/* $VF was: spr‱ */(this.spr_u203C_, 0, this.spr_u203C_.length, abyte1, k);
         this.spr_u2031_ = 0;
         j -= i1;
         i += i1;
         k += l;
         int j1 = j - j % this.spr_u203C_.length;
         l += this.spr_u201D_.spr_u2031_/* $VF was: spr‱ */(abyte, i, j1, abyte1, k);
         j -= j1;
         i += j1;
      }

      if (j != 0) {
         System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u2031_, j);
         this.spr_u2031_ += j;
      }

      return l;
   }

   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) {
      int k = 0;
      this.spr_u203C_[this.spr_u2031_++] = (byte)i;
      if (this.spr_u2031_ == this.spr_u203C_.length) {
         k = this.spr_u201D_.spr_u2031_/* $VF was: spr‱ */(this.spr_u203C_, 0, this.spr_u203C_.length, abyte, j);
         this.spr_u2031_ = 0;
      }

      return k;
   }

   public sprsoa(sprp sprp, int i) {
      this.spr_u201D_ = sprp;
      if (i % sprp.spr_u203C_/* $VF was: spr‼ */() != 0) {
         throw new IllegalArgumentException(
            sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001fU\u001bF\u0018R]S\u0014Z\u0018\u0000\u0013O\t\u0000\u0010U\u0011T\u0014P\u0011E]O\u001b\u0000\u0014N\rU\t\u0000\u001fL\u0012C\u0016\u0000\u000eI\u0007E"
            )
         );
      }

      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u2031_ = 0;
   }
}
