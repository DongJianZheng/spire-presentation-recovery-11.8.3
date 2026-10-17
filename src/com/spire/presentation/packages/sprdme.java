package com.spire.presentation.packages;

public class sprdme {
   public byte[] spr_u203C_;
   public int spr_u201D_;
   public sprvj spr_u2031_;

   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (j < 0) {
         throw new IllegalArgumentException(sprtck.spr_u2156__u201C_/* $VF was: spr⅖“ */("W6zp`w|6b24649q0u#}!qw}9d\"`wx2z0`?5"));
      }

      int l = 0;
      int i1 = this.spr_u203C_.length - this.spr_u201D_;
      if (j > i1) {
         System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u201D_, i1);
         l += this.spr_u2031_.spr_u2031_/* $VF was: spr‱ */(this.spr_u203C_, 0, this.spr_u203C_.length, abyte1, k);
         this.spr_u201D_ = 0;
         j -= i1;
         i += i1;
         k += l;
         int j1 = j - j % this.spr_u203C_.length;
         l += this.spr_u2031_.spr_u2031_/* $VF was: spr‱ */(abyte, i, j1, abyte1, k);
         j -= j1;
         i += j1;
      }

      if (j != 0) {
         System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u201D_, j);
         this.spr_u201D_ += j;
      }

      return l;
   }

   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) {
      int k = 0;
      this.spr_u203C_[this.spr_u201D_++] = (byte)i;
      if (this.spr_u201D_ == this.spr_u203C_.length) {
         k = this.spr_u2031_.spr_u2031_/* $VF was: spr‱ */(this.spr_u203C_, 0, this.spr_u203C_.length, abyte, j);
         this.spr_u201D_ = 0;
      }

      return k;
   }

   public sprdme(sprvj sprvj, int i) {
      this.spr_u2031_ = sprvj;
      if (i % sprvj.spr_u203C_/* $VF was: spr‼ */() != 0) {
         throw new IllegalArgumentException(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("[z_i\\}\u0019|Pu\\/W`M/TzU{P\u007fUj\u0019`_/PaIzM/[cVlR/JfCj"));
      }

      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u201D_ = 0;
   }
}
