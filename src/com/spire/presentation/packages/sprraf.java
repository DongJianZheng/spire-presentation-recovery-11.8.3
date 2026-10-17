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

public class sprraf extends KeyFactorySpi implements sprcn {
   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprjbf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprrxe)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017:\u0011!\u0012$\r&\u00161\u0006t\t1\u001bt\u0016-\u00121Xt"))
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
            .insert(0, sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0001!\u0001%\u0018$O!\n3O9\u001f/\f#\t#\f+\u001b#\u0000$Uj"))
            .append(oclass)
            .append(".")
            .toString()
      );
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprrxe(sprvhm);
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprjbf) && !(key instanceof sprrxe)) {
         throw new InvalidKeyException(sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017:\u0011!\u0012$\r&\u00161\u0006t\t1\u001bt\u0016-\u00121"));
      } else {
         return key;
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprjbf(sprcom);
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
               .insert(0, sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u00019\u001a:\u001f%\u001d>\n.O!\n3O9\u001f/\f#\t#\f+\u001b#\u0000$Uj"))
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
               .insert(0, sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\f?\f;\u0015:B?\u0007-B'\u00121\u0001=\u0004=\u00015\u0016=\r:Xt"))
               .append(keyspec)
               .append(".")
               .toString()
         );
      }
   }
}
