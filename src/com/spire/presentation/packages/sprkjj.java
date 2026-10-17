package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;

public class sprkjj extends spreqj {
   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      spryye spryye = sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spryye);
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      return null;
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      spryye spryye = sprdbk.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      if (this.appRandom != null) {
         boolean flag = true;
         this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprbgk(spryye, this.appRandom));
      } else {
         this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, spryye);
      }
   }

   public sprkjj(sprgf sprgf, sprjp sprjp, sprys sprys) {
      super(sprgf, sprjp, sprys);
   }
}
