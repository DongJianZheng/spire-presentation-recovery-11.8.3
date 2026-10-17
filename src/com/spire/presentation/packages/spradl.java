package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public abstract class spradl implements sprzq {
   private int spr_u203C_ = 1;
   public sprdul spr_u201D_ = new sprdul(new sprjrl());
   private char[] spr_u2031_;

   @Override
   public byte[] spr_u2026__u00AC_/* $VF was: spr…¬ */(int i, sprddm sprddm, int j) throws sprlyl {
      return this.spr_u201D_.spr_u2547__u246B_/* $VF was: spr╇⑫ */(i, this.spr_u2031_, sprddm, j);
   }

   @Override
   public int spr_u2031__uFEFF__u2014_/* $VF was: spr‱﻿— */() {
      return this.spr_u203C_;
   }

   public spradl(char[] achar) {
      this.spr_u2031_ = achar;
   }

   @Override
   public char[] spr_u2522_/* $VF was: spr┢ */() {
      return this.spr_u2031_;
   }

   public spradl spr_u2533__u21A1_/* $VF was: spr┳↡ */(int i) {
      this.spr_u203C_ = i;
      return this;
   }

   public spradl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprdul(new sprpfl(s));
      return this;
   }

      public java.security.Key spr_u2031__u246B_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, byte[] arg2, byte[] arg3) throws com.spire.presentation.packages.sprlyl {
      com.spire.presentation.packages.sprdul recoveredValue0 = ((com.spire.presentation.packages.spradl)(this)).spr_u201D_;
      com.spire.presentation.packages.sprlem recoveredValue1 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
      javax.crypto.Cipher recoveredValue2 = ((com.spire.presentation.packages.sprdul)(recoveredValue0)).spr_u224B__u246B_((com.spire.presentation.packages.sprlem)(recoveredValue1));
      javax.crypto.Cipher recoveredValue3 = recoveredValue2;
      try {
         javax.crypto.spec.IvParameterSpec recoveredValue8 = new javax.crypto.spec.IvParameterSpec((byte[])((((com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)((((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_())))))).spr_u222D__u21C6_())));
         javax.crypto.spec.IvParameterSpec recoveredValue9 = recoveredValue8;
         javax.crypto.spec.SecretKeySpec recoveredValue12 = new javax.crypto.spec.SecretKeySpec((byte[])(arg2), (java.lang.String)((((javax.crypto.Cipher)(recoveredValue3)).getAlgorithm())));
         ((javax.crypto.Cipher)(recoveredValue3)).init((int)(4), (java.security.Key)(recoveredValue12), (java.security.spec.AlgorithmParameterSpec)(recoveredValue9));
         com.spire.presentation.packages.sprlem recoveredValue13 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
         java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprlem)(recoveredValue13)).spr_u2539__u2018_();
         java.security.Key recoveredValue15 = ((javax.crypto.Cipher)(recoveredValue3)).unwrap((byte[])(arg3), (java.lang.String)(recoveredValue14), (int)(3));
         return (java.security.Key)(recoveredValue15);
      } catch (java.security.GeneralSecurityException recoveredValue16) {
         com.spire.presentation.packages.sprlyl recoveredValue26 = new com.spire.presentation.packages.sprlyl((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdlca.spr_u2156__u201C_((java.lang.String)(("}\\pSqI>MlR}XmN>^qSjXpI>Xp^lDnIwRp\u001duXg\u0007>"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue16)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue16));
         throw recoveredValue26;
      }
   }


   public spradl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprdul(new sprdhl(provider));
      return this;
   }
}
