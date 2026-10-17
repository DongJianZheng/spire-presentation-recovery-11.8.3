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

public class sprkof extends KeyFactorySpi implements sprcn {
   public static final String spr_u2031_ = "1.3.6.1.4.1.8301.3.1.3.4.1";

   public KeySpec spr_u2581__u2046_/* $VF was: spr▁⁆ */(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof spralf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprjif)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u0004:\u001f9\u001a&\u0018=\u000f-J\"\u000f0J=\u00139\u000fsJ"))
                  .append(key.getClass())
                  .append(".")
                  .toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder().insert(0, sprluda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004e:e>|?+:n(+\"{4h8m8h0\u007f8d?1q")).append(oclass).append(".").toString()
      );
   }

   public Key spr_u2326__u2042_/* $VF was: spr⌦⁂ */(Key key) throws InvalidKeyException {
      if (!(key instanceof spralf) && !(key instanceof sprjif)) {
         throw new InvalidKeyException(sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("?'\u0019<\u001a9\u0005;\u001e,\u000ei\u0001,\u0013i\u001e0\u001a,D"));
      } else {
         return key;
      }
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      spraqg spraqg = com.spire.presentation.packages.spraqg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */().spr_u201C_/* $VF was: spr“ */());
      return new spralf(
         new sprhff(
            spraqg.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            spraqg.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
            spraqg.spr_u2580__u2020_/* $VF was: spr▀† */(),
            spraqg.spr_u2242__u2042_/* $VF was: spr≂⁂ */(),
            spraqg.spr_u2534__u2046_/* $VF was: spr┴⁆ */(),
            spraqg.spr_u2326__u2046_/* $VF was: spr⌦⁆ */(),
            spraqg.spr_u322F__u20E0__u2046_/* $VF was: spr㈯⃠⁆ */()
         )
      );
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PKCS8EncodedKeySpec) {
         byte[] abyte = ((PKCS8EncodedKeySpec)keyspec).getEncoded();

         sprcom sprcom;
         try {
            sprcom = com.spire.presentation.packages.sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
         } catch (IOException ioexception1) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprluda.spr_u2156__u201C_/* $VF was: spr⅖“ */("^?j3g4+%dqo4h>o4+\u0001@\u0012XiN?h>o4o\u001an(X!n21q"))
                  .append(ioexception1)
                  .toString()
            );
         }

         try {
            if (sprbn.spr_u00B6_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())) {
               spraqg spraqg = com.spire.presentation.packages.spraqg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */());
               return new spralf(
                  new sprhff(
                     spraqg.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                     spraqg.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
                     spraqg.spr_u2580__u2020_/* $VF was: spr▀† */(),
                     spraqg.spr_u2242__u2042_/* $VF was: spr≂⁂ */(),
                     spraqg.spr_u2534__u2046_/* $VF was: spr┴⁆ */(),
                     spraqg.spr_u2326__u2046_/* $VF was: spr⌦⁆ */(),
                     spraqg.spr_u322F__u20E0__u2046_/* $VF was: spr㈯⃠⁆ */()
                  )
               );
            } else {
               throw new InvalidKeySpecException(
                  sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "?'\u000b+\u0006,J=\u0005i\u0018,\t&\r'\u0003:\u000fi%\u0000.i\u0003'J\u0004\t\f\u0006 \u000f*\u000fi\u001a;\u0003?\u000b=\u000fi\u0001,\u0013"
                  )
               );
            }
         } catch (IOException ioexception) {
            throw new InvalidKeySpecException(sprluda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004e0i=nq\u007f>+5n2d5nq[\u001aH\u00023\u0014e2d5n5@4r\u0002{4h\u007f"));
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(
                  0, sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("?'\u0019<\u001a9\u0005;\u001e,\u000ei\u0001,\u0013i\u00199\u000f*\u0003/\u0003*\u000b=\u0003&\u0004sJ")
               )
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof X509EncodedKeySpec) {
         byte[] abyte = ((X509EncodedKeySpec)keyspec).getEncoded();

         sprvhm sprvhm;
         try {
            sprvhm = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
         } catch (IOException ioexception1) {
            throw new InvalidKeySpecException(ioexception1.toString());
         }

         try {
            if (sprbn.spr_u00B6_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())) {
               sprppg sprppg = com.spire.presentation.packages.sprppg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */());
               return new sprjif(new sprxxe(sprppg.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprppg.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(), sprppg.spr_u2584__u2020_/* $VF was: spr▄† */()));
            } else {
               throw new InvalidKeySpecException(sprluda.spr_u2156__u201C_/* $VF was: spr⅖“ */("^?j3g4+%dqy4h>l?b\"nqD\u0018Oqb?+\u001ch\u0014g8n2nq{$i=b2+:n("));
            }
         } catch (IOException ioexception) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(
                     0,
                     sprzos.spr_u2156__u201C_/* $VF was: spr⅖“ */("?'\u000b+\u0006,J=\u0005i\u000e,\t&\u000e,J\u0011_yS\f\u0004*\u0005-\u000f-!,\u0013\u001a\u001a,\tsJ")
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprluda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004e\"~!{>y%n5+:n(+\"{4h8m8h0\u007f8d?1q"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprppg sprppg = com.spire.presentation.packages.sprppg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */());
      return new sprjif(new sprxxe(sprppg.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprppg.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(), sprppg.spr_u2584__u2020_/* $VF was: spr▄† */()));
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      return null;
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      return null;
   }
}
