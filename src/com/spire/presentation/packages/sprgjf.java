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

public class sprgjf extends KeyFactorySpi implements sprcn {
   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprlmf(sprcom);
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
               .insert(0, sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u000b\u007f\u000b{\u0012zE\u007f\u0000mEg\u0015q\u0006}\u0003}\u0006u\u0011}\nz_4"))
               .append(keyspec)
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprlmf) && !(key instanceof sprmlf)) {
         throw new InvalidKeyException(sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004q\"j!o>m%z5?:z(?%f!z"));
      } else {
         return key;
      }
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
               .insert(0, sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u000bg\u0010d\u0015{\u0017`\u0000pE\u007f\u0000mEg\u0015q\u0006}\u0003}\u0006u\u0011}\nz_4"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprlmf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprmlf)) {
            throw new InvalidKeySpecException(
               new StringBuilder().insert(0, sprxvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004q\"j!o>m%z5?:z(?%f!zk?")).append(key.getClass()).append(".").toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder()
            .insert(0, sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u000b\u007f\u000b{\u0012zE\u007f\u0000mEg\u0015q\u0006}\u0003}\u0006u\u0011}\nz_4"))
            .append(oclass)
            .append(".")
            .toString()
      );
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprmlf(sprvhm);
   }
}
