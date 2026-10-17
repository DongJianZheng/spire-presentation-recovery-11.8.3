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

public class spranc extends KeyPairGenerator {
   public SecureRandom spr_u201C_;
   public sprdld spr_u2018_;
   public int spr_u2020_;
   public String spr_u2026_;
   public boolean spr_u203C_;
   public Object spr_u201D_ = null;
   public sprmdd spr_u2031_ = new sprmdd();

   public spranc() {
      super("ECGOST3410");
      this.spr_u2026_ = "ECGOST3410";
      this.spr_u2020_ = 239;
      this.spr_u201C_ = null;
      this.spr_u203C_ = false;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u203C_) {
         throw new IllegalStateException(sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fxip,Bik(R;\u001b\u000e^'^;Z=T;\u001b'T=\u001b U O Z%R:^-"));
      }

      sprwnd sprwnd;
      sprwmd sprwmd = (sprwmd)(sprwnd = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      spreed spreed = (spreed)sprwnd.spr_u252B_/* $VF was: spr┫ */();
      if (this.spr_u201D_ instanceof sprlpb) {
         sprlpb sprlpb = (sprlpb)this.spr_u201D_;
         sprhkc sprhkc = new sprhkc(this.spr_u2026_, sprwmd, sprlpb);
         return new KeyPair(sprhkc, new sprflc(this.spr_u2026_, spreed, sprhkc, sprlpb));
      }

      if (this.spr_u201D_ == null) {
         return new KeyPair(new sprhkc(this.spr_u2026_, sprwmd), new sprflc(this.spr_u2026_, spreed));
      }

      ECParameterSpec ecparameterspec = (ECParameterSpec)this.spr_u201D_;
      sprhkc sprhkcx = new sprhkc(this.spr_u2026_, sprwmd, ecparameterspec);
      return new KeyPair(sprhkcx, new sprflc(this.spr_u2026_, spreed, sprhkcx, ecparameterspec));
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u2020_ = i;
      this.spr_u201C_ = securerandom;
      if (this.spr_u201D_ != null) {
         try {
            this.initialize((ECGenParameterSpec)this.spr_u201D_, securerandom);
         } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
            throw new InvalidParameterException(
               sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017U\u0005\u0010\u000fY\u0006U\\^\u0013D\\S\u0013^\u001aY\u001bE\u000eQ\u001e\\\u0019\u001e")
            );
         }
      } else {
         throw new InvalidParameterException(sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("<U\"U&L'\u001b\"^0\u001b:R3^g"));
      }
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof sprlpb) {
         sprlpb sprlpb = (sprlpb)algorithmparameterspec;
         this.spr_u201D_ = algorithmparameterspec;
         this.spr_u2018_ = new sprdld(
            new sprqid(sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpb.spr_u2584__u2020_/* $VF was: spr▄† */(), sprlpb.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()), securerandom
         );
         this.spr_u2031_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2018_);
         this.spr_u203C_ = true;
      } else if (algorithmparameterspec instanceof ECParameterSpec) {
         ECParameterSpec ecparameterspec1;
         ECParameterSpec ecparameterspec2 = ecparameterspec1 = (ECParameterSpec)algorithmparameterspec;
         this.spr_u201D_ = algorithmparameterspec;
         sprpib sprpib;
         sprrlb sprrlb = sprijc.spr_u2520__u2022_/* $VF was: spr┠• */(
            sprpib = sprijc.spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec2.getCurve()), ecparameterspec1.getGenerator(), false
         );
         this.spr_u2018_ = new sprdld(new sprqid(sprpib, sprrlb, ecparameterspec1.getOrder(), BigInteger.valueOf(ecparameterspec1.getCofactor())), securerandom);
         this.spr_u2031_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2018_);
         this.spr_u203C_ = true;
      } else if (algorithmparameterspec instanceof ECGenParameterSpec || algorithmparameterspec instanceof sprejb) {
         sprqid sprqid;
         String s;
         if ((
               sprqid = sprste.spr_u2507__u06E9_/* $VF was: spr┇۩ */(
                  algorithmparameterspec instanceof ECGenParameterSpec
                     ? (s = ((ECGenParameterSpec)algorithmparameterspec).getName())
                     : (s = ((sprejb)algorithmparameterspec).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
               )
            )
            == null) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t^\u0017^\u0013G\u0012\u0010\u001fE\u000eF\u0019\u0010\u0012Q\u0011UF\u0010"))
                  .append(s)
                  .toString()
            );
         }

         this.spr_u201D_ = new sprmjb(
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
            sprpibx = sprijc.spr_u25A1__u2031_/* $VF was: spr□‱ */((ecparameterspec = (ECParameterSpec)this.spr_u201D_).getCurve()), ecparameterspec.getGenerator(), false
         );
         this.spr_u2018_ = new sprdld(new sprqid(sprpibx, sprrlbx, ecparameterspec.getOrder(), BigInteger.valueOf(ecparameterspec.getCofactor())), securerandom);
         this.spr_u2031_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2018_);
         this.spr_u203C_ = true;
      } else if (algorithmparameterspec == null && sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() != null) {
         sprlpb sprlpbx = sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         this.spr_u201D_ = algorithmparameterspec;
         this.spr_u2018_ = new sprdld(
            new sprqid(sprlpbx.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpbx.spr_u2584__u2020_/* $VF was: spr▄† */(), sprlpbx.spr_u2444__u00AC_/* $VF was: spr⑄¬ */()), securerandom
         );
         this.spr_u2031_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2018_);
         this.spr_u203C_ = true;
      } else if (algorithmparameterspec == null && sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */() == null) {
         throw new InvalidAlgorithmParameterException(sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("'N%WiK(I(V,O,IiK(H:^-\u001b+N=\u001b'TiR$K%R*R=x\b\u001b:^="));
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(
                  0,
                  sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\fQ\u000eQ\u0011U\bU\u000e\u0010\u0013R\u0016U\u001fD\\^\u0013D\\Q\\u?`\u001dB\u001d]\u0019D\u0019B/@\u0019SF\u0010"
                  )
               )
               .append(algorithmparameterspec.getClass().getName())
               .toString()
         );
      }
   }
}
