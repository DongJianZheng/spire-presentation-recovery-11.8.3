package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.RSAKeyGenParameterSpec;

public class sprbkj extends KeyPairGenerator {
   public sprddm spr_u2018_;
   public sprlwk spr_u2020_;
   public sprzlk spr_u2026_;
   private static final sprddm spr_u203C_ = new sprddm(sprdl.spr_u2545_);
   private static final sprddm spr_u201D_ = new sprddm(sprdl.spr_u252A_, sprpen.spr_u2031_);
   public static final BigInteger spr_u2031_ = BigInteger.valueOf(65537L);

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u2026_ = new sprzlk(spr_u2031_, securerandom, i, sprfsj.spr_u2031__u233E_/* $VF was: spr‱⌾ */(i));
      this.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2026_);
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof RSAKeyGenParameterSpec)) {
         throw new InvalidAlgorithmParameterException(
            sprdfq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "a\u000fc\u000f|\u000be\u000bcN~\f{\u000br\u001a1\u0000~\u001a1\u000f1<B/Z\u000bh)t\u0000A\u000fc\u000f|\u000be\u000bc=a\u000br"
            )
         );
      }

      RSAKeyGenParameterSpec rsakeygenparameterspec = (RSAKeyGenParameterSpec)algorithmparameterspec;
      this.spr_u2026_ = new sprzlk(
         rsakeygenparameterspec.getPublicExponent(), securerandom, rsakeygenparameterspec.getKeysize(), sprfsj.spr_u2031__u233E_/* $VF was: spr‱⌾ */(2048)
      );
      this.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2026_);
   }

   public sprbkj() {
      this("RSA", spr_u201D_);
   }

   @Override
   public KeyPair generateKeyPair() {
      sprsil sprsil;
      sprkik sprkik = (sprkik)(sprsil = this.spr_u2020_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprkhk sprkhk = (sprkhk)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprbjj(this.spr_u2018_, sprkik), new sprlnj(this.spr_u2018_, sprkhk));
   }

   public sprbkj(String s, sprddm sprddm) {
      super(s);
      this.spr_u2018_ = sprddm;
      this.spr_u2020_ = new sprlwk();
      this.spr_u2026_ = new sprzlk(spr_u2031_, sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */(), 2048, sprfsj.spr_u2031__u233E_/* $VF was: spr‱⌾ */(2048));
      this.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2026_);
   }

   
       public static /* synthetic */ sprddm spr_u2584__u2022_() {
           return spr_u203C_;
       }
}
