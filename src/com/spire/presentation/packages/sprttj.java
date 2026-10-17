package com.spire.presentation.packages;

import com.spire.presentation.SaveToImageOption;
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

public class sprttj extends sprclj {
   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (key instanceof DHPublicKey) {
         return new sprczj((DHPublicKey)key);
      } else if (key instanceof DHPrivateKey) {
         return new sprzbk((DHPrivateKey)key);
      } else {
         throw new InvalidKeyException(sprfwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("@kR._w[k\u000b{EeEa\\`"));
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprlem sprlem;
      if ((sprlem = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2509_)) {
         return new sprzbk(sprcom);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u2023_)) {
         return new sprzbk(sprcom);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, SaveToImageOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u000bn\b{\u000e}\u000fdG`\u0003l\t}\u000eo\u000el\u0015)"))
               .append(sprlem)
               .append(sprfwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bgE.@kR.Ea_.YkHaL`B}Nj"))
               .toString()
         );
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
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof DHPublicKeySpec) {
         try {
            return new sprczj((DHPublicKeySpec)keyspec);
         } catch (IllegalArgumentException illegalargumentexception) {
            throw new sprboj(illegalargumentexception.getMessage(), illegalargumentexception);
         }
      } else {
         return super.engineGeneratePublic(keyspec);
      }
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprlem sprlem;
      if ((sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2509_)) {
         return new sprczj(sprvhm);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprbr.spr_u2023_)) {
         return new sprczj(sprvhm);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, SaveToImageOption.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u000bn\b{\u000e}\u000fdG`\u0003l\t}\u000eo\u000el\u0015)"))
               .append(sprlem)
               .append(sprfwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bgE.@kR.Ea_.YkHaL`B}Nj"))
               .toString()
         );
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      return keyspec instanceof DHPrivateKeySpec ? new sprzbk((DHPrivateKeySpec)keyspec) : super.engineGeneratePrivate(keyspec);
   }
}
