package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

public class sprhab extends KeyPairGenerator {
   public spruxa spr_u2020_;
   public sprtbb spr_u2026_ = new sprtbb();
   public boolean spr_u203C_;
   public int spr_u201D_ = 1024;
   public SecureRandom spr_u2031_ = new SecureRandom();

   public sprhab() {
      super(sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("}<F3M2X"));
      this.spr_u203C_ = false;
   }

   @Override
   public void initialize(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (!(algorithmparameterspec instanceof sprrpa)) {
         throw new InvalidAlgorithmParameterException(
            sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "m\u0006o\u0006p\u0002i\u0002oGr\u0005w\u0002~\u0013=\tr\u0013=\u0006=5|\u000es\u0005r\u0010M\u0006o\u0006p\u0002i\u0002o4m\u0002~"
            )
         );
      }

      sprrpa sprrpa = (sprrpa)algorithmparameterspec;
      this.spr_u2020_ = new spruxa(securerandom, new sprkgb(sprrpa.spr_u2019__u2042_/* $VF was: spr’⁂ */()));
      this.spr_u2026_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2020_);
      this.spr_u203C_ = true;
   }

   @Override
   public KeyPair generateKeyPair() {
      if (!this.spr_u203C_) {
         this.spr_u2020_ = new spruxa(this.spr_u2031_, new sprkgb(new sprrpa().spr_u2019__u2042_/* $VF was: spr’⁂ */()));
         this.spr_u2026_.spr_u250D_/* $VF was: spr┍ */(this.spr_u2020_);
         this.spr_u203C_ = true;
      }

      sprwnd sprwnd;
      sprhfb sprhfb = (sprhfb)(sprwnd = this.spr_u2026_.spr_u2503_/* $VF was: spr┃ */()).spr_u2155_/* $VF was: spr⅕ */();
      sprygb sprygb = (sprygb)sprwnd.spr_u252B_/* $VF was: spr┫ */();
      return new KeyPair(new sprndb(sprhfb), new sprtfb(sprygb));
   }

   @Override
   public void initialize(int i, SecureRandom securerandom) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = securerandom;
   }
}
