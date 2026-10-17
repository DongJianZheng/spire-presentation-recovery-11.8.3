package com.spire.presentation.packages;

public class sprxqha extends sprekha {
   public final int spr_u203C_;
   public final int spr_u201D_;
   public final sprmvha spr_u2031_;

   @Override
   public boolean spr_u2120__u21AE__uFEFF__u2014_/* $VF was: spr℠↮﻿— */(int i) {
      if (sprmvha.spr_u246B__u222B__uFEFF__u2014_/* $VF was: spr⑫∫﻿— */(this.spr_u203C_, i, this.spr_u201D_)) {
         return true;
      }

      int j = Character.toUpperCase(i);
      return sprmvha.spr_u246B__u222B__uFEFF__u2014_/* $VF was: spr⑫∫﻿— */(this.spr_u203C_, j, this.spr_u201D_)
         || sprmvha.spr_u246B__u222B__uFEFF__u2014_/* $VF was: spr⑫∫﻿— */(this.spr_u203C_, Character.toLowerCase(j), this.spr_u201D_);
   }

   public sprxqha(sprmvha sprmvha, int i, int j) {
      super(null);
      this.spr_u2031_ = sprmvha;
      this.spr_u203C_ = i;
      this.spr_u201D_ = j;
   }
}
