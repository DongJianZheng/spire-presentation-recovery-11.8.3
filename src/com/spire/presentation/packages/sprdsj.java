package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHPrivateKeySpec;
import javax.crypto.spec.DHPublicKeySpec;

public class sprdsj extends sprclj {
   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprsxh) {
         return new spremj((sprsxh)keyspec);
      } else {
         return keyspec instanceof DHPrivateKeySpec ? new spremj((DHPrivateKeySpec)keyspec) : super.engineGeneratePrivate(keyspec);
      }
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(DHPrivateKeySpec.class) && key instanceof DHPrivateKey) {
         DHPrivateKey dhprivatekey = (DHPrivateKey)key;
         return new DHPrivateKeySpec(dhprivatekey.getX(), dhprivatekey.getParams().getP(), dhprivatekey.getParams().getG());
      } else if (oclass.isAssignableFrom(DHPublicKeySpec.class) && key instanceof DHPublicKey) {
         DHPublicKey dhpublickey = (DHPublicKey)key;
         return new DHPublicKeySpec(dhpublickey.getY(), dhpublickey.getParams().getP(), dhpublickey.getParams().getG());
      } else {
         return super.engineGetKeySpec(key, oclass);
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprlem sprlem;
      if ((sprlem = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2509_)) {
         return new spremj(sprcom);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u2023_)) {
         return new spremj(sprcom);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprgt.spr_u2019_)) {
         return new spremj(sprcom);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprqyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q]W^BXDY]\u0011YUU_DXVXUC\u0010"))
               .append(sprlem)
               .append(sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">qp8u}g8pwj8l}}wyvwk{|"))
               .toString()
         );
      }
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (key instanceof DHPublicKey) {
         return new sprxoj((DHPublicKey)key);
      } else if (key instanceof DHPrivateKey) {
         return new spremj((DHPrivateKey)key);
      } else if (key instanceof sprdj) {
         return new sprxoj((sprdj)key);
      } else if (key instanceof sprbo) {
         return new spremj((sprbo)key);
      } else {
         throw new InvalidKeyException(sprqyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZUH\u0010EIAU\u0011E_[__F^"));
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprovh) {
         return new sprxoj((sprovh)keyspec);
      } else {
         return keyspec instanceof DHPublicKeySpec ? new sprxoj((DHPublicKeySpec)keyspec) : super.engineGeneratePublic(keyspec);
      }
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprlem sprlem;
      if ((sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2509_)) {
         return new sprxoj(sprvhm);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u2023_)) {
         return new sprxoj(sprvhm);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprgt.spr_u2019_)) {
         return new sprxoj(sprvhm);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("yr\u007fqjwlvu>qz}plw~w}l8"))
               .append(sprlem)
               .append(sprqyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011Y_\u0010ZUH\u0010__E\u0010CUR_V^XCTT"))
               .toString()
         );
      }
   }
}
