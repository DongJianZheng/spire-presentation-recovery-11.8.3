package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprhof extends KeyPairGenerator {
   private static Map spr_u2020_ = new HashMap();
   public sprzxf spr_u2026_ = new sprzxf();
   public SecureRandom spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
   public sprdyf spr_u201D_;
   public boolean spr_u2031_ = false;

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2031_) {
         this.spr_u201D_ = new sprdyf(this.spr_u203C_, spryeg.spr_u2122_);
         this.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
         this.spr_u2031_ = true;
      }

      sprsil sprsil;
      sprhbg sprhbg = (sprhbg)(sprsil = this.spr_u2026_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprmuf sprmuf = (sprmuf)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprzsf(sprhbg), new sprbpf(sprmuf));
   }

   public sprhof() {
      super(sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("+x,d-f\n_\u0015S"));
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprvzaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("oF\u007f\u0015[Y}Zh\\n]we{G{X\u007fA\u007fGIE\u007fV"));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null) {
         this.spr_u201D_ = new sprdyf(securerandom, (spryeg)spr_u2020_.get(s));
         this.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
         this.spr_u2031_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0016@\u0019Z\u0011RXf\u0019D\u0019[\u001dB\u001dD+F\u001dUB\u0016"))
               .append(algorithmparameterspec)
               .toString()
         );
      }
   }

   static {
      spr_u2020_.put(sprmbf.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spryeg.spr_u00A9_);
      spr_u2020_.put(sprmbf.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spryeg.spr_u2019_);
      spr_u2020_.put(sprmbf.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spryeg.spr_u2031_);
      spr_u2020_.put(sprmbf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spryeg.spr_u2122_);
      spr_u2020_.put(sprmbf.spr_u00B6_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spryeg.spr_u2020_);
      spr_u2020_.put(sprmbf.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spryeg.spr_u2026_);
   }


   private static /* synthetic */ String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
           if (arg0 instanceof sprmbf) {
               return ((sprmbf)arg0).spr_u232D__uFEFF__u2014_();
           }
           return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
       }
}
