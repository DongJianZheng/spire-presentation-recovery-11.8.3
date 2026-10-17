package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprdxe {
   private BigInteger spr_u201D_;
   private int spr_u2031_;

   public BigInteger spr_u2539__u222E_/* $VF was: spr┹∮ */() {
      sprdxe sprdxe;
      if (this.spr_u2031_ < sprhgf.spr_u2519__uFE3C_/* $VF was: spr┙︼ */().size()) {
         this.spr_u201D_ = (BigInteger)sprhgf.spr_u2519__uFE3C_/* $VF was: spr┙︼ */().get(this.spr_u2031_++);
         sprdxe = this;
      } else {
         sprdxe = this;
         this.spr_u201D_ = this.spr_u201D_.nextProbablePrime();
      }

      return sprdxe.spr_u201D_;
   }

   private sprdxe() {
      super();
      this.spr_u2031_ = 0;
   }

   public sprdxe(com.spire.presentation.packages.spreef arg0) {
      this();
   }
}
