package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import javax.crypto.spec.DHParameterSpec;

public class sprdyc extends KeyPairGenerator {
   public int spr_u00B6_;
   public SecureRandom spr_u201C_;
   private static Object spr_u2018_ = new Object();
   public boolean spr_u2020_;
   private static Hashtable spr_u2026_ = new Hashtable();
   public int spr_u203C_;
   public sprnnd spr_u201D_ = new sprnnd();
   public sprjid spr_u2031_;

   public sprdyc() {
      super(sprufba.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u000e"));
      this.spr_u00B6_ = 1024;
      this.spr_u203C_ = 20;
      this.spr_u201C_ = new SecureRandom();
      this.spr_u2020_ = false;
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u00B6_ = i;
      this.spr_u201C_ = securerandom;
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof DHParameterSpec)) {
         throw new InvalidAlgorithmParameterException(sprprc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ttvtipppv5kwnpga${ka$t$QLEegexaaagWeav"));
      }

      DHParameterSpec dhparameterspec = (DHParameterSpec)algorithmparameterspec;
      this.spr_u2031_ = new sprjid(securerandom, new sprzmd(dhparameterspec.getP(), dhparameterspec.getG(), null, dhparameterspec.getL()));
      this.spr_u201D_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2031_);
      this.spr_u2020_ = true;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2020_) {
         Integer integer = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(this.spr_u00B6_);
         sprdyc sprdyc;
         if (spr_u2026_.containsKey(integer)) {
            this.spr_u2031_ = (sprjid)spr_u2026_.get(integer);
            sprdyc = this;
         } else {
            DHParameterSpec dhparameterspec;
            if ((dhparameterspec = sprbrb.spr_u00A9_.spr_u222F__uFEFF__u2014_/* $VF was: spr∯﻿— */(this.spr_u00B6_)) != null) {
               sprdyc = this;
               this.spr_u2031_ = new sprjid(this.spr_u201C_, new sprzmd(dhparameterspec.getP(), dhparameterspec.getG(), null, dhparameterspec.getL()));
            } else {
               Object object = spr_u2018_;
               synchronized (spr_u2018_) {
                  if (spr_u2026_.containsKey(integer)) {
                     this.spr_u2031_ = (sprjid)spr_u2026_.get(integer);
                     sprdyc = (sprdyc)object;
                  } else {
                     sprbgd sprbgd = new sprbgd();
                     sprdyc = (sprdyc)object;
                     sprbgd.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u00B6_, this.spr_u203C_, this.spr_u201C_);
                     this.spr_u2031_ = new sprjid(this.spr_u201C_, sprbgd.spr_u2580__uFE3B_/* $VF was: spr▀︻ */());
                     spr_u2026_.put(integer, this.spr_u2031_);
                  }

                  // $VF: monitorexit
               }

               sprdyc = this;
            }
         }

         sprdyc.spr_u201D_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2031_);
         this.spr_u2020_ = true;
      }

      sprwnd sprwnd;
      sprmgd sprmgd = (sprmgd)(sprwnd = this.spr_u201D_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprrkd sprrkd = (sprrkd)sprwnd.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprksc(sprmgd), new sprlyc(sprrkd));
   }
}
