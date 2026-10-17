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

public class spresf extends KeyFactorySpi implements sprcn {
   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprssf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprqif)) {
            throw new InvalidKeySpecException(
               new StringBuilder().insert(0, sprojn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001650.3+,)7>'{(>:{7\"3>y{")).append(key.getClass()).append(".").toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder()
            .insert(0, sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */(";>\u0005>\u0001'\u0000p\u00055\u0017p\u001d \u000b3\u00076\u00073\u000f$\u0007?\u0000jN"))
            .append(oclass)
            .append(".")
            .toString()
      );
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
               .insert(0, sprojn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e-(6+341/&?c0&\"c(3> 2%2 :72,5y{"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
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
               .insert(0, sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */(";>\u0005>\u0001'\u0000p\u00055\u0017p\u001d \u000b3\u00076\u00073\u000f$\u0007?\u0000jN"))
               .append(keyspec)
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprqif(sprvhm);
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprssf(sprcom);
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprssf) && !(key instanceof sprqif)) {
         throw new InvalidKeyException(sprojn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001650.3+,)7>'{(>:{7\"3>"));
      } else {
         return key;
      }
   }
}
