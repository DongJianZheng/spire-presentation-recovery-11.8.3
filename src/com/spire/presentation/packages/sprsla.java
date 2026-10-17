package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.PublicKey;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;

/** @deprecated */
public class sprsla extends sprxqa {
   public sprsla(X509Certificate x509certificate) throws CertificateParsingException {
      super(spr_u322B__u20E1__u2019_/* $VF was: spr㈫⃡’ */(x509certificate));
   }

   public sprsla(byte[] abyte) throws IOException {
      super((sprbne)sprtua.spr_u2243__u201C_/* $VF was: spr≃“ */(abyte));
   }

   public sprsla(sprtie sprtie) {
      super((sprbne)sprtie.spr_u251E__u21AE_/* $VF was: spr┞↮ */());
   }

   public sprsla(PublicKey publickey) throws InvalidKeyException {
      super(spr_u2592__u2019_/* $VF was: spr▒’ */(publickey));
   }

   /** @deprecated */
   public sprsla(sprfje sprfje) {
      super((sprbne)sprfje.spr_u251E__u21AE_/* $VF was: spr┞↮ */());
   }

   private static com.spire.presentation.packages.sprbne spr_u2592__u2019_(java.security.PublicKey arg0) throws java.security.InvalidKeyException {
      try {
         com.spire.presentation.packages.sprdce recoveredValue6 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)((java.lang.Object)((((com.spire.presentation.packages.sprgle)((new com.spire.presentation.packages.sprgle((byte[])((((java.security.PublicKey)(arg0)).getEncoded())))))).spr_u2500__uFEFF__u2014_()))))));
         com.spire.presentation.packages.sprdce recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprxqa recoveredValue9 = new com.spire.presentation.packages.sprxqa((com.spire.presentation.packages.sprdce)(recoveredValue7));
         com.spire.presentation.packages.sprvva recoveredValue10 = ((com.spire.presentation.packages.sprxqa)(recoveredValue9)).spr_u222E__u201C_();
         com.spire.presentation.packages.sprbne recoveredValue11 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue10));
         return (com.spire.presentation.packages.sprbne)(recoveredValue11);
      } catch (java.lang.Exception recoveredValue12) {
         java.security.InvalidKeyException recoveredValue21 = new java.security.InvalidKeyException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprtar.spr_u2156__u201C_((java.lang.String)(("lAa\u0007{\u0000\u007fR`CjS|\u0000dEv\u001a/"))))))))).append((java.lang.Object)(recoveredValue12))))).toString())));
         throw recoveredValue21;
      }
   }

   private static com.spire.presentation.packages.sprbne spr_u322B__u20E1__u2019_(java.security.cert.X509Certificate arg0) throws java.security.cert.CertificateParsingException {
      try {
         int recoveredValue0 = ((java.security.cert.X509Certificate)(arg0)).getVersion();
         if (!(recoveredValue0 == 3)) {
            com.spire.presentation.packages.sprmee recoveredValue3 = new com.spire.presentation.packages.sprmee((com.spire.presentation.packages.spruib)((com.spire.presentation.packages.sprfrb.spr_u2580__u2031_((java.security.cert.X509Certificate)(arg0)))));
            com.spire.presentation.packages.sprmee recoveredValue4 = recoveredValue3;
            com.spire.presentation.packages.sprdce recoveredValue12 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)((java.lang.Object)((((com.spire.presentation.packages.sprgle)((new com.spire.presentation.packages.sprgle((byte[])((((java.security.PublicKey)((((java.security.cert.X509Certificate)(arg0)).getPublicKey()))).getEncoded())))))).spr_u2500__uFEFF__u2014_()))))));
            com.spire.presentation.packages.sprdce recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprxqa recoveredValue18 = new com.spire.presentation.packages.sprxqa((com.spire.presentation.packages.sprdce)(recoveredValue13), (com.spire.presentation.packages.spryee)((new com.spire.presentation.packages.spryee((com.spire.presentation.packages.sprmee)(recoveredValue4)))), (java.math.BigInteger)((((java.security.cert.X509Certificate)(arg0)).getSerialNumber())));
            com.spire.presentation.packages.sprvva recoveredValue19 = ((com.spire.presentation.packages.sprxqa)(recoveredValue18)).spr_u222E__u201C_();
            com.spire.presentation.packages.sprbne recoveredValue20 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue19));
            return (com.spire.presentation.packages.sprbne)(recoveredValue20);
         }
         com.spire.presentation.packages.sprmee recoveredValue23 = new com.spire.presentation.packages.sprmee((com.spire.presentation.packages.spruib)((com.spire.presentation.packages.sprfrb.spr_u2580__u2031_((java.security.cert.X509Certificate)(arg0)))));
         com.spire.presentation.packages.sprmee recoveredValue24 = recoveredValue23;
         com.spire.presentation.packages.sprtzd recoveredValue25 = com.spire.presentation.packages.sprude.spr_u2042_;
         java.lang.String recoveredValue26 = ((com.spire.presentation.packages.sprtzd)(recoveredValue25)).spr_u2539__u2018_();
         byte[] recoveredValue27 = ((java.security.cert.X509Certificate)(arg0)).getExtensionValue((java.lang.String)(recoveredValue26));
         byte[] recoveredValue28 = recoveredValue27;
         if (!(recoveredValue27 == null)) {
            com.spire.presentation.packages.sprvva recoveredValue29 = com.spire.presentation.packages.sprtua.spr_u2243__u201C_((byte[])(recoveredValue28));
            com.spire.presentation.packages.sprxue recoveredValue30 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue29));
            com.spire.presentation.packages.sprxue recoveredValue31 = recoveredValue30;
            com.spire.presentation.packages.sprxqa recoveredValue37 = new com.spire.presentation.packages.sprxqa((byte[])((((com.spire.presentation.packages.sprxue)(recoveredValue31)).spr_u222D__u21C6_())), (com.spire.presentation.packages.spryee)((new com.spire.presentation.packages.spryee((com.spire.presentation.packages.sprmee)(recoveredValue24)))), (java.math.BigInteger)((((java.security.cert.X509Certificate)(arg0)).getSerialNumber())));
            com.spire.presentation.packages.sprvva recoveredValue38 = ((com.spire.presentation.packages.sprxqa)(recoveredValue37)).spr_u222E__u201C_();
            com.spire.presentation.packages.sprbne recoveredValue39 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue38));
            return (com.spire.presentation.packages.sprbne)(recoveredValue39);
         }
         com.spire.presentation.packages.sprdce recoveredValue47 = new com.spire.presentation.packages.sprdce((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)((java.lang.Object)((((com.spire.presentation.packages.sprgle)((new com.spire.presentation.packages.sprgle((byte[])((((java.security.PublicKey)((((java.security.cert.X509Certificate)(arg0)).getPublicKey()))).getEncoded())))))).spr_u2500__uFEFF__u2014_()))))));
         com.spire.presentation.packages.sprdce recoveredValue48 = recoveredValue47;
         com.spire.presentation.packages.sprxqa recoveredValue53 = new com.spire.presentation.packages.sprxqa((com.spire.presentation.packages.sprdce)(recoveredValue48), (com.spire.presentation.packages.spryee)((new com.spire.presentation.packages.spryee((com.spire.presentation.packages.sprmee)(recoveredValue24)))), (java.math.BigInteger)((((java.security.cert.X509Certificate)(arg0)).getSerialNumber())));
         com.spire.presentation.packages.sprvva recoveredValue54 = ((com.spire.presentation.packages.sprxqa)(recoveredValue53)).spr_u222E__u201C_();
         com.spire.presentation.packages.sprbne recoveredValue55 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue54));
         return (com.spire.presentation.packages.sprbne)(recoveredValue55);
      } catch (java.lang.Exception recoveredValue56) {
         java.security.cert.CertificateParsingException recoveredValue66 = new java.security.cert.CertificateParsingException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprseaa.spr_u2156__u201C_((java.lang.String)(("~)X4K%R>Uq^)O#Z2O8U6\u001b2^#O8]8X0O4\u001b5^%Z8W\"\u0001q"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue56)).toString())))))).toString())));
         throw recoveredValue66;
      }
   }
}
