package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPrivateKeySpec;
import java.security.spec.RSAPublicKeySpec;

public class sprnjc extends sprknc {
   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (key instanceof RSAPublicKey) {
         return new sprhjc((RSAPublicKey)key);
      } else if (key instanceof RSAPrivateCrtKey) {
         return new sprylc((RSAPrivateCrtKey)key);
      } else if (key instanceof RSAPrivateKey) {
         return new sprnic((RSAPrivateKey)key);
      } else {
         throw new InvalidKeyException(sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("vzd?ifmz=jstspjq"));
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      return keyspec instanceof RSAPublicKeySpec ? new sprhjc((RSAPublicKeySpec)keyspec) : super.engineGeneratePublic(keyspec);
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(RSAPublicKeySpec.class) && key instanceof RSAPublicKey) {
         RSAPublicKey rsapublickey = (RSAPublicKey)key;
         return new RSAPublicKeySpec(rsapublickey.getModulus(), rsapublickey.getPublicExponent());
      } else if (oclass.isAssignableFrom(RSAPrivateKeySpec.class) && key instanceof RSAPrivateKey) {
         RSAPrivateKey rsaprivatekey = (RSAPrivateKey)key;
         return new RSAPrivateKeySpec(rsaprivatekey.getModulus(), rsaprivatekey.getPrivateExponent());
      } else if (oclass.isAssignableFrom(RSAPrivateCrtKeySpec.class) && key instanceof RSAPrivateCrtKey) {
         RSAPrivateCrtKey rsaprivatecrtkey = (RSAPrivateCrtKey)key;
         return new RSAPrivateCrtKeySpec(
            rsaprivatecrtkey.getModulus(),
            rsaprivatecrtkey.getPublicExponent(),
            rsaprivatecrtkey.getPrivateExponent(),
            rsaprivatecrtkey.getPrimeP(),
            rsaprivatecrtkey.getPrimeQ(),
            rsaprivatecrtkey.getPrimeExponentP(),
            rsaprivatecrtkey.getPrimeExponentQ(),
            rsaprivatecrtkey.getCrtCoefficient()
         );
      } else {
         return super.engineGetKeySpec(key, oclass);
      }
   }

   @Override
   public PublicKey spr_u233B_/* $VF was: spr⌻ */(sprdce sprdce) throws IOException {
      sprtzd sprtzd;
      if (spremc.spr_u222E__u2022_/* $VF was: spr∮• */(sprtzd = sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())) {
         return new sprhjc(sprdce);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprprc.spr_u2156__u201C_/* $VF was: spr⅖“ */("thrkgmalx$|`pjamsmpv5"))
               .append(sprtzd)
               .append(sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("=vs?vzd?spi?oz~pzqtlx{"))
               .toString()
         );
      }
   }

   @Override
   public PrivateKey spr_u2328_/* $VF was: spr⌨ */(sprmke sprmke) throws IOException {
      sprtzd sprtzd;
      if (spremc.spr_u222E__u2022_/* $VF was: spr∮• */(sprtzd = sprmke.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())) {
         sprlbe sprlbe;
         return (sprlbe = com.spire.presentation.packages.sprlbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */())).spr_u2154__u21C7_/* $VF was: spr⅔⇇ */().intValue() == 0
            ? new sprnic(sprlbe)
            : new sprylc(sprmke);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprprc.spr_u2156__u201C_/* $VF was: spr⅖“ */("thrkgmalx$|`pjamsmpv5"))
               .append(sprtzd)
               .append(sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("=vs?vzd?spi?oz~pzqtlx{"))
               .toString()
         );
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PKCS8EncodedKeySpec) {
         try {
            return this.spr_u2328_/* $VF was: spr⌨ */(sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(((PKCS8EncodedKeySpec)keyspec).getEncoded()));
         } catch (Exception exception1) {
            try {
               return new sprylc(sprlbe.spr_u2531__u201C_/* $VF was: spr┱“ */(((PKCS8EncodedKeySpec)keyspec).getEncoded()));
            } catch (Exception exception) {
               throw new sprpjc(
                  new StringBuilder().insert(0, sprprc.spr_u2156__u201C_/* $VF was: spr⅖“ */("q{ewhp$ak5tgkvafw5op}5weav>5")).append(exception1.toString()).toString(),
                  exception1
               );
            }
         }
      } else if (keyspec instanceof RSAPrivateCrtKeySpec) {
         return new sprylc((RSAPrivateCrtKeySpec)keyspec);
      } else if (keyspec instanceof RSAPrivateKeySpec) {
         return new sprnic((RSAPrivateKeySpec)keyspec);
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder().insert(0, sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hqvqrhs?VzdLmz~?ifmz'?")).append(keyspec.getClass().getName()).toString()
         );
      }
   }
}
