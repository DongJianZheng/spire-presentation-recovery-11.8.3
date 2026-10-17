package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprvpf extends KeyPairGenerator {
   private final sprvmg spr_u2018_;
   public SecureRandom spr_u2020_;
   public boolean spr_u2026_;
   public sprbng spr_u203C_;
   public sprmjg spr_u201D_ = new sprmjg();
   private static Map spr_u2031_ = new HashMap();

   static {
      spr_u2031_.put(spribf.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvmg.spr_u201C_);
      spr_u2031_.put(spribf.spr_u2026_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvmg.spr_u2018_);
      spr_u2031_.put(spribf.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvmg.spr_u2031_);
      spr_u2031_.put(spribf.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvmg.spr_u2020_);
      spr_u2031_.put(spribf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvmg.spr_u203C_);
      spr_u2031_.put(spribf.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvmg.spr_u201D_);
   }

   public sprvpf(sprvmg sprvmg) {
      super(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(sprvmg.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
      this.spr_u2020_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2026_ = false;
      this.spr_u2018_ = sprvmg;
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null && spr_u2031_.containsKey(s)) {
         sprvmg sprvmg = (sprvmg)spr_u2031_.get(s);
         this.spr_u203C_ = new sprbng(securerandom, sprvmg);
         if (this.spr_u2018_ != null && !sprvmg.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(this.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */("fBt\u0007}FdU-@hIhUlSbU-KbDfBi\u0007yH-"))
                  .append(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
                  .toString()
            );
         }

         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u2026_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprzxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\bU\u0007O\u000fGFs\u0007Q\u0007N\u0003W\u0003Q5S\u0003@\\\u0003"))
               .append(algorithmparameterspec)
               .toString()
         );
      }
   }

   public sprvpf() {
      super(sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */("InAnYoDr@"));
      this.spr_u2020_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2026_ = false;
      this.spr_u2018_ = null;
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(
         sprzxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013P\u0003\u0003'O\u0001L\u0014J\u0012K\u000bs\u0007Q\u0007N\u0003W\u0003Q5S\u0003@")
      );
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2026_) {
         sprvpf sprvpf;
         if (this.spr_u2018_ != null) {
            sprvpf = this;
            this.spr_u203C_ = new sprbng(this.spr_u2020_, this.spr_u2018_);
         } else {
            sprvpf = this;
            this.spr_u203C_ = new sprbng(this.spr_u2020_, sprvmg.spr_u2018_);
         }

         sprvpf.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u203C_);
         this.spr_u2026_ = true;
      }

      sprsil sprsil;
      sprpig sprpig = (sprpig)(sprsil = this.spr_u201D_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprxfg sprxfg = (sprxfg)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new spraif(sprpig), new sprsnf(sprxfg));
   }


   private static /* synthetic */ String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
           if (arg0 instanceof spribf) {
               return ((spribf)arg0).spr_u232D__uFEFF__u2014_();
           }
           return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
       }
}
