package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprubd implements sprta {
   private final sprlc spr_u203C_;
   private final spruj spr_u201D_;
   private boolean spr_u2031_;

   public sprubd(spruj spruj, sprlc sprlc) {
      this.spr_u203C_ = sprlc;
      this.spr_u201D_ = spruj;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u2031_ = (boolean)i;
      sprhgb sprhgb;
      boolean flag;
      if (sprt instanceof spraed) {
         sprhgb = (sprhgb)((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
         flag = (boolean)i;
      } else {
         sprhgb = (sprhgb)sprt;
         flag = (boolean)i;
      }

      if (flag && !sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Psdtjtd:Q\u007frojhfi#Jqsu{w\u007f#Qfc-"));
      }

      if (!i && sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(
            sprytp.spr_u2156__u201C_/* $VF was: spr⅖“ */("+U\u000fY\u001bY\u001eQ\tY\u0012^]b\u0018A\bY\u000fU\u000e\u0010-E\u001f\\\u0014S]{\u0018IS")
         );
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("^P[Gsd\u007fpnPsdtfh#tln#smswsbvjif~#|lh#lfhj|jybnjum"));
      }

      byte[] abyte2 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);

      try {
         BigInteger[] abiginteger = this.spr_u2546__u2031_/* $VF was: spr╆‱ */(abyte);
         return this.spr_u201D_.spr_u252E_/* $VF was: spr┮ */(abyte1, abiginteger[0], abiginteger[1]);
      } catch (IOException ioexception) {
         return false;
      }
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(
            sprytp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "9c<t\u0014W\u0018C\tc\u0014W\u0013U\u000f\u0010\u0013_\t\u0010\u0014^\u0014D\u0014Q\u0011Y\u000eU\u0019\u0010\u001b_\u000f\u0010\u000eY\u001a^\u001cD\bB\u0018\u0010\u001aU\u0013U\u000fQ\tY\u0012^S"
            )
         );
      }

      byte[] abyte1 = new byte[this.spr_u203C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      BigInteger[] abiginteger = this.spr_u201D_.spr_u2476_/* $VF was: spr⑶ */(abyte);

      try {
         return this.spr_u2535__u2031_/* $VF was: spr┵‱ */(abiginteger[0], abiginteger[1]);
      } catch (IOException ioexception) {
         throw new IllegalStateException(sproqda.spr_u2156__u201C_/* $VF was: spr⅖“ */("om{avf:wu#\u007fmyl~f:psdtbnvhf"));
      }
   }

   private byte[] spr_u2535__u2031_(java.math.BigInteger arg0, java.math.BigInteger arg1) throws java.io.IOException {
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprooe recoveredValue4 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg0));
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue4));
      com.spire.presentation.packages.sprooe recoveredValue6 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg1));
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue6));
      com.spire.presentation.packages.sprpse recoveredValue8 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
      java.lang.String recoveredValue9 = "DER";
      byte[] recoveredValue10 = ((com.spire.presentation.packages.sprpse)(recoveredValue8)).spr_u2339__u201C_((java.lang.String)(recoveredValue9));
      return (byte[])(recoveredValue10);
   }

   private java.math.BigInteger[] spr_u2546__u2031_(byte[] arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprvva recoveredValue0 = com.spire.presentation.packages.sprvva.spr_u25D1__u2019_((byte[])(arg0));
      com.spire.presentation.packages.sprbne recoveredValue1 = (com.spire.presentation.packages.sprbne)(recoveredValue0);
      com.spire.presentation.packages.sprbne recoveredValue2 = recoveredValue1;
      java.math.BigInteger[] recoveredValue3 = new java.math.BigInteger[2];
      com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprooe recoveredValue5 = (com.spire.presentation.packages.sprooe)(recoveredValue4);
      java.math.BigInteger recoveredValue6 = ((com.spire.presentation.packages.sprooe)(recoveredValue5)).spr_u2540_();
      ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue6;
      com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprooe recoveredValue8 = (com.spire.presentation.packages.sprooe)(recoveredValue7);
      java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprooe)(recoveredValue8)).spr_u2540_();
      ((java.lang.Object[])(recoveredValue3))[1] = recoveredValue9;
      return (java.math.BigInteger[])(recoveredValue3);
   }
}
