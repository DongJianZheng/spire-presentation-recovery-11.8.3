package com.spire.presentation.packages;

public class spruuha extends sprekha {
   public final int spr_u203C_;
   public final sprmvha spr_u201D_;
   public final int spr_u2031_;

   public spruuha(sprmvha sprmvha, int i, int j) {
      super(null);
      this.spr_u201D_ = sprmvha;
      this.spr_u203C_ = i;
      this.spr_u2031_ = j;
   }

   @Override
   public boolean spr_u2120__u21AE__uFEFF__u2014_/* $VF was: spr℠↮﻿— */(int i) {
      return sprmvha.spr_u246B__u222B__uFEFF__u2014_/* $VF was: spr⑫∫﻿— */(this.spr_u203C_, i, this.spr_u2031_)
         || sprzwha.spr_u2524__u222B__uFEFF__u2014_/* $VF was: spr┤∫﻿— */(i)
            && (
               sprmvha.spr_u246B__u222B__uFEFF__u2014_/* $VF was: spr⑫∫﻿— */(this.spr_u203C_, sprzwha.spr_u2030__u222B__uFEFF__u2014_/* $VF was: spr‰∫﻿— */(i), this.spr_u2031_)
                  || sprmvha.spr_u246B__u222B__uFEFF__u2014_/* $VF was: spr⑫∫﻿— */(this.spr_u203C_, sprzwha.spr_u2529__u21C7__uFEFF__u2014_/* $VF was: spr┩⇇﻿— */(i), this.spr_u2031_)
            );
   }
}
