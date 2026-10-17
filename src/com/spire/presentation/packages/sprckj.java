package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;

public class sprckj extends KeyPairGenerator {
   public SecureRandom spr_u201C_;
   public sprftk spr_u2018_;
   public String spr_u2020_;
   public Object spr_u2026_ = null;
   public int spr_u203C_;
   public sprqal spr_u201D_ = new sprqal();
   public boolean spr_u2031_;

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u203C_ = i;
      this.spr_u201C_ = securerandom;
      if (this.spr_u2026_ != null) {
         try {
            this.initialize((ECGenParameterSpec)this.spr_u2026_, securerandom);
         } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
            throw new InvalidParameterException(sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("w%e`o)f%<.s4<#s.z){5n!~,yn"));
         }
      } else {
         throw new InvalidParameterException(sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u001eY\u001e]\u0007\\PY\u0015KPA\u0019H\u0015\u001c"));
      }
   }

   public sprckj() {
      super("ECGOST3410");
      this.spr_u2020_ = "ECGOST3410";
      this.spr_u203C_ = 239;
      this.spr_u201C_ = null;
      this.spr_u2031_ = false;
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof sprkii) {
         sprkii sprkii = (sprkii)algorithmparameterspec;
         this.spr_u257F__u2440_/* $VF was: spr╿⑀ */(sprkii, securerandom);
      } else if (algorithmparameterspec instanceof sprrxh) {
         sprrxh sprrxh = (sprrxh)algorithmparameterspec;
         this.spr_u2026_ = algorithmparameterspec;
         this.spr_u2018_ = new sprftk(
            new sprqxk(
               sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u2584__u2020_/* $VF was: spr▄† */(), sprrxh.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprrxh.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            ),
            securerandom
         );
         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2018_);
         this.spr_u2031_ = true;
      } else if (algorithmparameterspec instanceof ECParameterSpec) {
         ECParameterSpec ecparameterspec;
         ECParameterSpec ecparameterspec1 = ecparameterspec = (ECParameterSpec)algorithmparameterspec;
         this.spr_u2026_ = algorithmparameterspec;
         sprgxh sprgxh;
         spreuh spreuh = sprnlj.spr_u06E9__u233E_/* $VF was: spr۩⌾ */(
            sprgxh = sprnlj.spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec1.getCurve()), ecparameterspec.getGenerator()
         );
         this.spr_u2018_ = new sprftk(new sprqxk(sprgxh, spreuh, ecparameterspec.getOrder(), BigInteger.valueOf(ecparameterspec.getCofactor())), securerandom);
         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2018_);
         this.spr_u2031_ = true;
      } else if (algorithmparameterspec instanceof ECGenParameterSpec || algorithmparameterspec instanceof sprwvh) {
         String s;
         sprckj sprckj;
         if (algorithmparameterspec instanceof ECGenParameterSpec) {
            s = ((ECGenParameterSpec)algorithmparameterspec).getName();
            sprckj = this;
         } else {
            s = ((sprwvh)algorithmparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
            sprckj = this;
         }

         sprckj.spr_u257F__u2440_/* $VF was: spr╿⑀ */(new sprkii(s), securerandom);
      } else if (algorithmparameterspec == null && sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() != null) {
         sprrxh sprrxhx = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         this.spr_u2026_ = algorithmparameterspec;
         this.spr_u2018_ = new sprftk(
            new sprqxk(
               sprrxhx.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
               sprrxhx.spr_u2584__u2020_/* $VF was: spr▄† */(),
               sprrxhx.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprrxhx.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            ),
            securerandom
         );
         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2018_);
         this.spr_u2031_ = true;
      } else if (algorithmparameterspec == null && sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() == null) {
         throw new InvalidAlgorithmParameterException(
            sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\\\u0005^\u001c\u0012\u0000S\u0002S\u001dW\u0004W\u0002\u0012\u0000S\u0003A\u0015VPP\u0005FP\\\u001f\u0012\u0019_\u0000^\u0019Q\u0019F3sPA\u0015F"
            )
         );
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("l!n!q%h%n`s\"v%\u007f4<.s4<!<\u0005_\u0010}2}-y4y2O0y#&`"))
               .append(algorithmparameterspec.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(
            sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w3\u0012;W\t\u0012 S\u0019@Pu\u0015\\\u0015@\u0011F\u001f@P\\\u001fFP[\u001e[\u0004[\u0011^\u0019A\u0015V")
         );
      }

      sprsil sprsil;
      sprnzk sprnzk = (sprnzk)(sprsil = this.spr_u201D_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprzuk sprzuk = (sprzuk)sprsil.spr_u252B_/* $VF was: spr┫ */();
      if (this.spr_u2026_ instanceof sprrxh) {
         sprrxh sprrxh = (sprrxh)this.spr_u2026_;
         sprxlj sprxlj = new sprxlj(this.spr_u2020_, sprnzk, sprrxh);
         return new KeyPair(sprxlj, new sprhnj(this.spr_u2020_, sprzuk, sprxlj, sprrxh));
      }

      if (this.spr_u2026_ == null) {
         return new KeyPair(new sprxlj(this.spr_u2020_, sprnzk), new sprhnj(this.spr_u2020_, sprzuk));
      }

      ECParameterSpec ecparameterspec = (ECParameterSpec)this.spr_u2026_;
      sprxlj sprxljx = new sprxlj(this.spr_u2020_, sprnzk, ecparameterspec);
      return new KeyPair(sprxljx, new sprhnj(this.spr_u2020_, sprzuk, sprxljx, ecparameterspec));
   }

   private void spr_u257F__u2440_(com.spire.presentation.packages.sprkii arg0, java.security.SecureRandom arg1) throws java.security.InvalidAlgorithmParameterException {
      com.spire.presentation.packages.sprlem recoveredValue0 = ((com.spire.presentation.packages.sprkii)(arg0)).spr_u25D1__u222B_();
      com.spire.presentation.packages.sprlem recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprhfm recoveredValue2 = com.spire.presentation.packages.spralm.spr_u21A0__u2501_((com.spire.presentation.packages.sprlem)(recoveredValue0));
      com.spire.presentation.packages.sprhfm recoveredValue3 = recoveredValue2;
      if (!(recoveredValue2 != null)) {
         java.security.InvalidAlgorithmParameterException recoveredValue12 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkwe.spr_u2156__u201C_((java.lang.String)(("5r+r/k.<#i2j%&`"))))))))).append((java.lang.Object)(recoveredValue1))))).toString())));
         throw recoveredValue12;
      }
      com.spire.presentation.packages.sprxvh recoveredValue20 = new com.spire.presentation.packages.sprxvh((java.lang.String)((com.spire.presentation.packages.spralm.spr_u251E__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue1)))), (com.spire.presentation.packages.sprgxh)((((com.spire.presentation.packages.sprhfm)(recoveredValue3)).spr_u00AC__u203C_())), (com.spire.presentation.packages.spreuh)((((com.spire.presentation.packages.sprhfm)(recoveredValue3)).spr_u2584__u2020_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue3)).spr_u2444__u00AC_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprhfm)(recoveredValue3)).spr_u2507__u2046_())), (byte[])((((com.spire.presentation.packages.sprhfm)(recoveredValue3)).spr_u222E__u2031_())));
      ((com.spire.presentation.packages.sprckj)(this)).spr_u2026_ = recoveredValue20;
      com.spire.presentation.packages.sprftk recoveredValue28 = new com.spire.presentation.packages.sprftk((com.spire.presentation.packages.sprqxk)((new com.spire.presentation.packages.sprbuk((com.spire.presentation.packages.sprqxk)((new com.spire.presentation.packages.sprxrk((com.spire.presentation.packages.sprlem)(recoveredValue1), (com.spire.presentation.packages.sprhfm)(recoveredValue3)))), (com.spire.presentation.packages.sprlem)(recoveredValue1), (com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprkii)(arg0)).spr_u2444__u222B_())), (com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprkii)(arg0)).spr_u2153__u21C6_()))))), (java.security.SecureRandom)(arg1));
      ((com.spire.presentation.packages.sprckj)(this)).spr_u2018_ = recoveredValue28;
      com.spire.presentation.packages.sprqal recoveredValue29 = ((com.spire.presentation.packages.sprckj)(this)).spr_u201D_;
      com.spire.presentation.packages.sprftk recoveredValue30 = ((com.spire.presentation.packages.sprckj)(this)).spr_u2018_;
      ((com.spire.presentation.packages.sprqal)(recoveredValue29)).spr_u253A_((com.spire.presentation.packages.sprgye)(recoveredValue30));
      ((com.spire.presentation.packages.sprckj)(this)).spr_u2031_ = ((1 & 1) != 0);
      return;
   }
}
