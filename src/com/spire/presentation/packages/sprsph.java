package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.PKIXParameters;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class sprsph extends CertPathValidatorSpi {
   private final sprrr spr_u2031_ = new sprdki();

   @Override
   public java.security.cert.CertPathValidatorResult engineValidate(java.security.cert.CertPath arg0, java.security.cert.CertPathParameters arg1) throws java.security.cert.CertPathValidatorException, java.security.InvalidAlgorithmParameterException {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprpre);
      if ((recoveredValue0 ? 1 : 0) != 0) {
         java.util.HashSet recoveredValue2 = new java.util.HashSet();
         java.util.HashSet recoveredValue3 = recoveredValue2;
         java.util.HashSet recoveredValue5 = new java.util.HashSet();
         java.util.HashSet recoveredValue6 = recoveredValue5;
         java.util.HashSet recoveredValue8 = new java.util.HashSet();
         java.util.HashSet recoveredValue9 = recoveredValue8;
         java.util.HashSet recoveredValue11 = new java.util.HashSet();
         java.util.HashSet recoveredValue12 = recoveredValue11;
         boolean recoveredValue13 = ((java.lang.Object)(arg1) instanceof java.security.cert.PKIXParameters);
         if ((recoveredValue13 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprgak recoveredValue14 = (com.spire.presentation.packages.sprgak)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprgak recoveredValue15 = recoveredValue14;
            java.util.Date recoveredValue17 = new java.util.Date();
            java.util.Date recoveredValue18 = recoveredValue17;
            java.util.Date recoveredValue19 = com.spire.presentation.packages.sprgai.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue15), (java.util.Date)(recoveredValue18));
            java.util.Date recoveredValue20 = recoveredValue19;
            com.spire.presentation.packages.sprexj recoveredValue21 = ((com.spire.presentation.packages.sprgak)(recoveredValue15)).spr_u2515__u201D_();
            com.spire.presentation.packages.sprexj recoveredValue22 = recoveredValue21;
            boolean recoveredValue23 = ((java.lang.Object)(recoveredValue21) instanceof com.spire.presentation.packages.spryue);
            if (!((recoveredValue23 ? 1 : 0) != 0)) {
               java.security.InvalidAlgorithmParameterException recoveredValue43 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("_^yXnKHPeL\u007fMjVeKx\u001ffJxK+]n\u001fjQ+VeL\u007f^e\\n\u001fdY+"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.spryue.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("CL\fXC"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(this)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("+\\g^xL%"))))))))).toString())));
               throw recoveredValue43;
            }
            com.spire.presentation.packages.spryue recoveredValue44 = (com.spire.presentation.packages.spryue)((java.lang.Object)(recoveredValue22));
            com.spire.presentation.packages.sprbd recoveredValue45 = ((com.spire.presentation.packages.spryue)(recoveredValue44)).spr_u2582__u201C_();
            com.spire.presentation.packages.sprbd recoveredValue46 = recoveredValue45;
            java.security.cert.CertPath recoveredValue47 = com.spire.presentation.packages.sprirh.spr_u232E__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue45), (com.spire.presentation.packages.sprgak)(recoveredValue15));
            java.security.cert.CertPath recoveredValue48 = recoveredValue47;
            java.security.cert.CertPathValidatorResult recoveredValue49 = com.spire.presentation.packages.sprirh.spr_u2511__u233B_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprgak)(recoveredValue15));
            java.security.cert.CertPathValidatorResult recoveredValue50 = recoveredValue49;
            java.util.List recoveredValue51 = ((java.security.cert.CertPath)(arg0)).getCertificates();
            java.lang.Object recoveredValue52 = ((java.util.List)(recoveredValue51)).get((int)(0));
            java.security.cert.X509Certificate recoveredValue53 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue52));
            java.security.cert.X509Certificate recoveredValue54 = recoveredValue53;
            com.spire.presentation.packages.sprirh.spr_u2583__u233B_((java.security.cert.X509Certificate)(recoveredValue54), (com.spire.presentation.packages.sprgak)(recoveredValue15));
            com.spire.presentation.packages.sprirh.spr_u2021__u233C_((java.security.cert.X509Certificate)(recoveredValue54), (java.util.Set)(recoveredValue12));
            com.spire.presentation.packages.sprirh.spr_u250B__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue46), (java.util.Date)(recoveredValue20));
            com.spire.presentation.packages.sprirh.spr_u2513__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue46), (java.security.cert.CertPath)(arg0), (java.security.cert.CertPath)(recoveredValue48), (com.spire.presentation.packages.sprgak)(recoveredValue15), (java.util.Set)(recoveredValue3));
            com.spire.presentation.packages.sprirh.spr_u21AE__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue46), (java.util.Set)(recoveredValue6), (java.util.Set)(recoveredValue9));
            java.util.List recoveredValue55 = ((java.security.cert.CertPath)(arg0)).getCertificates();
            com.spire.presentation.packages.sprrr recoveredValue56 = ((com.spire.presentation.packages.sprsph)(this)).spr_u2031_;
            com.spire.presentation.packages.sprirh.spr_u2155__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue46), (com.spire.presentation.packages.sprgak)(recoveredValue15), (java.util.Date)(recoveredValue18), (java.util.Date)(recoveredValue20), (java.security.cert.X509Certificate)(recoveredValue54), (java.util.List)(recoveredValue55), (com.spire.presentation.packages.sprrr)(recoveredValue56));
            return (java.security.cert.CertPathValidatorResult)(recoveredValue50);
         } else {
            com.spire.presentation.packages.sprmdk recoveredValue59 = new com.spire.presentation.packages.sprmdk((java.security.cert.PKIXParameters)(((java.security.cert.PKIXParameters)((java.lang.Object)(arg1)))));
            com.spire.presentation.packages.sprmdk recoveredValue60 = recoveredValue59;
            boolean recoveredValue61 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprpre);
            if ((recoveredValue61 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprgak recoveredValue62 = ((com.spire.presentation.packages.sprmdk)(recoveredValue60)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprgak recoveredValue63 = recoveredValue62;
               java.util.Date recoveredValue65 = new java.util.Date();
               java.util.Date recoveredValue66 = recoveredValue65;
               java.util.Date recoveredValue67 = com.spire.presentation.packages.sprgai.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue63), (java.util.Date)(recoveredValue66));
               java.util.Date recoveredValue68 = recoveredValue67;
               com.spire.presentation.packages.sprexj recoveredValue69 = ((com.spire.presentation.packages.sprgak)(recoveredValue63)).spr_u2515__u201D_();
               com.spire.presentation.packages.sprexj recoveredValue70 = recoveredValue69;
               boolean recoveredValue71 = ((java.lang.Object)(recoveredValue69) instanceof com.spire.presentation.packages.spryue);
               if (!((recoveredValue71 ? 1 : 0) != 0)) {
                  java.security.InvalidAlgorithmParameterException recoveredValue91 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("_^yXnKHPeL\u007fMjVeKx\u001ffJxK+]n\u001fjQ+VeL\u007f^e\\n\u001fdY+"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.spryue.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("CL\fXC"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(this)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("+\\g^xL%"))))))))).toString())));
                  throw recoveredValue91;
               }
               com.spire.presentation.packages.spryue recoveredValue92 = (com.spire.presentation.packages.spryue)((java.lang.Object)(recoveredValue70));
               com.spire.presentation.packages.sprbd recoveredValue93 = ((com.spire.presentation.packages.spryue)(recoveredValue92)).spr_u2582__u201C_();
               com.spire.presentation.packages.sprbd recoveredValue94 = recoveredValue93;
               java.security.cert.CertPath recoveredValue95 = com.spire.presentation.packages.sprirh.spr_u232E__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue93), (com.spire.presentation.packages.sprgak)(recoveredValue63));
               java.security.cert.CertPath recoveredValue96 = recoveredValue95;
               java.security.cert.CertPathValidatorResult recoveredValue97 = com.spire.presentation.packages.sprirh.spr_u2511__u233B_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprgak)(recoveredValue63));
               java.security.cert.CertPathValidatorResult recoveredValue98 = recoveredValue97;
               java.util.List recoveredValue99 = ((java.security.cert.CertPath)(arg0)).getCertificates();
               java.lang.Object recoveredValue100 = ((java.util.List)(recoveredValue99)).get((int)(0));
               java.security.cert.X509Certificate recoveredValue101 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue100));
               java.security.cert.X509Certificate recoveredValue102 = recoveredValue101;
               com.spire.presentation.packages.sprirh.spr_u2583__u233B_((java.security.cert.X509Certificate)(recoveredValue102), (com.spire.presentation.packages.sprgak)(recoveredValue63));
               com.spire.presentation.packages.sprirh.spr_u2021__u233C_((java.security.cert.X509Certificate)(recoveredValue102), (java.util.Set)(recoveredValue12));
               com.spire.presentation.packages.sprirh.spr_u250B__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue94), (java.util.Date)(recoveredValue68));
               com.spire.presentation.packages.sprirh.spr_u2513__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue94), (java.security.cert.CertPath)(arg0), (java.security.cert.CertPath)(recoveredValue96), (com.spire.presentation.packages.sprgak)(recoveredValue63), (java.util.Set)(recoveredValue3));
               com.spire.presentation.packages.sprirh.spr_u21AE__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue94), (java.util.Set)(recoveredValue6), (java.util.Set)(recoveredValue9));
               java.util.List recoveredValue103 = ((java.security.cert.CertPath)(arg0)).getCertificates();
               com.spire.presentation.packages.sprrr recoveredValue104 = ((com.spire.presentation.packages.sprsph)(this)).spr_u2031_;
               com.spire.presentation.packages.sprirh.spr_u2155__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue94), (com.spire.presentation.packages.sprgak)(recoveredValue63), (java.util.Date)(recoveredValue66), (java.util.Date)(recoveredValue68), (java.security.cert.X509Certificate)(recoveredValue102), (java.util.List)(recoveredValue103), (com.spire.presentation.packages.sprrr)(recoveredValue104));
               return (java.security.cert.CertPathValidatorResult)(recoveredValue98);
            } else {
               com.spire.presentation.packages.sprpre recoveredValue105 = (com.spire.presentation.packages.sprpre)((java.lang.Object)(arg1));
               com.spire.presentation.packages.sprpre recoveredValue106 = recoveredValue105;
               boolean recoveredValue107 = ((com.spire.presentation.packages.sprpre)(recoveredValue106)).spr_u25A6__u201D_();
               com.spire.presentation.packages.sprmdk recoveredValue108 = ((com.spire.presentation.packages.sprmdk)(recoveredValue60)).spr_u2020__u2021_((boolean)(recoveredValue107));
               int recoveredValue109 = ((com.spire.presentation.packages.sprpre)(recoveredValue106)).spr_u2516__u201D_();
               com.spire.presentation.packages.sprmdk recoveredValue110 = ((com.spire.presentation.packages.sprmdk)(recoveredValue60)).spr_u2506__u2021_((int)(recoveredValue109));
               java.util.Set recoveredValue111 = ((com.spire.presentation.packages.sprpre)(recoveredValue106)).spr_u2579__u201D_();
               java.util.Set recoveredValue112 = recoveredValue111;
               java.util.Set recoveredValue113 = ((com.spire.presentation.packages.sprpre)(recoveredValue106)).spr_u258F__u201D_();
               java.util.Set recoveredValue114 = recoveredValue113;
               java.util.Set recoveredValue115 = ((com.spire.presentation.packages.sprpre)(recoveredValue106)).spr_u2508__u2021_();
               java.util.Set recoveredValue116 = recoveredValue115;
               com.spire.presentation.packages.sprgak recoveredValue117 = ((com.spire.presentation.packages.sprmdk)(recoveredValue60)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprgak recoveredValue118 = recoveredValue117;
               java.util.Date recoveredValue120 = new java.util.Date();
               java.util.Date recoveredValue121 = recoveredValue120;
               java.util.Date recoveredValue122 = com.spire.presentation.packages.sprgai.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue118), (java.util.Date)(recoveredValue121));
               java.util.Date recoveredValue123 = recoveredValue122;
               com.spire.presentation.packages.sprexj recoveredValue124 = ((com.spire.presentation.packages.sprgak)(recoveredValue118)).spr_u2515__u201D_();
               com.spire.presentation.packages.sprexj recoveredValue125 = recoveredValue124;
               boolean recoveredValue126 = ((java.lang.Object)(recoveredValue124) instanceof com.spire.presentation.packages.spryue);
               if (!((recoveredValue126 ? 1 : 0) != 0)) {
                  java.security.InvalidAlgorithmParameterException recoveredValue146 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("_^yXnKHPeL\u007fMjVeKx\u001ffJxK+]n\u001fjQ+VeL\u007f^e\\n\u001fdY+"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.spryue.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("CL\fXC"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(this)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("+\\g^xL%"))))))))).toString())));
                  throw recoveredValue146;
               }
               com.spire.presentation.packages.spryue recoveredValue147 = (com.spire.presentation.packages.spryue)((java.lang.Object)(recoveredValue125));
               com.spire.presentation.packages.sprbd recoveredValue148 = ((com.spire.presentation.packages.spryue)(recoveredValue147)).spr_u2582__u201C_();
               com.spire.presentation.packages.sprbd recoveredValue149 = recoveredValue148;
               java.security.cert.CertPath recoveredValue150 = com.spire.presentation.packages.sprirh.spr_u232E__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue148), (com.spire.presentation.packages.sprgak)(recoveredValue118));
               java.security.cert.CertPath recoveredValue151 = recoveredValue150;
               java.security.cert.CertPathValidatorResult recoveredValue152 = com.spire.presentation.packages.sprirh.spr_u2511__u233B_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprgak)(recoveredValue118));
               java.security.cert.CertPathValidatorResult recoveredValue153 = recoveredValue152;
               java.util.List recoveredValue154 = ((java.security.cert.CertPath)(arg0)).getCertificates();
               java.lang.Object recoveredValue155 = ((java.util.List)(recoveredValue154)).get((int)(0));
               java.security.cert.X509Certificate recoveredValue156 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue155));
               java.security.cert.X509Certificate recoveredValue157 = recoveredValue156;
               com.spire.presentation.packages.sprirh.spr_u2583__u233B_((java.security.cert.X509Certificate)(recoveredValue157), (com.spire.presentation.packages.sprgak)(recoveredValue118));
               com.spire.presentation.packages.sprirh.spr_u2021__u233C_((java.security.cert.X509Certificate)(recoveredValue157), (java.util.Set)(recoveredValue12));
               com.spire.presentation.packages.sprirh.spr_u250B__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue149), (java.util.Date)(recoveredValue123));
               com.spire.presentation.packages.sprirh.spr_u2513__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue149), (java.security.cert.CertPath)(arg0), (java.security.cert.CertPath)(recoveredValue151), (com.spire.presentation.packages.sprgak)(recoveredValue118), (java.util.Set)(recoveredValue112));
               com.spire.presentation.packages.sprirh.spr_u21AE__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue149), (java.util.Set)(recoveredValue114), (java.util.Set)(recoveredValue116));
               java.util.List recoveredValue158 = ((java.security.cert.CertPath)(arg0)).getCertificates();
               com.spire.presentation.packages.sprrr recoveredValue159 = ((com.spire.presentation.packages.sprsph)(this)).spr_u2031_;
               com.spire.presentation.packages.sprirh.spr_u2155__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue149), (com.spire.presentation.packages.sprgak)(recoveredValue118), (java.util.Date)(recoveredValue121), (java.util.Date)(recoveredValue123), (java.security.cert.X509Certificate)(recoveredValue157), (java.util.List)(recoveredValue158), (com.spire.presentation.packages.sprrr)(recoveredValue159));
               return (java.security.cert.CertPathValidatorResult)(recoveredValue153);
            }
         }
      } else {
         boolean recoveredValue160 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprgak);
         if (!((recoveredValue160 ? 1 : 0) != 0)) {
            java.security.InvalidAlgorithmParameterException recoveredValue174 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("[^y^fZ\u007fZyL+R~L\u007f\u001fiZ+^+"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.sprpre.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("\n\nD\u0010^\u0002D\u0000OM"))))))))).toString())));
            throw recoveredValue174;
         }
         java.util.HashSet recoveredValue176 = new java.util.HashSet();
         java.util.HashSet recoveredValue177 = recoveredValue176;
         java.util.HashSet recoveredValue179 = new java.util.HashSet();
         java.util.HashSet recoveredValue180 = recoveredValue179;
         java.util.HashSet recoveredValue182 = new java.util.HashSet();
         java.util.HashSet recoveredValue183 = recoveredValue182;
         java.util.HashSet recoveredValue185 = new java.util.HashSet();
         java.util.HashSet recoveredValue186 = recoveredValue185;
         boolean recoveredValue187 = ((java.lang.Object)(arg1) instanceof java.security.cert.PKIXParameters);
         if ((recoveredValue187 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprgak recoveredValue188 = (com.spire.presentation.packages.sprgak)((java.lang.Object)(arg1));
            com.spire.presentation.packages.sprgak recoveredValue189 = recoveredValue188;
            java.util.Date recoveredValue191 = new java.util.Date();
            java.util.Date recoveredValue192 = recoveredValue191;
            java.util.Date recoveredValue193 = com.spire.presentation.packages.sprgai.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue189), (java.util.Date)(recoveredValue192));
            java.util.Date recoveredValue194 = recoveredValue193;
            com.spire.presentation.packages.sprexj recoveredValue195 = ((com.spire.presentation.packages.sprgak)(recoveredValue189)).spr_u2515__u201D_();
            com.spire.presentation.packages.sprexj recoveredValue196 = recoveredValue195;
            boolean recoveredValue197 = ((java.lang.Object)(recoveredValue195) instanceof com.spire.presentation.packages.spryue);
            if (!((recoveredValue197 ? 1 : 0) != 0)) {
               java.security.InvalidAlgorithmParameterException recoveredValue217 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("_^yXnKHPeL\u007fMjVeKx\u001ffJxK+]n\u001fjQ+VeL\u007f^e\\n\u001fdY+"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.spryue.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("CL\fXC"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(this)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("+\\g^xL%"))))))))).toString())));
               throw recoveredValue217;
            }
            com.spire.presentation.packages.spryue recoveredValue218 = (com.spire.presentation.packages.spryue)((java.lang.Object)(recoveredValue196));
            com.spire.presentation.packages.sprbd recoveredValue219 = ((com.spire.presentation.packages.spryue)(recoveredValue218)).spr_u2582__u201C_();
            com.spire.presentation.packages.sprbd recoveredValue220 = recoveredValue219;
            java.security.cert.CertPath recoveredValue221 = com.spire.presentation.packages.sprirh.spr_u232E__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue219), (com.spire.presentation.packages.sprgak)(recoveredValue189));
            java.security.cert.CertPath recoveredValue222 = recoveredValue221;
            java.security.cert.CertPathValidatorResult recoveredValue223 = com.spire.presentation.packages.sprirh.spr_u2511__u233B_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprgak)(recoveredValue189));
            java.security.cert.CertPathValidatorResult recoveredValue224 = recoveredValue223;
            java.util.List recoveredValue225 = ((java.security.cert.CertPath)(arg0)).getCertificates();
            java.lang.Object recoveredValue226 = ((java.util.List)(recoveredValue225)).get((int)(0));
            java.security.cert.X509Certificate recoveredValue227 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue226));
            java.security.cert.X509Certificate recoveredValue228 = recoveredValue227;
            com.spire.presentation.packages.sprirh.spr_u2583__u233B_((java.security.cert.X509Certificate)(recoveredValue228), (com.spire.presentation.packages.sprgak)(recoveredValue189));
            com.spire.presentation.packages.sprirh.spr_u2021__u233C_((java.security.cert.X509Certificate)(recoveredValue228), (java.util.Set)(recoveredValue186));
            com.spire.presentation.packages.sprirh.spr_u250B__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue220), (java.util.Date)(recoveredValue194));
            com.spire.presentation.packages.sprirh.spr_u2513__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue220), (java.security.cert.CertPath)(arg0), (java.security.cert.CertPath)(recoveredValue222), (com.spire.presentation.packages.sprgak)(recoveredValue189), (java.util.Set)(recoveredValue177));
            com.spire.presentation.packages.sprirh.spr_u21AE__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue220), (java.util.Set)(recoveredValue180), (java.util.Set)(recoveredValue183));
            java.util.List recoveredValue229 = ((java.security.cert.CertPath)(arg0)).getCertificates();
            com.spire.presentation.packages.sprrr recoveredValue230 = ((com.spire.presentation.packages.sprsph)(this)).spr_u2031_;
            com.spire.presentation.packages.sprirh.spr_u2155__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue220), (com.spire.presentation.packages.sprgak)(recoveredValue189), (java.util.Date)(recoveredValue192), (java.util.Date)(recoveredValue194), (java.security.cert.X509Certificate)(recoveredValue228), (java.util.List)(recoveredValue229), (com.spire.presentation.packages.sprrr)(recoveredValue230));
            return (java.security.cert.CertPathValidatorResult)(recoveredValue224);
         } else {
            com.spire.presentation.packages.sprmdk recoveredValue233 = new com.spire.presentation.packages.sprmdk((java.security.cert.PKIXParameters)(((java.security.cert.PKIXParameters)((java.lang.Object)(arg1)))));
            com.spire.presentation.packages.sprmdk recoveredValue234 = recoveredValue233;
            boolean recoveredValue235 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprpre);
            if ((recoveredValue235 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprgak recoveredValue236 = ((com.spire.presentation.packages.sprmdk)(recoveredValue234)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprgak recoveredValue237 = recoveredValue236;
               java.util.Date recoveredValue239 = new java.util.Date();
               java.util.Date recoveredValue240 = recoveredValue239;
               java.util.Date recoveredValue241 = com.spire.presentation.packages.sprgai.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue237), (java.util.Date)(recoveredValue240));
               java.util.Date recoveredValue242 = recoveredValue241;
               com.spire.presentation.packages.sprexj recoveredValue243 = ((com.spire.presentation.packages.sprgak)(recoveredValue237)).spr_u2515__u201D_();
               com.spire.presentation.packages.sprexj recoveredValue244 = recoveredValue243;
               boolean recoveredValue245 = ((java.lang.Object)(recoveredValue243) instanceof com.spire.presentation.packages.spryue);
               if (!((recoveredValue245 ? 1 : 0) != 0)) {
                  java.security.InvalidAlgorithmParameterException recoveredValue265 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("_^yXnKHPeL\u007fMjVeKx\u001ffJxK+]n\u001fjQ+VeL\u007f^e\\n\u001fdY+"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.spryue.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("CL\fXC"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(this)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("+\\g^xL%"))))))))).toString())));
                  throw recoveredValue265;
               }
               com.spire.presentation.packages.spryue recoveredValue266 = (com.spire.presentation.packages.spryue)((java.lang.Object)(recoveredValue244));
               com.spire.presentation.packages.sprbd recoveredValue267 = ((com.spire.presentation.packages.spryue)(recoveredValue266)).spr_u2582__u201C_();
               com.spire.presentation.packages.sprbd recoveredValue268 = recoveredValue267;
               java.security.cert.CertPath recoveredValue269 = com.spire.presentation.packages.sprirh.spr_u232E__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue267), (com.spire.presentation.packages.sprgak)(recoveredValue237));
               java.security.cert.CertPath recoveredValue270 = recoveredValue269;
               java.security.cert.CertPathValidatorResult recoveredValue271 = com.spire.presentation.packages.sprirh.spr_u2511__u233B_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprgak)(recoveredValue237));
               java.security.cert.CertPathValidatorResult recoveredValue272 = recoveredValue271;
               java.util.List recoveredValue273 = ((java.security.cert.CertPath)(arg0)).getCertificates();
               java.lang.Object recoveredValue274 = ((java.util.List)(recoveredValue273)).get((int)(0));
               java.security.cert.X509Certificate recoveredValue275 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue274));
               java.security.cert.X509Certificate recoveredValue276 = recoveredValue275;
               com.spire.presentation.packages.sprirh.spr_u2583__u233B_((java.security.cert.X509Certificate)(recoveredValue276), (com.spire.presentation.packages.sprgak)(recoveredValue237));
               com.spire.presentation.packages.sprirh.spr_u2021__u233C_((java.security.cert.X509Certificate)(recoveredValue276), (java.util.Set)(recoveredValue186));
               com.spire.presentation.packages.sprirh.spr_u250B__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue268), (java.util.Date)(recoveredValue242));
               com.spire.presentation.packages.sprirh.spr_u2513__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue268), (java.security.cert.CertPath)(arg0), (java.security.cert.CertPath)(recoveredValue270), (com.spire.presentation.packages.sprgak)(recoveredValue237), (java.util.Set)(recoveredValue177));
               com.spire.presentation.packages.sprirh.spr_u21AE__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue268), (java.util.Set)(recoveredValue180), (java.util.Set)(recoveredValue183));
               java.util.List recoveredValue277 = ((java.security.cert.CertPath)(arg0)).getCertificates();
               com.spire.presentation.packages.sprrr recoveredValue278 = ((com.spire.presentation.packages.sprsph)(this)).spr_u2031_;
               com.spire.presentation.packages.sprirh.spr_u2155__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue268), (com.spire.presentation.packages.sprgak)(recoveredValue237), (java.util.Date)(recoveredValue240), (java.util.Date)(recoveredValue242), (java.security.cert.X509Certificate)(recoveredValue276), (java.util.List)(recoveredValue277), (com.spire.presentation.packages.sprrr)(recoveredValue278));
               return (java.security.cert.CertPathValidatorResult)(recoveredValue272);
            } else {
               com.spire.presentation.packages.sprpre recoveredValue279 = (com.spire.presentation.packages.sprpre)((java.lang.Object)(arg1));
               com.spire.presentation.packages.sprpre recoveredValue280 = recoveredValue279;
               boolean recoveredValue281 = ((com.spire.presentation.packages.sprpre)(recoveredValue280)).spr_u25A6__u201D_();
               com.spire.presentation.packages.sprmdk recoveredValue282 = ((com.spire.presentation.packages.sprmdk)(recoveredValue234)).spr_u2020__u2021_((boolean)(recoveredValue281));
               int recoveredValue283 = ((com.spire.presentation.packages.sprpre)(recoveredValue280)).spr_u2516__u201D_();
               com.spire.presentation.packages.sprmdk recoveredValue284 = ((com.spire.presentation.packages.sprmdk)(recoveredValue234)).spr_u2506__u2021_((int)(recoveredValue283));
               java.util.Set recoveredValue285 = ((com.spire.presentation.packages.sprpre)(recoveredValue280)).spr_u2579__u201D_();
               java.util.Set recoveredValue286 = recoveredValue285;
               java.util.Set recoveredValue287 = ((com.spire.presentation.packages.sprpre)(recoveredValue280)).spr_u258F__u201D_();
               java.util.Set recoveredValue288 = recoveredValue287;
               java.util.Set recoveredValue289 = ((com.spire.presentation.packages.sprpre)(recoveredValue280)).spr_u2508__u2021_();
               java.util.Set recoveredValue290 = recoveredValue289;
               com.spire.presentation.packages.sprgak recoveredValue291 = ((com.spire.presentation.packages.sprmdk)(recoveredValue234)).spr_u2535__u2013_();
               com.spire.presentation.packages.sprgak recoveredValue292 = recoveredValue291;
               java.util.Date recoveredValue294 = new java.util.Date();
               java.util.Date recoveredValue295 = recoveredValue294;
               java.util.Date recoveredValue296 = com.spire.presentation.packages.sprgai.spr_u258F__u2327_((com.spire.presentation.packages.sprgak)(recoveredValue292), (java.util.Date)(recoveredValue295));
               java.util.Date recoveredValue297 = recoveredValue296;
               com.spire.presentation.packages.sprexj recoveredValue298 = ((com.spire.presentation.packages.sprgak)(recoveredValue292)).spr_u2515__u201D_();
               com.spire.presentation.packages.sprexj recoveredValue299 = recoveredValue298;
               boolean recoveredValue300 = ((java.lang.Object)(recoveredValue298) instanceof com.spire.presentation.packages.spryue);
               if (!((recoveredValue300 ? 1 : 0) != 0)) {
                  java.security.InvalidAlgorithmParameterException recoveredValue320 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("_^yXnKHPeL\u007fMjVeKx\u001ffJxK+]n\u001fjQ+VeL\u007f^e\\n\u001fdY+"))))))))).append((java.lang.String)((((java.lang.Class)((com.spire.presentation.packages.spryue.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("CL\fXC"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(this)).getClass()))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprlob.spr_u2156__u201C_((java.lang.String)(("+\\g^xL%"))))))))).toString())));
                  throw recoveredValue320;
               }
               com.spire.presentation.packages.spryue recoveredValue321 = (com.spire.presentation.packages.spryue)((java.lang.Object)(recoveredValue299));
               com.spire.presentation.packages.sprbd recoveredValue322 = ((com.spire.presentation.packages.spryue)(recoveredValue321)).spr_u2582__u201C_();
               com.spire.presentation.packages.sprbd recoveredValue323 = recoveredValue322;
               java.security.cert.CertPath recoveredValue324 = com.spire.presentation.packages.sprirh.spr_u232E__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue322), (com.spire.presentation.packages.sprgak)(recoveredValue292));
               java.security.cert.CertPath recoveredValue325 = recoveredValue324;
               java.security.cert.CertPathValidatorResult recoveredValue326 = com.spire.presentation.packages.sprirh.spr_u2511__u233B_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprgak)(recoveredValue292));
               java.security.cert.CertPathValidatorResult recoveredValue327 = recoveredValue326;
               java.util.List recoveredValue328 = ((java.security.cert.CertPath)(arg0)).getCertificates();
               java.lang.Object recoveredValue329 = ((java.util.List)(recoveredValue328)).get((int)(0));
               java.security.cert.X509Certificate recoveredValue330 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue329));
               java.security.cert.X509Certificate recoveredValue331 = recoveredValue330;
               com.spire.presentation.packages.sprirh.spr_u2583__u233B_((java.security.cert.X509Certificate)(recoveredValue331), (com.spire.presentation.packages.sprgak)(recoveredValue292));
               com.spire.presentation.packages.sprirh.spr_u2021__u233C_((java.security.cert.X509Certificate)(recoveredValue331), (java.util.Set)(recoveredValue186));
               com.spire.presentation.packages.sprirh.spr_u250B__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue323), (java.util.Date)(recoveredValue297));
               com.spire.presentation.packages.sprirh.spr_u2513__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue323), (java.security.cert.CertPath)(arg0), (java.security.cert.CertPath)(recoveredValue325), (com.spire.presentation.packages.sprgak)(recoveredValue292), (java.util.Set)(recoveredValue286));
               com.spire.presentation.packages.sprirh.spr_u21AE__u233C_((com.spire.presentation.packages.sprbd)(recoveredValue323), (java.util.Set)(recoveredValue288), (java.util.Set)(recoveredValue290));
               java.util.List recoveredValue332 = ((java.security.cert.CertPath)(arg0)).getCertificates();
               com.spire.presentation.packages.sprrr recoveredValue333 = ((com.spire.presentation.packages.sprsph)(this)).spr_u2031_;
               com.spire.presentation.packages.sprirh.spr_u2155__u233B_((com.spire.presentation.packages.sprbd)(recoveredValue323), (com.spire.presentation.packages.sprgak)(recoveredValue292), (java.util.Date)(recoveredValue295), (java.util.Date)(recoveredValue297), (java.security.cert.X509Certificate)(recoveredValue331), (java.util.List)(recoveredValue332), (com.spire.presentation.packages.sprrr)(recoveredValue333));
               return (java.security.cert.CertPathValidatorResult)(recoveredValue327);
            }
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 4 << 1;
      int l1 = 4 << 3 ^ 2;
      int i2 = (2 ^ 5) << 4 ^ 2 << 1;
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
}
