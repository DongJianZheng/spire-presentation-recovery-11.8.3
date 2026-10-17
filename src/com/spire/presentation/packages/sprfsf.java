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

public class sprfsf extends KeyFactorySpi implements sprcn {
   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprhrf(sprvhm);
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
                  spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "#\u001e\u0005\u0005\u0006\u0000\u0019\u0002\u0002\u0015\u0012P\u001d\u0015\u000fP\u0005\u0000\u0013\u0013\u001f\u0016\u001f\u0013\u0017\u0004\u001f\u001f\u0018JV"
                  )
               )
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprnlf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprhrf)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprwry.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014S2H1M.O5X%\u001d*X8\u001d5D1X{\u001d"))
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
               0,
               spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "#\u001e\u001d\u001e\u0019\u0007\u0018P\u001d\u0015\u000fP\u0005\u0000\u0013\u0013\u001f\u0016\u001f\u0013\u0017\u0004\u001f\u001f\u0018JV"
               )
            )
            .append(oclass)
            .append(".")
            .toString()
      );
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprnlf) && !(key instanceof sprhrf)) {
         throw new InvalidKeyException(sprwry.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014S2H1M.O5X%\u001d*X8\u001d5D1X"));
      } else {
         return key;
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprnlf(sprcom);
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
                  spryrh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "#\u001e\u001d\u001e\u0019\u0007\u0018P\u001d\u0015\u000fP\u0005\u0000\u0013\u0013\u001f\u0016\u001f\u0013\u0017\u0004\u001f\u001f\u0018JV"
                  )
               )
               .append(keyspec)
               .append(".")
               .toString()
         );
      }
   }
}
