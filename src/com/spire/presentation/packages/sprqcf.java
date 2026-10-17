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

public class sprqcf extends KeyFactorySpi implements sprcn {
   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprkcf(sprcom);
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprkcf) && !(key instanceof sprsaf)) {
         throw new InvalidKeyException(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\np\u0011s\u0014l\u0016w\u0001gDh\u0001zDw\u001ds\u0001"));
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
               .insert(0, sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("fs`hcm|ogxw=xxj=`mv~z{z~rizr}'3"))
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
               .insert(0, sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011m\u000fm\u000bt\n#\u000ff\u001d#\u0017s\u0001`\re\r`\u0005w\rl\n9D"))
               .append(keyspec)
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprsaf(sprvhm);
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprkcf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprsaf)) {
            throw new InvalidKeySpecException(
               new StringBuilder().insert(0, sprjgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("h}nfmcraivy3vvd3ijmv'3")).append(key.getClass()).append(".").toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder()
            .insert(0, sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011m\u000fm\u000bt\n#\u000ff\u001d#\u0017s\u0001`\re\r`\u0005w\rl\n9D"))
            .append(oclass)
            .append(".")
            .toString()
      );
   }
}
