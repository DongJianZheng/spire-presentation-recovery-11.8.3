package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprgpb extends sprmqb {
   public final sprdb spr_u201D_;
   public final sprpib spr_u2031_;

   @Override
   public sprrlb spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb sprrlb, BigInteger biginteger) {
      if (!this.spr_u2031_.spr_u3181__u203C_/* $VF was: sprㆁ‼ */(sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */())) {
         throw new IllegalStateException();
      }

      BigInteger biginteger1 = sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u252D__u2013_/* $VF was: spr┭– */();
      BigInteger[] abiginteger = this.spr_u201D_.spr_u25A5__uFEFF__u2014_/* $VF was: spr▥﻿— */(biginteger.mod(biginteger1));
      BigInteger biginteger2 = abiginteger[0];
      BigInteger biginteger3 = abiginteger[1];
      sprlb sprlb = this.spr_u201D_.spr_u2592_/* $VF was: spr▒ */();
      return this.spr_u201D_.spr_u3180_()
         ? sprunb.spr_u233A__u2030_/* $VF was: spr⌺‰ */(sprrlb, biginteger2, sprlb, biginteger3)
         : sprunb.spr_u2550__u2030_/* $VF was: spr═‰ */(sprrlb, biginteger2, sprlb.spr_u233E__uFEFF__u2014_/* $VF was: spr⌾﻿— */(sprrlb), biginteger3);
   }

   public sprgpb(sprpib sprpib, sprdb sprdb) {
      if (sprpib != null && sprpib.spr_u252D__u2013_/* $VF was: spr┭– */() != null) {
         this.spr_u2031_ = sprpib;
         this.spr_u201D_ = sprdb;
      } else {
         throw new IllegalArgumentException(sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("eFNG\u000b@^Q]F\u000bTBWC\u0003@MDTE\u0003LQDV[\u0003DQOFY"));
      }
   }
}
