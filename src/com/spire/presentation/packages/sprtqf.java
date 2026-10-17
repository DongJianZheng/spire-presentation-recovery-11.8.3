package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprtqf extends KeyPairGenerator {
   public SecureRandom spr_u2020_;
   public sprgog spr_u2026_;
   private static Map spr_u203C_ = new HashMap();
   public boolean spr_u201D_;
   public sprflg spr_u2031_ = new sprflg();

   static {
      spr_u203C_.put(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */(")S _z\bs"), sprjgg.spr_u2031_);
      spr_u203C_.put(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("UO\\C\u0006\u001f\u0005"), sprjgg.spr_u2026_);
      spr_u203C_.put(sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */(")S _y\u000f}"), sprjgg.spr_u00B6_);
      spr_u203C_.put(sprwwe.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprjgg.spr_u2031_);
      spr_u203C_.put(sprwwe.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprjgg.spr_u2026_);
      spr_u203C_.put(sprwwe.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprjgg.spr_u00B6_);
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("SDC\u0017g[AXT^R_KgGEGZCCCEuGCT"));
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u201D_) {
         this.spr_u2026_ = new sprgog(this.spr_u2020_, sprjgg.spr_u2031_);
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2026_);
         this.spr_u201D_ = true;
      }

      sprsil sprsil;
      sprwig sprwig = (sprwig)(sprsil = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprpkg sprpkg = (sprpkg)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprhtf(sprwig), new sprjjf(sprpkg));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null) {
         this.spr_u2026_ = new sprgog(securerandom, (sprjgg)spr_u203C_.get(s));
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2026_);
         this.spr_u201D_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"T=['S/\u001a\u001b[9[&_?_9i;_(\u0000k"))
               .append(algorithmparameterspec)
               .toString()
         );
      }
   }

   public sprtqf() {
      super(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("d~mr"));
      this.spr_u2020_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u201D_ = false;
   }


   private static /* synthetic */ String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
           if (arg0 instanceof sprwwe) {
               return ((sprwwe)arg0).spr_u232D__uFEFF__u2014_();
           }
           return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
       }
}
