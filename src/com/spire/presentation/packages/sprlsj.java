package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprlsj extends sprnij {
   public int spr_u201D_ = 1024;
   public SecureRandom spr_u2031_;

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = securerandom;
   }

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      sprlsk sprlskx = new sprlsk();
      sprlsk sprlskx__local21_14 = sprlskx;
      if (this.spr_u2031_ != null) {
         sprlskx__local21_14.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u201D_, 2, this.spr_u2031_);
      } else {
         sprlskx__local21_14.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u201D_, 2, sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
      }

      spriyk spriyk = sprlskx__local21_14.spr_u2580__uFE3B_/* $VF was: spr▀︻ */();

      try {
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("5c!xA\u0018C\u001c"));
         algorithmparameters.init(
            new spryxh(new sprmsh(spriyk.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), spriyk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), spriyk.spr_u2026__u00A9_/* $VF was: spr…© */()))
         );
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprdgha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            ",AB]\u0017^\u0012A\u0010Z\u0007JBo\u000eI\r\\\u000bZ\nC2O\u0010O\u000fK\u0016K\u0010}\u0012K\u0001\u000e\u0004A\u0010\u000e%a1zQ\u001aS\u001eB^\u0003\\\u0003C\u0007Z\u0007\\BI\u0007@\u0007\\\u0003Z\u000bA\f\u0000"
         )
      );
   }
}
