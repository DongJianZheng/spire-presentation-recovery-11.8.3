package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprmdd implements spry, sprpb {
   public SecureRandom spr_u201D_;
   public sprqid spr_u2031_;

   @Override
   public com.spire.presentation.packages.sprwnd spr_u2503_() {
      com.spire.presentation.packages.sprqid recoveredValue0 = ((com.spire.presentation.packages.sprmdd)(this)).spr_u2031_;
      java.math.BigInteger recoveredValue1 = ((com.spire.presentation.packages.sprqid)(recoveredValue0)).spr_u2444__u00AC_();
      java.math.BigInteger recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((java.math.BigInteger)(recoveredValue1)).bitLength();
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (recoveredValue3 >>> 2);
      int recoveredValue6 = recoveredValue5;
      looprecoveredValue7: while (true) {
         java.math.BigInteger recoveredValue10 = new java.math.BigInteger((int)(recoveredValue4), (java.util.Random)((((com.spire.presentation.packages.sprmdd)(this)).spr_u201D_)));
         java.math.BigInteger recoveredValue11 = recoveredValue10;
         java.math.BigInteger recoveredValue12 = com.spire.presentation.packages.sprpb.spr_u2031_;
         int recoveredValue13 = ((java.math.BigInteger)(recoveredValue10)).compareTo((java.math.BigInteger)(recoveredValue12));
         if (recoveredValue13 < 0) {
            continue looprecoveredValue7;
         } else {
            int recoveredValue14 = ((java.math.BigInteger)(recoveredValue11)).compareTo((java.math.BigInteger)(recoveredValue2));
            if (recoveredValue14 < 0) {
               int recoveredValue15 = com.spire.presentation.packages.sprotb.spr_u2592__u203B_((java.math.BigInteger)(recoveredValue11));
               if (recoveredValue15 >= recoveredValue6) {
                  com.spire.presentation.packages.spreb recoveredValue16 = ((com.spire.presentation.packages.sprmdd)(this)).spr_u257D__uFE34_();
                  com.spire.presentation.packages.sprqid recoveredValue17 = ((com.spire.presentation.packages.sprmdd)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprrlb recoveredValue18 = ((com.spire.presentation.packages.sprqid)(recoveredValue17)).spr_u2584__u2020_();
                  com.spire.presentation.packages.sprrlb recoveredValue19 = ((com.spire.presentation.packages.spreb)(recoveredValue16)).spr_u253C_((com.spire.presentation.packages.sprrlb)(recoveredValue18), (java.math.BigInteger)(recoveredValue11));
                  com.spire.presentation.packages.sprrlb recoveredValue20 = recoveredValue19;
                  com.spire.presentation.packages.sprwnd recoveredValue28 = new com.spire.presentation.packages.sprwnd((com.spire.presentation.packages.sprhgb)((new com.spire.presentation.packages.sprwmd((com.spire.presentation.packages.sprrlb)(recoveredValue20), (com.spire.presentation.packages.sprqid)((((com.spire.presentation.packages.sprmdd)(this)).spr_u2031_))))), (com.spire.presentation.packages.sprhgb)((new com.spire.presentation.packages.spreed((java.math.BigInteger)(recoveredValue11), (com.spire.presentation.packages.sprqid)((((com.spire.presentation.packages.sprmdd)(this)).spr_u2031_))))));
                  return (com.spire.presentation.packages.sprwnd)(recoveredValue28);
               } else {
                  continue looprecoveredValue7;
               }
            } else {
               continue looprecoveredValue7;
            }
         }
      }
   }

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      sprdld sprdldx;
      sprdld sprdldx__local29_14 = sprdldx = (sprdld)sprccb;
      this.spr_u201D_ = sprdldx__local29_14.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u2031_ = sprdldx__local29_14.spr_u2121__uFE3B_/* $VF was: spr℡︻ */();
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new SecureRandom();
      }
   }

   public spreb spr_u257D__uFE34_/* $VF was: spr╽︴ */() {
      return new sprelb();
   }
}
