package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class spramf extends KeyPairGenerator {
   public sprnkg spr_u2020_;
   public SecureRandom spr_u2026_;
   public boolean spr_u203C_;
   public sprolg spr_u201D_ = new sprolg();
   private static Map spr_u2031_ = new HashMap();

   public spramf() {
      super(sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("/*/\""));
      this.spr_u2026_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u203C_ = false;
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null) {
         this.spr_u2020_ = new sprnkg(securerandom, (sprcqg)spr_u2031_.get(s));
         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2020_);
         this.spr_u203C_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u001d4\u0012.\u001a&S\u0012\u00120\u0012/\u00166\u00160 2\u0016!Ib"))
               .append(algorithmparameterspec)
               .toString()
         );
      }
   }

   static {
      spr_u2031_.put(sprehf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprcqg.spr_u2046_);
      spr_u2031_.put(sprehf.spr_u2019_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprcqg.spr_u00AE_);
      spr_u2031_.put(sprehf.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprcqg.spr_u2031_);
      spr_u2031_.put(sprehf.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprcqg.spr_u203C_);
      spr_u2031_.put(sprehf.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprcqg.spr_u2013_);
      spr_u2031_.put(sprehf.spr_u00A9_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprcqg.spr_u2021_);
      spr_u2031_.put(sprehf.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprcqg.spr_u2020_);
      spr_u2031_.put(sprehf.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprcqg.spr_u2022_);
      spr_u2031_.put(sprehf.spr_u00AE_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprcqg.spr_u2023_);
      spr_u2031_.put(sprehf.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprcqg.spr_u00A9_);
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u203C_) {
         this.spr_u2020_ = new sprnkg(this.spr_u2026_, sprcqg.spr_u00A9_);
         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2020_);
         this.spr_u203C_ = true;
      }

      sprsil sprsil;
      sprcfg sprcfg = (sprcfg)(sprsil = this.spr_u201D_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprfhg sprfhg = (sprfhg)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprejf(sprcfg), new spruof(sprfhg));
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(
         sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0014\tG-\u000b\u000b\b\u001e\u000e\u0018\u000f\u00017\r\u0015\r\n\t\u0013\t\u0015?\u0017\t\u0004")
      );
   }


    private static  String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
        if (arg0 instanceof sprehf) {
            return ((sprehf)arg0).spr_u232D__uFEFF__u2014_();
        }
        return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
    }
}
