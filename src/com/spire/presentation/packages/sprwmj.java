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

public class sprwmj extends KeyFactorySpi {
   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof X509EncodedKeySpec) {
         try {
            sprvhm sprvhm;
            PublicKey publickey;
            if ((publickey = sprsci.spr_u2440__u222F_/* $VF was: spr⑀∯ */(sprvhm = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(((X509EncodedKeySpec)keyspec).getEncoded()))) != null) {
               return publickey;
            } else {
               throw new InvalidKeySpecException(
                  new StringBuilder()
                     .insert(0, sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e)@ \u0001%\u0014)\u0012?@ \u000f3\u000e\"@ \u000f4@\t)\u0002Zf"))
                     .append(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())
                     .toString()
               );
            }
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder().insert(0, sprkbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("tmJmNtO#jfXPQfB#UzQf\u001b#")).append(keyspec.getClass().getName()).toString()
         );
      }
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(PKCS8EncodedKeySpec.class) && key.getFormat().equals(sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\r#\u0015C~"))) {
         return new PKCS8EncodedKeySpec(key.getEncoded());
      } else if (oclass.isAssignableFrom(X509EncodedKeySpec.class) && key.getFormat().equals(sprkbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u000f6\u0011:"))) {
         return new X509EncodedKeySpec(key.getEncoded());
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e)\u0014f\t+\u0010*\u0005+\u0005(\u0014#\u0004f\u0019#\u0014f"))
               .append(key)
               .append(" ")
               .append(oclass)
               .toString()
         );
      }
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      throw new InvalidKeyException(new StringBuilder().insert(0, sprkbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("OlU#HnQoDnDmUfE#XfU#")).append(key).toString());
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PKCS8EncodedKeySpec) {
         try {
            sprcom sprcom;
            PrivateKey privatekey;
            if ((privatekey = sprsci.spr_u2590__u222F_/* $VF was: spr▐∯ */(sprcom = com.spire.presentation.packages.sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(((PKCS8EncodedKeySpec)keyspec).getEncoded()))) != null
               )
             {
               return privatekey;
            } else {
               throw new InvalidKeySpecException(
                  new StringBuilder()
                     .insert(0, sprafba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e)@ \u0001%\u0014)\u0012?@ \u000f3\u000e\"@ \u000f4@\t)\u0002Zf"))
                     .append(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())
                     .toString()
               );
            }
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder().insert(0, sprkbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("tmJmNtO#jfXPQfB#UzQf\u001b#")).append(keyspec.getClass().getName()).toString()
         );
      }
   }
}
