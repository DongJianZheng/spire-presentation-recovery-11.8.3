package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;

public class sprglc extends sprknc {
   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      return keyspec instanceof sprnjb ? new sprxfc((sprnjb)keyspec) : super.engineGeneratePrivate(keyspec);
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (key instanceof sprpc) {
         return new sprqfc((sprpc)key);
      } else if (key instanceof sprnc) {
         return new sprxfc((sprnc)key);
      } else {
         throw new InvalidKeyException(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017T\u0005\u0011\bH\fT\\D\u0012Z\u0012^\u000b_"));
      }
   }

   @Override
   public PublicKey spr_u233B_/* $VF was: spr⌻ */(sprdce sprdce) throws IOException {
      sprtzd sprtzd;
      if ((sprtzd = sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).equals(sprji.spr_u2022_)) {
         return new sprqfc(sprdce);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */("2N4M!K'J>\u0002:F6L'K5K6Ps"))
               .append(sprtzd)
               .append(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\X\u0012\u0011\u0017T\u0005\u0011\u0012^\b\u0011\u000eT\u001f^\u001b_\u0015B\u0019U"))
               .toString()
         );
      }
   }

   @Override
   public PrivateKey spr_u2328_/* $VF was: spr⌨ */(sprmke sprmke) throws IOException {
      sprtzd sprtzd;
      if ((sprtzd = sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */()).equals(sprji.spr_u2022_)) {
         return new sprxfc(sprmke);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprfdf.spr_u2156__u201C_/* $VF was: spr⅖“ */("2N4M!K'J>\u0002:F6L'K5K6Ps"))
               .append(sprtzd)
               .append(sprhdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\X\u0012\u0011\u0017T\u0005\u0011\u0012^\b\u0011\u000eT\u001f^\u001b_\u0015B\u0019U"))
               .toString()
         );
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      return keyspec instanceof sprqnb ? new sprqfc((sprqnb)keyspec) : super.engineGeneratePublic(keyspec);
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(sprqnb.class) && key instanceof sprpc) {
         sprpc sprpc;
         sprrob sprrob = (sprpc = (sprpc)key).spr_u25D1_/* $VF was: spr◑ */().spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */();
         return new sprqnb(sprpc.spr_u3181_(), sprrob.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprrob.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprrob.spr_u2026__u00A9_/* $VF was: spr…© */());
      } else if (oclass.isAssignableFrom(sprnjb.class) && key instanceof sprnc) {
         sprnc sprnc;
         sprrob sprrobx = (sprnc = (sprnc)key).spr_u25D1_/* $VF was: spr◑ */().spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */();
         return new sprnjb(
            sprnc.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprrobx.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprrobx.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprrobx.spr_u2026__u00A9_/* $VF was: spr…© */()
         );
      } else {
         return super.engineGetKeySpec(key, oclass);
      }
   }
}
