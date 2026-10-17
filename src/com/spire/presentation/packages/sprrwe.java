package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprrwe extends KeyPairGenerator {
   private static Map spr_u2020_ = new HashMap();
   public sprobg spr_u2026_ = new sprobg();
   public spryxf spr_u203C_;
   public boolean spr_u201D_;
   public SecureRandom spr_u2031_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("$]4\u000e\u0010B6A#G%F<~0\\0C4Z4\\\u0002^4M"));
   }

   public sprrwe() {
      super(sprlny.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013?\b&\u000e,\u0013D"));
      this.spr_u201D_ = false;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u201D_) {
         this.spr_u203C_ = new spryxf(this.spr_u2031_, sprovf.spr_u2021_);
         this.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u201D_ = true;
      }

      sprsil sprsil;
      sprjzf sprjzf = (sprjzf)(sprsil = this.spr_u2026_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprcvf sprcvf = (sprcvf)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprpdf(sprjzf), new sprxff(sprcvf));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null) {
         this.spr_u203C_ = new spryxf(securerandom, (sprovf)spr_u2020_.get(s));
         this.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u201D_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder().insert(0, sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("G?X0B8Jq~0\\0C4Z4\\\u0002^4Mk\u000e")).append(algorithmparameterspec).toString()
         );
      }
   }

   static {
      spr_u2020_.put(sprgef.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u00A9_);
      spr_u2020_.put(sprgef.spr_u232D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_uFE3C_);
      spr_u2020_.put(sprgef.spr_u2023_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2023_);
      spr_u2020_.put(sprgef.spr_u2021_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2046_);
      spr_u2020_.put(sprgef.spr_u2243_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u201D_);
      spr_u2020_.put(sprgef.spr_u2046_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2021_);
      spr_u2020_.put(sprgef.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2031_);
      spr_u2020_.put(sprgef.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u232D_);
      spr_u2020_.put(sprgef.spr_u233B_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u201C_);
      spr_u2020_.put(sprgef.spr_u21A0_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2013_);
      spr_u2020_.put(sprgef.spr_u232B_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2020_);
      spr_u2020_.put(sprgef.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2042_);
      spr_u2020_.put(sprgef.spr_u00A9_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2030_);
      spr_u2020_.put(sprgef.spr_uFEFF__u2014_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u222E_);
      spr_u2020_.put(sprgef.spr_u2013_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u222C_);
      spr_u2020_.put(sprgef.spr_u2339_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_uFE34_);
      spr_u2020_.put(sprgef.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u00AE_);
      spr_u2020_.put(sprgef.spr_u203B_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u00A7_);
      spr_u2020_.put(sprgef.spr_u2326_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u224B_);
      spr_u2020_.put(sprgef.spr_u00B6_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u203C_);
      spr_u2020_.put(sprgef.spr_u00AE_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2327_);
      spr_u2020_.put(sprgef.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u203B_);
      spr_u2020_.put(sprgef.spr_u2022_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2243_);
      spr_u2020_.put(sprgef.spr_u00AC_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u233A_);
      spr_u2020_.put(sprgef.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u00AC_);
      spr_u2020_.put(sprgef.spr_u00A7_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2026_);
      spr_u2020_.put(sprgef.spr_uFE3C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u00B6_);
      spr_u2020_.put(sprgef.spr_u2019_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u232C_);
      spr_u2020_.put(sprgef.spr_u224C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2122_);
      spr_u2020_.put(sprgef.spr_u2042_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u224C_);
      spr_u2020_.put(sprgef.spr_uFE34_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2022_);
      spr_u2020_.put(sprgef.spr_u2030_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u233B_);
      spr_u2020_.put(sprgef.spr_u224B_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2019_);
      spr_u2020_.put(sprgef.spr_u2327_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_uFEFF__u2014_);
      spr_u2020_.put(sprgef.spr_uFE3B_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u2326_);
      spr_u2020_.put(sprgef.spr_u222E_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprovf.spr_u232B_);
   }


   private static /* synthetic */ String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
           if (arg0 instanceof sprgef) {
               return ((sprgef)arg0).spr_u232D__uFEFF__u2014_();
           }
           return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
       }
}
