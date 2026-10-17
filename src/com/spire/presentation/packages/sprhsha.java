package com.spire.presentation.packages;

public final class sprhsha extends sprvyha {
   public static final boolean spr_u2031_ = !sprmvha.class.desiredAssertionStatus();

   public final boolean[] spr_u201D_;

   public sprhsha() {
      super(null);
      boolean[] aboolean = new boolean[256];
      boolean flag = true;
      this.spr_u201D_ = aboolean;
   }

   @Override
   public boolean spr_u2120__u21AE__uFEFF__u2014_/* $VF was: spr℠↮﻿— */(int i) {
      return i < 256 && this.spr_u201D_[i];
   }

   public sprhsha spr_u257D__u2020_/* $VF was: spr╽† */(int i, int j) {
      if (spr_u2031_ || i >= 0 && i <= 255) {
         sprhsha sprhsha;
         label21: {
            if ((j & 2) != 0) {
               if (sprzwha.spr_u2524__u222B__uFEFF__u2014_/* $VF was: spr┤∫﻿— */(i)) {
                  sprhsha = this;
                  this.spr_u201D_[sprzwha.spr_u2030__u222B__uFEFF__u2014_/* $VF was: spr‰∫﻿— */(i)] = true;
                  this.spr_u201D_[sprzwha.spr_u2529__u21C7__uFEFF__u2014_/* $VF was: spr┩⇇﻿— */(i)] = true;
                  break label21;
               }

               if ((j & 64) != 0) {
                  this.spr_u201D_[Character.toLowerCase(i)] = true;
                  this.spr_u201D_[Character.toUpperCase(i)] = true;
               }
            }

            sprhsha = this;
         }

         sprhsha.spr_u201D_[i] = true;
         return this;
      } else {
         throw new AssertionError();
      }
   }
}
