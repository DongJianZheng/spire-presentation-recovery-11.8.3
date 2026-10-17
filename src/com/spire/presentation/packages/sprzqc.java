package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;

public class sprzqc {
   public static sprhgb spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprsb) {
         sprsb sprsb = (sprsb)publickey;
         return new sprzkd(
            sprsb.getY(), new sprpgd(sprsb.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprsb.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */())
         );
      } else if (publickey instanceof DHPublicKey) {
         DHPublicKey dhpublickey = (DHPublicKey)publickey;
         return new sprzkd(dhpublickey.getY(), new sprpgd(dhpublickey.getParams().getP(), dhpublickey.getParams().getG()));
      } else {
         throw new InvalidKeyException(sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("05=s't:06:'=5-s$&6?=0t81*t5;!t\u00168s\u00132928}"));
      }
   }

   public static sprhgb spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprkb) {
         sprkb sprkb = (sprkb)privatekey;
         return new sprimd(
            sprkb.getX(), new sprpgd(sprkb.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprkb.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */())
         );
      } else if (privatekey instanceof DHPrivateKey) {
         DHPrivateKey dhprivatekey = (DHPrivateKey)privatekey;
         return new sprimd(dhprivatekey.getX(), new sprpgd(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG()));
      } else {
         throw new InvalidKeyException(sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("r|\u007f:e=xytsetwd1mctg|ex1vtd1{~o1X}=V|||}3"));
      }
   }
}
