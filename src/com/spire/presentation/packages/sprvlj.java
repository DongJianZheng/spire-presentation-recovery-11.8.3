package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;

public class sprvlj extends sprclj {
   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprnsh) {
         return new sprxlj((sprnsh)keyspec, sprsci.spr_u203B_);
      } else {
         return keyspec instanceof ECPublicKeySpec ? new sprxlj((ECPublicKeySpec)keyspec) : super.engineGeneratePublic(keyspec);
      }
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      throw new InvalidKeyException(sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("I;[~V'R;\u0002+L5L1U0"));
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprlem sprlem;
      if ((sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprqo.spr_u00AE_)) {
         return new sprxlj(sprvhm);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprqo.spr_u2018_)) {
         return new sprxlj(sprvhm);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprqo.spr_u2042_)) {
         return new sprxlj(sprvhm);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003t\u0005w\u0010q\u0016p\u000f8\u000b|\u0007v\u0016q\u0004q\u0007jB"))
               .append(sprlem)
               .append(sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00027L~I;[~L1V~P;A1E0K-G:"))
               .toString()
         );
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprlem sprlem;
      if ((sprlem = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprqo.spr_u00AE_)) {
         return new sprhnj(sprcom);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprqo.spr_u2018_)) {
         return new sprhnj(sprcom);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprqo.spr_u2042_)) {
         return new sprhnj(sprcom);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprqgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003t\u0005w\u0010q\u0016p\u000f8\u000b|\u0007v\u0016q\u0004q\u0007jB"))
               .append(sprlem)
               .append(sprnvc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00027L~I;[~L1V~P;A1E0K-G:"))
               .toString()
         );
      }
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(ECPublicKeySpec.class) && key instanceof ECPublicKey) {
         ECPublicKey ecpublickey1;
         if ((ecpublickey1 = (ECPublicKey)key).getParams() != null) {
            return new ECPublicKeySpec(ecpublickey1.getW(), ecpublickey1.getParams());
         }

         sprrxh sprrxh = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new ECPublicKeySpec(
            ecpublickey1.getW(),
            sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxh.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxh.spr_u222E__u2031_/* $VF was: spr∮‱ */()), sprrxh)
         );
      } else if (oclass.isAssignableFrom(ECPrivateKeySpec.class) && key instanceof ECPrivateKey) {
         ECPrivateKey ecprivatekey1;
         if ((ecprivatekey1 = (ECPrivateKey)key).getParams() != null) {
            return new ECPrivateKeySpec(ecprivatekey1.getS(), ecprivatekey1.getParams());
         }

         sprrxh sprrxhx = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new ECPrivateKeySpec(
            ecprivatekey1.getS(),
            sprnlj.spr_u2506__u233E_/* $VF was: spr┆⌾ */(
               sprnlj.spr_u2588__u233B_/* $VF was: spr█⌻ */(sprrxhx.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprrxhx.spr_u222E__u2031_/* $VF was: spr∮‱ */()), sprrxhx
            )
         );
      } else if (oclass.isAssignableFrom(sprnsh.class) && key instanceof ECPublicKey) {
         ECPublicKey ecpublickey;
         if ((ecpublickey = (ECPublicKey)key).getParams() != null) {
            return new sprnsh(
               sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(ecpublickey.getParams(), ecpublickey.getW()), sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(ecpublickey.getParams())
            );
         }

         sprrxh sprrxhxx = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new sprnsh(sprnlj.spr_u322D__u20DF__u233E_/* $VF was: spr㈭⃟⌾ */(ecpublickey.getParams(), ecpublickey.getW()), sprrxhxx);
      } else if (oclass.isAssignableFrom(sprguh.class) && key instanceof ECPrivateKey) {
         ECPrivateKey ecprivatekey;
         if ((ecprivatekey = (ECPrivateKey)key).getParams() != null) {
            return new sprguh(ecprivatekey.getS(), sprnlj.spr_u2580__u233C_/* $VF was: spr▀⌼ */(ecprivatekey.getParams()));
         }

         sprrxh sprrxhxxx = sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new sprguh(ecprivatekey.getS(), sprrxhxxx);
      } else {
         return super.engineGetKeySpec(key, oclass);
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprguh) {
         return new sprhnj((sprguh)keyspec);
      } else {
         return keyspec instanceof ECPrivateKeySpec ? new sprhnj((ECPrivateKeySpec)keyspec) : super.engineGeneratePrivate(keyspec);
      }
   }
}
