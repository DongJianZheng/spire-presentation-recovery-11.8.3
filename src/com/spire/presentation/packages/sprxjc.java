package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public class sprxjc extends KeyFactorySpi {
   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(PKCS8EncodedKeySpec.class) && key.getFormat().equals(sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005c\u0016{v\u0010"))) {
         return new PKCS8EncodedKeySpec(key.getEncoded());
      } else if (oclass.isAssignableFrom(X509EncodedKeySpec.class) && key.getFormat().equals(sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("P?=!1"))) {
         return new X509EncodedKeySpec(key.getEncoded());
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder().insert(0, sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */(";G!\b<E%D0E0F!M1\b,M!\b")).append(key).append(" ").append(oclass).toString()
         );
      }
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      throw new InvalidKeyException(new StringBuilder().insert(0, sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fge(xeadtetfemu(hme(")).append(key).toString());
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof X509EncodedKeySpec) {
         try {
            sprdce sprdce;
            PublicKey publickey;
            if ((publickey = sprbrb.spr_u322E__u20DE__u2046_/* $VF was: spr㈮⃞⁆ */(sprdce = com.spire.presentation.packages.sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(((X509EncodedKeySpec)keyspec).getEncoded()))) != null
               )
             {
               return publickey;
            } else {
               throw new InvalidKeySpecException(
                  new StringBuilder()
                     .insert(0, sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */(";GuN4K!G'QuN:];LuN:Zug\u001clo\b"))
                     .append(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())
                     .toString()
               );
            }
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Dfzf~\u007f\u007f(Zmh[amr(eqam+("))
               .append(keyspec.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PKCS8EncodedKeySpec) {
         try {
            sprmke sprmke;
            PrivateKey privatekey;
            if ((privatekey = sprbrb.spr_u2018__u2046_/* $VF was: spr‘⁆ */(sprmke = com.spire.presentation.packages.sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(((PKCS8EncodedKeySpec)keyspec).getEncoded()))) != null
               )
             {
               return privatekey;
            } else {
               throw new InvalidKeySpecException(
                  new StringBuilder()
                     .insert(0, sprasy.spr_u2156__u201C_/* $VF was: spr⅖“ */(";GuN4K!G'QuN:];LuN:Zug\u001clo\b"))
                     .append(sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())
                     .toString()
               );
            }
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Dfzf~\u007f\u007f(Zmh[amr(eqam+("))
               .append(keyspec.getClass().getName())
               .toString()
         );
      }
   }
}
