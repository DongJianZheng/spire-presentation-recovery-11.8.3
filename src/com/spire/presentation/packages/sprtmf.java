package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public class sprtmf extends KeyFactorySpi implements sprcn {
   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprjjf(sprcom);
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof X509EncodedKeySpec) {
         byte[] abyte = ((X509EncodedKeySpec)keyspec).getEncoded();

         try {
            return this.spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte));
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder().insert(0, sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("{DEDA]@\nEOW\n]ZKIGLGIO^GE@\u0010\u000e")).append(keyspec).append(".").toString()
         );
      }
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprhtf(sprvhm);
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PKCS8EncodedKeySpec) {
         byte[] abyte = ((PKCS8EncodedKeySpec)keyspec).getEncoded();

         try {
            return this.spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)));
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u001aU\u0001V\u0004I\u0006R\u0011BTM\u0011_TU\u0004C\u0017O\u0012O\u0017G\u0000O\u001bHN\u0006"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprjjf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprhtf)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f@Y[Z^E\\^KN\u000eAKS\u000e^WZK\u0010\u000e"))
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
         new StringBuilder()
            .insert(0, spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u001aM\u001aI\u0003HTM\u0011_TU\u0004C\u0017O\u0012O\u0017G\u0000O\u001bHN\u0006"))
            .append(oclass)
            .append(".")
            .toString()
      );
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprjjf) && !(key instanceof sprhtf)) {
         throw new InvalidKeyException(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f@Y[Z^E\\^KN\u000eAKS\u000e^WZK"));
      } else {
         return key;
      }
   }
}
