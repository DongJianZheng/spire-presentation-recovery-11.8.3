package com.spire.presentation.packages;

public class sprfne {
   public int spr_u203C_;
   public sprvj spr_u201D_;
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

   public sprfne(sprvj sprvj, int i) {
      this.spr_u201D_ = sprvj;
      if (i % sprvj.spr_u203C_/* $VF was: spr‼ */() != 0) {
         throw new IllegalArgumentException(
            sprlny.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"\u001a&\t%\u001d`\u001c)\u0015%O.\u00004O-\u001a,\u001b)\u001f,\n`\u0000&O)\u00010\u001a4O\"\u0003/\f+O3\u0006:\n"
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
            spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0004eB\u007fEc\u0004}\u0000+\u0004+\u000bn\u0002j\u0011b\u0013nEb\u000b{\u0010\u007fEg\u0000e\u0002\u007f\r*")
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
