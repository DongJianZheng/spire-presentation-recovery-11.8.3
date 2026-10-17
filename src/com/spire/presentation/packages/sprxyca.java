package com.spire.presentation.packages;

public class sprxyca {
   public int spr_u203C_;
   public byte[] spr_u201D_;
   public sprnaa spr_u2031_;

   public sprxyca(sprnaa sprnaa, int i) {
      this.spr_u2031_ = sprnaa;
      if (i % sprnaa.spr_u203C_/* $VF was: spr‼ */() != 0) {
         throw new sprquha(sprcxm.spr_u2156__u201C_/* $VF was: spr⅖“ */("@,D?G+\u0002*K#GyL6VyO,N-K)N<\u00026DyK7R,Vy@5M:IyQ0X<"));
      }

      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }

   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) {
      int k = 0;
      this.spr_u201D_[this.spr_u203C_++] = (byte)i;
      if (this.spr_u203C_ == this.spr_u201D_.length) {
         k = this.spr_u2031_.spr_u222B_/* $VF was: spr∫ */(this.spr_u201D_, 0, this.spr_u201D_.length, abyte, j);
         this.spr_u203C_ = 0;
      }

      return k;
   }

   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (j < 0) {
         throw new sprquha(
            sprgny.spr_u2156__u201C_/* $VF was: spr⅖“ */(",m\u0001+\u001b,\u0007m\u0019iOmOb\nk\u000ex\u0006z\n,\u0006b\u001fy\u001b,\u0003i\u0001k\u001bdN")
         );
      }

      int l = 0;
      int i1 = this.spr_u201D_.length - this.spr_u203C_;
      if (j > i1) {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), this.spr_u203C_, i1);
         l += this.spr_u2031_.spr_u222B_/* $VF was: spr∫ */(this.spr_u201D_, 0, this.spr_u201D_.length, abyte1, k);
         this.spr_u203C_ = 0;
         j -= i1;
         i += i1;
         k += l;
         int j1 = j - j % this.spr_u201D_.length;
         l += this.spr_u2031_.spr_u222B_/* $VF was: spr∫ */(abyte, i, j1, abyte1, k);
         j -= j1;
         i += j1;
      }

      if (j != 0) {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), this.spr_u203C_, j);
         this.spr_u203C_ += j;
      }

      return l;
   }
}
