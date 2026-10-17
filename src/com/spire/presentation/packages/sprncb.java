package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbrz;
import com.spire.presentation.packages.sprcyd;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.spreyd;
import com.spire.presentation.packages.sprfcs;
import com.spire.presentation.packages.sprfya;
import com.spire.presentation.packages.sprhn;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.spritd;
import com.spire.presentation.packages.sprja;
import com.spire.presentation.packages.sprjza;
import com.spire.presentation.packages.sprkvd;
import com.spire.presentation.packages.sprlxa;
import com.spire.presentation.packages.sprohb;
import com.spire.presentation.packages.sprqxa;
import com.spire.presentation.packages.sprrwd;
import java.security.GeneralSecurityException;
import java.security.Signature;
import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

public class sprncb {
   private sprlxa spr_u2031_ = new sprlxa(new sprkvd());

   public sprja spr_u2525__u203B_/* $VF was: spr┥※ */(PublicKey publickey) throws sprfya {
      return new sprjza(this, publickey);
   }

   public sprja spr_u2532_/* $VF was: spr┲ */(sprcyd sprcyd) throws sprfya, CertificateException {
      return this.spr_u322B__u20E1__u2042_/* $VF was: spr㈫⃡⁂ */(this.spr_u2031_.spr_u2522__u2042_/* $VF was: spr┢⁂ */(sprcyd));
   }

   public sprja spr_u2018__uFEFF__u2014_/* $VF was: spr‘﻿— */(sprdce sprdce) throws sprfya {
      return this.spr_u2525__u203B_/* $VF was: spr┥※ */(this.spr_u2031_.spr_u2593__u2042_/* $VF was: spr▓⁂ */(sprdce));
   }

   public sprncb spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprlxa(new spritd(provider));
      return this;
   }

   public sprja spr_u322B__u20E1__u2042_/* $VF was: spr㈫⃡⁂ */(X509Certificate x509certificate) throws sprfya {
      spreyd spreyd;
      try {
         spreyd = new spreyd(x509certificate);
      } catch (CertificateEncodingException certificateencodingexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(
                  0,
                  sprfcs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0007\u0001\n\u000e\u000b\u0014D\u0010\u0016\u000f\u0007\u0005\u0017\u0013D\u0003\u0001\u0012\u0010\t\u0002\t\u0007\u0001\u0010\u0005^@"
                  )
               )
               .append(certificateencodingexception.getMessage())
               .toString(),
            certificateencodingexception
         );
      }

      return new sprohb(this, spreyd, x509certificate);
   }

   public sprncb spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprlxa(new sprrwd(s));
      return this;
   }

   public static java.security.Signature spr_u258B__u2042_(com.spire.presentation.packages.sprncb arg0, com.spire.presentation.packages.sprije arg1, java.security.PublicKey arg2) {
      java.security.Signature recoveredValue0 = arg0.spr_u2446__u203B_((com.spire.presentation.packages.sprije)(arg1), (java.security.PublicKey)(arg2));
      return (java.security.Signature)(recoveredValue0);
   }

   public static com.spire.presentation.packages.sprlxa spr_u2528__u203B_(com.spire.presentation.packages.sprncb arg0) {
      com.spire.presentation.packages.sprlxa recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprqxa spr_u2023__u203B_(com.spire.presentation.packages.sprncb arg0, com.spire.presentation.packages.sprije arg1, java.security.PublicKey arg2) throws com.spire.presentation.packages.sprfya {
      com.spire.presentation.packages.sprqxa recoveredValue0 = arg0.spr_u232C__u203B_((com.spire.presentation.packages.sprije)(arg1), (java.security.PublicKey)(arg2));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprqxa spr_u232C__u203B_(com.spire.presentation.packages.sprije arg0, java.security.PublicKey arg1) throws com.spire.presentation.packages.sprfya {
      try {
         com.spire.presentation.packages.sprlxa recoveredValue0 = ((com.spire.presentation.packages.sprncb)(this)).spr_u2031_;
         java.security.Signature recoveredValue1 = ((com.spire.presentation.packages.sprlxa)(recoveredValue0)).spr_u2557__u203B_((com.spire.presentation.packages.sprije)(arg0));
         java.security.Signature recoveredValue2 = recoveredValue1;
         ((java.security.Signature)(recoveredValue1)).initVerify((java.security.PublicKey)(arg1));
         com.spire.presentation.packages.sprqxa recoveredValue4 = new com.spire.presentation.packages.sprqxa((com.spire.presentation.packages.sprncb)(this), (java.security.Signature)(recoveredValue2));
         return (com.spire.presentation.packages.sprqxa)(recoveredValue4);
      } catch (java.security.GeneralSecurityException recoveredValue5) {
         com.spire.presentation.packages.sprfya recoveredValue14 = new com.spire.presentation.packages.sprfya((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbrz.spr_u2156__u201C_((java.lang.String)(("\tC\u000f^\u001cO\u0005T\u0002\u001b\u0003ULH\tO\u0019KV\u001b"))))))))).append((java.lang.Object)(recoveredValue5))))).toString())), (java.lang.Throwable)(recoveredValue5));
         throw recoveredValue14;
      }
   }

   private java.security.Signature spr_u2446__u203B_(com.spire.presentation.packages.sprije arg0, java.security.PublicKey arg1) {
      try {
         com.spire.presentation.packages.sprlxa recoveredValue0 = ((com.spire.presentation.packages.sprncb)(this)).spr_u2031_;
         java.security.Signature recoveredValue1 = ((com.spire.presentation.packages.sprlxa)(recoveredValue0)).spr_u2551__u203B_((com.spire.presentation.packages.sprije)(arg0));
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
}
