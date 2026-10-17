package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprflf extends KeyPairGenerator {
   public SecureRandom spr_u2018_;
   private sprwuf spr_u2020_;
   public spredg spr_u2026_ = new spredg();
   private static Map spr_u203C_ = new HashMap();
   public boolean spr_u201D_;
   public sprjbg spr_u2031_;

   public sprflf(sprwuf sprwuf) {
      super(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(sprwuf.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
      this.spr_u2018_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u201D_ = false;
      this.spr_u2020_ = sprwuf;
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprmbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("I_Y\f}@[CNEHDQ|]^]AYXY^o\\YO"));
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u201D_) {
         sprflf sprflf;
         if (this.spr_u2020_ != null) {
            sprflf = this;
            this.spr_u2031_ = new sprjbg(this.spr_u2018_, this.spr_u2020_);
         } else {
            sprflf = this;
            this.spr_u2031_ = new sprjbg(this.spr_u2018_, sprwuf.spr_u201C_);
         }

         sprflf.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2031_);
         this.spr_u201D_ = true;
      }

      sprsil sprsil;
      sprkeg sprkeg = (sprkeg)(sprsil = this.spr_u2026_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprneg sprneg = (sprneg)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprcnf(sprkeg), new sprosf(sprneg));
   }

   static {
      spr_u203C_.put(sprqbf.spr_u201C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprwuf.spr_u203C_);
      spr_u203C_.put(sprqbf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprwuf.spr_u00A9_);
      spr_u203C_.put(sprqbf.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprwuf.spr_u201C_);
      spr_u203C_.put(sprqbf.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprwuf.spr_u201D_);
      spr_u203C_.put(sprqbf.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprwuf.spr_u2019_);
      spr_u203C_.put(sprqbf.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprwuf.spr_u00B6_);
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null && spr_u203C_.containsKey(s)) {
         sprwuf sprwuf = (sprwuf)spr_u203C_.get(s);
         this.spr_u2031_ = new sprjbg(securerandom, sprwuf);
         if (this.spr_u2020_ != null && !sprwuf.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(this.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            throw new InvalidAlgorithmParameterException(
               new StringBuilder()
                  .insert(0, sprjzh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\/NjG+^8\u0017-R$R8V>X8\u0017&X)\\/SjC%\u0017"))
                  .append(sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(this.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()))
                  .toString()
            );
         }

         this.spr_u2026_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2031_);
         this.spr_u201D_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder().insert(0, sprmbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("ERZ]@UH\u001c|]^]AYXY^o\\YO\u0006\f")).append(algorithmparameterspec).toString()
         );
      }
   }

   public sprflf() {
      super(sprjzh.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0013u\u000fe"));
      this.spr_u2018_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u201D_ = false;
      this.spr_u2020_ = null;
   }


    private static  String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
        if (arg0 instanceof sprqbf) {
            return ((sprqbf)arg0).spr_u232D__uFEFF__u2014_();
        }
        return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
    }
}
