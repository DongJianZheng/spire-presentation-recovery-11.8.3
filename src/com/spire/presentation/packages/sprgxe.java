package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprgxe extends KeyPairGenerator {
   public boolean spr_u2020_;
   public SecureRandom spr_u2026_;
   private static Map spr_u203C_ = new HashMap();
   public sprlzf spr_u201D_ = new sprlzf();
   public sprkcg spr_u2031_;

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u2020_) {
         this.spr_u2031_ = new sprkcg(this.spr_u2026_, sprxuf.spr_uFEFF__u2014_);
         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2031_);
         this.spr_u2020_ = true;
      }

      sprsil sprsil;
      sprlvf sprlvf = (sprlvf)(sprsil = this.spr_u201D_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprrbg sprrbg = (sprrbg)sprsil.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprlbf(sprlvf), new sprxze(sprrbg));
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      throw new IllegalArgumentException(sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0012KAo\rI\u000e\\\bZ\tC1O\u0013O\fK\u0015K\u0013}\u0011K\u0002"));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      String s;
      if ((s = spr_u2580__u222F_/* $VF was: spr▀∯ */(algorithmparameterspec)) != null) {
         this.spr_u2031_ = new sprkcg(securerandom, (sprxuf)spr_u203C_.get(s));
         this.spr_u201D_.spr_u253A_/* $VF was: spr┺ */(this.spr_u2031_);
         this.spr_u2020_ = true;
      } else {
         throw new InvalidAlgorithmParameterException(
            new StringBuilder()
               .insert(0, sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nr\u0015}\u000fu\u0007<3}\u0011}\u000ey\u0017y\u0011O\u0013y\u0000&C"))
               .append(algorithmparameterspec)
               .toString()
         );
      }
   }

   public sprgxe() {
      super(sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */("2o#k3"));
      this.spr_u2026_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      this.spr_u2020_ = false;
   }

   static {
      spr_u203C_.put(sprvdf.spr_u2018_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprxuf.spr_u00A7_);
      spr_u203C_.put(sprvdf.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprxuf.spr_u2026_);
      spr_u203C_.put(sprvdf.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprxuf.spr_u203B_);
      spr_u203C_.put(sprvdf.spr_u00AE_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprxuf.spr_u203C_);
      spr_u203C_.put(sprvdf.spr_u00A9_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprxuf.spr_u00B6_);
      spr_u203C_.put(sprvdf.spr_u00B6_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprxuf.spr_u2046_);
      spr_u203C_.put(sprvdf.spr_u2020_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprxuf.spr_u2022_);
      spr_u203C_.put(sprvdf.spr_u2019_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprxuf.spr_u2020_);
      spr_u203C_.put(sprvdf.spr_u203C_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprxuf.spr_uFEFF__u2014_);
   }


   private static /* synthetic */ String spr_u2580__u222F_(AlgorithmParameterSpec arg0) {
           if (arg0 instanceof sprvdf) {
               return ((sprvdf)arg0).spr_u232D__uFEFF__u2014_();
           }
           return sprkoe.spr_u2578__u201D_(sprqff.spr_u2502__u222F_(arg0));
       }
}
