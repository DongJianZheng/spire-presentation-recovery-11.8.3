package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;

public class sprcwb extends sprrkb {
   public RC2ParameterSpec spr_u2031_ = null;

   @Override
   public java.security.AlgorithmParameters engineGenerateParameters() {
      javax.crypto.spec.RC2ParameterSpec recoveredValue0 = ((com.spire.presentation.packages.sprcwb)(this)).spr_u2031_;
      if (recoveredValue0 != null) {
         try {
            java.lang.String recoveredValue1 = "RC2";
            java.lang.String recoveredValue2 = "BC";
            java.security.AlgorithmParameters recoveredValue3 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue1), (java.lang.String)(recoveredValue2));
            java.security.AlgorithmParameters recoveredValue4 = recoveredValue3;
            javax.crypto.spec.RC2ParameterSpec recoveredValue5 = ((com.spire.presentation.packages.sprcwb)(this)).spr_u2031_;
            ((java.security.AlgorithmParameters)(recoveredValue3)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue5));
            return (java.security.AlgorithmParameters)(recoveredValue4);
         } catch (java.lang.Exception recoveredValue6) {
            java.lang.RuntimeException recoveredValue9 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue6)).getMessage())));
            throw recoveredValue9;
         }
      } else {
         byte[] recoveredValue10 = new byte[8];
         byte[] recoveredValue11 = recoveredValue10;
         java.security.SecureRandom recoveredValue12 = ((com.spire.presentation.packages.sprrkb)(this)).spr_u2031_;
         if (recoveredValue12 != null) {
            java.security.SecureRandom recoveredValue13 = ((com.spire.presentation.packages.sprrkb)(this)).spr_u2031_;
            ((java.security.SecureRandom)(recoveredValue13)).nextBytes((byte[])(recoveredValue11));
            try {
               java.lang.String recoveredValue14 = "RC2";
               java.lang.String recoveredValue15 = "BC";
               java.security.AlgorithmParameters recoveredValue16 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue14), (java.lang.String)(recoveredValue15));
               java.security.AlgorithmParameters recoveredValue17 = recoveredValue16;
               javax.crypto.spec.IvParameterSpec recoveredValue19 = new javax.crypto.spec.IvParameterSpec((byte[])(recoveredValue11));
               ((java.security.AlgorithmParameters)(recoveredValue16)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue19));
               return (java.security.AlgorithmParameters)(recoveredValue17);
            } catch (java.lang.Exception recoveredValue20) {
               java.lang.RuntimeException recoveredValue23 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue20)).getMessage())));
               throw recoveredValue23;
            }
         } else {
            java.security.SecureRandom recoveredValue25 = new java.security.SecureRandom();
            ((com.spire.presentation.packages.sprrkb)(this)).spr_u2031_ = recoveredValue25;
            java.security.SecureRandom recoveredValue26 = ((com.spire.presentation.packages.sprrkb)(this)).spr_u2031_;
            ((java.security.SecureRandom)(recoveredValue26)).nextBytes((byte[])(recoveredValue11));
            try {
               java.lang.String recoveredValue27 = "RC2";
               java.lang.String recoveredValue28 = "BC";
               java.security.AlgorithmParameters recoveredValue29 = java.security.AlgorithmParameters.getInstance((java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue28));
               java.security.AlgorithmParameters recoveredValue30 = recoveredValue29;
               javax.crypto.spec.IvParameterSpec recoveredValue32 = new javax.crypto.spec.IvParameterSpec((byte[])(recoveredValue11));
               ((java.security.AlgorithmParameters)(recoveredValue29)).init((java.security.spec.AlgorithmParameterSpec)(recoveredValue32));
               return (java.security.AlgorithmParameters)(recoveredValue30);
            } catch (java.lang.Exception recoveredValue33) {
               java.lang.RuntimeException recoveredValue36 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue33)).getMessage())));
               throw recoveredValue36;
            }
         }
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof RC2ParameterSpec) {
         this.spr_u2031_ = (RC2ParameterSpec)algorithmparameterspec;
      } else {
         throw new InvalidAlgorithmParameterException(
            sprnlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "]\b3\u0014f\u0017c\ba\u0013v\u00033&\u007f\u0000|\u0015z\u0013{\nC\u0006a\u0006~\u0002g\u0002a4c\u0002pGu\baGA$!Gc\u0006a\u0006~\u0002g\u0002aGt\u0002}\u0002a\u0006g\u000e|\t="
            )
         );
      }
   }
}
