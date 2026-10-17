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

public class sprauj extends sprclj {
   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprnsh) {
         return new sprctj((sprnsh)keyspec, sprsci.spr_u203B_);
      } else {
         return keyspec instanceof ECPublicKeySpec ? new sprctj((ECPublicKeySpec)keyspec) : super.engineGeneratePublic(keyspec);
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
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      throw new InvalidKeyException(sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9H+\r&T\"HrX<F<B%C"));
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprlem sprlem;
      if (!(sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprcr.spr_u2030_)
         && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprcr.spr_u232B_)) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0016d\u0015q\u0013w\u0012nZj\u001ef\u0014w\u0013e\u0013f\b#"))
               .append(sprlem)
               .append(sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("rD<\r9H+\r<B&\r H1B5C;^7I"))
               .toString()
         );
      } else {
         return new sprctj(sprvhm);
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprguh) {
         return new sprqbk((sprguh)keyspec);
      } else {
         return keyspec instanceof ECPrivateKeySpec ? new sprqbk((ECPrivateKeySpec)keyspec) : super.engineGeneratePrivate(keyspec);
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprlem sprlem;
      if (!(sprlem = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprcr.spr_u2030_)
         && !sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprcr.spr_u232B_)) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0016d\u0015q\u0013w\u0012nZj\u001ef\u0014w\u0013e\u0013f\b#"))
               .append(sprlem)
               .append(sprfvca.spr_u2156__u201C_/* $VF was: spr⅖“ */("rD<\r9H+\r<B&\r H1B5C;^7I"))
               .toString()
         );
      } else {
         return new sprqbk(sprcom);
      }
   }
}
