package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;

/** @deprecated */
public class sprjte extends sprzne {
   public sprjte(X509Certificate x509certificate) throws CertificateParsingException {
      super(spr_u322B__u20E1__u2019_/* $VF was: spr㈫⃡’ */(x509certificate));
   }

   public sprjte(PublicKey publickey) throws InvalidKeyException {
      super(spr_u2592__u2019_/* $VF was: spr▒’ */(publickey));
   }

   public sprjte(sprrdm sprrdm) {
      super((sprszm)sprrdm.spr_u251E__u21AE_/* $VF was: spr┞↮ */());
   }

   public sprjte(byte[] abyte) throws IOException {
      super((sprszm)sprape.spr_u2243__u201C_/* $VF was: spr≃“ */(abyte));
   }

   /** @deprecated */
   public sprjte(spryim spryim) {
      super((sprszm)spryim.spr_u251E__u21AE_/* $VF was: spr┞↮ */());
   }

   private static com.spire.presentation.packages.sprszm spr_u2592__u2019_(java.security.PublicKey arg0) throws java.security.InvalidKeyException {
      try {
         byte[] recoveredValue0 = ((java.security.PublicKey)(arg0)).getEncoded();
         com.spire.presentation.packages.sprvhm recoveredValue1 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
         com.spire.presentation.packages.sprvhm recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprzne recoveredValue4 = new com.spire.presentation.packages.sprzne((com.spire.presentation.packages.sprvhm)(recoveredValue2));
         com.spire.presentation.packages.sprxgf recoveredValue5 = ((com.spire.presentation.packages.sprzne)(recoveredValue4)).spr_u201C_();
         com.spire.presentation.packages.sprszm recoveredValue6 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue5));
         return (com.spire.presentation.packages.sprszm)(recoveredValue6);
      } catch (java.lang.Exception recoveredValue7) {
         java.security.InvalidKeyException recoveredValue16 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprosq.spr_u2156__u201C_((java.lang.String)(("a\u001clZv]r\u000fm\u001eg\u000eq]i\u0018{G\""))))))))).append((java.lang.Object)(recoveredValue7))))).toString())));
         throw recoveredValue16;
      }
   }

   private static com.spire.presentation.packages.sprszm spr_u322B__u20E1__u2019_(java.security.cert.X509Certificate arg0) throws java.security.cert.CertificateParsingException {
      try {
         int recoveredValue0 = ((java.security.cert.X509Certificate)(arg0)).getVersion();
         if (!(recoveredValue0 == 3)) {
            com.spire.presentation.packages.sprigm recoveredValue3 = new com.spire.presentation.packages.sprigm((com.spire.presentation.packages.sprjii)((com.spire.presentation.packages.sprwdi.spr_u2580__u2031_((java.security.cert.X509Certificate)(arg0)))));
            com.spire.presentation.packages.sprigm recoveredValue4 = recoveredValue3;
            java.security.PublicKey recoveredValue5 = ((java.security.cert.X509Certificate)(arg0)).getPublicKey();
            byte[] recoveredValue6 = ((java.security.PublicKey)(recoveredValue5)).getEncoded();
            com.spire.presentation.packages.sprvhm recoveredValue7 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprvhm recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.sprzne recoveredValue13 = new com.spire.presentation.packages.sprzne((com.spire.presentation.packages.sprvhm)(recoveredValue8), (com.spire.presentation.packages.spraem)((new com.spire.presentation.packages.spraem((com.spire.presentation.packages.sprigm)(recoveredValue4)))), (java.math.BigInteger)((((java.security.cert.X509Certificate)(arg0)).getSerialNumber())));
            com.spire.presentation.packages.sprxgf recoveredValue14 = ((com.spire.presentation.packages.sprzne)(recoveredValue13)).spr_u201C_();
            com.spire.presentation.packages.sprszm recoveredValue15 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue14));
            return (com.spire.presentation.packages.sprszm)(recoveredValue15);
         }
         com.spire.presentation.packages.sprigm recoveredValue18 = new com.spire.presentation.packages.sprigm((com.spire.presentation.packages.sprjii)((com.spire.presentation.packages.sprwdi.spr_u2580__u2031_((java.security.cert.X509Certificate)(arg0)))));
         com.spire.presentation.packages.sprigm recoveredValue19 = recoveredValue18;
         com.spire.presentation.packages.sprlem recoveredValue20 = com.spire.presentation.packages.sprrdm.spr_u2030_;
         java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprlem)(recoveredValue20)).spr_u2539__u2018_();
         byte[] recoveredValue22 = ((java.security.cert.X509Certificate)(arg0)).getExtensionValue((java.lang.String)(recoveredValue21));
         byte[] recoveredValue23 = recoveredValue22;
         if (!(recoveredValue22 == null)) {
            com.spire.presentation.packages.sprxgf recoveredValue24 = com.spire.presentation.packages.sprape.spr_u2243__u201C_((byte[])(recoveredValue23));
            com.spire.presentation.packages.sproug recoveredValue25 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue24));
            com.spire.presentation.packages.sproug recoveredValue26 = recoveredValue25;
            com.spire.presentation.packages.sprzne recoveredValue32 = new com.spire.presentation.packages.sprzne((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue26)).spr_u222D__u21C6_())), (com.spire.presentation.packages.spraem)((new com.spire.presentation.packages.spraem((com.spire.presentation.packages.sprigm)(recoveredValue19)))), (java.math.BigInteger)((((java.security.cert.X509Certificate)(arg0)).getSerialNumber())));
            com.spire.presentation.packages.sprxgf recoveredValue33 = ((com.spire.presentation.packages.sprzne)(recoveredValue32)).spr_u201C_();
            com.spire.presentation.packages.sprszm recoveredValue34 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue33));
            return (com.spire.presentation.packages.sprszm)(recoveredValue34);
         }
         java.security.PublicKey recoveredValue35 = ((java.security.cert.X509Certificate)(arg0)).getPublicKey();
         byte[] recoveredValue36 = ((java.security.PublicKey)(recoveredValue35)).getEncoded();
         com.spire.presentation.packages.sprvhm recoveredValue37 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue36));
         com.spire.presentation.packages.sprvhm recoveredValue38 = recoveredValue37;
         com.spire.presentation.packages.sprzne recoveredValue43 = new com.spire.presentation.packages.sprzne((com.spire.presentation.packages.sprvhm)(recoveredValue38), (com.spire.presentation.packages.spraem)((new com.spire.presentation.packages.spraem((com.spire.presentation.packages.sprigm)(recoveredValue19)))), (java.math.BigInteger)((((java.security.cert.X509Certificate)(arg0)).getSerialNumber())));
         com.spire.presentation.packages.sprxgf recoveredValue44 = ((com.spire.presentation.packages.sprzne)(recoveredValue43)).spr_u201C_();
         com.spire.presentation.packages.sprszm recoveredValue45 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue44));
         return (com.spire.presentation.packages.sprszm)(recoveredValue45);
      } catch (java.lang.Exception recoveredValue46) {
         java.security.cert.CertificateParsingException recoveredValue56 = new java.security.cert.CertificateParsingException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqvk.spr_u2156__u201C_((java.lang.String)(("\u0004V\"K1Z(A/\u000e$V5\\ M5G/IaM$\\5G'G\"O5KaJ$Z G-]{\u000e"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue46)).toString())))))).toString())));
         throw recoveredValue56;
      }
   }
}
