package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprvzk implements sprii {
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(1L);
   private sprcyk spr_u2031_;

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u2031_ = (sprcyk)sprgye;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(
            sprvmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u0015\u001d\r9?\u001b#2"),
            sprrkl.spr_u2446__u246B_/* $VF was: spr⑆⑫ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */()),
            this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */(),
            spriil.spr_u2018_
         )
      );
   }

   @Override
   public com.spire.presentation.packages.sprsil spr_u2503_() {
      com.spire.presentation.packages.sprcyk recoveredValue0 = this.spr_u2031_;
      com.spire.presentation.packages.sprmqk recoveredValue1 = ((com.spire.presentation.packages.sprcyk)(recoveredValue0)).spr_u25D1_();
      com.spire.presentation.packages.sprmqk recoveredValue2 = recoveredValue1;
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprmqk)(recoveredValue1)).spr_u322C__u20DD_();
      com.spire.presentation.packages.sprcyk recoveredValue4 = this.spr_u2031_;
      java.security.SecureRandom recoveredValue5 = ((com.spire.presentation.packages.sprcyk)(recoveredValue4)).spr_u257D__u2046_();
      java.math.BigInteger recoveredValue6 = com.spire.presentation.packages.sprvzk.spr_u2326__uFE3C_((java.math.BigInteger)(recoveredValue3), (java.security.SecureRandom)(recoveredValue5));
      java.math.BigInteger recoveredValue7 = recoveredValue6;
      java.math.BigInteger recoveredValue8 = ((com.spire.presentation.packages.sprmqk)(recoveredValue1)).spr_u2523__u2046_();
      java.math.BigInteger recoveredValue9 = ((com.spire.presentation.packages.sprmqk)(recoveredValue2)).spr_u2584__u2020_();
      java.math.BigInteger recoveredValue10 = com.spire.presentation.packages.sprvzk.spr_u21C7__uFE3C_((java.math.BigInteger)(recoveredValue8), (java.math.BigInteger)(recoveredValue9), (java.math.BigInteger)(recoveredValue7));
      java.math.BigInteger recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprsil recoveredValue17 = new com.spire.presentation.packages.sprsil((com.spire.presentation.packages.spryye)((new com.spire.presentation.packages.sprytk((java.math.BigInteger)(recoveredValue11), (com.spire.presentation.packages.sprmqk)(recoveredValue2)))), (com.spire.presentation.packages.spryye)((new com.spire.presentation.packages.sprusk((java.math.BigInteger)(recoveredValue7), (com.spire.presentation.packages.sprmqk)(recoveredValue2)))));
      return (com.spire.presentation.packages.sprsil)(recoveredValue17);
   }

   private static java.math.BigInteger spr_u21C7__uFE3C_(java.math.BigInteger arg0, java.math.BigInteger arg1, java.math.BigInteger arg2) {
      java.math.BigInteger recoveredValue0 = ((java.math.BigInteger)(arg1)).modPow((java.math.BigInteger)(arg2), (java.math.BigInteger)(arg0));
      return recoveredValue0;
   }

   private static java.math.BigInteger spr_u2326__uFE3C_(java.math.BigInteger arg0, java.security.SecureRandom arg1) {
      int recoveredValue0 = ((java.math.BigInteger)(arg0)).bitLength();
      int recoveredValue1 = (recoveredValue0 >>> 2);
      int recoveredValue2 = recoveredValue1;
      looprecoveredValue3: while (true) {
         java.math.BigInteger recoveredValue4 = com.spire.presentation.packages.sprvzk.spr_u201D_;
         java.math.BigInteger recoveredValue5 = com.spire.presentation.packages.sprvzk.spr_u201D_;
         java.math.BigInteger recoveredValue6 = ((java.math.BigInteger)(arg0)).subtract((java.math.BigInteger)(recoveredValue5));
         java.math.BigInteger recoveredValue7 = com.spire.presentation.packages.sprhdf.spr_u2109__u201D_((java.math.BigInteger)(recoveredValue4), (java.math.BigInteger)(recoveredValue6), (java.security.SecureRandom)(arg1));
         java.math.BigInteger recoveredValue8 = recoveredValue7;
         int recoveredValue9 = com.spire.presentation.packages.sprdvh.spr_u2592__u203B_((java.math.BigInteger)(recoveredValue7));
         if (recoveredValue9 < recoveredValue2) {
            continue looprecoveredValue3;
         } else {
            return (java.math.BigInteger)(recoveredValue8);
         }
      }
   }
}
