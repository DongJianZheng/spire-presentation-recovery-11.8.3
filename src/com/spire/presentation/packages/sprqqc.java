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

public class sprqqc extends KeyPairGenerator {
   public boolean spr_u2018_;
   public sprdld spr_u2020_;
   public SecureRandom spr_u2026_;
   public sprmdd spr_u203C_;
   public String spr_u201D_;
   public Object spr_u2031_ = null;

   public sprqqc() {
      super("DSTU4145");
      this.spr_u203C_ = new sprwdd();
      this.spr_u201D_ = "DSTU4145";
      this.spr_u2026_ = null;
      this.spr_u2018_ = false;
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof sprlpb) {
         sprlpb sprlpb = (sprlpb)algorithmparameterspec;
         this.spr_u2031_ = algorithmparameterspec;
         this.spr_u2020_ = new sprdld(
            new sprqid(sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */(), sprlpb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()), securerandom
         );
         this.spr_u203C_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2020_);
         this.spr_u2018_ = true;
      } else if (algorithmparameterspec instanceof ECParameterSpec) {
         ECParameterSpec ecparameterspec1;
         ECParameterSpec ecparameterspec2 = ecparameterspec1 = (ECParameterSpec)algorithmparameterspec;
         this.spr_u2031_ = algorithmparameterspec;
         sprpib sprpib;
         sprrlb sprrlb = sprijc.spr_u2520__u2022_/* $VF was: spr┠• */(
            sprpib = sprijc.spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec2.getCurve()), ecparameterspec1.getGenerator(), false
         );
         this.spr_u2020_ = new sprdld(new sprqid(sprpib, sprrlb, ecparameterspec1.getOrder(), BigInteger.valueOf(ecparameterspec1.getCofactor())), securerandom);
         this.spr_u203C_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2020_);
         this.spr_u2018_ = true;
      } else if (algorithmparameterspec instanceof ECGenParameterSpec || algorithmparameterspec instanceof sprejb) {
         String s;
         if (algorithmparameterspec instanceof ECGenParameterSpec) {
            s = ((ECGenParameterSpec)algorithmparameterspec).getName();
         } else {
            s = ((sprejb)algorithmparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
         }

         sprqid sprqid;
         if ((sprqid = sprxie.spr_u2046__u06E9_/* $VF was: spr⁆۩ */(new sprtzd(s))) == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder().insert(0, sprato.spr_u2156__u201C_/* $VF was: spr⅖“ */("o.q.u7t`y5h6\u007f`t!w% `")).append(s).toString()
            );
         }

         this.spr_u2031_ = new sprmjb(
            s,
            sprqid.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
            sprqid.spr_u2584__u2020_/* $VF was: spr▄† */(),
            sprqid.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprqid.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
            sprqid.spr_u222E__u2031_/* $VF was: spr∮‱ */()
         );
         ECParameterSpec ecparameterspec;
         sprpib sprpibx;
         sprrlb sprrlbx = sprijc.spr_u2520__u2022_/* $VF was: spr┠• */(
            sprpibx = sprijc.spr_u25A1__u2031_/* $VF was: spr□‱ */((ecparameterspec = (ECParameterSpec)this.spr_u2031_).getCurve()), ecparameterspec.getGenerator(), false
         );
         this.spr_u2020_ = new sprdld(new sprqid(sprpibx, sprrlbx, ecparameterspec.getOrder(), BigInteger.valueOf(ecparameterspec.getCofactor())), securerandom);
         this.spr_u203C_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2020_);
         this.spr_u2018_ = true;
      } else if (algorithmparameterspec == null && sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() != null) {
         sprlpb sprlpbx = sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         this.spr_u2031_ = algorithmparameterspec;
         this.spr_u2020_ = new sprdld(
            new sprqid(sprlpbx.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpbx.spr_u2584__u2020_/* $VF was: spr▄† */(), sprlpbx.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()), securerandom
         );
         this.spr_u203C_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2020_);
         this.spr_u2018_ = true;
      } else if (algorithmparameterspec == null && sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() == null) {
         throw new InvalidAlgorithmParameterException(
            sprunfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\nA\bXDD\u0005F\u0005Y\u0001@\u0001FDD\u0005G\u0017Q\u0000\u0014\u0006A\u0010\u0014\n[D]\tD\b]\u0007]\u0010w%\u0014\u0017Q\u0010"
            )
         );
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprato.spr_u2156__u201C_/* $VF was: spr⅖“ */("j!h!w%n%h`u\"p%y4:.u4:!:\u0005Y\u0010{2{-\u007f4\u007f2I0\u007f# `"))
               .append(algorithmparameterspec.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u2026_ = securerandom;
      if (this.spr_u2031_ != null) {
         try {
            this.initialize((ECGenParameterSpec)this.spr_u2031_, securerandom);
         } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
            throw new InvalidParameterException(sprunfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0001MDG\rN\u0001\u0014\n[\u0010\u0014\u0007[\nR\rS\u0011F\u0005V\bQJ"));
         }
      } else {
         throw new InvalidParameterException(sprato.spr_u2156__u201C_/* $VF was: spr⅖“ */("5t+t/m.:+\u007f9:3s:\u007fn"));
      }
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2018_) {
         throw new IllegalStateException(
            sprunfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" g0aD\u007f\u0001MDd\u0005]\u0016\u0014#Q\nQ\u0016U\u0010[\u0016\u0014\n[\u0010\u0014\rZ\r@\rU\b]\u0017Q\u0000")
         );
      }

      sprwnd sprwnd;
      sprwmd sprwmd = (sprwmd)(sprwnd = this.spr_u203C_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      spreed spreed = (spreed)sprwnd.spr_u252B_/* $VF was: spr┫ */();
      if (this.spr_u2031_ instanceof sprlpb) {
         sprlpb sprlpb = (sprlpb)this.spr_u2031_;
         sprccd sprccd = new sprccd(this.spr_u201D_, sprwmd, sprlpb);
         return new KeyPair(sprccd, new sprwvc(this.spr_u201D_, spreed, sprccd, sprlpb));
      }

      if (this.spr_u2031_ == null) {
         return new KeyPair(new sprccd(this.spr_u201D_, sprwmd), new sprwvc(this.spr_u201D_, spreed));
      }

      ECParameterSpec ecparameterspec = (ECParameterSpec)this.spr_u2031_;
      sprccd sprccdx = new sprccd(this.spr_u201D_, sprwmd, ecparameterspec);
      return new KeyPair(sprccdx, new sprwvc(this.spr_u201D_, spreed, sprccdx, ecparameterspec));
   }
}
