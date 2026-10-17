package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import java.util.Set;

public class sprbkf extends sprpqf {
   private static final Set<sprlem> spr_u2031_ = new HashSet<>();

   public sprbkf() {
      super(spr_u2031_);
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprpjf) && !(key instanceof sprkif)) {
         throw new InvalidKeyException(sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("mGK\\HYW[LL\\\tSLA\tLPHL"));
      } else {
         return key;
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprpjf(sprcom);
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprpjf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprkif)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprdmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"S\u0004H\u0007M\u0018O\u0003X\u0013\u001d\u001cX\u000e\u001d\u0003D\u0007XM\u001d"))
                  .append(key.getClass())
                  .append(".")
                  .toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder().insert(0, sprxgi.spr_u2156__u201C_/* $VF was: spr⅖“ */("|VBVFOG\u0018B]P\u0018ZHL[@^@[HL@WG\u0002\t")).append(oclass).append(".").toString()
      );
   }

   public sprbkf(sprlem sprlem) {
      super(sprlem);
   }

   static {
      spr_u2031_.add(sprjv.spr_u258F_);
      spr_u2031_.add(sprjv.spr_u21A0_);
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprkif(sprvhm);
   }
}
