package com.spire.presentation.packages;

public class sprnva {
   public int spr_u203C_;
   public sprp spr_u201D_;
   public byte[] spr_u2031_;

   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) {
      int k = 0;
      this.spr_u2031_[this.spr_u203C_++] = (byte)i;
      if (this.spr_u203C_ == this.spr_u2031_.length) {
         k = this.spr_u201D_.spr_u222B_/* $VF was: spr∫ */(this.spr_u2031_, 0, this.spr_u2031_.length, abyte, j);
         this.spr_u203C_ = 0;
      }

      return k;
   }

   public sprnva(sprp sprp, int i) {
      this.spr_u201D_ = sprp;
      if (i % sprp.spr_u203C_/* $VF was: spr‼ */() != 0) {
         throw new IllegalArgumentException(
            sprfoo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0016\\\u0012O\u0011[TZ\u001dS\u0011\t\u001aF\u0000\t\u0019\\\u0018]\u001dY\u0018LTF\u0012\t\u001dG\u0004\\\u0000\t\u0016E\u001bJ\u001f\t\u0007@\u000eL"
            )
         );
      }

      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = 0;
   }

   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (j < 0) {
         throw new IllegalArgumentException(
            sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "%\u0014\bR\u0012U\u000e\u0014\u0010\u0010F\u0014F\u001b\u0003\u0012\u0007\u0001\u000f\u0003\u0003U\u000f\u001b\u0016\u0000\u0012U\n\u0010\b\u0012\u0012\u001dG"
            )
         );
      }

      int l = 0;
      int i1 = this.spr_u2031_.length - this.spr_u203C_;
      if (j > i1) {
         System.arraycopy(abyte, i, this.spr_u2031_, this.spr_u203C_, i1);
         l += this.spr_u201D_.spr_u222B_/* $VF was: spr∫ */(this.spr_u2031_, 0, this.spr_u2031_.length, abyte1, k);
         this.spr_u203C_ = 0;
         j -= i1;
         i += i1;
         k += l;
         int j1 = j - j % this.spr_u2031_.length;
         l += this.spr_u201D_.spr_u222B_/* $VF was: spr∫ */(abyte, i, j1, abyte1, k);
         j -= j1;
         i += j1;
      }

      if (j != 0) {
         System.arraycopy(abyte, i, this.spr_u2031_, this.spr_u203C_, j);
         this.spr_u203C_ += j;
      }

      return l;
   }
}
