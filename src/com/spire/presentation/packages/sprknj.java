package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;

public class sprknj extends sprclj {
   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprlem sprlem;
      if ((sprlem = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprqo.spr_uFE34_)) {
         return new sprarj(sprcom);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("TwRtGrAsX;\\\u007fPuArSrPi\u0015"))
               .append(sprlem)
               .append(sprndz.spr_u2156__u201C_/* $VF was: spr⅖“ */("}D3\r6H$\r3B)\r/H>B:C4^8I"))
               .toString()
         );
      }
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(sprzqh.class) && key instanceof spruv) {
         spruv spruv;
         sprmsh sprmsh = (spruv = (spruv)key).spr_u25D1_/* $VF was: spr◑ */().spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */();
         return new sprzqh(spruv.spr_u3181_(), sprmsh.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmsh.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprmsh.spr_u2026__u00A9_/* $VF was: spr…© */());
      } else if (oclass.isAssignableFrom(sprdph.class) && key instanceof sprpr) {
         sprpr sprpr;
         sprmsh sprmshx = (sprpr = (sprpr)key).spr_u25D1_/* $VF was: spr◑ */().spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */();
         return new sprdph(
            sprpr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprmshx.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmshx.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprmshx.spr_u2026__u00A9_/* $VF was: spr…© */()
         );
      } else {
         return super.engineGetKeySpec(key, oclass);
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      return keyspec instanceof sprzqh ? new sprinj((sprzqh)keyspec) : super.engineGeneratePublic(keyspec);
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (key instanceof spruv) {
         return new sprinj((spruv)key);
      } else if (key instanceof sprpr) {
         return new sprarj((sprpr)key);
      } else {
         throw new InvalidKeyException(spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("pPb\u0015oLkP;@u^uZl["));
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      return keyspec instanceof sprdph ? new sprarj((sprdph)keyspec) : super.engineGeneratePrivate(keyspec);
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprlem sprlem;
      if ((sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprqo.spr_uFE34_)) {
         return new sprinj(sprvhm);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprndz.spr_u2156__u201C_/* $VF was: spr⅖“ */("L1J2_4Y5@}D9H3Y4K4H/\r"))
               .append(sprlem)
               .append(spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\\u\u0015pPb\u0015uZo\u0015iPxZ|[rF~Q"))
               .toString()
         );
      }
   }
}
