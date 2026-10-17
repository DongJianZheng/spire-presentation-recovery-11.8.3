package com.spire.presentation.packages;

import java.math.BigInteger;

public class spreoh extends sprcph {
   public final sprzh spr_u201D_;
   public final sprgxh spr_u2031_;

   public spreoh(sprgxh sprgxh, sprzh sprzh) {
      if (sprgxh != null && sprgxh.spr_u252D__u2013_/* $VF was: spr┭– */() != null) {
         this.spr_u2031_ = sprgxh;
         this.spr_u201D_ = sprzh;
      } else {
         throw new IllegalArgumentException(sprbgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f)'(b/7>4)b;+8*l)\"-;,l%>-92l->&)0"));
      }
   }

   @Override
   public spreuh spr_u2535__u233B_/* $VF was: spr┵⌻ */(spreuh spreuh, BigInteger biginteger) {
      if (!this.spr_u2031_.spr_u232C__u233C_/* $VF was: spr⌬⌼ */(spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */())) {
         throw new IllegalStateException();
      }

      BigInteger biginteger1 = spreuh.spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u252D__u2013_/* $VF was: spr┭– */();
      BigInteger[] abiginteger = this.spr_u201D_.spr_u25A5__uFEFF__u2014_/* $VF was: spr▥﻿— */(biginteger.mod(biginteger1));
      BigInteger biginteger2 = abiginteger[0];
      BigInteger biginteger3 = abiginteger[1];
      if (this.spr_u201D_.spr_u3180_()) {
         return sprmvh.spr_u2327__u233B_/* $VF was: spr⌧⌻ */(this.spr_u201D_, spreuh, biginteger2, biginteger3);
      }

      spreuh spreuhx = sprqvh.spr_u25D0__u233B_/* $VF was: spr◐⌻ */(this.spr_u201D_, spreuh);
      return sprmvh.spr_u251D__u233C_/* $VF was: spr┝⌼ */(spreuh, biginteger2, spreuhx, biginteger3);
   }
}
