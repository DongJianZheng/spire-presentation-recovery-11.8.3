package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprfza extends sprfib {
   public sprrgb spr_u2031_;

   @Override
   public KeyPair generateKeyPair() {
      sprwnd sprwnd;
      spruhb spruhb = (spruhb)(sprwnd = this.spr_u2031_.spr_u2503_/* $VF was: spr┃ */()).spr_u252B_/* $VF was: spr┫ */();
      sprgeb sprgeb = (sprgeb)sprwnd.spr_u2155_/* $VF was: spr⅕ */();
      return new KeyPair(new sprdbb(sprgeb), new sprhdb(spruhb));
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec) throws InvalidAlgorithmParameterException {
      this.spr_u2031_ = new sprrgb();
      super.initialize(algorithmparameterspec);
      sprhhb sprhhb = (sprhhb)algorithmparameterspec;
      sprqeb sprqeb = new sprqeb(new SecureRandom(), new sprdcb(sprhhb.spr_u21AE__u2042_/* $VF was: spr↮⁂ */(), sprhhb.spr_u2449__u2046_/* $VF was: spr⑉⁆ */()));
      this.spr_u2031_.spr_u250D_/* $VF was: spr┍ */(sprqeb);
   }

   public sprfza() {
      super(sprrnr.spr_u2156__u201C_/* $VF was: spr⅖“ */("c&k)G M "));
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      sprhhb sprhhb = new sprhhb();

      try {
         this.initialize(sprhhb);
      } catch (InvalidAlgorithmParameterException invalidalgorithmparameterexception) {
      }
   }
}
