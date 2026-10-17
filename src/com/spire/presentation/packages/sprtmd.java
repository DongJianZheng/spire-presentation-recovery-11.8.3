package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprtmd implements sprzf {
   public spreed spr_u2031_;

   @Override
   public int spr_u2588_/* $VF was: spr█ */() {
      return (this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2588_/* $VF was: spr█ */() + 7) / 8;
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      this.spr_u2031_ = (spreed)sprt;
   }

   @Override
   public BigInteger spr_u253C__uFEFF__u2014_/* $VF was: spr┼﻿— */(sprt sprt) {
      sprwmd sprwmd = (sprwmd)sprt;
      sprqid sprqid;
      BigInteger biginteger = (sprqid = ((sprwmd)sprt).spr_u25D1_/* $VF was: spr◑ */())
         .spr_u2507__u2046_/* $VF was: spr┇⁆ */()
         .multiply(this.spr_u2031_.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */())
         .mod(sprqid.spr_u2444__u00AC_/* $VF was: spr⑄¬ */());
      sprrlb sprrlb;
      if ((sprrlb = sprwmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger).spr_u253D__u203C_/* $VF was: spr┽‼ */()).spr_uFE3C__u203C_/* $VF was: spr︼‼ */()) {
         throw new IllegalStateException(
            sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0M\u001fJ\u0017J\rZYJ\n\u0003\u0017L\r\u0003\u0018\u0003\u000fB\u0015J\u001d\u0003\u0018D\u000bF\u001cN\u001cM\r\u0003\u000fB\u0015V\u001c\u0003\u001fL\u000b\u0003<`=k:"
            )
         );
      } else {
         return sprrlb.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
      }
   }
}
