package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class spreif extends KeyPairGenerator {
   public sprheg spr_u2020_ = new sprheg();
   private static Map spr_u2026_ = new HashMap();
   public boolean spr_u203C_;
   public sprpvf spr_u201D_;
   public SecureRandom spr_u2031_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();

   static {
      spr_u2026_.put(spruff.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprhvf.spr_u00AC_);
      spr_u2026_.put(spruff.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprhvf.spr_u203C_);
      spr_u2026_.put(spruff.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprhvf.spr_u00B6_);
      spr_u2026_.put(spruff.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprhvf.spr_u2019_);
      spr_u2026_.put(spruff.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprhvf.spr_u00A9_);
      spr_u2026_.put(spruff.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprhvf.spr_uFE3B_);
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null) {
         this.spr_u201D_ = new sprpvf(securerandom, (sprhvf)spr_u2026_.get(s));
         this.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
         this.spr_u203C_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder().insert(0, sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */(":L%C?K7\u0002\u0003C!C>G'G!q#G0\u0018s")).append(algorithmparameterspec).toString()
         );
      }
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprydf.spr_u2156__u201C_/* $VF was: spr⅖“ */("5{%(\u0001d'g2a4`-X!z!e%|%z\u0013x%k"));
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u203C_) {
         this.spr_u201D_ = new sprpvf(this.spr_u2031_, sprhvf.spr_u2019_);
         this.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
         this.spr_u203C_ = true;
      }

      sprsil sprsil;
      sprpwf sprpwf = (sprpwf)(sprsil = this.spr_u2020_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprxxf sprxxf = (sprxxf)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprhrf(sprpwf), new sprnlf(sprxxf));
   }

   public spreif() {
      super(sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u0007p\u0006n\u0003p:O6"));
      this.spr_u203C_ = false;
   }


    private static  String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
        if (arg0 instanceof spruff) {
            return ((spruff)arg0).spr_u232D__uFEFF__u2014_();
        }
        return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
    }
}
