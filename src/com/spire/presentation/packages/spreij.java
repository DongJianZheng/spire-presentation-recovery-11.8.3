package com.spire.presentation.packages;


import com.spire.presentation.packages.sprclj;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprdt;
import com.spire.presentation.packages.sprekj;
import com.spire.presentation.packages.sprguh;
import com.spire.presentation.packages.sprgxh;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlmj;
import com.spire.presentation.packages.sprnlj;
import com.spire.presentation.packages.sprnsh;
import com.spire.presentation.packages.sprqtha;
import com.spire.presentation.packages.sprqwl;
import com.spire.presentation.packages.sprrxh;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprxgf;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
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

public class spreij extends sprclj {
   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprlem sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */();
      if (this.spr_u2510__u2440_/* $VF was: spr┐⑀ */(sprlem)) {
         return new sprekj(sprvhm);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprqtha.spr_u2156__u201C_/* $VF was: spr⅖“ */("5k3h&n o9'=c1i n2n1ut"))
               .append(sprlem)
               .append(sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("@z\u000e3\u000bv\u00193\u000e|\u00143\u0012v\u0003|\u0007}\t`\u0005w"))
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
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprnsh) {
         return new sprekj((sprnsh)keyspec, sprsci.spr_u203B_);
      } else {
         return keyspec instanceof ECPublicKeySpec ? new sprekj((ECPublicKeySpec)keyspec) : super.engineGeneratePublic(keyspec);
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprlem sprlem = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */();
      if (this.spr_u2510__u2440_/* $VF was: spr┐⑀ */(sprlem)) {
         return new sprlmj(sprcom);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprqtha.spr_u2156__u201C_/* $VF was: spr⅖“ */("5k3h&n o9'=c1i n2n1ut"))
               .append(sprlem)
               .append(sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("@z\u000e3\u000bv\u00193\u000e|\u00143\u0012v\u0003|\u0007}\t`\u0005w"))
               .toString()
         );
      }
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      throw new InvalidKeyException(sprqtha.spr_u2156__u201C_/* $VF was: spr⅖“ */("l1~ts-w1'!i?i;p:"));
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprguh) {
         return new sprlmj((sprguh)keyspec);
      } else {
         return keyspec instanceof ECPrivateKeySpec ? new sprlmj((ECPrivateKeySpec)keyspec) : super.engineGeneratePrivate(keyspec);
      }
   }

   private /* synthetic */ boolean spr_u2510__u2440_(sprlem arg0) {
        return arg0.spr_u2327__u222E_((sprxgf)sprdt.spr_uFE3B_) || arg0.spr_u2327__u222E_((sprxgf)sprdt.spr_u2018_) || arg0.spr_u2327__u222E_((sprxgf)sprdt.spr_u2046_) || arg0.spr_u2327__u222E_((sprxgf)sprdt.spr_u00AE_);
    }
}
