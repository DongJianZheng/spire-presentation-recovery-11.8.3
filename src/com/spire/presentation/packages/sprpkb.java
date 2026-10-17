package com.spire.presentation.packages;

import java.util.Collection;

public class sprpkb extends sprwlb {
   private sprltd spr_u2031_;

   @Override
   public Collection spr_u2159__u2030_/* $VF was: spr⅙‰ */(sprb sprb) {
      return this.spr_u2031_.spr_u2019_/* $VF was: spr’ */(sprb);
   }

   @Override
   public void spr_u2510__u2031_/* $VF was: spr┐‱ */(sprw sprw) {
      if (!(sprw instanceof sprwpa)) {
         throw new IllegalArgumentException(sprw.toString());
      }

      this.spr_u2031_ = new sprltd(((sprwpa)sprw).spr_u2102__u2019_/* $VF was: sprℂ’ */());
   }
}
