package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprswca extends spruuca {
   private final String spr_u203C_;
   private final sprib spr_u201D_;
   private spreed spr_u2031_;

   @Override
   public BigInteger spr_u253C__uFEFF__u2014_/* $VF was: spr┼﻿— */(sprt sprt) {
      BigInteger biginteger = super.spr_u253C__uFEFF__u2014_/* $VF was: spr┼﻿— */(sprt);
      int i = sprhyca.spr_u252D__u215A_/* $VF was: spr┭⅚ */(this.spr_u203C_);
      sprrmd sprrmd = new sprrmd(new sprtzd(this.spr_u203C_), i, this.spr_u25CD__u2031_/* $VF was: spr◍‱ */(biginteger));
      this.spr_u201D_.spr_u222D__uFEFF__u2014_/* $VF was: spr∭﻿— */(sprrmd);
      byte[] abyte1 = new byte[i / 8];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u201D_.spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(abyte, 0, abyte.length);
      return new BigInteger(1, abyte);
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      super.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt);
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, spraed.class)) {
         sprt = ((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u2031_ = (spreed)sprt;
   }

   public sprswca(String s, sprib sprib) {
      if (s == null) {
         throw new sprkyja("algorithm");
      }

      if (sprib == null) {
         throw new sprkyja(sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("#]."));
      }

      this.spr_u203C_ = s;
      this.spr_u201D_ = sprib;
   }

   private byte[] spr_u25CD__u2031_(java.math.BigInteger arg0) {
      com.spire.presentation.packages.sprizd recoveredValue1 = new com.spire.presentation.packages.sprizd();
      com.spire.presentation.packages.spreed recoveredValue2 = this.spr_u2031_;
      com.spire.presentation.packages.sprqid recoveredValue3 = ((com.spire.presentation.packages.spreed)(recoveredValue2)).spr_u25D1_();
      com.spire.presentation.packages.sprrlb recoveredValue4 = ((com.spire.presentation.packages.sprqid)(recoveredValue3)).spr_u2584__u2020_();
      com.spire.presentation.packages.sprwtb recoveredValue5 = ((com.spire.presentation.packages.sprrlb)(recoveredValue4)).spr_u2546__uFEFF__u2014_();
      int recoveredValue6 = ((com.spire.presentation.packages.sprizd)(recoveredValue1)).spr_u2326__u21AE_((com.spire.presentation.packages.sprwtb)(recoveredValue5));
      int recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprizd recoveredValue9 = new com.spire.presentation.packages.sprizd();
      byte[] recoveredValue10 = ((com.spire.presentation.packages.sprizd)(recoveredValue9)).spr_u250D__u21AE_((java.math.BigInteger)(arg0), (int)(recoveredValue7));
      return (byte[])(recoveredValue10);
   }
}
