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

public class sprerf extends KeyFactorySpi implements sprcn {
   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof spruof) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprejf)) {
            throw new InvalidKeySpecException(
               new StringBuilder().insert(0, sprazaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006< '#\"< '77r87*r'+#7ir")).append(key.getClass()).append(".").toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder().insert(0, sprrmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00040:0>)?~:;(~\".4=888=0*81?dq")).append(oclass).append(".").toString()
      );
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new spruof(sprcom);
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprejf(sprvhm);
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
               .insert(0, sprazaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007=!&\"#=!&66s96+s!#70;5;03';<<ir"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof spruof) && !(key instanceof sprejf)) {
         throw new InvalidKeyException(sprrmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b?-$.!1#*4:q54'q*(.4"));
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
            new StringBuilder().insert(0, sprazaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007=9==$<s96+s!#70;5;03';<<ir")).append(keyspec).append(".").toString()
         );
      }
   }
}
