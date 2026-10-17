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

public class sprzrf extends KeyFactorySpi implements sprcn {
   public static final String spr_u2031_ = "1.3.6.1.4.1.8301.3.1.3.4.2";

   public KeySpec spr_u2581__u2046_/* $VF was: spr▁⁆ */(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprsjf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sproof)) {
            throw new InvalidKeySpecException(
               new StringBuilder().insert(0, sprmbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("iBOYL\\S^HIX\fWIE\fHULI\u0006\f")).append(key.getClass()).append(".").toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder().insert(0, sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("{/E/A6@aE$Wa]1K\"G'G\"O5G.@{\u000e")).append(oclass).append(".").toString()
      );
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      sprkhg sprkhg = com.spire.presentation.packages.sprkhg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */());
      return new sproof(
         new sprvef(
            sprkhg.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprkhg.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(),
            sprkhg.spr_u2584__u2020_/* $VF was: spr▄† */(),
            sprylf.spr_u233E__u222F_/* $VF was: spr⌾∯ */(sprkhg.spr_u2525_/* $VF was: spr┥ */()).spr_u2589_/* $VF was: spr▉ */()
         )
      );
   }

   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      return null;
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
                  .insert(0, sprmbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("iB]NPI\u001cXS\fXI_CXI\u001c|woo\u0014yB_CXIXgYUo\\YO\u0006\f"))
                  .append(ioexception1)
                  .toString()
            );
         }

         try {
            if (sprbn.spr_u2022_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */())) {
               sprlkg sprlkg = com.spire.presentation.packages.sprlkg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */());
               return new sprsjf(
                  new sprwxe(
                     sprlkg.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                     sprlkg.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
                     sprlkg.spr_u2580__u2020_/* $VF was: spr▀† */(),
                     sprlkg.spr_u2242__u2042_/* $VF was: spr≂⁂ */(),
                     sprlkg.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
                     sprylf.spr_u233E__u222F_/* $VF was: spr⌾∯ */(sprlkg.spr_u2525_/* $VF was: spr┥ */()).spr_u2589_/* $VF was: spr▉ */()
                  )
               );
            } else {
               throw new InvalidKeySpecException(
                  sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014@ L-KaZ.\u000e3K\"A&@(]$\u000e\u000eg\u0005\u000e(@ac\"k-G$M$\u000e1[#B(MaE$W")
               );
            }
         } catch (IOException ioexception) {
            throw new InvalidKeySpecException(sprmbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("yRM^@Y\fHC\u001cHYOSHY\flg\u007f\u007f\u0004iROSHYHwIE\u007fLI_\u0002"));
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("{/]4^1A3Z$JaE$Wa]1K\"G'G\"O5G.@{\u000e"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   public Key spr_u2326__u2042_/* $VF was: spr⌦⁂ */(Key key) throws InvalidKeyException {
      if (!(key instanceof sprsjf) && !(key instanceof sproof)) {
         throw new InvalidKeyException(sprmbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("yR_I\\LCNXYH\u001cGYU\u001cXE\\Y\u0002"));
      } else {
         return key;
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
            if (sprbn.spr_u2022_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */())) {
               sprkhg sprkhg = com.spire.presentation.packages.sprkhg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u2156__u21A0_/* $VF was: spr⅖↠ */());
               return new sproof(
                  new sprvef(
                     sprkhg.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                     sprkhg.spr_u2449__u2046_/* $VF was: spr⑉⁆ */(),
                     sprkhg.spr_u2584__u2020_/* $VF was: spr▄† */(),
                     sprylf.spr_u233E__u222F_/* $VF was: spr⌾∯ */(sprkhg.spr_u2525_/* $VF was: spr┥ */()).spr_u2589_/* $VF was: spr▉ */()
                  )
               );
            } else {
               throw new InvalidKeySpecException(sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("{/O#B$\u000e5Aa\\$M.I/G2Kaa\bjaG/\u000e\fM\u0004B(K\"Ka^3G7O5KaE$W"));
            }
         } catch (IOException ioexception) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprmbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("yRM^@Y\fHC\u001cHYOSHY\fd\u0019\f\u0015yB_CXIXgYUo\\YO\u0006\f"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprqvk.spr_u2156__u201C_/* $VF was: spr⅖“ */("{/]4^1A3Z$JaE$Wa]1K\"G'G\"O5G.@{\u000e"))
               .append(keyspec.getClass())
               .append(".")
               .toString()
         );
      }
   }

   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      return null;
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      sprlkg sprlkg = com.spire.presentation.packages.sprlkg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */().spr_u201C_/* $VF was: spr“ */());
      return new sprsjf(
         new sprwxe(
            sprlkg.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
            sprlkg.spr_u2522__u2046_/* $VF was: spr┢⁆ */(),
            sprlkg.spr_u2580__u2020_/* $VF was: spr▀† */(),
            sprlkg.spr_u2242__u2042_/* $VF was: spr≂⁂ */(),
            sprlkg.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
            null
         )
      );
   }
}
