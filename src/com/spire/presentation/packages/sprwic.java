package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;

public class sprwic extends sprjlc {
   public sprwic(sprlc sprlc, spruj spruj, sprec sprec) {
      super(sprlc, spruj, sprec);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      sprhgb sprhgb = sprjkc.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      if (this.appRandom != null) {
         boolean flag = true;
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, new spraed(sprhgb, this.appRandom));
      } else {
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, sprhgb);
      }
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      sprhgb sprhgb = sprjkc.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(false, sprhgb);
   }
}
