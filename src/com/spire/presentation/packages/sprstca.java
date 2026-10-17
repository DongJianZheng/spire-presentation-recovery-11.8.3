package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprstca extends sprpzca {
   private final String spr_u201D_;
   private final sprib spr_u2031_;
   private sprtnd spr_u2031_tnd;

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      super.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt);
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, spraed.class)) {
         sprt = ((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u2031_tnd = (sprtnd)sprt;
   }

   @Override
   public java.math.BigInteger spr_u253C__uFEFF__u2014_(com.spire.presentation.packages.sprt arg0) {
      java.math.BigInteger recoveredValue0 = super.spr_u253C__uFEFF__u2014_((com.spire.presentation.packages.sprt)(arg0));
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = this.spr_u201D_;
      int recoveredValue3 = com.spire.presentation.packages.sprhyca.spr_u252D__u215A_((java.lang.String)(recoveredValue2));
      int recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprrmd recoveredValue10 = new com.spire.presentation.packages.sprrmd((com.spire.presentation.packages.sprtzd)((new com.spire.presentation.packages.sprtzd((java.lang.String)((this.spr_u201D_))))), (int)(recoveredValue4), (byte[])((this.spr_u25CD__u2031_((java.math.BigInteger)(recoveredValue1)))));
      com.spire.presentation.packages.sprrmd recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprib recoveredValue12 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprib)(recoveredValue12)).spr_u222D__uFEFF__u2014_((com.spire.presentation.packages.sprel)(recoveredValue11));
      int recoveredValue13 = (recoveredValue4 / 8);
      byte[] recoveredValue14 = new byte[recoveredValue13];
      byte[] recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprib recoveredValue16 = this.spr_u2031_;
      int recoveredValue17 = recoveredValue15.length;
      int recoveredValue18 = ((com.spire.presentation.packages.sprib)(recoveredValue16)).spr_u2507__uFEFF__u2014_((byte[])(recoveredValue15), (int)(0), (int)(recoveredValue17));
      java.math.BigInteger recoveredValue20 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue15));
      return (java.math.BigInteger)(recoveredValue20);
   }

   public sprstca(String s, sprib sprib) {
      if (s == null) {
         throw new sprkyja("algorithm");
      }

      if (sprib == null) {
         throw new sprkyja(sprlrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016E\u001b"));
      }

      this.spr_u201D_ = s;
      this.spr_u2031_ = sprib;
   }

   private byte[] spr_u25CD__u2031_(java.math.BigInteger arg0) {
      com.spire.presentation.packages.sprizd recoveredValue1 = new com.spire.presentation.packages.sprizd();
      com.spire.presentation.packages.sprtnd recoveredValue2 = ((com.spire.presentation.packages.sprstca)(this)).spr_u2031_tnd;
      com.spire.presentation.packages.spreed recoveredValue3 = ((com.spire.presentation.packages.sprtnd)(recoveredValue2)).spr_u21A0__uFEFF__u2014_();
      com.spire.presentation.packages.sprqid recoveredValue4 = ((com.spire.presentation.packages.spreed)(recoveredValue3)).spr_u25D1_();
      com.spire.presentation.packages.sprrlb recoveredValue5 = ((com.spire.presentation.packages.sprqid)(recoveredValue4)).spr_u2584__u2020_();
      com.spire.presentation.packages.sprwtb recoveredValue6 = ((com.spire.presentation.packages.sprrlb)(recoveredValue5)).spr_u2546__uFEFF__u2014_();
      int recoveredValue7 = ((com.spire.presentation.packages.sprizd)(recoveredValue1)).spr_u2326__u21AE_((com.spire.presentation.packages.sprwtb)(recoveredValue6));
      int recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprizd recoveredValue10 = new com.spire.presentation.packages.sprizd();
      byte[] recoveredValue11 = ((com.spire.presentation.packages.sprizd)(recoveredValue10)).spr_u250D__u21AE_((java.math.BigInteger)(arg0), (int)(recoveredValue8));
      return (byte[])(recoveredValue11);
   }
}
