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

public class sprmrj extends sprclj {
   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if ((oclass.isAssignableFrom(KeySpec.class) || oclass.isAssignableFrom(RSAPublicKeySpec.class)) && key instanceof RSAPublicKey) {
         RSAPublicKey rsapublickey = (RSAPublicKey)key;
         return new RSAPublicKeySpec(rsapublickey.getModulus(), rsapublickey.getPublicExponent());
      }

      if ((oclass.isAssignableFrom(KeySpec.class) || oclass.isAssignableFrom(RSAPrivateCrtKeySpec.class)) && key instanceof RSAPrivateCrtKey) {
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
      }

      if ((oclass.isAssignableFrom(KeySpec.class) || oclass.isAssignableFrom(RSAPrivateKeySpec.class)) && key instanceof RSAPrivateKey) {
         RSAPrivateKey rsaprivatekey = (RSAPrivateKey)key;
         return new RSAPrivateKeySpec(rsaprivatekey.getModulus(), rsaprivatekey.getPrivateExponent());
      }

      if (oclass.isAssignableFrom(sprkzh.class) && key instanceof RSAPublicKey) {
         try {
            return new sprkzh(sprxjk.spr_u2526__u2446_/* $VF was: spr┦⑆ */(new sprkik(false, ((RSAPublicKey)key).getModulus(), ((RSAPublicKey)key).getPublicExponent())));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("`gtkyl5}z)e{zm`jp)pgvfq`{n/)")).append(ioexception.getMessage()).toString()
            );
         }
      } else if (oclass.isAssignableFrom(sprubi.class) && key instanceof RSAPrivateCrtKey) {
         try {
            return new sprubi(
               sprmpk.spr_u252C__u2446_/* $VF was: spr┬⑆ */(
                  new sprkhk(
                     ((RSAPrivateCrtKey)key).getModulus(),
                     ((RSAPrivateCrtKey)key).getPublicExponent(),
                     ((RSAPrivateCrtKey)key).getPrivateExponent(),
                     ((RSAPrivateCrtKey)key).getPrimeP(),
                     ((RSAPrivateCrtKey)key).getPrimeQ(),
                     ((RSAPrivateCrtKey)key).getPrimeExponentP(),
                     ((RSAPrivateCrtKey)key).getPrimeExponentQ(),
                     ((RSAPrivateCrtKey)key).getCrtCoefficient()
                  )
               )
            );
         } catch (IOException ioexception1) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprgkj.spr_u2156__u201C_/* $VF was: spr⅖“ */("`/t#y$55zae3z%`\"pap/v.q({&/a")).append(ioexception1.getMessage()).toString()
            );
         }
      } else {
         return super.engineGetKeySpec(key, oclass);
      }
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprlem sprlem;
      if (sprgij.spr_u2511__u233E_/* $VF was: spr┑⌾ */(sprlem = sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())) {
         return new sprbjj(sprvhm);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("hynz{|}}d5`ql{}|o|lg)"))
               .append(sprlem)
               .append(sprgkj.spr_u2156__u201C_/* $VF was: spr⅖“ */("5({a~$la{.aag$v.r/|2p%"))
               .toString()
         );
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof RSAPublicKeySpec) {
         return new sprbjj((RSAPublicKeySpec)keyspec);
      }

      if (keyspec instanceof sprkzh) {
         spryye spryye;
         if ((spryye = sprxjk.spr_u2587__u2446_/* $VF was: spr▇⑆ */(((sprkzh)keyspec).getEncoded())) instanceof sprkik) {
            return new sprbjj((sprkik)spryye);
         } else {
            throw new InvalidKeySpecException(sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fel{)FZ])e|we|j5bpp5`f){fa)GZT)e|we|j5bpp"));
         }
      } else {
         return super.engineGeneratePublic(keyspec);
      }
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (key instanceof RSAPublicKey) {
         return new sprbjj((RSAPublicKey)key);
      } else if (key instanceof RSAPrivateCrtKey) {
         return new sprlnj((RSAPrivateCrtKey)key);
      } else if (key instanceof RSAPrivateKey) {
         return new sprcoj((RSAPrivateKey)key);
      } else {
         throw new InvalidKeyException(sprgkj.spr_u2156__u201C_/* $VF was: spr⅖“ */("~$laa8e$54{*{.b/"));
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprlem sprlem;
      if (sprgij.spr_u2511__u233E_/* $VF was: spr┑⌾ */(sprlem = sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())) {
         sprctm sprctm;
         return (sprctm = com.spire.presentation.packages.sprctm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */())).spr_u2154__u21C7_/* $VF was: spr⅔⇇ */().intValue() == 0
            ? new sprcoj(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */(), sprctm)
            : new sprlnj(sprcom);
      } else {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("hynz{|}}d5`ql{}|o|lg)"))
               .append(sprlem)
               .append(sprgkj.spr_u2156__u201C_/* $VF was: spr⅖“ */("5({a~$la{.aag$v.r/|2p%"))
               .toString()
         );
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PKCS8EncodedKeySpec) {
         try {
            return this.spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(((PKCS8EncodedKeySpec)keyspec).getEncoded()));
         } catch (Exception exception1) {
            try {
               return new sprlnj(sprctm.spr_u2531__u201C_/* $VF was: spr┱“ */(((PKCS8EncodedKeySpec)keyspec).getEncoded()));
            } catch (Exception exception) {
               throw new sprboj(
                  new StringBuilder().insert(0, sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("`gtkyl5}z)e{zjpzf)~ll)fypj/)")).append(exception1.toString()).toString(),
                  exception1
               );
            }
         }
      } else {
         if (keyspec instanceof RSAPrivateCrtKeySpec) {
            return new sprlnj((RSAPrivateCrtKeySpec)keyspec);
         }

         if (keyspec instanceof RSAPrivateKeySpec) {
            return new sprcoj((RSAPrivateKeySpec)keyspec);
         }

         if (keyspec instanceof sprubi) {
            spryye spryye;
            if ((spryye = sprmpk.spr_u2528__u2444_/* $VF was: spr┨⑄ */(((sprubi)keyspec).getEncoded())) instanceof sprkhk) {
               return new sprlnj((sprkhk)spryye);
            } else {
               throw new InvalidKeySpecException(sprgkj.spr_u2156__u201C_/* $VF was: spr⅖“ */("z1p/5\u0012F\t51`#y(va~$la|25/z55\u0013F\u000051g(c a$5*p8"));
            }
         } else {
            throw new InvalidKeySpecException(
               new StringBuilder().insert(0, sprhao.spr_u2156__u201C_/* $VF was: spr⅖“ */("`g~gz~{)^llZelv)apel/)")).append(keyspec.getClass().getName()).toString()
            );
         }
      }
   }
}
