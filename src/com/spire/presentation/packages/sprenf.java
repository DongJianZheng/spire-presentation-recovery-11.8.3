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

public class sprenf extends KeyFactorySpi implements sprcn {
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
               .insert(0, spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("AS\u007fS{Jz\u001d\u007fXm\u001dgMq^}[}^uI}Rz\u00074"))
               .append(keyspec)
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprukf(sprcom);
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprgrf(sprvhm);
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprukf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprgrf)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprmxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0017a\fb\t}\u000bf\u001cvYy\u001ckYf\u0000b\u001c(Y"))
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
            .insert(0, spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("AS\u007fS{Jz\u001d\u007fXm\u001dgMq^}[}^uI}Rz\u00074"))
            .append(oclass)
            .append(".")
            .toString()
      );
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprukf) && !(key instanceof sprgrf)) {
         throw new InvalidKeyException(sprmxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0017a\fb\t}\u000bf\u001cvYy\u001ckYf\u0000b\u001c"));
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
               .insert(0, spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("ASgHdM{O`Xp\u001d\u007fXm\u001dgMq^}[}^uI}Rz\u00074"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }
}
