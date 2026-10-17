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

public class sprsif extends KeyFactorySpi implements sprcn {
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
                  0, sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */(",Q\nJ\tO\u0016M\rZ\u001d\u001f\u0012Z\u0000\u001f\nO\u001c\\\u0010Y\u0010\\\u0018K\u0010P\u0017\u0005Y")
               )
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprcpf(sprcom);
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
            new StringBuilder().insert(0, sprqkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("gvYv]o\\8Y}K8AhW{[~[{Sl[w\\\"\u0012")).append(keyspec).append(".").toString()
         );
      }
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprpmf(sprvhm);
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprcpf) && !(key instanceof sprpmf)) {
         throw new InvalidKeyException(sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0017L\fO\tP\u000bK\u001c[YT\u001cFYK\u0000O\u001c"));
      } else {
         return key;
      }
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprcpf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprpmf)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprqkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\\kGhBw@lW|\u0012sWa\u0012lKhW\"\u0012"))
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
            .insert(0, sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */(",Q\u0012Q\u0016H\u0017\u001f\u0012Z\u0000\u001f\nO\u001c\\\u0010Y\u0010\\\u0018K\u0010P\u0017\u0005Y"))
            .append(oclass)
            .append(".")
            .toString()
      );
   }
}
