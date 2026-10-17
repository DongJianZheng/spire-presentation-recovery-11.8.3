package com.spire.presentation.packages;

import java.security.SecureRandom;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class sprxui extends sprkai {
   private boolean spr_u2031_ = false;

   public sprxui() {
      super(spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("mhzHMH"), 192, new sprtsk());
   }

   @Override
   public javax.crypto.SecretKey engineGenerateKey() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprkai)(this)).spr_u2020_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprxui)(this)).spr_u2031_;
         if ((recoveredValue1 ? 1 : 0) != 0) {
            javax.crypto.spec.SecretKeySpec recoveredValue6 = new javax.crypto.spec.SecretKeySpec((byte[])((((com.spire.presentation.packages.sprjyk)((((com.spire.presentation.packages.sprkai)(this)).spr_u2026_))).spr_u258B__uFE3C_())), (java.lang.String)((((com.spire.presentation.packages.sprkai)(this)).spr_u2031_)));
            return (javax.crypto.SecretKey)(recoveredValue6);
         } else {
            com.spire.presentation.packages.sprjyk recoveredValue7 = ((com.spire.presentation.packages.sprkai)(this)).spr_u2026_;
            byte[] recoveredValue8 = ((com.spire.presentation.packages.sprjyk)(recoveredValue7)).spr_u258B__uFE3C_();
            byte[] recoveredValue9 = recoveredValue8;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(recoveredValue9), (int)(16), (int)(8));
            javax.crypto.spec.SecretKeySpec recoveredValue12 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue9), (java.lang.String)((((com.spire.presentation.packages.sprkai)(this)).spr_u2031_)));
            return (javax.crypto.SecretKey)(recoveredValue12);
         }
      } else {
         com.spire.presentation.packages.sprjyk recoveredValue13 = ((com.spire.presentation.packages.sprkai)(this)).spr_u2026_;
         com.spire.presentation.packages.sprgye recoveredValue17 = new com.spire.presentation.packages.sprgye((java.security.SecureRandom)((com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_())), (int)((((com.spire.presentation.packages.sprkai)(this)).spr_u203C_)));
         ((com.spire.presentation.packages.sprjyk)(recoveredValue13)).spr_u253A_((com.spire.presentation.packages.sprgye)(recoveredValue17));
         ((com.spire.presentation.packages.sprkai)(this)).spr_u2020_ = ((0 & 1) != 0);
         boolean recoveredValue18 = ((com.spire.presentation.packages.sprxui)(this)).spr_u2031_;
         if ((recoveredValue18 ? 1 : 0) != 0) {
            javax.crypto.spec.SecretKeySpec recoveredValue23 = new javax.crypto.spec.SecretKeySpec((byte[])((((com.spire.presentation.packages.sprjyk)((((com.spire.presentation.packages.sprkai)(this)).spr_u2026_))).spr_u258B__uFE3C_())), (java.lang.String)((((com.spire.presentation.packages.sprkai)(this)).spr_u2031_)));
            return (javax.crypto.SecretKey)(recoveredValue23);
         } else {
            com.spire.presentation.packages.sprjyk recoveredValue24 = ((com.spire.presentation.packages.sprkai)(this)).spr_u2026_;
            byte[] recoveredValue25 = ((com.spire.presentation.packages.sprjyk)(recoveredValue24)).spr_u258B__uFE3C_();
            byte[] recoveredValue26 = recoveredValue25;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(0), (java.lang.Object)(recoveredValue26), (int)(16), (int)(8));
            javax.crypto.spec.SecretKeySpec recoveredValue29 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue26), (java.lang.String)((((com.spire.presentation.packages.sprkai)(this)).spr_u2031_)));
            return (javax.crypto.SecretKey)(recoveredValue29);
         }
      }
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      super.engineInit(i, securerandom);
      this.spr_u2031_ = true;
   }
}
