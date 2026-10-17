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

public class sprcuc extends sprknc {
   @Override
   public PublicKey spr_u233B_/* $VF was: spr⌻ */(sprdce sprdce) throws IOException {
      sprtzd sprtzd;
      if (!(sprtzd = sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */()).equals(sprjk.spr_u201D_) && !sprtzd.equals(sprjk.spr_u2031_)) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("583;&= <9t=01: =2=1&t"))
               .append(sprtzd)
               .append(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0018EQ@\u0014RQE\u001e_QY\u0014H\u001eL\u001fB\u0002N\u0015"))
               .toString()
         );
      } else {
         return new sprccd(sprdce);
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprhqb) {
         return new sprwvc((sprhqb)keyspec);
      } else {
         return keyspec instanceof ECPrivateKeySpec ? new sprwvc((ECPrivateKeySpec)keyspec) : super.engineGeneratePrivate(keyspec);
      }
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(ECPublicKeySpec.class) && key instanceof ECPublicKey) {
         ECPublicKey ecpublickey1;
         if ((ecpublickey1 = (ECPublicKey)key).getParams() != null) {
            return new ECPublicKeySpec(ecpublickey1.getW(), ecpublickey1.getParams());
         }

         sprlpb sprlpb = sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new ECPublicKeySpec(
            ecpublickey1.getW(),
            sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprlpb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpb.spr_u222E__u2031_/* $VF was: spr∮‱ */()), sprlpb)
         );
      } else if (oclass.isAssignableFrom(ECPrivateKeySpec.class) && key instanceof ECPrivateKey) {
         ECPrivateKey ecprivatekey1;
         if ((ecprivatekey1 = (ECPrivateKey)key).getParams() != null) {
            return new ECPrivateKeySpec(ecprivatekey1.getS(), ecprivatekey1.getParams());
         }

         sprlpb sprlpbx = sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new ECPrivateKeySpec(
            ecprivatekey1.getS(),
            sprijc.spr_uFE3C__u2022_/* $VF was: spr︼• */(
               sprijc.spr_u2508__u2030_/* $VF was: spr┈‰ */(sprlpbx.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprlpbx.spr_u222E__u2031_/* $VF was: spr∮‱ */()), sprlpbx
            )
         );
      } else if (oclass.isAssignableFrom(sprkkb.class) && key instanceof ECPublicKey) {
         ECPublicKey ecpublickey;
         if ((ecpublickey = (ECPublicKey)key).getParams() != null) {
            return new sprkkb(
               sprijc.spr_u253B__u2022_/* $VF was: spr┻• */(ecpublickey.getParams(), ecpublickey.getW(), false),
               sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(ecpublickey.getParams(), false)
            );
         }

         sprlpb sprlpbxx = sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new sprkkb(sprijc.spr_u253B__u2022_/* $VF was: spr┻• */(ecpublickey.getParams(), ecpublickey.getW(), false), sprlpbxx);
      } else if (oclass.isAssignableFrom(sprhqb.class) && key instanceof ECPrivateKey) {
         ECPrivateKey ecprivatekey;
         if ((ecprivatekey = (ECPrivateKey)key).getParams() != null) {
            return new sprhqb(ecprivatekey.getS(), sprijc.spr_u252B__u2022_/* $VF was: spr┫• */(ecprivatekey.getParams(), false));
         }

         sprlpb sprlpbxxx = sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */();
         return new sprhqb(ecprivatekey.getS(), sprlpbxxx);
      } else {
         return super.engineGetKeySpec(key, oclass);
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprkkb) {
         return new sprccd((sprkkb)keyspec);
      } else {
         return keyspec instanceof ECPublicKeySpec ? new sprccd((ECPublicKeySpec)keyspec) : super.engineGeneratePublic(keyspec);
      }
   }

   @Override
   public PrivateKey spr_u2328_/* $VF was: spr⌨ */(sprmke sprmke) throws IOException {
      sprtzd sprtzd;
      if (!(sprtzd = sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */()).equals(sprjk.spr_u201D_) && !sprtzd.equals(sprjk.spr_u2031_)) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("583;&= <9t=01: =2=1&t"))
               .append(sprtzd)
               .append(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0018EQ@\u0014RQE\u001e_QY\u0014H\u001eL\u001fB\u0002N\u0015"))
               .toString()
         );
      } else {
         return new sprwvc(sprmke);
      }
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      throw new InvalidKeyException(sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("?1-t -$1t!:?:;#:"));
   }
}
