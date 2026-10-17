package com.spire.presentation.packages;


import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprge;
import com.spire.presentation.packages.sprhjg;
import com.spire.presentation.packages.sprhk;
import com.spire.presentation.packages.sprkhi;
import com.spire.presentation.packages.sprknf;
import com.spire.presentation.packages.sprmig;
import com.spire.presentation.packages.sprnig;
import com.spire.presentation.packages.sprowl;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrul;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprthg;
import com.spire.presentation.packages.sprtpl;
import com.spire.presentation.packages.sprvao;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprvng;
import com.spire.presentation.packages.sprwbk;
import com.spire.presentation.packages.sprxil;
import java.security.GeneralSecurityException;
import java.util.List;
import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.Signature;

public class sprhpg {
   private sprvng spr_u2031_ ;

   public sprhpg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprvng(new sprkhi(provider));
      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 4 << 4 ^ 3 << 2 ^ 3;
      int j1 = 1 << 3 ^ 2 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   public sprhpg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprvng(new sprxil(s));
      return this;
   }

   public sprhk spr_u2525__u203B_/* $VF was: spr┥※ */(PublicKey publickey) throws sprhjg {
      return new sprmig(this, publickey);
   }

   public sprhk spr_u322B__u20E1__u2042_/* $VF was: spr㈫⃡⁂ */(X509Certificate x509certificate) throws sprhjg {
      sprowl sprowl;
      try {
         sprowl = new sprowl(x509certificate);
      } catch (CertificateEncodingException certificateencodingexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprvao.spr_u2156__u201C_/* $VF was: spr⅖“ */("<I1F0\\\u007fX-G<M,[\u007fK:Z+A9A<I+Me\b"))
               .append(certificateencodingexception.getMessage())
               .toString(),
            certificateencodingexception
         );
      }

      return new sprnig(this, sprowl, x509certificate);
   }

   public sprhk spr_u252A__u2013_/* $VF was: spr┪– */(sprvhm sprvhm) throws sprhjg {
      return this.spr_u2525__u203B_/* $VF was: spr┥※ */(this.spr_u2031_.spr_u21A1__u2326_/* $VF was: spr↡⌦ */(sprvhm));
   }

   public sprhk spr_u322B__u20E1__uFEFF__u2014_/* $VF was: spr㈫⃡﻿— */(sprtpl sprtpl) throws sprhjg, CertificateException {
      return this.spr_u322B__u20E1__u2042_/* $VF was: spr㈫⃡⁂ */(this.spr_u2031_.spr_u257F__u2327_/* $VF was: spr╿⌧ */(sprtpl));
   }

   public static java.security.Signature spr_u2030__u2326_(com.spire.presentation.packages.sprhpg arg0, com.spire.presentation.packages.sprddm arg1, java.security.PublicKey arg2) {
      java.security.Signature recoveredValue0 = arg0.spr_u2122__u2327_((com.spire.presentation.packages.sprddm)(arg1), (java.security.PublicKey)(arg2));
      return (java.security.Signature)(recoveredValue0);
   }

   public static com.spire.presentation.packages.sprge spr_u2534__u2327_(com.spire.presentation.packages.sprhpg arg0, com.spire.presentation.packages.sprddm arg1, java.security.PublicKey arg2) throws com.spire.presentation.packages.sprhjg {
      com.spire.presentation.packages.sprge recoveredValue0 = arg0.spr_u25A8__u2327_((com.spire.presentation.packages.sprddm)(arg1), (java.security.PublicKey)(arg2));
      return (com.spire.presentation.packages.sprge)(recoveredValue0);
   }

   public static java.security.Signature spr_u2578__u2327_(com.spire.presentation.packages.sprhpg arg0, com.spire.presentation.packages.sprddm arg1, java.security.PublicKey arg2) throws com.spire.presentation.packages.sprhjg {
      java.security.Signature recoveredValue0 = arg0.spr_u2444__u2327_((com.spire.presentation.packages.sprddm)(arg1), (java.security.PublicKey)(arg2));
      return (java.security.Signature)(recoveredValue0);
   }

   public static com.spire.presentation.packages.sprvng spr_u2515__u2327_(com.spire.presentation.packages.sprhpg arg0) {
      com.spire.presentation.packages.sprvng recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   private java.security.Signature spr_u2122__u2327_(com.spire.presentation.packages.sprddm arg0, java.security.PublicKey arg1) {
      try {
         com.spire.presentation.packages.sprvng recoveredValue0 = ((com.spire.presentation.packages.sprhpg)(this)).spr_u2031_;
         java.security.Signature recoveredValue1 = ((com.spire.presentation.packages.sprvng)(recoveredValue0)).spr_u21AE__u2327_((com.spire.presentation.packages.sprddm)(arg0));
         java.security.Signature recoveredValue2 = recoveredValue1;
         if (recoveredValue1 == null) {
            return (java.security.Signature)(recoveredValue2);
         } else {
            ((java.security.Signature)(recoveredValue2)).initVerify((java.security.PublicKey)(arg1));
            return (java.security.Signature)(recoveredValue2);
         }
      } catch (java.lang.Exception recoveredValue3) {
         java.lang.Object recoveredValue4 = null;
         return (java.security.Signature)((java.security.Signature)(recoveredValue4));
      }
   }

   private java.security.Signature spr_u2444__u2327_(com.spire.presentation.packages.sprddm arg0, java.security.PublicKey arg1) throws com.spire.presentation.packages.sprhjg {
      try {
         com.spire.presentation.packages.sprvng recoveredValue0 = ((com.spire.presentation.packages.sprhpg)(this)).spr_u2031_;
         java.security.Signature recoveredValue1 = ((com.spire.presentation.packages.sprvng)(recoveredValue0)).spr_u2502__u2327_((com.spire.presentation.packages.sprddm)(arg0));
         java.security.Signature recoveredValue2 = recoveredValue1;
         ((java.security.Signature)(recoveredValue1)).initVerify((java.security.PublicKey)(arg1));
         return (java.security.Signature)(recoveredValue2);
      } catch (java.security.GeneralSecurityException recoveredValue3) {
         com.spire.presentation.packages.sprhjg recoveredValue12 = new com.spire.presentation.packages.sprhjg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprknf.spr_u2156__u201C_((java.lang.String)(("Q\u0003W\u001eD\u000f]\u0014Z[[\u0015\u0014\bQ\u000fA\u000b\u000e["))))))))).append((java.lang.Object)(recoveredValue3))))).toString())), (java.lang.Throwable)(recoveredValue3));
         throw recoveredValue12;
      }
   }


   public sprhpg() {
      super();
      com.spire.presentation.packages.sprvng recoveredValue3 = new com.spire.presentation.packages.sprvng((com.spire.presentation.packages.sprrr)((new com.spire.presentation.packages.sprrul())));
      this.spr_u2031_ = recoveredValue3;
      return;
   }

   private com.spire.presentation.packages.sprge spr_u25A8__u2327_(com.spire.presentation.packages.sprddm arg0, java.security.PublicKey arg1) throws com.spire.presentation.packages.sprhjg {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprwbk);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
         com.spire.presentation.packages.sprszm recoveredValue2 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         com.spire.presentation.packages.sprszm recoveredValue3 = recoveredValue2;
         int recoveredValue4 = ((com.spire.presentation.packages.sprszm)(recoveredValue2)).spr_u2339_();
         java.security.Signature[] recoveredValue5 = new java.security.Signature[recoveredValue4];
         java.security.Signature[] recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = ((com.spire.presentation.packages.sprszm)(recoveredValue3)).spr_u2339_();
            if (recoveredValue9 == recoveredValue11) {
               com.spire.presentation.packages.sprthg recoveredValue13 = new com.spire.presentation.packages.sprthg((java.security.Signature[])(recoveredValue6));
               return (com.spire.presentation.packages.sprge)(recoveredValue13);
            } else {
               com.spire.presentation.packages.sprco recoveredValue14 = ((com.spire.presentation.packages.sprszm)(recoveredValue3)).spr_u2026__u222B_((int)(recoveredValue8));
               com.spire.presentation.packages.sprddm recoveredValue15 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue14));
               com.spire.presentation.packages.sprddm recoveredValue16 = recoveredValue15;
               tryExitrecoveredValue17: {
         try {
                  java.security.Signature recoveredValue18 = this.spr_u2444__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue16), (java.security.PublicKey)(arg1));
                  ((java.lang.Object[])(recoveredValue6))[recoveredValue8] = recoveredValue18;
                  
                  break tryExitrecoveredValue17;
               } catch (java.lang.Exception recoveredValue20) {
                  ((java.lang.Object[])(recoveredValue6))[recoveredValue8] = null;
                  int recoveredValue21 = recoveredValue8 + (1);
                  int recoveredValue22 = (int)(recoveredValue21);
                  int recoveredValue23 = (int)(recoveredValue21);
                  recoveredValue8 = recoveredValue22;
                  recoveredValue9 = recoveredValue23;
                  continue looprecoveredValue10;
               }
               }
               int recoveredValue24 = recoveredValue8 + (1);
               int recoveredValue25 = (int)(recoveredValue24);
               int recoveredValue26 = (int)(recoveredValue24);
               recoveredValue8 = recoveredValue25;
               recoveredValue9 = recoveredValue26;
               continue looprecoveredValue10;
            }
         }
      } else {
         com.spire.presentation.packages.sprwbk recoveredValue27 = (com.spire.presentation.packages.sprwbk)((java.lang.Object)(arg1));
         java.util.List recoveredValue28 = ((com.spire.presentation.packages.sprwbk)(recoveredValue27)).spr_u2339__u232B_();
         java.util.List recoveredValue29 = recoveredValue28;
         com.spire.presentation.packages.sprco recoveredValue30 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
         com.spire.presentation.packages.sprszm recoveredValue31 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue30));
         com.spire.presentation.packages.sprszm recoveredValue32 = recoveredValue31;
         int recoveredValue33 = ((com.spire.presentation.packages.sprszm)(recoveredValue31)).spr_u2339_();
         java.security.Signature[] recoveredValue34 = new java.security.Signature[recoveredValue33];
         java.security.Signature[] recoveredValue35 = recoveredValue34;
         int recoveredValue36 = 0;
         int recoveredValue37 = (int)(recoveredValue36);
         int recoveredValue38 = (int)(0);
         looprecoveredValue39: while (true) {
            int recoveredValue40 = ((com.spire.presentation.packages.sprszm)(recoveredValue32)).spr_u2339_();
            if (recoveredValue38 == recoveredValue40) {
               com.spire.presentation.packages.sprthg recoveredValue42 = new com.spire.presentation.packages.sprthg((java.security.Signature[])(recoveredValue35));
               return (com.spire.presentation.packages.sprge)(recoveredValue42);
            } else {
               com.spire.presentation.packages.sprco recoveredValue43 = ((com.spire.presentation.packages.sprszm)(recoveredValue32)).spr_u2026__u222B_((int)(recoveredValue37));
               com.spire.presentation.packages.sprddm recoveredValue44 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue43));
               com.spire.presentation.packages.sprddm recoveredValue45 = recoveredValue44;
               java.lang.Object recoveredValue46 = ((java.util.List)(recoveredValue29)).get((int)(recoveredValue37));
               if (recoveredValue46 == null) {
                  ((java.lang.Object[])(recoveredValue35))[recoveredValue37] = null;
                  int recoveredValue47 = recoveredValue37 + (1);
                  int recoveredValue48 = (int)(recoveredValue47);
                  int recoveredValue49 = (int)(recoveredValue47);
                  recoveredValue37 = recoveredValue48;
                  recoveredValue38 = recoveredValue49;
                  continue looprecoveredValue39;
               } else {
                  java.lang.Object recoveredValue50 = ((java.util.List)(recoveredValue29)).get((int)(recoveredValue37));
                  java.security.PublicKey recoveredValue51 = (java.security.PublicKey)((java.lang.Object)(recoveredValue50));
                  java.security.Signature recoveredValue52 = this.spr_u2444__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue45), (java.security.PublicKey)(recoveredValue51));
                  ((java.lang.Object[])(recoveredValue35))[recoveredValue37] = recoveredValue52;
                  int recoveredValue53 = recoveredValue37 + (1);
                  int recoveredValue54 = (int)(recoveredValue53);
                  int recoveredValue55 = (int)(recoveredValue53);
                  recoveredValue37 = recoveredValue54;
                  recoveredValue38 = recoveredValue55;
                  continue looprecoveredValue39;
               }
            }
         }
      }
   }
}
