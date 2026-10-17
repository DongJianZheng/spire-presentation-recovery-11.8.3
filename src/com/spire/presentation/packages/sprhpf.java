package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprhpf extends KeyPairGenerator {
   public boolean spr_u2020_;
   public sprtxf spr_u2026_;
   public SecureRandom spr_u203C_;
   private static Map spr_u201D_ = new HashMap();
   public sprlwf spr_u2031_ = new sprlwf();

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2020_) {
         this.spr_u2026_ = new sprtxf(this.spr_u203C_, spryyf.spr_u2019_);
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2026_);
         this.spr_u2020_ = true;
      }

      sprsil sprsil;
      sprgdg sprgdg = (sprgdg)(sprsil = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprmag sprmag = (sprmag)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprwnf(sprgdg), new sprwpf(sprmag));
   }

   static {
      spr_u201D_.put(sprlhk.spr_u2156__u201C_/* $VF was: spr⅖“ */("eQn\r<\u00125"), spryyf.spr_u2019_);
      spr_u201D_.put(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("?t4(f<e"), spryyf.spr_u2026_);
      spr_u201D_.put(sprlhk.spr_u2156__u201C_/* $VF was: spr⅖“ */("eQn\r?\u0015;"), spryyf.spr_u2122_);
      spr_u201D_.put(sprjaf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spryyf.spr_u2019_);
      spr_u201D_.put(sprjaf.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spryyf.spr_u2026_);
      spr_u201D_.put(sprjaf.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), spryyf.spr_u2122_);
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("p$`wD;b8w>q?h\u0007d%d:`#`%V'`4"));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null) {
         this.spr_u2026_ = new sprtxf(securerandom, (spryyf)spr_u201D_.get(s));
         this.spr_u2031_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2026_);
         this.spr_u2020_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprlhk.spr_u2156__u201C_/* $VF was: spr⅖“ */("dN{AaIi\u0000]A\u007fA`EyE\u007fs}En\u001a-"))
               .append(algorithmparameterspec)
               .toString()
         );
      }
   }

   public sprhpf() {
      super(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fT\u0014"));
      this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2020_ = false;
   }


   private static /* synthetic */ String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
           if (arg0 instanceof sprjaf) {
               return ((sprjaf)arg0).spr_u232D__uFEFF__u2014_();
           }
           return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
       }
}
