package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprucf extends KeyPairGenerator {
   private SecureRandom spr_u2020_;
   private sprlem spr_u2026_;
   private boolean spr_u203C_;
   private sprzif spr_u201D_;
   private sprmof spr_u2031_ = new sprmof();

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprfpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("v1fbB.d-q+w*n\u0012b0b/f6f0P2f!"));
   }

   public sprucf() {
      super(sprxwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0007e\u0019{\u001e"));
      this.spr_u2020_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u203C_ = false;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u203C_) {
         this.spr_u201D_ = new sprzif(new sprvjf(10, 20, new sprocl()), this.spr_u2020_);
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
         this.spr_u203C_ = true;
      }

      sprsil sprsil;
      sprvif sprvif = (sprvif)(sprsil = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprpof sprpof = (sprpof)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprrxe(this.spr_u2026_, sprvif), new sprjbf(this.spr_u2026_, sprpof));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof sprcgf)) {
         throw new InvalidAlgorithmParameterException(sprfpf.spr_u2156__u201C_/* $VF was: spr⅖“ */("s#q#n'w'qbl i'`6#,l6###\u001aN\u0011P\u000fW\u0012b0b/f6f0P2f!"));
      }

      sprcgf sprcgf;
      sprucf sprucf;
      if ((sprcgf = (sprcgf)algorithmparameterspec).spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */().equals("SHA256")) {
         this.spr_u2026_ = sprwr.spr_u233B_;
         sprucf = this;
         this.spr_u201D_ = new sprzif(new sprvjf(sprcgf.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), sprcgf.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */(), new sprohl()), securerandom);
      } else if (sprcgf.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */().equals("SHA512")) {
         sprucf = this;
         this.spr_u2026_ = sprwr.spr_u2013_;
         this.spr_u201D_ = new sprzif(new sprvjf(sprcgf.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), sprcgf.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */(), new sprocl()), securerandom);
      } else if (sprcgf.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */().equals("SHAKE128")) {
         sprucf = this;
         this.spr_u2026_ = sprwr.spr_u2026_;
         this.spr_u201D_ = new sprzif(new sprvjf(sprcgf.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), sprcgf.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */(), new sprnil(128)), securerandom);
      } else {
         if (sprcgf.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */().equals("SHAKE256")) {
            this.spr_u2026_ = sprwr.spr_uFE34_;
            this.spr_u201D_ = new sprzif(new sprvjf(sprcgf.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), sprcgf.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */(), new sprnil(256)), securerandom);
         }

         sprucf = this;
      }

      sprucf.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
      this.spr_u203C_ = true;
   }
}
