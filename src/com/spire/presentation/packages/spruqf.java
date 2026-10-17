package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class spruqf extends KeyPairGenerator {
   public boolean spr_u2018_;
   private static Map spr_u2020_ = new HashMap();
   public sprdbg spr_u2026_;
   public sprgeg spr_u203C_ = new sprgeg();
   private final sprbbg spr_u201D_;
   public SecureRandom spr_u2031_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null && spr_u2020_.containsKey(s)) {
         sprbbg sprbbg = (sprbbg)spr_u2020_.get(s);
         this.spr_u2026_ = new sprdbg(securerandom, sprbbg);
         if (this.spr_u201D_ != null && !sprbbg.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(this.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("%R7\u0017>V'EnP+Y+E/C!En[!T%R*\u0017:Xn"))
                  .append(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
                  .toString()
            );
         }

         this.spr_u203C_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2026_);
         this.spr_u2018_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u000fX\u0000B\bJA~\u0000\\\u0000C\u0004Z\u0004\\2^\u0004M[\u000e"))
               .append(algorithmparameterspec)
               .toString()
         );
      }
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("B=Rnv\"P!E'C&Z\u001eV<V#R:R<d>R-"));
   }

   public spruqf() {
      super(sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("'o-m.`"));
      this.spr_u2018_ = false;
      this.spr_u201D_ = null;
   }

   static {
      spr_u2020_.put(spruxe.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprbbg.spr_u2020_);
      spr_u2020_.put(spruxe.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprbbg.spr_u203C_);
   }

   public spruqf(sprbbg sprbbg) {
      super(sprbbg.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
      this.spr_u2018_ = false;
      this.spr_u201D_ = sprbbg;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2018_) {
         spruqf spruqf;
         if (this.spr_u201D_ != null) {
            spruqf = this;
            this.spr_u2026_ = new sprdbg(this.spr_u2031_, this.spr_u201D_);
         } else {
            spruqf = this;
            this.spr_u2026_ = new sprdbg(this.spr_u2031_, sprbbg.spr_u2020_);
         }

         spruqf.spr_u203C_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2026_);
         this.spr_u2018_ = true;
      }

      sprsil sprsil;
      sprpuf sprpuf = (sprpuf)(sprsil = this.spr_u203C_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprdwf sprdwf = (sprdwf)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprkif(sprpuf), new sprpjf(sprdwf));
   }


   private static /* synthetic */ String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
           if (arg0 instanceof spruxe) {
               return ((spruxe)arg0).spr_u232D__uFEFF__u2014_();
           }
           return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
       }
}
