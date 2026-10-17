package com.spire.presentation.packages;

public class sprzada {
   public byte[] spr_u203C_;
   public int spr_u201D_;
   public sprnaa spr_u2031_;

   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (j < 0) {
         throw new sprquha(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004N)\b3\u000f/N1JgNgA\"H&[.Y\"\u000f.A7Z3\u000f+J)H3Gf"));
      }

      int l = 0;
      int i1 = this.spr_u203C_.length - this.spr_u201D_;
      if (j > i1) {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), this.spr_u201D_, i1);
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
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), this.spr_u201D_, j);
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

   public sprzada(sprnaa sprnaa, int i) {
      this.spr_u2031_ = sprnaa;
      if (i % sprnaa.spr_u203C_/* $VF was: spr‼ */() != 0) {
         throw new sprquha(sprtno.spr_u2156__u201C_/* $VF was: spr⅖“ */("(g,t/`ja#h/2$}>2'g&f#b&wj},2#|:g>2(~%q!29{0w"));
      }

      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }
}
