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

public class sprdnf extends KeyFactorySpi implements sprcn {
   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprcrf) && !(key instanceof sprdpf)) {
         throw new InvalidKeyException(sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" F&]%X:Z!M1\b>M,\b!Q%M"));
      } else {
         return key;
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprcrf(sprcom);
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PKCS8EncodedKeySpec) {
         byte[] abyte = ((PKCS8EncodedKeySpec)keyspec).getEncoded();

         try {
            return this.spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)));
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString(), exception);
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprjjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("r>t%w h\"s5cpl5~pt b3n6n3f$n?ij'"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprcrf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprdpf)) {
            throw new InvalidKeySpecException(
               new StringBuilder().insert(0, sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" F&]%X:Z!M1\b>M,\b!Q%Mo\b")).append(key.getClass()).append(".").toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder().insert(0, sprjjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("r>l>h'ipl5~pt b3n6n3f$n?ij'")).append(oclass).append(".").toString()
      );
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprdpf(sprvhm);
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof X509EncodedKeySpec) {
         byte[] abyte = ((X509EncodedKeySpec)keyspec).getEncoded();

         try {
            return this.spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte));
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString(), exception);
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder().insert(0, sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("];C;G\"FuC0Qu[%M6A3A6I!A:Fo\b")).append(keyspec).append(".").toString()
         );
      }
   }
}
