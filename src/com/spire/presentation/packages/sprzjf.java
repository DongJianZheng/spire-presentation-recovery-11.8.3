package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprzjf extends KeyPairGenerator {
   public sprnbg spr_u2020_ = new sprnbg();
   public boolean spr_u2026_;
   private static Map spr_u203C_ = new HashMap();
   public SecureRandom spr_u201D_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
   public sprnag spr_u2031_;

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2026_) {
         this.spr_u2031_ = new sprnag(this.spr_u201D_, sprvuf.spr_u2026_);
         this.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2031_);
         this.spr_u2026_ = true;
      }

      sprsil sprsil;
      sprsdg sprsdg = (sprsdg)(sprsil = this.spr_u2020_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprczf sprczf = (sprczf)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprgrf(sprsdg), new sprukf(sprczf));
   }

   static {
      spr_u203C_.put(sprccf.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvuf.spr_u2026_);
      spr_u203C_.put(sprccf.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvuf.spr_u2020_);
      spr_u203C_.put(sprccf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvuf.spr_u2018_);
      spr_u203C_.put(sprccf.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvuf.spr_u2031_);
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("xfh5Lyjz\u007f|y}`Elglxhahg^ehv"));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null) {
         this.spr_u2031_ = new sprnag(securerandom, (sprvuf)spr_u203C_.get(s));
         this.spr_u2020_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2031_);
         this.spr_u2026_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder().insert(0, sprqmk.spr_u2156__u201C_/* $VF was: spr⅖“ */("[ZDU^]V\u0014bU@U_QFQ@gBQQ\u000e\u0012")).append(algorithmparameterspec).toString()
         );
      }
   }

   public sprzjf() {
      super(sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("CA_@"));
      this.spr_u2026_ = false;
   }


   private static /* synthetic */ String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
           if (arg0 instanceof sprccf) {
               return ((sprccf)arg0).spr_u232D__uFEFF__u2014_();
           }
           return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
       }
}
