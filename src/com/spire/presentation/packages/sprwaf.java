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

public class sprwaf extends KeyFactorySpi implements sprcn {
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
               .insert(
                  0,
                  sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "%^\u0003E\u0000@\u001fB\u0004U\u0014\u0010\u001bU\t\u0010\u0003@\u0015S\u0019V\u0019S\u0011D\u0019_\u001e\nP"
                  )
               )
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprpze(sprvhm);
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprgcf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprpze)) {
            throw new InvalidKeySpecException(
               new StringBuilder().insert(0, sprzoaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n~,e/`0b+u;04u&0+i/ue0")).append(key.getClass()).append(".").toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder()
            .insert(0, sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("%^\u001b^\u001fG\u001e\u0010\u001bU\t\u0010\u0003@\u0015S\u0019V\u0019S\u0011D\u0019_\u001e\nP"))
            .append(oclass)
            .append(".")
            .toString()
      );
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprgcf(sprcom);
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprgcf) && !(key instanceof sprpze)) {
         throw new InvalidKeyException(sprzoaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n~,e/`0b+u;04u&0+i/u"));
      } else {
         return key;
      }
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
            new StringBuilder()
               .insert(0, sprljn.spr_u2156__u201C_/* $VF was: spr⅖“ */("%^\u001b^\u001fG\u001e\u0010\u001bU\t\u0010\u0003@\u0015S\u0019V\u0019S\u0011D\u0019_\u001e\nP"))
               .append(keyspec)
               .append(".")
               .toString()
         );
      }
   }
}
