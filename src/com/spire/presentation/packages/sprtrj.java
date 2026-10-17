package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;

public class sprtrj {
   public static spryye spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprbo) {
         sprbo sprbo = (sprbo)privatekey;
         return new sprwrk(
            sprbo.getX(), new sprcuk(sprbo.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprbo.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */())
         );
      } else if (privatekey instanceof DHPrivateKey) {
         DHPrivateKey dhprivatekey = (DHPrivateKey)privatekey;
         return new sprwrk(dhprivatekey.getX(), new sprcuk(dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG()));
      } else {
         throw new InvalidKeyException(
            sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001fI\u0012\u000f\b\b\u0015L\u0019F\bA\u001aQ\\X\u000eA\nI\bM\\C\u0019Q\\N\u0013Z\\m\u0010\b;I\u0011I\u0010\u0006"
            )
         );
      }
   }

   public static spryye spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprdj) {
         sprdj sprdj = (sprdj)publickey;
         return new sprssk(
            sprdj.getY(), new sprcuk(sprdj.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprdj.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */())
         );
      } else if (publickey instanceof DHPublicKey) {
         DHPublicKey dhpublickey = (DHPublicKey)publickey;
         return new sprssk(dhpublickey.getY(), new sprcuk(dhpublickey.getParams().getP(), dhpublickey.getParams().getG()));
      } else {
         throw new InvalidKeyException(sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZwW1M6Pr\\xM\u007f_o\u0019fLtU\u007fZ6Rs@6_yK6|z\u0019QX{Xz\u0017"));
      }
   }
}
