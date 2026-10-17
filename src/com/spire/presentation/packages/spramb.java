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

public class spramb {
   public static PrivateKey spr_u25CD__u2022_/* $VF was: spr◍• */(PrivateKey privatekey, String s) throws IllegalArgumentException, NoSuchAlgorithmException, NoSuchProviderException {
      Provider provider;
      if ((provider = Security.getProvider(s)) == null) {
         throw new NoSuchProviderException(
            new StringBuilder().insert(0, sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z)W&V<\u0019.P&]hI:V>P,\\:\u0003h")).append(s).toString()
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
               .insert(
                  0,
                  sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0010\u0016\u001d\u0019\u001c\u0003S\u0011\u001a\u0019\u0017W\u0003\u0005\u001c\u0001\u001a\u0013\u0016\u0005IW"
                  )
               )
               .append(s)
               .toString()
         );
      } else {
         return spr_u253E__u2031_/* $VF was: spr┾‱ */(publickey, provider);
      }
   }

   public static PrivateKey spr_u00B6__u2022_/* $VF was: spr¶• */(PrivateKey privatekey, Provider provider) throws IllegalArgumentException, NoSuchAlgorithmException {
      try {
         sprmke sprmke;
         if ((sprmke = com.spire.presentation.packages.sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(privatekey.getEncoded())))
            .spr_u203B__u21AE_/* $VF was: spr※↮ */()
            .spr_u2517__u21C6_/* $VF was: spr┗⇆ */()
            .equals(sprji.spr_u2031_)) {
            throw new UnsupportedEncodingException(
               sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("+X&W'MhZ'W>\\:Mh~\u0007j\u001c\u0019#\\1\u0019<Vh\\0I$P+P<\u00198X:X%\\<\\:Jf")
            );
         }

         spruxd spruxd;
         sprfpd sprfpd;
         if ((spruxd = com.spire.presentation.packages.spruxd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmke.spr_u203B__u21AE_/* $VF was: spr※↮ */().spr_u25D1_/* $VF was: spr◑ */())).spr_u258C__u21AE_/* $VF was: spr▌↮ */()) {
            sprfpd = sprjkc.spr_u2531__u2022_/* $VF was: spr┱• */(sprtzd.spr_u2531__u201C_/* $VF was: spr┱“ */(spruxd.spr_u25D1_/* $VF was: spr◑ */()));
            sprfpd = new sprfpd(
               sprfpd.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprfpd.spr_u2584__u2020_/* $VF was: spr▄† */(), sprfpd.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprfpd.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            );
         } else {
            if (!spruxd.spr_u2544__u21AE_/* $VF was: spr╄↮ */()) {
               return privatekey;
            }

            sprfpd = new sprfpd(
               sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
               sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2584__u2020_/* $VF was: spr▄† */(),
               sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            );
         }

         spruxd = new spruxd(sprfpd);
         sprmke = new sprmke(new sprije(sprtk.spr_u00A7_, spruxd), sprmke.spr_u2518__u21C7_/* $VF was: spr┘⇇ */());
         KeyFactory keyfactory = KeyFactory.getInstance(privatekey.getAlgorithm(), provider);
         return keyfactory.generatePrivate(new PKCS8EncodedKeySpec(sprmke.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IllegalArgumentException illegalargumentexception) {
         throw illegalargumentexception;
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw nosuchalgorithmexception;
      } catch (Exception exception) {
         throw new sprznb(exception);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int l1 = 3 << 3 ^ 3 ^ 5;
      int i2 = 5 << 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static PublicKey spr_u253E__u2031_/* $VF was: spr┾‱ */(PublicKey publickey, Provider provider) throws IllegalArgumentException, NoSuchAlgorithmException {
      try {
         sprdce sprdce;
         if ((sprdce = com.spire.presentation.packages.sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(publickey.getEncoded())))
            .spr_u203B__u21AE_/* $VF was: spr※↮ */()
            .spr_u2517__u21C6_/* $VF was: spr┗⇆ */()
            .equals(sprji.spr_u2031_)) {
            throw new IllegalArgumentException(
               sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0014\u0012\u0019\u001d\u0018\u0007W\u0010\u0018\u001d\u0001\u0016\u0005\u0007W48 #S\u001c\u0016\u000eS\u0003\u001cW\u0016\u000f\u0003\u001b\u001a\u0014\u001a\u0003S\u0007\u0012\u0005\u0012\u001a\u0016\u0003\u0016\u0005\u0000Y"
               )
            );
         }

         spruxd spruxd;
         sprfpd sprfpd;
         if ((spruxd = com.spire.presentation.packages.spruxd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdce.spr_u203B__u21AE_/* $VF was: spr※↮ */().spr_u25D1_/* $VF was: spr◑ */())).spr_u258C__u21AE_/* $VF was: spr▌↮ */()) {
            sprfpd = sprjkc.spr_u2531__u2022_/* $VF was: spr┱• */(sprtzd.spr_u2531__u201C_/* $VF was: spr┱“ */(spruxd.spr_u25D1_/* $VF was: spr◑ */()));
            sprfpd = new sprfpd(
               sprfpd.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), sprfpd.spr_u2584__u2020_/* $VF was: spr▄† */(), sprfpd.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(), sprfpd.spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            );
         } else {
            if (!spruxd.spr_u2544__u21AE_/* $VF was: spr╄↮ */()) {
               return publickey;
            }

            sprfpd = new sprfpd(
               sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
               sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2584__u2020_/* $VF was: spr▄† */(),
               sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
               sprbrb.spr_u00A9_.spr_u2515__uFEFF__u2014_/* $VF was: spr┕﻿— */().spr_u2507__u2046_/* $VF was: spr┇⁆ */()
            );
         }

         spruxd = new spruxd(sprfpd);
         sprdce = new sprdce(new sprije(sprtk.spr_u00A7_, spruxd), sprdce.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
         KeyFactory keyfactory = KeyFactory.getInstance(publickey.getAlgorithm(), provider);
         return keyfactory.generatePublic(new X509EncodedKeySpec(sprdce.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IllegalArgumentException illegalargumentexception) {
         throw illegalargumentexception;
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw nosuchalgorithmexception;
      } catch (Exception exception) {
         throw new sprznb(exception);
      }
   }
}
