package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class sprdhi extends spreki {
   private final spraq spr_u2031_;

   public sprdhi(String s, spraq spraq) {
      super(s);
      this.spr_u2031_ = spraq;
   }

   @Override
   public javax.crypto.SecretKey engineGenerateSecret(java.security.spec.KeySpec arg0) throws java.security.spec.InvalidKeySpecException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprdei);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         javax.crypto.spec.SecretKeySpec recoveredValue6 = new javax.crypto.spec.SecretKeySpec((byte[])((this.spr_u2020__u233E_((com.spire.presentation.packages.sprdei)(((com.spire.presentation.packages.sprdei)((java.lang.Object)(arg0)))), (com.spire.presentation.packages.spraq)((((com.spire.presentation.packages.sprdhi)(this)).spr_u2031_))))), (java.lang.String)((((com.spire.presentation.packages.sprodi)(this)).spr_u2031_)));
         return (javax.crypto.SecretKey)(recoveredValue6);
      }
      java.security.spec.InvalidKeySpecException recoveredValue10 = new java.security.spec.InvalidKeySpecException((java.lang.String)((com.spire.presentation.packages.sprttl.spr_u2156__u201C_((java.lang.String)(("N}qrkzc3Lv~@wvd"))))));
      throw recoveredValue10;
   }

   private byte[] spr_u2020__u233E_(com.spire.presentation.packages.sprdei arg0, com.spire.presentation.packages.spraq arg1) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprdei)(arg0)).spr_u2327__u2018_();
      byte[] recoveredValue1 = com.spire.presentation.packages.sprkoe.spr_u215D__u201D_((java.lang.String)(recoveredValue0));
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprdei)(arg0)).spr_u222E__u2031_();
      byte[] recoveredValue3 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue1), (byte[])(recoveredValue2));
      byte[] recoveredValue4 = recoveredValue3;
      byte[] recoveredValue5 = ((com.spire.presentation.packages.sprdei)(arg0)).spr_u2519__u2013_();
      byte[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprdei)(arg0)).spr_u2031__u2013_();
      byte[] recoveredValue8 = new byte[recoveredValue7];
      byte[] recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.spradi.spr_u2591__u233E_((com.spire.presentation.packages.spraq)(arg1), (byte[])(recoveredValue6), (byte[])(recoveredValue4), (byte[])(recoveredValue9));
      return (byte[])(recoveredValue8);
   }
}
