package com.spire.presentation.packages;

import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public class sprngi {
   public static PrivateKey spr_u00B6__u2022_/* $VF was: spr¶• */(PrivateKey privatekey, Provider provider) throws IllegalArgumentException, NoSuchAlgorithmException {
      try {
         sprcom sprcom;
         if ((sprcom = com.spire.presentation.packages.sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(privatekey.getEncoded())))
            .spr_u25D1__u21C7_/* $VF was: spr◑⇇ */()
            .spr_u250F_/* $VF was: spr┏ */()
            .spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprqo.spr_u00AE_)) {
            throw new UnsupportedEncodingException(
               sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u001bD\u0016K\u0017QXF\u0017K\u000e@\nQXb7v,\u0005\u0013@\u0001\u0005\fJX@\u0000U\u0014L\u001bL\f\u0005\bD\nD\u0015@\f@\nVV"
               )
            );
         }

         sprcgm sprcgm;
         sprhfm sprhfm;
         if ((sprcgm = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u25D1_/* $VF was: spr◑ */())).spr_u258C__u21AE_/* $VF was: spr▌↮ */()) {
            if ((sprhfm = sprqpj.spr_u2542__u233E_/* $VF was: spr╂⌾ */(sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcgm.spr_u25D1_/* $VF was: spr◑ */()))).spr_u21AE__u2501_/* $VF was: spr↮━ */()) {
               sprhfm = new sprhfm(
                  sprhfm.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
                  sprhfm.spr_u2582__u2500_/* $VF was: spr▂─ */(),
                  sprhfm.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                  sprhfm.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
               );
            }
         } else {
            if (!sprcgm.spr_u2544__u21AE_/* $VF was: spr╄↮ */()) {
               return privatekey;
            }

            sprhfm = new sprhfm(
               sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
               new sprfim(sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2584__u2020_/* $VF was: spr▄† */(), false),
               sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            );
         }

         sprcgm = new sprcgm(sprhfm);
         sprcom = new sprcom(new sprddm(sprbr.spr_u21C6_, sprcgm), sprcom.spr_u2518__u21C7_/* $VF was: spr┘⇇ */());
         KeyFactory keyfactory = KeyFactory.getInstance(privatekey.getAlgorithm(), provider);
         return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(sprcom.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IllegalArgumentException illegalargumentexception) {
         throw illegalargumentexception;
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw nosuchalgorithmexception;
      } catch (Exception exception) {
         throw new spreei(exception);
      }
   }

   public static PrivateKey spr_u25CD__u2022_/* $VF was: spr◍• */(PrivateKey privatekey, String s) throws IllegalArgumentException, NoSuchAlgorithmException, NoSuchProviderException {
      Provider provider;
      if ((provider = Security.getProvider(s)) == null) {
         throw new NoSuchProviderException(
            new StringBuilder()
               .insert(0, sprrbia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\r\n\u0002\u000b\u0018D\n\r\u0002\u0000L\u0014\u001e\u000b\u001a\r\b\u0001\u001e^L"))
               .append(s)
               .toString()
         );
      } else {
         return spr_u00B6__u2022_/* $VF was: spr¶• */(privatekey, provider);
      }
   }

   public static PublicKey spr_u2103__u2031_/* $VF was: spr℃‱ */(PublicKey publickey, String s) throws IllegalArgumentException, NoSuchAlgorithmException, NoSuchProviderException {
      Provider provider;
      if ((provider = Security.getProvider(s)) == null) {
         throw new NoSuchProviderException(
            new StringBuilder()
               .insert(0, sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0019K\u0016J\f\u0005\u001eL\u0016AXU\nJ\u000eL\u001c@\n\u001fX"))
               .append(s)
               .toString()
         );
      } else {
         return spr_u253E__u2031_/* $VF was: spr┾‱ */(publickey, provider);
      }
   }

   public static PublicKey spr_u253E__u2031_/* $VF was: spr┾‱ */(PublicKey publickey, Provider provider) throws IllegalArgumentException, NoSuchAlgorithmException {
      try {
         sprvhm sprvhm;
         if ((sprvhm = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(publickey.getEncoded())))
            .spr_u250F_/* $VF was: spr┏ */()
            .spr_u250F_/* $VF was: spr┏ */()
            .spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprqo.spr_u00AE_)) {
            throw new IllegalArgumentException(
               sprrbia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u000f\u0005\u0002\n\u0003\u0010L\u0007\u0003\n\u001a\u0001\u001e\u0010L##78D\u0007\u0001\u0015D\u0018\u000bL\u0001\u0014\u0014\u0000\r\u000f\r\u0018D\u001c\u0005\u001e\u0005\u0001\u0001\u0018\u0001\u001e\u0017B"
               )
            );
         }

         sprcgm sprcgm;
         sprhfm sprhfm;
         if ((sprcgm = com.spire.presentation.packages.sprcgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvhm.spr_u250F_/* $VF was: spr┏ */().spr_u25D1_/* $VF was: spr◑ */())).spr_u258C__u21AE_/* $VF was: spr▌↮ */()) {
            if ((sprhfm = sprqpj.spr_u2542__u233E_/* $VF was: spr╂⌾ */(sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprcgm.spr_u25D1_/* $VF was: spr◑ */()))).spr_u21AE__u2501_/* $VF was: spr↮━ */()) {
               sprhfm = new sprhfm(
                  sprhfm.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
                  sprhfm.spr_u2582__u2500_/* $VF was: spr▂─ */(),
                  sprhfm.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                  sprhfm.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
               );
            }
         } else {
            if (!sprcgm.spr_u2544__u21AE_/* $VF was: spr╄↮ */()) {
               return publickey;
            }

            sprhfm = new sprhfm(
               sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
               new sprfim(sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2584__u2020_/* $VF was: spr▄† */(), false),
               sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprsci.spr_u203B_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            );
         }

         sprcgm = new sprcgm(sprhfm);
         sprvhm = new sprvhm(new sprddm(sprbr.spr_u21C6_, sprcgm), sprvhm.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
         KeyFactory keyfactory = KeyFactory.getInstance(publickey.getAlgorithm(), provider);
         return keyfactory.generatePublic(new X509EncodedKeySpec(sprvhm.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IllegalArgumentException illegalargumentexception) {
         throw illegalargumentexception;
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw nosuchalgorithmexception;
      } catch (Exception exception) {
         throw new spreei(exception);
      }
   }
}
