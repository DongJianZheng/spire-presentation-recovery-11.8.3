package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.DHParameterSpec;

public class sprznc extends KeyPairGenerator {
   public spryjd spr_u2018_;
   public boolean spr_u2020_;
   public SecureRandom spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public sprnmd spr_u2031_ = new sprnmd();

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof spraob) && !(algorithmparameterspec instanceof DHParameterSpec)) {
         throw new InvalidAlgorithmParameterException(
            sprakia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0019T\u001bT\u0004P\u001dP\u001b\u0015\u0006W\u0003P\nAI[\u0006AITIq!e\bG\bX\fA\fG:E\fVIZ\u001b\u0015\b[Ip\u0005r\bX\bY9T\u001bT\u0004P\u001dP\u001bf\u0019P\n"
            )
         );
      }

      sprznc sprznc;
      if (algorithmparameterspec instanceof spraob) {
         spraob spraob = (spraob)algorithmparameterspec;
         sprznc = this;
         this.spr_u2018_ = new spryjd(securerandom, new sprpgd(spraob.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), spraob.spr_u2584__u2020_/* $VF was: spr▄† */()));
      } else {
         DHParameterSpec dhparameterspec = (DHParameterSpec)algorithmparameterspec;
         sprznc = this;
         this.spr_u2018_ = new spryjd(securerandom, new sprpgd(dhparameterspec.getP(), dhparameterspec.getG(), dhparameterspec.getL()));
      }

      sprznc.spr_u2031_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2018_);
      this.spr_u2020_ = true;
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u201D_ = i;
      this.spr_u2026_ = securerandom;
   }

   public sprznc() {
      super(sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("ndliFiG"));
      this.spr_u201D_ = 1024;
      this.spr_u203C_ = 20;
      this.spr_u2026_ = new SecureRandom();
      this.spr_u2020_ = false;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2020_) {
         DHParameterSpec dhparameterspec;
         sprznc sprznc;
         if ((dhparameterspec = sprbrb.spr_u00A9_.spr_u222F__uFEFF__u2014_/* $VF was: spr∯﻿— */(this.spr_u201D_)) != null) {
            sprznc = this;
            this.spr_u2018_ = new spryjd(this.spr_u2026_, new sprpgd(dhparameterspec.getP(), dhparameterspec.getG(), dhparameterspec.getL()));
         } else {
            sprvnd sprvndx;
            sprvnd sprvndx__local67_20 = sprvndx = new sprvnd();
            sprznc = this;
            sprvndx__local67_20.spr_u2532__uFE3C_/* $VF was: spr┲︼ */(this.spr_u201D_, this.spr_u203C_, this.spr_u2026_);
            this.spr_u2018_ = new spryjd(this.spr_u2026_, sprvndx__local67_20.spr_u2580__uFE3B_/* $VF was: spr▀︻ */());
         }

         sprznc.spr_u2031_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2018_);
         this.spr_u2020_ = true;
      }

      sprwnd sprwnd;
      sprzkd sprzkd = (sprzkd)(sprwnd = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprimd sprimd = (sprimd)sprwnd.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprnhc(sprzkd), new sprqgc(sprimd));
   }
}
