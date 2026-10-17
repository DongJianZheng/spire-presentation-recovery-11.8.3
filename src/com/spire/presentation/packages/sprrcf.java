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

public class sprrcf extends KeyFactorySpi implements sprcn {
   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprpdf(sprvhm);
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprxff(sprcom);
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
               .insert(0, sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002k$p'u8w#`3%<`.%$u2f>c>f6q>j9?w"))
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
               .insert(
                  0,
                  sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "3\u0002\r\u0002\t\u001b\bL\r\t\u001fL\u0015\u001c\u0003\u000f\u000f\n\u000f\u000f\u0007\u0018\u000f\u0003\bVF"
                  )
               )
               .append(keyspec)
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprxff) && !(key instanceof sprpdf)) {
         throw new InvalidKeyException(sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("P9v\"u'j%q2awn2|wq.u2"));
      } else {
         return key;
      }
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprxff) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprpdf)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(
                     0, sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\b\u001f\u0013\u001c\u0016\u0003\u0014\u0018\u0003\bF\u0007\u0003\u0015F\u0018\u001f\u001c\u0003VF")
                  )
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
         new StringBuilder().insert(0, sprccb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002k<k8r9%<`.%$u2f>c>f6q>j9?w")).append(oclass).append(".").toString()
      );
   }
}
