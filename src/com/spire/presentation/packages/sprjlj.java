package com.spire.presentation.packages;


import com.spire.presentation.packages.sprarj;
import com.spire.presentation.packages.sprask;
import com.spire.presentation.packages.sprgye;
import com.spire.presentation.packages.sprhxk;
import com.spire.presentation.packages.sprinj;
import com.spire.presentation.packages.spriyk;
import com.spire.presentation.packages.sprlui;
import com.spire.presentation.packages.sprmsh;
import com.spire.presentation.packages.sprmtk;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprsil;
import com.spire.presentation.packages.sprvnj;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.spryxh;
import com.spire.presentation.packages.sprzrk;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprjlj extends KeyPairGenerator {
   public SecureRandom spr_u2018_;
   public spryxh spr_u2020_;
   public int spr_u2026_;
   public sprhxk spr_u203C_;
   public boolean spr_u201D_;
   public sprask spr_u2031_ = new sprask();

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u2026_ = i;
      this.spr_u2018_ = securerandom;
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof spryxh)) {
         throw new InvalidAlgorithmParameterException(
            sprlui.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c>\u001e>\u0001:\u0018:\u001e\u007f\u0003=\u0006:\u000f+L1\u0003+L>L\u0018#\f8lXn\\\u000f\r-\r2\t+\t-?/\t<")
         );
      }

      this.spr_u232E__u233E_/* $VF was: spr⌮⌾ */((spryxh)algorithmparameterspec, securerandom);
   }

   public sprjlj() {
      super(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Oc[x;\u00189\u001c"));
      this.spr_u2026_ = 1024;
      this.spr_u2018_ = null;
      this.spr_u201D_ = false;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u201D_) {
         this.spr_u232E__u233E_/* $VF was: spr⌮⌾ */(new spryxh(sprqo.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */()), sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */());
      }

      sprsil sprsil;
      sprmtk sprmtk = (sprmtk)(sprsil = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprzrk sprzrk = (sprzrk)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprinj(sprmtk, this.spr_u2020_), new sprarj(sprzrk, this.spr_u2020_));
   }

   private /* synthetic */ void spr_u232E__u233E_(spryxh arg0, SecureRandom arg1) {
        sprmsh sprmsh2 = arg0.spr_u2506__uFEFF__u2014_();
        sprjlj sprjlj2 = this;
        this.spr_u203C_ = new sprhxk(arg1, new spriyk(sprmsh2.spr_u2523__u2046_(), sprmsh2.spr_u322C__u20DD_(), sprmsh2.spr_u2026__u00A9_()));
        this.spr_u2031_.spr_u253A_((sprgye)this.spr_u203C_);
        sprjlj2.spr_u201D_ = true;
        sprjlj2.spr_u2020_ = arg0;
    }
}
