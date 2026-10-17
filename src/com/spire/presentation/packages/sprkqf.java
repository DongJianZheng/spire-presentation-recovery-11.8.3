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

public class sprkqf extends KeyFactorySpi implements sprcn {
   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprwpf) && !(key instanceof sprwnf)) {
         throw new InvalidKeyException(
            sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\r\u0012\u0016\u0011\u0013\u000e\u0011\u0015\u0006\u0005C\n\u0006\u0018C\u0015\u001a\u0011\u0006")
         );
      } else {
         return key;
      }
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprwpf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprwnf)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("0e\u0016~\u0015{\ny\u0011n\u0001+\u000en\u001c+\u0011r\u0015n_+"))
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
            .insert(
               0, sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u000f\b\u000f\f\u0016\rA\b\u0004\u001aA\u0010\u0011\u0006\u0002\n\u0007\n\u0002\u0002\u0015\n\u000e\r[C")
            )
            .append(oclass)
            .append(".")
            .toString()
      );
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
               .insert(0, spruzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u000b`\u000bd\u0012eE`\u0000rEx\u0015n\u0006b\u0003b\u0006j\u0011b\ne_+"))
               .append(keyspec)
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprwnf(sprvhm);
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
               .insert(
                  0,
                  sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "6\u000f\u0010\u0014\u0013\u0011\f\u0013\u0017\u0004\u0007A\b\u0004\u001aA\u0010\u0011\u0006\u0002\n\u0007\n\u0002\u0002\u0015\n\u000e\r[C"
                  )
               )
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprwpf(sprcom);
   }
}
