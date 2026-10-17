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

public class sprsfb extends KeyFactorySpi implements sprj {
   @Override
   public PublicKey spr_u233B_/* $VF was: spr⌻ */(sprdce sprdce) throws IOException {
      sprvxa sprvxa = com.spire.presentation.packages.sprvxa.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdce.spr_u2156__u21A0_/* $VF was: spr⅖↠ */());
      return new sprndb(
         sprvxa.spr_u258D__u2046_/* $VF was: spr▍⁆ */(), sprvxa.spr_u257E__u2046_/* $VF was: spr╾⁆ */(), sprvxa.spr_u258E__u2046_/* $VF was: spr▎⁆ */(), sprvxa.spr_u233E__u2042_/* $VF was: spr⌾⁂ */()
      );
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sproma) {
         return new sprndb((sproma)keyspec);
      }

      if (keyspec instanceof X509EncodedKeySpec) {
         byte[] abyte = ((X509EncodedKeySpec)keyspec).getEncoded();

         try {
            return this.spr_u233B_/* $VF was: spr⌻ */(sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte));
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder().insert(0, sprcbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("W`i`myl.ik{.q~gmkhkmczkal4\"")).append(keyspec).append(".").toString()
         );
      }
   }

   @Override
   public PrivateKey spr_u2328_/* $VF was: spr⌨ */(sprmke sprmke) throws IOException {
      sprfab sprfab = com.spire.presentation.packages.sprfab.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */());
      return new sprtfb(
         sprfab.spr_u322D__u20DF__u2046_/* $VF was: spr㈭⃟⁆ */(),
         sprfab.spr_u2328__u2042_/* $VF was: spr⌨⁂ */(),
         sprfab.spr_u00AC__u2046_/* $VF was: spr¬⁆ */(),
         sprfab.spr_u2155__u2020_/* $VF was: spr⅕† */(),
         sprfab.spr_u2019__u2042_/* $VF was: spr’⁂ */(),
         sprfab.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */()
      );
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprtfb) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }

         if (sprlva.class.isAssignableFrom(oclass)) {
            sprtfb sprtfb = (sprtfb)key;
            return new sprlva(
               sprtfb.spr_u322D__u20DF__u2046_/* $VF was: spr㈭⃟⁆ */(),
               sprtfb.spr_u2328__u2042_/* $VF was: spr⌨⁂ */(),
               sprtfb.spr_u00AC__u2046_/* $VF was: spr¬⁆ */(),
               sprtfb.spr_u2155__u2020_/* $VF was: spr⅕† */(),
               sprtfb.spr_u2019__u2042_/* $VF was: spr’⁂ */(),
               sprtfb.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */()
            );
         }
      } else {
         if (!(key instanceof sprndb)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprdbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("yF_]\\XCZXMH\bGMU\bXQ\\M\u0016\b"))
                  .append(key.getClass())
                  .append(".")
                  .toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }

         if (sproma.class.isAssignableFrom(oclass)) {
            sprndb sprndb = (sprndb)key;
            return new sproma(
               sprndb.spr_u258D__u2046_/* $VF was: spr▍⁆ */(), sprndb.spr_u257E__u2046_/* $VF was: spr╾⁆ */(), sprndb.spr_u258E__u2046_/* $VF was: spr▎⁆ */(), sprndb.spr_u233E__u2042_/* $VF was: spr⌾⁂ */()
            );
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder().insert(0, sprcbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("W`i`myl.ik{.q~gmkhkmczkal4\"")).append(oclass).append(".").toString()
      );
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprlva) {
         return new sprtfb((sprlva)keyspec);
      }

      if (keyspec instanceof PKCS8EncodedKeySpec) {
         byte[] abyte = ((PKCS8EncodedKeySpec)keyspec).getEncoded();

         try {
            return this.spr_u2328_/* $VF was: spr⌨ */(sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)));
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprdbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("}B[YX\\G^\\IL\fCIQ\f[\\MOAJAOIXACF\u0016\b"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprtfb) && !(key instanceof sprndb)) {
         throw new InvalidKeyException(sprcbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[l}w~rapzgj\"egw\"z{~g"));
      } else {
         return key;
      }
   }
}
