package com.spire.presentation.packages;

import java.security.SecureRandom;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class sprjec extends sprgkb {
   private boolean spr_u2031_ = false;

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      super.engineInit(i, securerandom);
      this.spr_u2031_ = true;
   }

   public sprjec() {
      super(sprssy.spr_u2156__u201C_/* $VF was: spr⅖“ */("r&e\u0006R\u0006"), 192, new spried());
   }

   @Override
   public javax.crypto.SecretKey engineGenerateKey() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprgkb)(this)).spr_u201D_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprjec)(this)).spr_u2031_;
         if ((recoveredValue1 ? 1 : 0) != 0) {
            javax.crypto.spec.SecretKeySpec recoveredValue6 = new javax.crypto.spec.SecretKeySpec((byte[])((((com.spire.presentation.packages.sprwed)((((com.spire.presentation.packages.sprgkb)(this)).spr_u2026_))).spr_u258B__uFE3C_())), (java.lang.String)((((com.spire.presentation.packages.sprgkb)(this)).spr_u2031_)));
            return (javax.crypto.SecretKey)(recoveredValue6);
         } else {
            com.spire.presentation.packages.sprwed recoveredValue7 = ((com.spire.presentation.packages.sprgkb)(this)).spr_u2026_;
            byte[] recoveredValue8 = ((com.spire.presentation.packages.sprwed)(recoveredValue7)).spr_u258B__uFE3C_();
            byte[] recoveredValue9 = recoveredValue8;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(recoveredValue9), (int)(16), (int)(8));
            javax.crypto.spec.SecretKeySpec recoveredValue12 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue9), (java.lang.String)((((com.spire.presentation.packages.sprgkb)(this)).spr_u2031_)));
            return (javax.crypto.SecretKey)(recoveredValue12);
         }
      } else {
         com.spire.presentation.packages.sprwed recoveredValue13 = ((com.spire.presentation.packages.sprgkb)(this)).spr_u2026_;
         com.spire.presentation.packages.sprccb recoveredValue18 = new com.spire.presentation.packages.sprccb((java.security.SecureRandom)((new java.security.SecureRandom())), (int)((((com.spire.presentation.packages.sprgkb)(this)).spr_u203C_)));
         ((com.spire.presentation.packages.sprwed)(recoveredValue13)).spr_u250D_((com.spire.presentation.packages.sprccb)(recoveredValue18));
         ((com.spire.presentation.packages.sprgkb)(this)).spr_u201D_ = ((0 & 1) != 0);
         boolean recoveredValue19 = ((com.spire.presentation.packages.sprjec)(this)).spr_u2031_;
         if ((recoveredValue19 ? 1 : 0) != 0) {
            javax.crypto.spec.SecretKeySpec recoveredValue24 = new javax.crypto.spec.SecretKeySpec((byte[])((((com.spire.presentation.packages.sprwed)((((com.spire.presentation.packages.sprgkb)(this)).spr_u2026_))).spr_u258B__uFE3C_())), (java.lang.String)((((com.spire.presentation.packages.sprgkb)(this)).spr_u2031_)));
            return (javax.crypto.SecretKey)(recoveredValue24);
         } else {
            com.spire.presentation.packages.sprwed recoveredValue25 = ((com.spire.presentation.packages.sprgkb)(this)).spr_u2026_;
            byte[] recoveredValue26 = ((com.spire.presentation.packages.sprwed)(recoveredValue25)).spr_u258B__uFE3C_();
            byte[] recoveredValue27 = recoveredValue26;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue27), (int)(0), (java.lang.Object)(recoveredValue27), (int)(16), (int)(8));
            javax.crypto.spec.SecretKeySpec recoveredValue30 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue27), (java.lang.String)((((com.spire.presentation.packages.sprgkb)(this)).spr_u2031_)));
            return (javax.crypto.SecretKey)(recoveredValue30);
         }
      }
   }
}
