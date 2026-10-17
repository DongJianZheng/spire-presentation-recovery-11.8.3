package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprnqf extends KeyPairGenerator {
   private static Map spr_u2020_ = new HashMap();
   public boolean spr_u2026_;
   public SecureRandom spr_u203C_;
   public sprwvf spr_u201D_;
   public sprcdg spr_u2031_ = new sprcdg();

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null) {
         this.spr_u201D_ = new sprwvf(securerandom, (sprnxf)spr_u2020_.get(s));
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
         this.spr_u2026_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003V\u001cY\u0006Q\u000e\u0018:Y\u0018Y\u0007]\u001e]\u0018k\u001a]\t\u0002J"))
               .append(algorithmparameterspec)
               .toString()
         );
      }
   }

   static {
      spr_u2020_.put(sprpbf.spr_u2021_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u2018_);
      spr_u2020_.put(sprpbf.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u00AE_);
      spr_u2020_.put(sprpbf.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u00B6_);
      spr_u2020_.put(sprpbf.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u2021_);
      spr_u2020_.put(sprpbf.spr_u2019_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u00A9_);
      spr_u2020_.put(sprpbf.spr_u00A9_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u2031_);
      spr_u2020_.put(sprpbf.spr_u00B6_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u2020_);
      spr_u2020_.put(sprpbf.spr_u2122_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u2026_);
      spr_u2020_.put(sprpbf.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u2122_);
      spr_u2020_.put(sprpbf.spr_u2022_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u2022_);
      spr_u2020_.put(sprpbf.spr_u00AE_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u203C_);
      spr_u2020_.put(sprpbf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprnxf.spr_u201D_);
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2026_) {
         this.spr_u201D_ = new sprwvf(this.spr_u203C_, sprnxf.spr_u2021_);
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u201D_);
         this.spr_u2026_ = true;
      }

      sprsil sprsil;
      sprtvf sprtvf = (sprtvf)(sprsil = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprybg sprybg = (sprybg)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprmlf(sprtvf), new sprlmf(sprybg));
   }

   public sprnqf() {
      super(sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rK>L4A"));
      this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2026_ = false;
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprquba.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0019]Jy\u0006_\u0005J\u0003L\u0002U:Y\u0018Y\u0007]\u001e]\u0018k\u001a]\t"));
   }


   private static /* synthetic */ String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
           if (arg0 instanceof sprpbf) {
               return ((sprpbf)arg0).spr_u232D__uFEFF__u2014_();
           }
           return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
       }
}
