package com.spire.presentation.packages;

import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public abstract class sprclj extends KeyFactorySpi implements sprcn {
   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof X509EncodedKeySpec) {
         try {
            return this.spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(((X509EncodedKeySpec)keyspec).getEncoded()));
         } catch (Exception exception) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u007f~~yty1vtd1naxr=\u007fre=cxrrvsxgty+="))
                  .append(exception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new InvalidKeySpecException(sprdal.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u001c&Y,\t:\u001a\u007f\u00170\r\u007f\u000b:\u001a0\u001e1\u0010%\u001c;"));
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PKCS8EncodedKeySpec) {
         try {
            return this.spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(((PKCS8EncodedKeySpec)keyspec).getEncoded()));
         } catch (Exception exception) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u007f~~yty1vtd1naxr=\u007fre=cxrrvsxgty+="))
                  .append(exception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new InvalidKeySpecException(sprdal.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u001c&Y,\t:\u001a\u007f\u00170\r\u007f\u000b:\u001a0\u001e1\u0010%\u001c;"));
      }
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(PKCS8EncodedKeySpec.class) && key.getFormat().equals(sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("AVRN2%"))) {
         return new PKCS8EncodedKeySpec(key.getEncoded());
      } else if (oclass.isAssignableFrom(X509EncodedKeySpec.class) && key.getFormat().equals(sprdal.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007WjIf"))) {
         return new X509EncodedKeySpec(key.getEncoded());
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder().insert(0, sprqje.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fre=xpaqtptsexu=hxe=")).append(key).append(" ").append(oclass).toString()
         );
      }
   }
}
