package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class spraef extends KeyPairGenerator {
   private sprlem spr_u2020_;
   private SecureRandom spr_u2026_;
   private sprqlf spr_u203C_;
   private boolean spr_u201D_;
   private sprvnf spr_u2031_ = new sprvnf();

   public spraef() {
      super(sprzwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007N\fP"));
      this.spr_u2026_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u201D_ = false;
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof spreze)) {
         throw new InvalidAlgorithmParameterException(sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("*o(o7k.k(.5l0k9zz`5zzozV\u0017]\t^;|;c?z?|\t~?m"));
      }

      spreze spreze;
      spraef spraef;
      if ((spreze = (spreze)algorithmparameterspec).spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */().equals("SHA256")) {
         this.spr_u2020_ = sprwr.spr_u233B_;
         spraef = this;
         this.spr_u203C_ = new sprqlf(new sprlpf(spreze.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), new sprohl()), securerandom);
      } else if (spreze.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */().equals("SHA512")) {
         spraef = this;
         this.spr_u2020_ = sprwr.spr_u2013_;
         this.spr_u203C_ = new sprqlf(new sprlpf(spreze.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), new sprocl()), securerandom);
      } else if (spreze.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */().equals("SHAKE128")) {
         spraef = this;
         this.spr_u2020_ = sprwr.spr_u2026_;
         this.spr_u203C_ = new sprqlf(new sprlpf(spreze.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), new sprnil(128)), securerandom);
      } else {
         if (spreze.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */().equals("SHAKE256")) {
            this.spr_u2020_ = sprwr.spr_uFE34_;
            this.spr_u203C_ = new sprqlf(new sprlpf(spreze.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), new sprnil(256)), securerandom);
         }

         spraef = this;
      }

      spraef.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
      this.spr_u201D_ = true;
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprzwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("*p:#\u001eo8l-j+k2S>q>n:w:q\fs:`"));
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u201D_) {
         this.spr_u203C_ = new sprqlf(new sprlpf(10, new sprocl()), this.spr_u2026_);
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u201D_ = true;
      }

      sprsil sprsil;
      sprgpf sprgpf = (sprgpf)(sprsil = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      spremf spremf = (spremf)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprsaf(this.spr_u2020_, sprgpf), new sprkcf(this.spr_u2020_, spremf));
   }
}
