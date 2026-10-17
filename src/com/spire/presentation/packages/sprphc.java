package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;

public class sprphc {
   public static sprhgb spr_u222B__u2046_/* $VF was: spr∫⁆ */(PrivateKey privatekey) throws InvalidKeyException {
      if (privatekey instanceof sprnc) {
         sprnc sprnc;
         sprrob sprrob = (sprnc = (sprnc)privatekey).spr_u25D1_/* $VF was: spr◑ */().spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */();
         return new sprshd(
            sprnc.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            new sprcfd(sprrob.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprrob.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprrob.spr_u2026__u00A9_/* $VF was: spr…© */())
         );
      } else {
         throw new InvalidKeyException(sprsbj.spr_u2156__u201C_/* $VF was: spr⅖“ */("K~F8\\?A{Mq\\vNf\bXgL|,\u001c.\u0018?XmAiIkM?CzQ1"));
      }
   }

   public static sprhgb spr_u215A__u2046_/* $VF was: spr⅚⁆ */(PublicKey publickey) throws InvalidKeyException {
      if (publickey instanceof sprpc) {
         sprpc sprpc;
         sprrob sprrob = (sprpc = (sprpc)publickey).spr_u25D1_/* $VF was: spr◑ */().spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */();
         return new sprpcd(sprpc.spr_u3181_(), new sprcfd(sprrob.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprrob.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprrob.spr_u2026__u00A9_/* $VF was: spr…© */()));
      } else {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(
                  0,
                  sprdmo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0014\\\u0019\u001a\u0003\u001d\u001eY\u0012S\u0003T\u0011DWz8n#\u000eC\fG\u001d\u0007H\u0015Q\u001e^WV\u0012DM\u001d"
                  )
               )
               .append(publickey.getClass().getName())
               .toString()
         );
      }
   }
}
