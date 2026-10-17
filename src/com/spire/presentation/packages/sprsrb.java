package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.CertPathParameters;
import java.security.cert.CertPathValidatorException;
import java.security.cert.CertPathValidatorResult;
import java.security.cert.CertPathValidatorSpi;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXCertPathValidatorResult;
import java.security.cert.PKIXParameters;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public class sprsrb extends CertPathValidatorSpi {
   @Override
   public java.security.cert.CertPathValidatorResult engineValidate(java.security.cert.CertPath arg0, java.security.cert.CertPathParameters arg1) throws java.security.cert.CertPathValidatorException, java.security.InvalidAlgorithmParameterException {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof java.security.cert.PKIXParameters);
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.security.InvalidAlgorithmParameterException recoveredValue14 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("h=J=U9L9J/\u00181M/L|Z9\u0018=\u0018"))))))))).append((java.lang.String)((((java.lang.Class)((java.security.cert.PKIXParameters.class))).getName())))))).append((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("`;.!43.1%|"))))))))).toString())));
         throw recoveredValue14;
      }
      boolean recoveredValue15 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprlsa);
      com.spire.presentation.packages.sprlsa recoveredValue24;
      com.spire.presentation.packages.sprlsa recoveredValue25;
      joinrecoveredValue16: {
if ((recoveredValue15 ? 1 : 0) == 0) {
         java.security.cert.PKIXParameters recoveredValue17 = (java.security.cert.PKIXParameters)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprlsa recoveredValue18 = com.spire.presentation.packages.sprlsa.spr_u21C7__u201D_((java.security.cert.PKIXParameters)(recoveredValue17));
         com.spire.presentation.packages.sprlsa recoveredValue19 = recoveredValue18;
         recoveredValue24 = (com.spire.presentation.packages.sprlsa)(recoveredValue19);
recoveredValue25 = (com.spire.presentation.packages.sprlsa)(recoveredValue18);
         break joinrecoveredValue16;
      } else {
         com.spire.presentation.packages.sprlsa recoveredValue21 = (com.spire.presentation.packages.sprlsa)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprlsa recoveredValue22 = recoveredValue21;
         recoveredValue24 = (com.spire.presentation.packages.sprlsa)(recoveredValue22);
recoveredValue25 = (com.spire.presentation.packages.sprlsa)(recoveredValue21);
         break joinrecoveredValue16;
      }
      }
      java.util.Set recoveredValue26 = ((com.spire.presentation.packages.sprlsa)(recoveredValue25)).getTrustAnchors();
      if (!(recoveredValue26 != null)) {
         java.security.InvalidAlgorithmParameterException recoveredValue30 = new java.security.InvalidAlgorithmParameterException((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("(J)K(y2[4W.K|Q/\u00182M0Tp\u0018(P5K|Q/\u00182W(\u0018=T0W+]8\u0018:W.\u0018?].L5^5[=L5W2\u0018,Y(P|N=T5\\=L5W2\u0016"))))));
         throw recoveredValue30;
      }
      java.util.List recoveredValue31 = ((java.security.cert.CertPath)(arg0)).getCertificates();
      java.util.List recoveredValue32 = recoveredValue31;
      int recoveredValue33 = ((java.util.List)(recoveredValue31)).size();
      int recoveredValue34 = recoveredValue33;
      boolean recoveredValue35 = ((java.util.List)(recoveredValue31)).isEmpty();
      if (!((recoveredValue35 ? 1 : 0) == 0)) {
         java.security.cert.CertPathValidatorException recoveredValue39 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u000372&)4)1!&)=.r034:`;3r%?0&9|"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(0));
         throw recoveredValue39;
      }
      java.util.Set recoveredValue40 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).getInitialPolicies();
      java.util.Set recoveredValue41 = recoveredValue40;
      java.security.cert.TrustAnchor recoveredValue58;
      tryExitrecoveredValue42: {
try {
         int recoveredValue43 = ((java.util.List)(recoveredValue32)).size();
         int recoveredValue44 = (recoveredValue43 - 1);
         java.lang.Object recoveredValue45 = ((java.util.List)(recoveredValue32)).get((int)(recoveredValue44));
         java.security.cert.X509Certificate recoveredValue46 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue45));
         java.util.Set recoveredValue47 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).getTrustAnchors();
         java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).getSigProvider();
         java.security.cert.TrustAnchor recoveredValue49 = com.spire.presentation.packages.sprmqa.spr_u2546__u201C_((java.security.cert.X509Certificate)(recoveredValue46), (java.util.Set)(recoveredValue47), (java.lang.String)(recoveredValue48));
         java.security.cert.TrustAnchor recoveredValue50 = recoveredValue49;
         recoveredValue58 = (java.security.cert.TrustAnchor)(recoveredValue50);
         break tryExitrecoveredValue42;
      } catch (com.spire.presentation.packages.sprakb recoveredValue52) {
         java.security.cert.CertPathValidatorException recoveredValue57 = new java.security.cert.CertPathValidatorException((java.lang.String)((((com.spire.presentation.packages.sprakb)(recoveredValue52)).getMessage())), (java.lang.Throwable)(recoveredValue52), (java.security.cert.CertPath)(arg0), (int)((((((java.util.List)(recoveredValue32)).size()) - 1))));
         throw recoveredValue57;
      }
      }
      if (!(recoveredValue58 != null)) {
         java.security.cert.CertPathValidatorException recoveredValue62 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("\bJ)K(\u0018=V?P3J|^3J|[9J(Q:Q?Y(Q3V|H=L4\u00182W(\u0018:W)V8\u0016"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(-1));
         throw recoveredValue62;
      }
      int recoveredValue63 = 0;
      int recoveredValue64 = (recoveredValue34 + 1);
      java.util.ArrayList[] recoveredValue65 = new java.util.ArrayList[recoveredValue64];
      java.util.ArrayList[] recoveredValue66 = recoveredValue65;
      int recoveredValue67 = 0;
      int recoveredValue68 = (int)(recoveredValue67);
      int recoveredValue69 = (int)(0);
      looprecoveredValue70: while (true) {
         int recoveredValue71 = recoveredValue66.length;
         if (recoveredValue69 >= recoveredValue71) {
            java.util.HashSet recoveredValue73 = new java.util.HashSet();
            java.util.HashSet recoveredValue74 = recoveredValue73;
            java.lang.String recoveredValue75 = "2.5.29.32.0";
            boolean recoveredValue76 = ((java.util.Set)(recoveredValue73)).add((java.lang.Object)(recoveredValue75));
            com.spire.presentation.packages.sprkpb recoveredValue83 = new com.spire.presentation.packages.sprkpb((java.util.List)((new java.util.ArrayList())), (int)(0), (java.util.Set)(recoveredValue74), (java.security.cert.PolicyNode)(null), (java.util.Set)((new java.util.HashSet())), (java.lang.String)(("2.5.29.32.0")), (boolean)(((0 & 1) != 0)));
            com.spire.presentation.packages.sprkpb recoveredValue84 = recoveredValue83;
            java.util.ArrayList recoveredValue85 = recoveredValue66[0];
            boolean recoveredValue86 = ((java.util.List)(recoveredValue85)).add((java.lang.Object)(recoveredValue84));
            com.spire.presentation.packages.sprkmb recoveredValue88 = new com.spire.presentation.packages.sprkmb();
            com.spire.presentation.packages.sprkmb recoveredValue89 = recoveredValue88;
            java.util.HashSet recoveredValue91 = new java.util.HashSet();
            java.util.HashSet recoveredValue92 = recoveredValue91;
            boolean recoveredValue93 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).isExplicitPolicyRequired();
            int recoveredValue100;
            joinrecoveredValue94: {
      if ((recoveredValue93 ? 1 : 0) == 0) {
               int recoveredValue95 = (recoveredValue34 + 1);
               int recoveredValue96 = recoveredValue95;
               recoveredValue100 = (int)(recoveredValue96);
               break joinrecoveredValue94;
            } else {
               int recoveredValue98 = 0;
               recoveredValue100 = (int)(recoveredValue98);
               break joinrecoveredValue94;
            }
            }
            boolean recoveredValue101 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).isAnyPolicyInhibited();
            int recoveredValue108;
            joinrecoveredValue102: {
      if ((recoveredValue101 ? 1 : 0) == 0) {
               int recoveredValue103 = (recoveredValue34 + 1);
               int recoveredValue104 = recoveredValue103;
               recoveredValue108 = (int)(recoveredValue104);
               break joinrecoveredValue102;
            } else {
               int recoveredValue106 = 0;
               recoveredValue108 = (int)(recoveredValue106);
               break joinrecoveredValue102;
            }
            }
            boolean recoveredValue109 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).isPolicyMappingInhibited();
            int recoveredValue116;
            joinrecoveredValue110: {
      if ((recoveredValue109 ? 1 : 0) == 0) {
               int recoveredValue111 = (recoveredValue34 + 1);
               int recoveredValue112 = recoveredValue111;
               recoveredValue116 = (int)(recoveredValue112);
               break joinrecoveredValue110;
            } else {
               int recoveredValue114 = 0;
               recoveredValue116 = (int)(recoveredValue114);
               break joinrecoveredValue110;
            }
            }
            java.security.cert.X509Certificate recoveredValue117 = ((java.security.cert.TrustAnchor)(recoveredValue58)).getTrustedCert();
            java.security.cert.X509Certificate recoveredValue118 = recoveredValue117;
            java.security.PublicKey recoveredValue138;
            javax.security.auth.x500.X500Principal recoveredValue139;
            java.security.PublicKey recoveredValue140;
            javax.security.auth.x500.X500Principal recoveredValue141;
            tryExitrecoveredValue119: {
      tryExitrecoveredValue120: {
      try {
               if (recoveredValue118 == null) {
                  javax.security.auth.x500.X500Principal recoveredValue123 = new javax.security.auth.x500.X500Principal((java.lang.String)((((java.security.cert.TrustAnchor)(recoveredValue58)).getCAName())));
                  javax.security.auth.x500.X500Principal recoveredValue124 = recoveredValue123;
                  java.security.PublicKey recoveredValue125 = ((java.security.cert.TrustAnchor)(recoveredValue58)).getCAPublicKey();
                  java.security.PublicKey recoveredValue126 = recoveredValue125;
                  recoveredValue138 = (java.security.PublicKey)(recoveredValue126);
      recoveredValue139 = (javax.security.auth.x500.X500Principal)(recoveredValue124);
                  break tryExitrecoveredValue119;
               } else {
                  javax.security.auth.x500.X500Principal recoveredValue128 = com.spire.presentation.packages.sprmqa.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue118));
                  javax.security.auth.x500.X500Principal recoveredValue129 = recoveredValue128;
                  java.security.PublicKey recoveredValue130 = ((java.security.cert.X509Certificate)(recoveredValue118)).getPublicKey();
                  java.security.PublicKey recoveredValue131 = recoveredValue130;
                  recoveredValue140 = (java.security.PublicKey)(recoveredValue131);
      recoveredValue141 = (javax.security.auth.x500.X500Principal)(recoveredValue129);
                  break tryExitrecoveredValue120;
               }
            } catch (java.lang.IllegalArgumentException recoveredValue133) {
               com.spire.presentation.packages.sprgmb recoveredValue137 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u000150*7#&`=&r4 5!4r!<#:/ `1/',6`</&`0%rh %{%<#=$7$|"))))), (java.lang.Throwable)(recoveredValue133), (java.security.cert.CertPath)(arg0), (int)(-1));
               throw recoveredValue137;
            }
            }
            java.lang.Object recoveredValue142 = null;
            com.spire.presentation.packages.sprije recoveredValue152;
            tryExitrecoveredValue143: {
      try {
               com.spire.presentation.packages.sprije recoveredValue144 = com.spire.presentation.packages.sprmqa.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue140));
               com.spire.presentation.packages.sprije recoveredValue145 = recoveredValue144;
               recoveredValue152 = (com.spire.presentation.packages.sprije)(recoveredValue145);
               break tryExitrecoveredValue143;
            } catch (java.security.cert.CertPathValidatorException recoveredValue147) {
               com.spire.presentation.packages.sprgmb recoveredValue151 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("y0_3J5L4U|Q8]2L5^5].\u00183^|H)Z0Q?\u00187]%\u00183^|L.M/L|Y2[4W.\u0018?W)T8\u00182W(\u0018>]|J9Y8\u0016"))))), (java.lang.Throwable)(recoveredValue147), (java.security.cert.CertPath)(arg0), (int)(-1));
               throw recoveredValue151;
            }
            }
            com.spire.presentation.packages.sprtzd recoveredValue153 = ((com.spire.presentation.packages.sprije)(recoveredValue152)).spr_u250F_();
            com.spire.presentation.packages.sprtzd recoveredValue154 = recoveredValue153;
            com.spire.presentation.packages.spra recoveredValue155 = ((com.spire.presentation.packages.sprije)(recoveredValue152)).spr_u25D1_();
            com.spire.presentation.packages.spra recoveredValue156 = recoveredValue155;
            int recoveredValue157 = recoveredValue34;
            com.spire.presentation.packages.sprb recoveredValue158 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).spr_u2515__u201D_();
            if (recoveredValue158 == null) {
               java.util.List recoveredValue159 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).getCertPathCheckers();
               java.util.List recoveredValue160 = recoveredValue159;
               java.util.Iterator recoveredValue161 = ((java.util.List)(recoveredValue159)).iterator();
               java.util.Iterator recoveredValue162 = recoveredValue161;
               java.util.Iterator recoveredValue163 = (java.util.Iterator)(recoveredValue161);
               looprecoveredValue164: while (true) {
                  boolean recoveredValue165 = ((java.util.Iterator)(recoveredValue163)).hasNext();
                  if ((recoveredValue165 ? 1 : 0) == 0) {
                     java.lang.Object recoveredValue166 = null;
                     int recoveredValue167 = ((java.util.List)(recoveredValue32)).size();
                     int recoveredValue168 = (recoveredValue167 - 1);
                     int recoveredValue169 = recoveredValue168;
                     int recoveredValue170 = (int)(recoveredValue169);
                     com.spire.presentation.packages.sprkpb recoveredValue171 = (com.spire.presentation.packages.sprkpb)(recoveredValue84);
                     int recoveredValue172 = (int)(recoveredValue100);
                     int recoveredValue173 = (int)(recoveredValue108);
                     int recoveredValue174 = (int)(recoveredValue116);
                     java.security.PublicKey recoveredValue175 = (java.security.PublicKey)(recoveredValue140);
                     javax.security.auth.x500.X500Principal recoveredValue176 = (javax.security.auth.x500.X500Principal)(recoveredValue141);
                     java.security.cert.X509Certificate recoveredValue177 = (java.security.cert.X509Certificate)(recoveredValue118);
                     com.spire.presentation.packages.sprije recoveredValue178 = (com.spire.presentation.packages.sprije)(recoveredValue152);
                     com.spire.presentation.packages.sprtzd recoveredValue179 = (com.spire.presentation.packages.sprtzd)(recoveredValue154);
                     com.spire.presentation.packages.spra recoveredValue180 = (com.spire.presentation.packages.spra)(recoveredValue156);
                     int recoveredValue181 = (int)(recoveredValue157);
                     java.security.cert.X509Certificate recoveredValue182 = (java.security.cert.X509Certificate)((java.security.cert.X509Certificate)(recoveredValue166));
                     int recoveredValue183 = (int)(recoveredValue168);
                     looprecoveredValue184: while (true) {
                        if (recoveredValue183 < 0) {
                           int recoveredValue185 = com.spire.presentation.packages.sprwmb.spr_u21AE__u2031_((int)(recoveredValue172), (java.security.cert.X509Certificate)(recoveredValue182));
                           int recoveredValue186 = recoveredValue185;
                           int recoveredValue187 = (recoveredValue170 + 1);
                           int recoveredValue188 = com.spire.presentation.packages.sprwmb.spr_u224B__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue187), (int)(recoveredValue186));
                           int recoveredValue189 = recoveredValue188;
                           java.util.Set recoveredValue190 = ((java.security.cert.X509Certificate)(recoveredValue182)).getCriticalExtensionOIDs();
                           java.util.Set recoveredValue191 = recoveredValue190;
                           java.util.HashSet recoveredValue222;
                           joinrecoveredValue193: {
                     if (recoveredValue190 == null) {
                              java.util.HashSet recoveredValue194 = new java.util.HashSet();
                              java.util.HashSet recoveredValue195 = recoveredValue194;
                              recoveredValue222 = (java.util.HashSet)(recoveredValue195);
                              break joinrecoveredValue193;
                           } else {
                              java.util.HashSet recoveredValue197 = new java.util.HashSet((java.util.Collection)(recoveredValue191));
                              java.util.HashSet recoveredValue198 = recoveredValue197;
                              java.lang.String recoveredValue199 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                              boolean recoveredValue200 = ((java.util.Set)(recoveredValue198)).remove((java.lang.Object)(recoveredValue199));
                              java.lang.String recoveredValue201 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                              boolean recoveredValue202 = ((java.util.Set)(recoveredValue198)).remove((java.lang.Object)(recoveredValue201));
                              java.lang.String recoveredValue203 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                              boolean recoveredValue204 = ((java.util.Set)(recoveredValue198)).remove((java.lang.Object)(recoveredValue203));
                              java.lang.String recoveredValue205 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                              boolean recoveredValue206 = ((java.util.Set)(recoveredValue198)).remove((java.lang.Object)(recoveredValue205));
                              java.lang.String recoveredValue207 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                              boolean recoveredValue208 = ((java.util.Set)(recoveredValue198)).remove((java.lang.Object)(recoveredValue207));
                              java.lang.String recoveredValue209 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                              boolean recoveredValue210 = ((java.util.Set)(recoveredValue198)).remove((java.lang.Object)(recoveredValue209));
                              java.lang.String recoveredValue211 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                              boolean recoveredValue212 = ((java.util.Set)(recoveredValue198)).remove((java.lang.Object)(recoveredValue211));
                              java.lang.String recoveredValue213 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                              boolean recoveredValue214 = ((java.util.Set)(recoveredValue198)).remove((java.lang.Object)(recoveredValue213));
                              java.lang.String recoveredValue215 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                              boolean recoveredValue216 = ((java.util.Set)(recoveredValue198)).remove((java.lang.Object)(recoveredValue215));
                              java.lang.String recoveredValue217 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                              boolean recoveredValue218 = ((java.util.Set)(recoveredValue198)).remove((java.lang.Object)(recoveredValue217));
                              java.lang.String recoveredValue219 = com.spire.presentation.packages.sprwmb.spr_u00B6_;
                              boolean recoveredValue220 = ((java.util.Set)(recoveredValue198)).remove((java.lang.Object)(recoveredValue219));
                              recoveredValue222 = (java.util.HashSet)(recoveredValue198);
                              break joinrecoveredValue193;
                           }
                           }
                           int recoveredValue223 = (recoveredValue170 + 1);
                           com.spire.presentation.packages.sprwmb.spr_u2512__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue223), (java.util.List)(recoveredValue160), (java.util.Set)(recoveredValue222));
                           int recoveredValue224 = (recoveredValue170 + 1);
                           com.spire.presentation.packages.sprkpb recoveredValue225 = com.spire.presentation.packages.sprwmb.spr_u2242__u2030_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprlsa)(recoveredValue24), (java.util.Set)(recoveredValue41), (int)(recoveredValue224), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue171), (java.util.Set)(recoveredValue92));
                           com.spire.presentation.packages.sprkpb recoveredValue226 = recoveredValue225;
                           if (recoveredValue189 > 0) {
                              java.security.cert.PKIXCertPathValidatorResult recoveredValue229 = new java.security.cert.PKIXCertPathValidatorResult((java.security.cert.TrustAnchor)(recoveredValue58), (java.security.cert.PolicyNode)(recoveredValue226), (java.security.PublicKey)((((java.security.cert.X509Certificate)(recoveredValue182)).getPublicKey())));
                              return (java.security.cert.CertPathValidatorResult)(recoveredValue229);
                           } else {
                              if (!(recoveredValue226 == null)) {
                                 java.security.cert.PKIXCertPathValidatorResult recoveredValue232 = new java.security.cert.PKIXCertPathValidatorResult((java.security.cert.TrustAnchor)(recoveredValue58), (java.security.cert.PolicyNode)(recoveredValue226), (java.security.PublicKey)((((java.security.cert.X509Certificate)(recoveredValue182)).getPublicKey())));
                                 return (java.security.cert.CertPathValidatorResult)(recoveredValue232);
                              }
                              java.security.cert.CertPathValidatorException recoveredValue236 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("h=L4\u0018,J3[9K/Q2_|^=Q0]8\u00183V|H3T5[%\u0016"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(recoveredValue170));
                              throw recoveredValue236;
                           }
                        } else {
                           int recoveredValue237 = (recoveredValue34 - recoveredValue170);
                           int recoveredValue238 = recoveredValue237;
                           java.lang.Object recoveredValue239 = ((java.util.List)(recoveredValue32)).get((int)(recoveredValue170));
                           java.security.cert.X509Certificate recoveredValue240 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue239));
                           java.security.cert.X509Certificate recoveredValue241 = recoveredValue240;
                           int recoveredValue242 = ((java.util.List)(recoveredValue32)).size();
                           int recoveredValue243 = (recoveredValue242 - 1);
                           int recoveredValue247;
                           joinrecoveredValue244: {
                     if (recoveredValue170 != recoveredValue243) {
                              recoveredValue247 = (int)(0);
                              break joinrecoveredValue244;
                           } else {
                              recoveredValue247 = (int)(1);
                              break joinrecoveredValue244;
                           }
                           }
                           int recoveredValue248 = recoveredValue247;
                           com.spire.presentation.packages.sprwmb.spr_u233C__u2030_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprlsa)(recoveredValue24), (int)(recoveredValue170), (java.security.PublicKey)(recoveredValue175), (boolean)(((recoveredValue248 & 1) != 0)), (javax.security.auth.x500.X500Principal)(recoveredValue176), (java.security.cert.X509Certificate)(recoveredValue177));
                           com.spire.presentation.packages.sprwmb.spr_u233A__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                           com.spire.presentation.packages.sprkpb recoveredValue249 = com.spire.presentation.packages.sprwmb.spr_u2440__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (java.util.Set)(recoveredValue92), (com.spire.presentation.packages.sprkpb)(recoveredValue171), (java.util.List[])(recoveredValue66), (int)(recoveredValue173));
                           com.spire.presentation.packages.sprkpb recoveredValue250 = recoveredValue249;
                           com.spire.presentation.packages.sprkpb recoveredValue251 = com.spire.presentation.packages.sprwmb.spr_u201D__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (com.spire.presentation.packages.sprkpb)(recoveredValue250));
                           com.spire.presentation.packages.sprkpb recoveredValue252 = recoveredValue251;
                           com.spire.presentation.packages.sprwmb.spr_u232E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (com.spire.presentation.packages.sprkpb)(recoveredValue252), (int)(recoveredValue172));
                           if (recoveredValue238 == recoveredValue34) {
                              int recoveredValue253 = recoveredValue170 + (-1);
                              int recoveredValue254 = (int)(recoveredValue253);
                              com.spire.presentation.packages.sprkpb recoveredValue255 = (com.spire.presentation.packages.sprkpb)(recoveredValue252);
                              int recoveredValue256 = (int)(recoveredValue172);
                              int recoveredValue257 = (int)(recoveredValue173);
                              int recoveredValue258 = (int)(recoveredValue174);
                              java.security.PublicKey recoveredValue259 = (java.security.PublicKey)(recoveredValue175);
                              javax.security.auth.x500.X500Principal recoveredValue260 = (javax.security.auth.x500.X500Principal)(recoveredValue176);
                              java.security.cert.X509Certificate recoveredValue261 = (java.security.cert.X509Certificate)(recoveredValue177);
                              com.spire.presentation.packages.sprije recoveredValue262 = (com.spire.presentation.packages.sprije)(recoveredValue178);
                              com.spire.presentation.packages.sprtzd recoveredValue263 = (com.spire.presentation.packages.sprtzd)(recoveredValue179);
                              com.spire.presentation.packages.spra recoveredValue264 = (com.spire.presentation.packages.spra)(recoveredValue180);
                              int recoveredValue265 = (int)(recoveredValue181);
                              java.security.cert.X509Certificate recoveredValue266 = (java.security.cert.X509Certificate)(recoveredValue241);
                              int recoveredValue267 = (int)(recoveredValue253);
                              recoveredValue170 = recoveredValue254;
                              recoveredValue171 = recoveredValue255;
                              recoveredValue172 = recoveredValue256;
                              recoveredValue173 = recoveredValue257;
                              recoveredValue174 = recoveredValue258;
                              recoveredValue175 = recoveredValue259;
                              recoveredValue176 = recoveredValue260;
                              recoveredValue177 = recoveredValue261;
                              recoveredValue178 = recoveredValue262;
                              recoveredValue179 = recoveredValue263;
                              recoveredValue180 = recoveredValue264;
                              recoveredValue181 = recoveredValue265;
                              recoveredValue182 = recoveredValue266;
                              recoveredValue183 = recoveredValue267;
                              continue looprecoveredValue184;
                           } else {
                              if (recoveredValue241 == null) {
                                 com.spire.presentation.packages.sprwmb.spr_u222C__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170));
                                 com.spire.presentation.packages.sprkpb recoveredValue268 = com.spire.presentation.packages.sprwmb.spr_u2109__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue252), (int)(recoveredValue174));
                                 com.spire.presentation.packages.sprkpb recoveredValue269 = recoveredValue268;
                                 com.spire.presentation.packages.sprwmb.spr_u2589__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                                 int recoveredValue270 = com.spire.presentation.packages.sprwmb.spr_u25CF__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue172));
                                 int recoveredValue271 = recoveredValue270;
                                 int recoveredValue272 = com.spire.presentation.packages.sprwmb.spr_u2030__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue174));
                                 int recoveredValue273 = recoveredValue272;
                                 int recoveredValue274 = com.spire.presentation.packages.sprwmb.spr_u2046__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue173));
                                 int recoveredValue275 = recoveredValue274;
                                 int recoveredValue276 = com.spire.presentation.packages.sprwmb.spr_u253E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue271));
                                 int recoveredValue277 = recoveredValue276;
                                 int recoveredValue278 = com.spire.presentation.packages.sprwmb.spr_u00A9__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue273));
                                 int recoveredValue279 = recoveredValue278;
                                 int recoveredValue280 = com.spire.presentation.packages.sprwmb.spr_u2505__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue275));
                                 int recoveredValue281 = recoveredValue280;
                                 com.spire.presentation.packages.sprwmb.spr_u2531__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170));
                                 int recoveredValue282 = com.spire.presentation.packages.sprwmb.spr_u2516__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue181));
                                 int recoveredValue283 = recoveredValue282;
                                 int recoveredValue284 = com.spire.presentation.packages.sprwmb.spr_u2504__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue283));
                                 int recoveredValue285 = recoveredValue284;
                                 com.spire.presentation.packages.sprwmb.spr_u252D__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170));
                                 java.util.Set recoveredValue286 = ((java.security.cert.X509Certificate)(recoveredValue241)).getCriticalExtensionOIDs();
                                 java.util.Set recoveredValue287 = recoveredValue286;
                                 java.util.HashSet recoveredValue316;
                                 joinrecoveredValue289: {
                           if (recoveredValue286 == null) {
                                    java.util.HashSet recoveredValue290 = new java.util.HashSet();
                                    java.util.HashSet recoveredValue291 = recoveredValue290;
                                    recoveredValue316 = (java.util.HashSet)(recoveredValue291);
                                    break joinrecoveredValue289;
                                 } else {
                                    java.util.HashSet recoveredValue293 = new java.util.HashSet((java.util.Collection)(recoveredValue287));
                                    java.util.HashSet recoveredValue294 = recoveredValue293;
                                    java.lang.String recoveredValue295 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                                    boolean recoveredValue296 = ((java.util.Set)(recoveredValue294)).remove((java.lang.Object)(recoveredValue295));
                                    java.lang.String recoveredValue297 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                                    boolean recoveredValue298 = ((java.util.Set)(recoveredValue294)).remove((java.lang.Object)(recoveredValue297));
                                    java.lang.String recoveredValue299 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                                    boolean recoveredValue300 = ((java.util.Set)(recoveredValue294)).remove((java.lang.Object)(recoveredValue299));
                                    java.lang.String recoveredValue301 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                                    boolean recoveredValue302 = ((java.util.Set)(recoveredValue294)).remove((java.lang.Object)(recoveredValue301));
                                    java.lang.String recoveredValue303 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                                    boolean recoveredValue304 = ((java.util.Set)(recoveredValue294)).remove((java.lang.Object)(recoveredValue303));
                                    java.lang.String recoveredValue305 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                                    boolean recoveredValue306 = ((java.util.Set)(recoveredValue294)).remove((java.lang.Object)(recoveredValue305));
                                    java.lang.String recoveredValue307 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                                    boolean recoveredValue308 = ((java.util.Set)(recoveredValue294)).remove((java.lang.Object)(recoveredValue307));
                                    java.lang.String recoveredValue309 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                                    boolean recoveredValue310 = ((java.util.Set)(recoveredValue294)).remove((java.lang.Object)(recoveredValue309));
                                    java.lang.String recoveredValue311 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                                    boolean recoveredValue312 = ((java.util.Set)(recoveredValue294)).remove((java.lang.Object)(recoveredValue311));
                                    java.lang.String recoveredValue313 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                                    boolean recoveredValue314 = ((java.util.Set)(recoveredValue294)).remove((java.lang.Object)(recoveredValue313));
                                    recoveredValue316 = (java.util.HashSet)(recoveredValue294);
                                    break joinrecoveredValue289;
                                 }
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_uFE34__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (java.util.Set)(recoveredValue316), (java.util.List)(recoveredValue160));
                                 java.security.cert.X509Certificate recoveredValue317 = recoveredValue241;
                                 javax.security.auth.x500.X500Principal recoveredValue318 = com.spire.presentation.packages.sprmqa.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue241));
                                 javax.security.auth.x500.X500Principal recoveredValue319 = recoveredValue318;
                                 java.security.PublicKey recoveredValue330;
                                 tryExitrecoveredValue320: {
                           try {
                                    java.util.List recoveredValue321 = ((java.security.cert.CertPath)(arg0)).getCertificates();
                                    java.security.PublicKey recoveredValue322 = com.spire.presentation.packages.sprmqa.spr_u25D0__u2019_((java.util.List)(recoveredValue321), (int)(recoveredValue170));
                                    java.security.PublicKey recoveredValue323 = recoveredValue322;
                                    recoveredValue330 = (java.security.PublicKey)(recoveredValue323);
                                    break tryExitrecoveredValue320;
                                 } catch (java.security.cert.CertPathValidatorException recoveredValue325) {
                                    java.security.cert.CertPathValidatorException recoveredValue329 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u000e78&`%/ +;.5`9%+`1/',6`</&`0%r274 )767$|"))))), (java.lang.Throwable)(recoveredValue325), (java.security.cert.CertPath)(arg0), (int)(recoveredValue170));
                                    throw recoveredValue329;
                                 }
                                 }
                                 com.spire.presentation.packages.sprije recoveredValue331 = com.spire.presentation.packages.sprmqa.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue330));
                                 com.spire.presentation.packages.sprije recoveredValue332 = recoveredValue331;
                                 com.spire.presentation.packages.sprtzd recoveredValue333 = ((com.spire.presentation.packages.sprije)(recoveredValue331)).spr_u250F_();
                                 com.spire.presentation.packages.sprtzd recoveredValue334 = recoveredValue333;
                                 com.spire.presentation.packages.spra recoveredValue335 = ((com.spire.presentation.packages.sprije)(recoveredValue331)).spr_u25D1_();
                                 com.spire.presentation.packages.spra recoveredValue336 = recoveredValue335;
                                 int recoveredValue337 = recoveredValue170 + (-1);
                                 int recoveredValue338 = (int)(recoveredValue337);
                                 com.spire.presentation.packages.sprkpb recoveredValue339 = (com.spire.presentation.packages.sprkpb)(recoveredValue269);
                                 int recoveredValue340 = (int)(recoveredValue277);
                                 int recoveredValue341 = (int)(recoveredValue281);
                                 int recoveredValue342 = (int)(recoveredValue279);
                                 java.security.PublicKey recoveredValue343 = (java.security.PublicKey)(recoveredValue330);
                                 javax.security.auth.x500.X500Principal recoveredValue344 = (javax.security.auth.x500.X500Principal)(recoveredValue319);
                                 java.security.cert.X509Certificate recoveredValue345 = (java.security.cert.X509Certificate)(recoveredValue317);
                                 com.spire.presentation.packages.sprije recoveredValue346 = (com.spire.presentation.packages.sprije)(recoveredValue332);
                                 com.spire.presentation.packages.sprtzd recoveredValue347 = (com.spire.presentation.packages.sprtzd)(recoveredValue334);
                                 com.spire.presentation.packages.spra recoveredValue348 = (com.spire.presentation.packages.spra)(recoveredValue336);
                                 int recoveredValue349 = (int)(recoveredValue285);
                                 java.security.cert.X509Certificate recoveredValue350 = (java.security.cert.X509Certificate)(recoveredValue241);
                                 int recoveredValue351 = (int)(recoveredValue337);
                                 recoveredValue170 = recoveredValue338;
                                 recoveredValue171 = recoveredValue339;
                                 recoveredValue172 = recoveredValue340;
                                 recoveredValue173 = recoveredValue341;
                                 recoveredValue174 = recoveredValue342;
                                 recoveredValue175 = recoveredValue343;
                                 recoveredValue176 = recoveredValue344;
                                 recoveredValue177 = recoveredValue345;
                                 recoveredValue178 = recoveredValue346;
                                 recoveredValue179 = recoveredValue347;
                                 recoveredValue180 = recoveredValue348;
                                 recoveredValue181 = recoveredValue349;
                                 recoveredValue182 = recoveredValue350;
                                 recoveredValue183 = recoveredValue351;
                                 continue looprecoveredValue184;
                              } else {
                                 int recoveredValue352 = ((java.security.cert.X509Certificate)(recoveredValue241)).getVersion();
                                 if (!(recoveredValue352 != 1)) {
                                    java.security.cert.CertPathValidatorException recoveredValue356 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("\n].K5W2\u0018m\u0018?].L5^5[=L9K|[=V{L|Z9\u0018)K9\\|Y/\u0018\u001fy|W2]/\u0016"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(recoveredValue170));
                                    throw recoveredValue356;
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_u222C__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170));
                                 com.spire.presentation.packages.sprkpb recoveredValue357 = com.spire.presentation.packages.sprwmb.spr_u2109__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue252), (int)(recoveredValue174));
                                 com.spire.presentation.packages.sprkpb recoveredValue358 = recoveredValue357;
                                 com.spire.presentation.packages.sprwmb.spr_u2589__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                                 int recoveredValue359 = com.spire.presentation.packages.sprwmb.spr_u25CF__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue172));
                                 int recoveredValue360 = recoveredValue359;
                                 int recoveredValue361 = com.spire.presentation.packages.sprwmb.spr_u2030__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue174));
                                 int recoveredValue362 = recoveredValue361;
                                 int recoveredValue363 = com.spire.presentation.packages.sprwmb.spr_u2046__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue173));
                                 int recoveredValue364 = recoveredValue363;
                                 int recoveredValue365 = com.spire.presentation.packages.sprwmb.spr_u253E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue360));
                                 int recoveredValue366 = recoveredValue365;
                                 int recoveredValue367 = com.spire.presentation.packages.sprwmb.spr_u00A9__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue362));
                                 int recoveredValue368 = recoveredValue367;
                                 int recoveredValue369 = com.spire.presentation.packages.sprwmb.spr_u2505__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue364));
                                 int recoveredValue370 = recoveredValue369;
                                 com.spire.presentation.packages.sprwmb.spr_u2531__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170));
                                 int recoveredValue371 = com.spire.presentation.packages.sprwmb.spr_u2516__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue181));
                                 int recoveredValue372 = recoveredValue371;
                                 int recoveredValue373 = com.spire.presentation.packages.sprwmb.spr_u2504__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (int)(recoveredValue372));
                                 int recoveredValue374 = recoveredValue373;
                                 com.spire.presentation.packages.sprwmb.spr_u252D__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170));
                                 java.util.Set recoveredValue375 = ((java.security.cert.X509Certificate)(recoveredValue241)).getCriticalExtensionOIDs();
                                 java.util.Set recoveredValue376 = recoveredValue375;
                                 java.util.HashSet recoveredValue405;
                                 joinrecoveredValue378: {
                           if (recoveredValue375 == null) {
                                    java.util.HashSet recoveredValue379 = new java.util.HashSet();
                                    java.util.HashSet recoveredValue380 = recoveredValue379;
                                    recoveredValue405 = (java.util.HashSet)(recoveredValue380);
                                    break joinrecoveredValue378;
                                 } else {
                                    java.util.HashSet recoveredValue382 = new java.util.HashSet((java.util.Collection)(recoveredValue376));
                                    java.util.HashSet recoveredValue383 = recoveredValue382;
                                    java.lang.String recoveredValue384 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                                    boolean recoveredValue385 = ((java.util.Set)(recoveredValue383)).remove((java.lang.Object)(recoveredValue384));
                                    java.lang.String recoveredValue386 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                                    boolean recoveredValue387 = ((java.util.Set)(recoveredValue383)).remove((java.lang.Object)(recoveredValue386));
                                    java.lang.String recoveredValue388 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                                    boolean recoveredValue389 = ((java.util.Set)(recoveredValue383)).remove((java.lang.Object)(recoveredValue388));
                                    java.lang.String recoveredValue390 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                                    boolean recoveredValue391 = ((java.util.Set)(recoveredValue383)).remove((java.lang.Object)(recoveredValue390));
                                    java.lang.String recoveredValue392 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                                    boolean recoveredValue393 = ((java.util.Set)(recoveredValue383)).remove((java.lang.Object)(recoveredValue392));
                                    java.lang.String recoveredValue394 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                                    boolean recoveredValue395 = ((java.util.Set)(recoveredValue383)).remove((java.lang.Object)(recoveredValue394));
                                    java.lang.String recoveredValue396 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                                    boolean recoveredValue397 = ((java.util.Set)(recoveredValue383)).remove((java.lang.Object)(recoveredValue396));
                                    java.lang.String recoveredValue398 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                                    boolean recoveredValue399 = ((java.util.Set)(recoveredValue383)).remove((java.lang.Object)(recoveredValue398));
                                    java.lang.String recoveredValue400 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                                    boolean recoveredValue401 = ((java.util.Set)(recoveredValue383)).remove((java.lang.Object)(recoveredValue400));
                                    java.lang.String recoveredValue402 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                                    boolean recoveredValue403 = ((java.util.Set)(recoveredValue383)).remove((java.lang.Object)(recoveredValue402));
                                    recoveredValue405 = (java.util.HashSet)(recoveredValue383);
                                    break joinrecoveredValue378;
                                 }
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_uFE34__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue170), (java.util.Set)(recoveredValue405), (java.util.List)(recoveredValue160));
                                 java.security.cert.X509Certificate recoveredValue406 = recoveredValue241;
                                 javax.security.auth.x500.X500Principal recoveredValue407 = com.spire.presentation.packages.sprmqa.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue241));
                                 javax.security.auth.x500.X500Principal recoveredValue408 = recoveredValue407;
                                 java.security.PublicKey recoveredValue419;
                                 tryExitrecoveredValue409: {
                           try {
                                    java.util.List recoveredValue410 = ((java.security.cert.CertPath)(arg0)).getCertificates();
                                    java.security.PublicKey recoveredValue411 = com.spire.presentation.packages.sprmqa.spr_u25D0__u2019_((java.util.List)(recoveredValue410), (int)(recoveredValue170));
                                    java.security.PublicKey recoveredValue412 = recoveredValue411;
                                    recoveredValue419 = (java.security.PublicKey)(recoveredValue412);
                                    break tryExitrecoveredValue409;
                                 } catch (java.security.cert.CertPathValidatorException recoveredValue414) {
                                    java.security.cert.CertPathValidatorException recoveredValue418 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u000e78&`%/ +;.5`9%+`1/',6`</&`0%r274 )767$|"))))), (java.lang.Throwable)(recoveredValue414), (java.security.cert.CertPath)(arg0), (int)(recoveredValue170));
                                    throw recoveredValue418;
                                 }
                                 }
                                 com.spire.presentation.packages.sprije recoveredValue420 = com.spire.presentation.packages.sprmqa.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue419));
                                 com.spire.presentation.packages.sprije recoveredValue421 = recoveredValue420;
                                 com.spire.presentation.packages.sprtzd recoveredValue422 = ((com.spire.presentation.packages.sprije)(recoveredValue420)).spr_u250F_();
                                 com.spire.presentation.packages.sprtzd recoveredValue423 = recoveredValue422;
                                 com.spire.presentation.packages.spra recoveredValue424 = ((com.spire.presentation.packages.sprije)(recoveredValue420)).spr_u25D1_();
                                 com.spire.presentation.packages.spra recoveredValue425 = recoveredValue424;
                                 int recoveredValue426 = recoveredValue170 + (-1);
                                 int recoveredValue427 = (int)(recoveredValue426);
                                 com.spire.presentation.packages.sprkpb recoveredValue428 = (com.spire.presentation.packages.sprkpb)(recoveredValue358);
                                 int recoveredValue429 = (int)(recoveredValue366);
                                 int recoveredValue430 = (int)(recoveredValue370);
                                 int recoveredValue431 = (int)(recoveredValue368);
                                 java.security.PublicKey recoveredValue432 = (java.security.PublicKey)(recoveredValue419);
                                 javax.security.auth.x500.X500Principal recoveredValue433 = (javax.security.auth.x500.X500Principal)(recoveredValue408);
                                 java.security.cert.X509Certificate recoveredValue434 = (java.security.cert.X509Certificate)(recoveredValue406);
                                 com.spire.presentation.packages.sprije recoveredValue435 = (com.spire.presentation.packages.sprije)(recoveredValue421);
                                 com.spire.presentation.packages.sprtzd recoveredValue436 = (com.spire.presentation.packages.sprtzd)(recoveredValue423);
                                 com.spire.presentation.packages.spra recoveredValue437 = (com.spire.presentation.packages.spra)(recoveredValue425);
                                 int recoveredValue438 = (int)(recoveredValue374);
                                 java.security.cert.X509Certificate recoveredValue439 = (java.security.cert.X509Certificate)(recoveredValue241);
                                 int recoveredValue440 = (int)(recoveredValue426);
                                 recoveredValue170 = recoveredValue427;
                                 recoveredValue171 = recoveredValue428;
                                 recoveredValue172 = recoveredValue429;
                                 recoveredValue173 = recoveredValue430;
                                 recoveredValue174 = recoveredValue431;
                                 recoveredValue175 = recoveredValue432;
                                 recoveredValue176 = recoveredValue433;
                                 recoveredValue177 = recoveredValue434;
                                 recoveredValue178 = recoveredValue435;
                                 recoveredValue179 = recoveredValue436;
                                 recoveredValue180 = recoveredValue437;
                                 recoveredValue181 = recoveredValue438;
                                 recoveredValue182 = recoveredValue439;
                                 recoveredValue183 = recoveredValue440;
                                 continue looprecoveredValue184;
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue441 = ((java.util.Iterator)(recoveredValue162)).next();
                     java.security.cert.PKIXCertPathChecker recoveredValue442 = (java.security.cert.PKIXCertPathChecker)((java.lang.Object)(recoveredValue441));
                     ((java.security.cert.PKIXCertPathChecker)(recoveredValue442)).init((boolean)(((0 & 1) != 0)));
                     java.util.Iterator recoveredValue443 = (java.util.Iterator)(recoveredValue162);
                     recoveredValue163 = recoveredValue443;
                     continue looprecoveredValue164;
                  }
               }
            } else {
               com.spire.presentation.packages.sprb recoveredValue444 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).spr_u2515__u201D_();
               java.lang.Object recoveredValue445 = ((java.util.List)(recoveredValue32)).get((int)(0));
               java.security.cert.X509Certificate recoveredValue446 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue445));
               boolean recoveredValue447 = ((com.spire.presentation.packages.sprb)(recoveredValue444)).spr_u2021_((java.lang.Object)(recoveredValue446));
               if (!((recoveredValue447 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprgmb recoveredValue451 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u0014325%&`1% 4;&;#347`;.r#72&)4)1!&)=.r034:`6/73r.=4r-341(r4325%&\u0003=.!4 !;.&3|"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(0));
                  throw recoveredValue451;
               }
               java.util.List recoveredValue452 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).getCertPathCheckers();
               java.util.List recoveredValue453 = recoveredValue452;
               java.util.Iterator recoveredValue454 = ((java.util.List)(recoveredValue452)).iterator();
               java.util.Iterator recoveredValue455 = recoveredValue454;
               java.util.Iterator recoveredValue456 = (java.util.Iterator)(recoveredValue454);
               looprecoveredValue457: while (true) {
                  boolean recoveredValue458 = ((java.util.Iterator)(recoveredValue456)).hasNext();
                  if ((recoveredValue458 ? 1 : 0) == 0) {
                     java.lang.Object recoveredValue459 = null;
                     int recoveredValue460 = ((java.util.List)(recoveredValue32)).size();
                     int recoveredValue461 = (recoveredValue460 - 1);
                     int recoveredValue462 = recoveredValue461;
                     int recoveredValue463 = (int)(recoveredValue462);
                     com.spire.presentation.packages.sprkpb recoveredValue464 = (com.spire.presentation.packages.sprkpb)(recoveredValue84);
                     int recoveredValue465 = (int)(recoveredValue100);
                     int recoveredValue466 = (int)(recoveredValue108);
                     int recoveredValue467 = (int)(recoveredValue116);
                     java.security.PublicKey recoveredValue468 = (java.security.PublicKey)(recoveredValue140);
                     javax.security.auth.x500.X500Principal recoveredValue469 = (javax.security.auth.x500.X500Principal)(recoveredValue141);
                     java.security.cert.X509Certificate recoveredValue470 = (java.security.cert.X509Certificate)(recoveredValue118);
                     com.spire.presentation.packages.sprije recoveredValue471 = (com.spire.presentation.packages.sprije)(recoveredValue152);
                     com.spire.presentation.packages.sprtzd recoveredValue472 = (com.spire.presentation.packages.sprtzd)(recoveredValue154);
                     com.spire.presentation.packages.spra recoveredValue473 = (com.spire.presentation.packages.spra)(recoveredValue156);
                     int recoveredValue474 = (int)(recoveredValue157);
                     java.security.cert.X509Certificate recoveredValue475 = (java.security.cert.X509Certificate)((java.security.cert.X509Certificate)(recoveredValue459));
                     int recoveredValue476 = (int)(recoveredValue461);
                     looprecoveredValue477: while (true) {
                        if (recoveredValue476 < 0) {
                           int recoveredValue478 = com.spire.presentation.packages.sprwmb.spr_u21AE__u2031_((int)(recoveredValue465), (java.security.cert.X509Certificate)(recoveredValue475));
                           int recoveredValue479 = recoveredValue478;
                           int recoveredValue480 = (recoveredValue463 + 1);
                           int recoveredValue481 = com.spire.presentation.packages.sprwmb.spr_u224B__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue480), (int)(recoveredValue479));
                           int recoveredValue482 = recoveredValue481;
                           java.util.Set recoveredValue483 = ((java.security.cert.X509Certificate)(recoveredValue475)).getCriticalExtensionOIDs();
                           java.util.Set recoveredValue484 = recoveredValue483;
                           java.util.HashSet recoveredValue515;
                           joinrecoveredValue486: {
                     if (recoveredValue483 == null) {
                              java.util.HashSet recoveredValue487 = new java.util.HashSet();
                              java.util.HashSet recoveredValue488 = recoveredValue487;
                              recoveredValue515 = (java.util.HashSet)(recoveredValue488);
                              break joinrecoveredValue486;
                           } else {
                              java.util.HashSet recoveredValue490 = new java.util.HashSet((java.util.Collection)(recoveredValue484));
                              java.util.HashSet recoveredValue491 = recoveredValue490;
                              java.lang.String recoveredValue492 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                              boolean recoveredValue493 = ((java.util.Set)(recoveredValue491)).remove((java.lang.Object)(recoveredValue492));
                              java.lang.String recoveredValue494 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                              boolean recoveredValue495 = ((java.util.Set)(recoveredValue491)).remove((java.lang.Object)(recoveredValue494));
                              java.lang.String recoveredValue496 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                              boolean recoveredValue497 = ((java.util.Set)(recoveredValue491)).remove((java.lang.Object)(recoveredValue496));
                              java.lang.String recoveredValue498 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                              boolean recoveredValue499 = ((java.util.Set)(recoveredValue491)).remove((java.lang.Object)(recoveredValue498));
                              java.lang.String recoveredValue500 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                              boolean recoveredValue501 = ((java.util.Set)(recoveredValue491)).remove((java.lang.Object)(recoveredValue500));
                              java.lang.String recoveredValue502 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                              boolean recoveredValue503 = ((java.util.Set)(recoveredValue491)).remove((java.lang.Object)(recoveredValue502));
                              java.lang.String recoveredValue504 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                              boolean recoveredValue505 = ((java.util.Set)(recoveredValue491)).remove((java.lang.Object)(recoveredValue504));
                              java.lang.String recoveredValue506 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                              boolean recoveredValue507 = ((java.util.Set)(recoveredValue491)).remove((java.lang.Object)(recoveredValue506));
                              java.lang.String recoveredValue508 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                              boolean recoveredValue509 = ((java.util.Set)(recoveredValue491)).remove((java.lang.Object)(recoveredValue508));
                              java.lang.String recoveredValue510 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                              boolean recoveredValue511 = ((java.util.Set)(recoveredValue491)).remove((java.lang.Object)(recoveredValue510));
                              java.lang.String recoveredValue512 = com.spire.presentation.packages.sprwmb.spr_u00B6_;
                              boolean recoveredValue513 = ((java.util.Set)(recoveredValue491)).remove((java.lang.Object)(recoveredValue512));
                              recoveredValue515 = (java.util.HashSet)(recoveredValue491);
                              break joinrecoveredValue486;
                           }
                           }
                           int recoveredValue516 = (recoveredValue463 + 1);
                           com.spire.presentation.packages.sprwmb.spr_u2512__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue516), (java.util.List)(recoveredValue453), (java.util.Set)(recoveredValue515));
                           int recoveredValue517 = (recoveredValue463 + 1);
                           com.spire.presentation.packages.sprkpb recoveredValue518 = com.spire.presentation.packages.sprwmb.spr_u2242__u2030_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprlsa)(recoveredValue24), (java.util.Set)(recoveredValue41), (int)(recoveredValue517), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue464), (java.util.Set)(recoveredValue92));
                           com.spire.presentation.packages.sprkpb recoveredValue519 = recoveredValue518;
                           if (recoveredValue482 > 0) {
                              java.security.cert.PKIXCertPathValidatorResult recoveredValue522 = new java.security.cert.PKIXCertPathValidatorResult((java.security.cert.TrustAnchor)(recoveredValue58), (java.security.cert.PolicyNode)(recoveredValue519), (java.security.PublicKey)((((java.security.cert.X509Certificate)(recoveredValue475)).getPublicKey())));
                              return (java.security.cert.CertPathValidatorResult)(recoveredValue522);
                           } else {
                              if (!(recoveredValue519 == null)) {
                                 java.security.cert.PKIXCertPathValidatorResult recoveredValue525 = new java.security.cert.PKIXCertPathValidatorResult((java.security.cert.TrustAnchor)(recoveredValue58), (java.security.cert.PolicyNode)(recoveredValue519), (java.security.PublicKey)((((java.security.cert.X509Certificate)(recoveredValue475)).getPublicKey())));
                                 return (java.security.cert.CertPathValidatorResult)(recoveredValue525);
                              }
                              java.security.cert.CertPathValidatorException recoveredValue529 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("h=L4\u0018,J3[9K/Q2_|^=Q0]8\u00183V|H3T5[%\u0016"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(recoveredValue463));
                              throw recoveredValue529;
                           }
                        } else {
                           int recoveredValue530 = (recoveredValue34 - recoveredValue463);
                           int recoveredValue531 = recoveredValue530;
                           java.lang.Object recoveredValue532 = ((java.util.List)(recoveredValue32)).get((int)(recoveredValue463));
                           java.security.cert.X509Certificate recoveredValue533 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue532));
                           java.security.cert.X509Certificate recoveredValue534 = recoveredValue533;
                           int recoveredValue535 = ((java.util.List)(recoveredValue32)).size();
                           int recoveredValue536 = (recoveredValue535 - 1);
                           int recoveredValue540;
                           joinrecoveredValue537: {
                     if (recoveredValue463 != recoveredValue536) {
                              recoveredValue540 = (int)(0);
                              break joinrecoveredValue537;
                           } else {
                              recoveredValue540 = (int)(1);
                              break joinrecoveredValue537;
                           }
                           }
                           int recoveredValue541 = recoveredValue540;
                           com.spire.presentation.packages.sprwmb.spr_u233C__u2030_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprlsa)(recoveredValue24), (int)(recoveredValue463), (java.security.PublicKey)(recoveredValue468), (boolean)(((recoveredValue541 & 1) != 0)), (javax.security.auth.x500.X500Principal)(recoveredValue469), (java.security.cert.X509Certificate)(recoveredValue470));
                           com.spire.presentation.packages.sprwmb.spr_u233A__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                           com.spire.presentation.packages.sprkpb recoveredValue542 = com.spire.presentation.packages.sprwmb.spr_u2440__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (java.util.Set)(recoveredValue92), (com.spire.presentation.packages.sprkpb)(recoveredValue464), (java.util.List[])(recoveredValue66), (int)(recoveredValue466));
                           com.spire.presentation.packages.sprkpb recoveredValue543 = recoveredValue542;
                           com.spire.presentation.packages.sprkpb recoveredValue544 = com.spire.presentation.packages.sprwmb.spr_u201D__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (com.spire.presentation.packages.sprkpb)(recoveredValue543));
                           com.spire.presentation.packages.sprkpb recoveredValue545 = recoveredValue544;
                           com.spire.presentation.packages.sprwmb.spr_u232E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (com.spire.presentation.packages.sprkpb)(recoveredValue545), (int)(recoveredValue465));
                           if (recoveredValue531 == recoveredValue34) {
                              int recoveredValue546 = recoveredValue463 + (-1);
                              int recoveredValue547 = (int)(recoveredValue546);
                              com.spire.presentation.packages.sprkpb recoveredValue548 = (com.spire.presentation.packages.sprkpb)(recoveredValue545);
                              int recoveredValue549 = (int)(recoveredValue465);
                              int recoveredValue550 = (int)(recoveredValue466);
                              int recoveredValue551 = (int)(recoveredValue467);
                              java.security.PublicKey recoveredValue552 = (java.security.PublicKey)(recoveredValue468);
                              javax.security.auth.x500.X500Principal recoveredValue553 = (javax.security.auth.x500.X500Principal)(recoveredValue469);
                              java.security.cert.X509Certificate recoveredValue554 = (java.security.cert.X509Certificate)(recoveredValue470);
                              com.spire.presentation.packages.sprije recoveredValue555 = (com.spire.presentation.packages.sprije)(recoveredValue471);
                              com.spire.presentation.packages.sprtzd recoveredValue556 = (com.spire.presentation.packages.sprtzd)(recoveredValue472);
                              com.spire.presentation.packages.spra recoveredValue557 = (com.spire.presentation.packages.spra)(recoveredValue473);
                              int recoveredValue558 = (int)(recoveredValue474);
                              java.security.cert.X509Certificate recoveredValue559 = (java.security.cert.X509Certificate)(recoveredValue534);
                              int recoveredValue560 = (int)(recoveredValue546);
                              recoveredValue463 = recoveredValue547;
                              recoveredValue464 = recoveredValue548;
                              recoveredValue465 = recoveredValue549;
                              recoveredValue466 = recoveredValue550;
                              recoveredValue467 = recoveredValue551;
                              recoveredValue468 = recoveredValue552;
                              recoveredValue469 = recoveredValue553;
                              recoveredValue470 = recoveredValue554;
                              recoveredValue471 = recoveredValue555;
                              recoveredValue472 = recoveredValue556;
                              recoveredValue473 = recoveredValue557;
                              recoveredValue474 = recoveredValue558;
                              recoveredValue475 = recoveredValue559;
                              recoveredValue476 = recoveredValue560;
                              continue looprecoveredValue477;
                           } else {
                              if (recoveredValue534 == null) {
                                 com.spire.presentation.packages.sprwmb.spr_u222C__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463));
                                 com.spire.presentation.packages.sprkpb recoveredValue561 = com.spire.presentation.packages.sprwmb.spr_u2109__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue545), (int)(recoveredValue467));
                                 com.spire.presentation.packages.sprkpb recoveredValue562 = recoveredValue561;
                                 com.spire.presentation.packages.sprwmb.spr_u2589__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                                 int recoveredValue563 = com.spire.presentation.packages.sprwmb.spr_u25CF__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue465));
                                 int recoveredValue564 = recoveredValue563;
                                 int recoveredValue565 = com.spire.presentation.packages.sprwmb.spr_u2030__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue467));
                                 int recoveredValue566 = recoveredValue565;
                                 int recoveredValue567 = com.spire.presentation.packages.sprwmb.spr_u2046__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue466));
                                 int recoveredValue568 = recoveredValue567;
                                 int recoveredValue569 = com.spire.presentation.packages.sprwmb.spr_u253E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue564));
                                 int recoveredValue570 = recoveredValue569;
                                 int recoveredValue571 = com.spire.presentation.packages.sprwmb.spr_u00A9__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue566));
                                 int recoveredValue572 = recoveredValue571;
                                 int recoveredValue573 = com.spire.presentation.packages.sprwmb.spr_u2505__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue568));
                                 int recoveredValue574 = recoveredValue573;
                                 com.spire.presentation.packages.sprwmb.spr_u2531__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463));
                                 int recoveredValue575 = com.spire.presentation.packages.sprwmb.spr_u2516__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue474));
                                 int recoveredValue576 = recoveredValue575;
                                 int recoveredValue577 = com.spire.presentation.packages.sprwmb.spr_u2504__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue576));
                                 int recoveredValue578 = recoveredValue577;
                                 com.spire.presentation.packages.sprwmb.spr_u252D__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463));
                                 java.util.Set recoveredValue579 = ((java.security.cert.X509Certificate)(recoveredValue534)).getCriticalExtensionOIDs();
                                 java.util.Set recoveredValue580 = recoveredValue579;
                                 java.util.HashSet recoveredValue609;
                                 joinrecoveredValue582: {
                           if (recoveredValue579 == null) {
                                    java.util.HashSet recoveredValue583 = new java.util.HashSet();
                                    java.util.HashSet recoveredValue584 = recoveredValue583;
                                    recoveredValue609 = (java.util.HashSet)(recoveredValue584);
                                    break joinrecoveredValue582;
                                 } else {
                                    java.util.HashSet recoveredValue586 = new java.util.HashSet((java.util.Collection)(recoveredValue580));
                                    java.util.HashSet recoveredValue587 = recoveredValue586;
                                    java.lang.String recoveredValue588 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                                    boolean recoveredValue589 = ((java.util.Set)(recoveredValue587)).remove((java.lang.Object)(recoveredValue588));
                                    java.lang.String recoveredValue590 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                                    boolean recoveredValue591 = ((java.util.Set)(recoveredValue587)).remove((java.lang.Object)(recoveredValue590));
                                    java.lang.String recoveredValue592 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                                    boolean recoveredValue593 = ((java.util.Set)(recoveredValue587)).remove((java.lang.Object)(recoveredValue592));
                                    java.lang.String recoveredValue594 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                                    boolean recoveredValue595 = ((java.util.Set)(recoveredValue587)).remove((java.lang.Object)(recoveredValue594));
                                    java.lang.String recoveredValue596 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                                    boolean recoveredValue597 = ((java.util.Set)(recoveredValue587)).remove((java.lang.Object)(recoveredValue596));
                                    java.lang.String recoveredValue598 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                                    boolean recoveredValue599 = ((java.util.Set)(recoveredValue587)).remove((java.lang.Object)(recoveredValue598));
                                    java.lang.String recoveredValue600 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                                    boolean recoveredValue601 = ((java.util.Set)(recoveredValue587)).remove((java.lang.Object)(recoveredValue600));
                                    java.lang.String recoveredValue602 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                                    boolean recoveredValue603 = ((java.util.Set)(recoveredValue587)).remove((java.lang.Object)(recoveredValue602));
                                    java.lang.String recoveredValue604 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                                    boolean recoveredValue605 = ((java.util.Set)(recoveredValue587)).remove((java.lang.Object)(recoveredValue604));
                                    java.lang.String recoveredValue606 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                                    boolean recoveredValue607 = ((java.util.Set)(recoveredValue587)).remove((java.lang.Object)(recoveredValue606));
                                    recoveredValue609 = (java.util.HashSet)(recoveredValue587);
                                    break joinrecoveredValue582;
                                 }
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_uFE34__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (java.util.Set)(recoveredValue609), (java.util.List)(recoveredValue453));
                                 java.security.cert.X509Certificate recoveredValue610 = recoveredValue534;
                                 javax.security.auth.x500.X500Principal recoveredValue611 = com.spire.presentation.packages.sprmqa.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue534));
                                 javax.security.auth.x500.X500Principal recoveredValue612 = recoveredValue611;
                                 java.security.PublicKey recoveredValue623;
                                 tryExitrecoveredValue613: {
                           try {
                                    java.util.List recoveredValue614 = ((java.security.cert.CertPath)(arg0)).getCertificates();
                                    java.security.PublicKey recoveredValue615 = com.spire.presentation.packages.sprmqa.spr_u25D0__u2019_((java.util.List)(recoveredValue614), (int)(recoveredValue463));
                                    java.security.PublicKey recoveredValue616 = recoveredValue615;
                                    recoveredValue623 = (java.security.PublicKey)(recoveredValue616);
                                    break tryExitrecoveredValue613;
                                 } catch (java.security.cert.CertPathValidatorException recoveredValue618) {
                                    java.security.cert.CertPathValidatorException recoveredValue622 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u000e78&`%/ +;.5`9%+`1/',6`</&`0%r274 )767$|"))))), (java.lang.Throwable)(recoveredValue618), (java.security.cert.CertPath)(arg0), (int)(recoveredValue463));
                                    throw recoveredValue622;
                                 }
                                 }
                                 com.spire.presentation.packages.sprije recoveredValue624 = com.spire.presentation.packages.sprmqa.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue623));
                                 com.spire.presentation.packages.sprije recoveredValue625 = recoveredValue624;
                                 com.spire.presentation.packages.sprtzd recoveredValue626 = ((com.spire.presentation.packages.sprije)(recoveredValue624)).spr_u250F_();
                                 com.spire.presentation.packages.sprtzd recoveredValue627 = recoveredValue626;
                                 com.spire.presentation.packages.spra recoveredValue628 = ((com.spire.presentation.packages.sprije)(recoveredValue624)).spr_u25D1_();
                                 com.spire.presentation.packages.spra recoveredValue629 = recoveredValue628;
                                 int recoveredValue630 = recoveredValue463 + (-1);
                                 int recoveredValue631 = (int)(recoveredValue630);
                                 com.spire.presentation.packages.sprkpb recoveredValue632 = (com.spire.presentation.packages.sprkpb)(recoveredValue562);
                                 int recoveredValue633 = (int)(recoveredValue570);
                                 int recoveredValue634 = (int)(recoveredValue574);
                                 int recoveredValue635 = (int)(recoveredValue572);
                                 java.security.PublicKey recoveredValue636 = (java.security.PublicKey)(recoveredValue623);
                                 javax.security.auth.x500.X500Principal recoveredValue637 = (javax.security.auth.x500.X500Principal)(recoveredValue612);
                                 java.security.cert.X509Certificate recoveredValue638 = (java.security.cert.X509Certificate)(recoveredValue610);
                                 com.spire.presentation.packages.sprije recoveredValue639 = (com.spire.presentation.packages.sprije)(recoveredValue625);
                                 com.spire.presentation.packages.sprtzd recoveredValue640 = (com.spire.presentation.packages.sprtzd)(recoveredValue627);
                                 com.spire.presentation.packages.spra recoveredValue641 = (com.spire.presentation.packages.spra)(recoveredValue629);
                                 int recoveredValue642 = (int)(recoveredValue578);
                                 java.security.cert.X509Certificate recoveredValue643 = (java.security.cert.X509Certificate)(recoveredValue534);
                                 int recoveredValue644 = (int)(recoveredValue630);
                                 recoveredValue463 = recoveredValue631;
                                 recoveredValue464 = recoveredValue632;
                                 recoveredValue465 = recoveredValue633;
                                 recoveredValue466 = recoveredValue634;
                                 recoveredValue467 = recoveredValue635;
                                 recoveredValue468 = recoveredValue636;
                                 recoveredValue469 = recoveredValue637;
                                 recoveredValue470 = recoveredValue638;
                                 recoveredValue471 = recoveredValue639;
                                 recoveredValue472 = recoveredValue640;
                                 recoveredValue473 = recoveredValue641;
                                 recoveredValue474 = recoveredValue642;
                                 recoveredValue475 = recoveredValue643;
                                 recoveredValue476 = recoveredValue644;
                                 continue looprecoveredValue477;
                              } else {
                                 int recoveredValue645 = ((java.security.cert.X509Certificate)(recoveredValue534)).getVersion();
                                 if (!(recoveredValue645 != 1)) {
                                    java.security.cert.CertPathValidatorException recoveredValue649 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("\n].K5W2\u0018m\u0018?].L5^5[=L9K|[=V{L|Z9\u0018)K9\\|Y/\u0018\u001fy|W2]/\u0016"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(recoveredValue463));
                                    throw recoveredValue649;
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_u222C__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463));
                                 com.spire.presentation.packages.sprkpb recoveredValue650 = com.spire.presentation.packages.sprwmb.spr_u2109__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue545), (int)(recoveredValue467));
                                 com.spire.presentation.packages.sprkpb recoveredValue651 = recoveredValue650;
                                 com.spire.presentation.packages.sprwmb.spr_u2589__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                                 int recoveredValue652 = com.spire.presentation.packages.sprwmb.spr_u25CF__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue465));
                                 int recoveredValue653 = recoveredValue652;
                                 int recoveredValue654 = com.spire.presentation.packages.sprwmb.spr_u2030__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue467));
                                 int recoveredValue655 = recoveredValue654;
                                 int recoveredValue656 = com.spire.presentation.packages.sprwmb.spr_u2046__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue466));
                                 int recoveredValue657 = recoveredValue656;
                                 int recoveredValue658 = com.spire.presentation.packages.sprwmb.spr_u253E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue653));
                                 int recoveredValue659 = recoveredValue658;
                                 int recoveredValue660 = com.spire.presentation.packages.sprwmb.spr_u00A9__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue655));
                                 int recoveredValue661 = recoveredValue660;
                                 int recoveredValue662 = com.spire.presentation.packages.sprwmb.spr_u2505__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue657));
                                 int recoveredValue663 = recoveredValue662;
                                 com.spire.presentation.packages.sprwmb.spr_u2531__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463));
                                 int recoveredValue664 = com.spire.presentation.packages.sprwmb.spr_u2516__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue474));
                                 int recoveredValue665 = recoveredValue664;
                                 int recoveredValue666 = com.spire.presentation.packages.sprwmb.spr_u2504__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (int)(recoveredValue665));
                                 int recoveredValue667 = recoveredValue666;
                                 com.spire.presentation.packages.sprwmb.spr_u252D__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463));
                                 java.util.Set recoveredValue668 = ((java.security.cert.X509Certificate)(recoveredValue534)).getCriticalExtensionOIDs();
                                 java.util.Set recoveredValue669 = recoveredValue668;
                                 java.util.HashSet recoveredValue698;
                                 joinrecoveredValue671: {
                           if (recoveredValue668 == null) {
                                    java.util.HashSet recoveredValue672 = new java.util.HashSet();
                                    java.util.HashSet recoveredValue673 = recoveredValue672;
                                    recoveredValue698 = (java.util.HashSet)(recoveredValue673);
                                    break joinrecoveredValue671;
                                 } else {
                                    java.util.HashSet recoveredValue675 = new java.util.HashSet((java.util.Collection)(recoveredValue669));
                                    java.util.HashSet recoveredValue676 = recoveredValue675;
                                    java.lang.String recoveredValue677 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                                    boolean recoveredValue678 = ((java.util.Set)(recoveredValue676)).remove((java.lang.Object)(recoveredValue677));
                                    java.lang.String recoveredValue679 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                                    boolean recoveredValue680 = ((java.util.Set)(recoveredValue676)).remove((java.lang.Object)(recoveredValue679));
                                    java.lang.String recoveredValue681 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                                    boolean recoveredValue682 = ((java.util.Set)(recoveredValue676)).remove((java.lang.Object)(recoveredValue681));
                                    java.lang.String recoveredValue683 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                                    boolean recoveredValue684 = ((java.util.Set)(recoveredValue676)).remove((java.lang.Object)(recoveredValue683));
                                    java.lang.String recoveredValue685 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                                    boolean recoveredValue686 = ((java.util.Set)(recoveredValue676)).remove((java.lang.Object)(recoveredValue685));
                                    java.lang.String recoveredValue687 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                                    boolean recoveredValue688 = ((java.util.Set)(recoveredValue676)).remove((java.lang.Object)(recoveredValue687));
                                    java.lang.String recoveredValue689 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                                    boolean recoveredValue690 = ((java.util.Set)(recoveredValue676)).remove((java.lang.Object)(recoveredValue689));
                                    java.lang.String recoveredValue691 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                                    boolean recoveredValue692 = ((java.util.Set)(recoveredValue676)).remove((java.lang.Object)(recoveredValue691));
                                    java.lang.String recoveredValue693 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                                    boolean recoveredValue694 = ((java.util.Set)(recoveredValue676)).remove((java.lang.Object)(recoveredValue693));
                                    java.lang.String recoveredValue695 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                                    boolean recoveredValue696 = ((java.util.Set)(recoveredValue676)).remove((java.lang.Object)(recoveredValue695));
                                    recoveredValue698 = (java.util.HashSet)(recoveredValue676);
                                    break joinrecoveredValue671;
                                 }
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_uFE34__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue463), (java.util.Set)(recoveredValue698), (java.util.List)(recoveredValue453));
                                 java.security.cert.X509Certificate recoveredValue699 = recoveredValue534;
                                 javax.security.auth.x500.X500Principal recoveredValue700 = com.spire.presentation.packages.sprmqa.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue534));
                                 javax.security.auth.x500.X500Principal recoveredValue701 = recoveredValue700;
                                 java.security.PublicKey recoveredValue712;
                                 tryExitrecoveredValue702: {
                           try {
                                    java.util.List recoveredValue703 = ((java.security.cert.CertPath)(arg0)).getCertificates();
                                    java.security.PublicKey recoveredValue704 = com.spire.presentation.packages.sprmqa.spr_u25D0__u2019_((java.util.List)(recoveredValue703), (int)(recoveredValue463));
                                    java.security.PublicKey recoveredValue705 = recoveredValue704;
                                    recoveredValue712 = (java.security.PublicKey)(recoveredValue705);
                                    break tryExitrecoveredValue702;
                                 } catch (java.security.cert.CertPathValidatorException recoveredValue707) {
                                    java.security.cert.CertPathValidatorException recoveredValue711 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u000e78&`%/ +;.5`9%+`1/',6`</&`0%r274 )767$|"))))), (java.lang.Throwable)(recoveredValue707), (java.security.cert.CertPath)(arg0), (int)(recoveredValue463));
                                    throw recoveredValue711;
                                 }
                                 }
                                 com.spire.presentation.packages.sprije recoveredValue713 = com.spire.presentation.packages.sprmqa.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue712));
                                 com.spire.presentation.packages.sprije recoveredValue714 = recoveredValue713;
                                 com.spire.presentation.packages.sprtzd recoveredValue715 = ((com.spire.presentation.packages.sprije)(recoveredValue713)).spr_u250F_();
                                 com.spire.presentation.packages.sprtzd recoveredValue716 = recoveredValue715;
                                 com.spire.presentation.packages.spra recoveredValue717 = ((com.spire.presentation.packages.sprije)(recoveredValue713)).spr_u25D1_();
                                 com.spire.presentation.packages.spra recoveredValue718 = recoveredValue717;
                                 int recoveredValue719 = recoveredValue463 + (-1);
                                 int recoveredValue720 = (int)(recoveredValue719);
                                 com.spire.presentation.packages.sprkpb recoveredValue721 = (com.spire.presentation.packages.sprkpb)(recoveredValue651);
                                 int recoveredValue722 = (int)(recoveredValue659);
                                 int recoveredValue723 = (int)(recoveredValue663);
                                 int recoveredValue724 = (int)(recoveredValue661);
                                 java.security.PublicKey recoveredValue725 = (java.security.PublicKey)(recoveredValue712);
                                 javax.security.auth.x500.X500Principal recoveredValue726 = (javax.security.auth.x500.X500Principal)(recoveredValue701);
                                 java.security.cert.X509Certificate recoveredValue727 = (java.security.cert.X509Certificate)(recoveredValue699);
                                 com.spire.presentation.packages.sprije recoveredValue728 = (com.spire.presentation.packages.sprije)(recoveredValue714);
                                 com.spire.presentation.packages.sprtzd recoveredValue729 = (com.spire.presentation.packages.sprtzd)(recoveredValue716);
                                 com.spire.presentation.packages.spra recoveredValue730 = (com.spire.presentation.packages.spra)(recoveredValue718);
                                 int recoveredValue731 = (int)(recoveredValue667);
                                 java.security.cert.X509Certificate recoveredValue732 = (java.security.cert.X509Certificate)(recoveredValue534);
                                 int recoveredValue733 = (int)(recoveredValue719);
                                 recoveredValue463 = recoveredValue720;
                                 recoveredValue464 = recoveredValue721;
                                 recoveredValue465 = recoveredValue722;
                                 recoveredValue466 = recoveredValue723;
                                 recoveredValue467 = recoveredValue724;
                                 recoveredValue468 = recoveredValue725;
                                 recoveredValue469 = recoveredValue726;
                                 recoveredValue470 = recoveredValue727;
                                 recoveredValue471 = recoveredValue728;
                                 recoveredValue472 = recoveredValue729;
                                 recoveredValue473 = recoveredValue730;
                                 recoveredValue474 = recoveredValue731;
                                 recoveredValue475 = recoveredValue732;
                                 recoveredValue476 = recoveredValue733;
                                 continue looprecoveredValue477;
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue734 = ((java.util.Iterator)(recoveredValue455)).next();
                     java.security.cert.PKIXCertPathChecker recoveredValue735 = (java.security.cert.PKIXCertPathChecker)((java.lang.Object)(recoveredValue734));
                     ((java.security.cert.PKIXCertPathChecker)(recoveredValue735)).init((boolean)(((0 & 1) != 0)));
                     java.util.Iterator recoveredValue736 = (java.util.Iterator)(recoveredValue455);
                     recoveredValue456 = recoveredValue736;
                     continue looprecoveredValue457;
                  }
               }
            }
      
            }
            java.lang.Object recoveredValue737 = null;
            com.spire.presentation.packages.sprije recoveredValue747;
            tryExitrecoveredValue738: {
      try {
               com.spire.presentation.packages.sprije recoveredValue739 = com.spire.presentation.packages.sprmqa.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue138));
               com.spire.presentation.packages.sprije recoveredValue740 = recoveredValue739;
               recoveredValue747 = (com.spire.presentation.packages.sprije)(recoveredValue740);
               break tryExitrecoveredValue738;
            } catch (java.security.cert.CertPathValidatorException recoveredValue742) {
               com.spire.presentation.packages.sprgmb recoveredValue746 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("y0_3J5L4U|Q8]2L5^5].\u00183^|H)Z0Q?\u00187]%\u00183^|L.M/L|Y2[4W.\u0018?W)T8\u00182W(\u0018>]|J9Y8\u0016"))))), (java.lang.Throwable)(recoveredValue742), (java.security.cert.CertPath)(arg0), (int)(-1));
               throw recoveredValue746;
            }
            }
            com.spire.presentation.packages.sprtzd recoveredValue748 = ((com.spire.presentation.packages.sprije)(recoveredValue747)).spr_u250F_();
            com.spire.presentation.packages.sprtzd recoveredValue749 = recoveredValue748;
            com.spire.presentation.packages.spra recoveredValue750 = ((com.spire.presentation.packages.sprije)(recoveredValue747)).spr_u25D1_();
            com.spire.presentation.packages.spra recoveredValue751 = recoveredValue750;
            int recoveredValue752 = recoveredValue34;
            com.spire.presentation.packages.sprb recoveredValue753 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).spr_u2515__u201D_();
            if (recoveredValue753 == null) {
               java.util.List recoveredValue754 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).getCertPathCheckers();
               java.util.List recoveredValue755 = recoveredValue754;
               java.util.Iterator recoveredValue756 = ((java.util.List)(recoveredValue754)).iterator();
               java.util.Iterator recoveredValue757 = recoveredValue756;
               java.util.Iterator recoveredValue758 = (java.util.Iterator)(recoveredValue756);
               looprecoveredValue759: while (true) {
                  boolean recoveredValue760 = ((java.util.Iterator)(recoveredValue758)).hasNext();
                  if ((recoveredValue760 ? 1 : 0) == 0) {
                     java.lang.Object recoveredValue761 = null;
                     int recoveredValue762 = ((java.util.List)(recoveredValue32)).size();
                     int recoveredValue763 = (recoveredValue762 - 1);
                     int recoveredValue764 = recoveredValue763;
                     int recoveredValue765 = (int)(recoveredValue764);
                     com.spire.presentation.packages.sprkpb recoveredValue766 = (com.spire.presentation.packages.sprkpb)(recoveredValue84);
                     int recoveredValue767 = (int)(recoveredValue100);
                     int recoveredValue768 = (int)(recoveredValue108);
                     int recoveredValue769 = (int)(recoveredValue116);
                     java.security.PublicKey recoveredValue770 = (java.security.PublicKey)(recoveredValue138);
                     javax.security.auth.x500.X500Principal recoveredValue771 = (javax.security.auth.x500.X500Principal)(recoveredValue139);
                     java.security.cert.X509Certificate recoveredValue772 = (java.security.cert.X509Certificate)(recoveredValue118);
                     com.spire.presentation.packages.sprije recoveredValue773 = (com.spire.presentation.packages.sprije)(recoveredValue747);
                     com.spire.presentation.packages.sprtzd recoveredValue774 = (com.spire.presentation.packages.sprtzd)(recoveredValue749);
                     com.spire.presentation.packages.spra recoveredValue775 = (com.spire.presentation.packages.spra)(recoveredValue751);
                     int recoveredValue776 = (int)(recoveredValue752);
                     java.security.cert.X509Certificate recoveredValue777 = (java.security.cert.X509Certificate)((java.security.cert.X509Certificate)(recoveredValue761));
                     int recoveredValue778 = (int)(recoveredValue763);
                     looprecoveredValue779: while (true) {
                        if (recoveredValue778 < 0) {
                           int recoveredValue780 = com.spire.presentation.packages.sprwmb.spr_u21AE__u2031_((int)(recoveredValue767), (java.security.cert.X509Certificate)(recoveredValue777));
                           int recoveredValue781 = recoveredValue780;
                           int recoveredValue782 = (recoveredValue765 + 1);
                           int recoveredValue783 = com.spire.presentation.packages.sprwmb.spr_u224B__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue782), (int)(recoveredValue781));
                           int recoveredValue784 = recoveredValue783;
                           java.util.Set recoveredValue785 = ((java.security.cert.X509Certificate)(recoveredValue777)).getCriticalExtensionOIDs();
                           java.util.Set recoveredValue786 = recoveredValue785;
                           java.util.HashSet recoveredValue817;
                           joinrecoveredValue788: {
                     if (recoveredValue785 == null) {
                              java.util.HashSet recoveredValue789 = new java.util.HashSet();
                              java.util.HashSet recoveredValue790 = recoveredValue789;
                              recoveredValue817 = (java.util.HashSet)(recoveredValue790);
                              break joinrecoveredValue788;
                           } else {
                              java.util.HashSet recoveredValue792 = new java.util.HashSet((java.util.Collection)(recoveredValue786));
                              java.util.HashSet recoveredValue793 = recoveredValue792;
                              java.lang.String recoveredValue794 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                              boolean recoveredValue795 = ((java.util.Set)(recoveredValue793)).remove((java.lang.Object)(recoveredValue794));
                              java.lang.String recoveredValue796 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                              boolean recoveredValue797 = ((java.util.Set)(recoveredValue793)).remove((java.lang.Object)(recoveredValue796));
                              java.lang.String recoveredValue798 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                              boolean recoveredValue799 = ((java.util.Set)(recoveredValue793)).remove((java.lang.Object)(recoveredValue798));
                              java.lang.String recoveredValue800 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                              boolean recoveredValue801 = ((java.util.Set)(recoveredValue793)).remove((java.lang.Object)(recoveredValue800));
                              java.lang.String recoveredValue802 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                              boolean recoveredValue803 = ((java.util.Set)(recoveredValue793)).remove((java.lang.Object)(recoveredValue802));
                              java.lang.String recoveredValue804 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                              boolean recoveredValue805 = ((java.util.Set)(recoveredValue793)).remove((java.lang.Object)(recoveredValue804));
                              java.lang.String recoveredValue806 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                              boolean recoveredValue807 = ((java.util.Set)(recoveredValue793)).remove((java.lang.Object)(recoveredValue806));
                              java.lang.String recoveredValue808 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                              boolean recoveredValue809 = ((java.util.Set)(recoveredValue793)).remove((java.lang.Object)(recoveredValue808));
                              java.lang.String recoveredValue810 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                              boolean recoveredValue811 = ((java.util.Set)(recoveredValue793)).remove((java.lang.Object)(recoveredValue810));
                              java.lang.String recoveredValue812 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                              boolean recoveredValue813 = ((java.util.Set)(recoveredValue793)).remove((java.lang.Object)(recoveredValue812));
                              java.lang.String recoveredValue814 = com.spire.presentation.packages.sprwmb.spr_u00B6_;
                              boolean recoveredValue815 = ((java.util.Set)(recoveredValue793)).remove((java.lang.Object)(recoveredValue814));
                              recoveredValue817 = (java.util.HashSet)(recoveredValue793);
                              break joinrecoveredValue788;
                           }
                           }
                           int recoveredValue818 = (recoveredValue765 + 1);
                           com.spire.presentation.packages.sprwmb.spr_u2512__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue818), (java.util.List)(recoveredValue755), (java.util.Set)(recoveredValue817));
                           int recoveredValue819 = (recoveredValue765 + 1);
                           com.spire.presentation.packages.sprkpb recoveredValue820 = com.spire.presentation.packages.sprwmb.spr_u2242__u2030_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprlsa)(recoveredValue24), (java.util.Set)(recoveredValue41), (int)(recoveredValue819), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue766), (java.util.Set)(recoveredValue92));
                           com.spire.presentation.packages.sprkpb recoveredValue821 = recoveredValue820;
                           if (recoveredValue784 > 0) {
                              java.security.cert.PKIXCertPathValidatorResult recoveredValue824 = new java.security.cert.PKIXCertPathValidatorResult((java.security.cert.TrustAnchor)(recoveredValue58), (java.security.cert.PolicyNode)(recoveredValue821), (java.security.PublicKey)((((java.security.cert.X509Certificate)(recoveredValue777)).getPublicKey())));
                              return (java.security.cert.CertPathValidatorResult)(recoveredValue824);
                           } else {
                              if (!(recoveredValue821 == null)) {
                                 java.security.cert.PKIXCertPathValidatorResult recoveredValue827 = new java.security.cert.PKIXCertPathValidatorResult((java.security.cert.TrustAnchor)(recoveredValue58), (java.security.cert.PolicyNode)(recoveredValue821), (java.security.PublicKey)((((java.security.cert.X509Certificate)(recoveredValue777)).getPublicKey())));
                                 return (java.security.cert.CertPathValidatorResult)(recoveredValue827);
                              }
                              java.security.cert.CertPathValidatorException recoveredValue831 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("h=L4\u0018,J3[9K/Q2_|^=Q0]8\u00183V|H3T5[%\u0016"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(recoveredValue765));
                              throw recoveredValue831;
                           }
                        } else {
                           int recoveredValue832 = (recoveredValue34 - recoveredValue765);
                           int recoveredValue833 = recoveredValue832;
                           java.lang.Object recoveredValue834 = ((java.util.List)(recoveredValue32)).get((int)(recoveredValue765));
                           java.security.cert.X509Certificate recoveredValue835 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue834));
                           java.security.cert.X509Certificate recoveredValue836 = recoveredValue835;
                           int recoveredValue837 = ((java.util.List)(recoveredValue32)).size();
                           int recoveredValue838 = (recoveredValue837 - 1);
                           int recoveredValue842;
                           joinrecoveredValue839: {
                     if (recoveredValue765 != recoveredValue838) {
                              recoveredValue842 = (int)(0);
                              break joinrecoveredValue839;
                           } else {
                              recoveredValue842 = (int)(1);
                              break joinrecoveredValue839;
                           }
                           }
                           int recoveredValue843 = recoveredValue842;
                           com.spire.presentation.packages.sprwmb.spr_u233C__u2030_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprlsa)(recoveredValue24), (int)(recoveredValue765), (java.security.PublicKey)(recoveredValue770), (boolean)(((recoveredValue843 & 1) != 0)), (javax.security.auth.x500.X500Principal)(recoveredValue771), (java.security.cert.X509Certificate)(recoveredValue772));
                           com.spire.presentation.packages.sprwmb.spr_u233A__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                           com.spire.presentation.packages.sprkpb recoveredValue844 = com.spire.presentation.packages.sprwmb.spr_u2440__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (java.util.Set)(recoveredValue92), (com.spire.presentation.packages.sprkpb)(recoveredValue766), (java.util.List[])(recoveredValue66), (int)(recoveredValue768));
                           com.spire.presentation.packages.sprkpb recoveredValue845 = recoveredValue844;
                           com.spire.presentation.packages.sprkpb recoveredValue846 = com.spire.presentation.packages.sprwmb.spr_u201D__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (com.spire.presentation.packages.sprkpb)(recoveredValue845));
                           com.spire.presentation.packages.sprkpb recoveredValue847 = recoveredValue846;
                           com.spire.presentation.packages.sprwmb.spr_u232E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (com.spire.presentation.packages.sprkpb)(recoveredValue847), (int)(recoveredValue767));
                           if (recoveredValue833 == recoveredValue34) {
                              int recoveredValue848 = recoveredValue765 + (-1);
                              int recoveredValue849 = (int)(recoveredValue848);
                              com.spire.presentation.packages.sprkpb recoveredValue850 = (com.spire.presentation.packages.sprkpb)(recoveredValue847);
                              int recoveredValue851 = (int)(recoveredValue767);
                              int recoveredValue852 = (int)(recoveredValue768);
                              int recoveredValue853 = (int)(recoveredValue769);
                              java.security.PublicKey recoveredValue854 = (java.security.PublicKey)(recoveredValue770);
                              javax.security.auth.x500.X500Principal recoveredValue855 = (javax.security.auth.x500.X500Principal)(recoveredValue771);
                              java.security.cert.X509Certificate recoveredValue856 = (java.security.cert.X509Certificate)(recoveredValue772);
                              com.spire.presentation.packages.sprije recoveredValue857 = (com.spire.presentation.packages.sprije)(recoveredValue773);
                              com.spire.presentation.packages.sprtzd recoveredValue858 = (com.spire.presentation.packages.sprtzd)(recoveredValue774);
                              com.spire.presentation.packages.spra recoveredValue859 = (com.spire.presentation.packages.spra)(recoveredValue775);
                              int recoveredValue860 = (int)(recoveredValue776);
                              java.security.cert.X509Certificate recoveredValue861 = (java.security.cert.X509Certificate)(recoveredValue836);
                              int recoveredValue862 = (int)(recoveredValue848);
                              recoveredValue765 = recoveredValue849;
                              recoveredValue766 = recoveredValue850;
                              recoveredValue767 = recoveredValue851;
                              recoveredValue768 = recoveredValue852;
                              recoveredValue769 = recoveredValue853;
                              recoveredValue770 = recoveredValue854;
                              recoveredValue771 = recoveredValue855;
                              recoveredValue772 = recoveredValue856;
                              recoveredValue773 = recoveredValue857;
                              recoveredValue774 = recoveredValue858;
                              recoveredValue775 = recoveredValue859;
                              recoveredValue776 = recoveredValue860;
                              recoveredValue777 = recoveredValue861;
                              recoveredValue778 = recoveredValue862;
                              continue looprecoveredValue779;
                           } else {
                              if (recoveredValue836 == null) {
                                 com.spire.presentation.packages.sprwmb.spr_u222C__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765));
                                 com.spire.presentation.packages.sprkpb recoveredValue863 = com.spire.presentation.packages.sprwmb.spr_u2109__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue847), (int)(recoveredValue769));
                                 com.spire.presentation.packages.sprkpb recoveredValue864 = recoveredValue863;
                                 com.spire.presentation.packages.sprwmb.spr_u2589__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                                 int recoveredValue865 = com.spire.presentation.packages.sprwmb.spr_u25CF__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue767));
                                 int recoveredValue866 = recoveredValue865;
                                 int recoveredValue867 = com.spire.presentation.packages.sprwmb.spr_u2030__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue769));
                                 int recoveredValue868 = recoveredValue867;
                                 int recoveredValue869 = com.spire.presentation.packages.sprwmb.spr_u2046__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue768));
                                 int recoveredValue870 = recoveredValue869;
                                 int recoveredValue871 = com.spire.presentation.packages.sprwmb.spr_u253E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue866));
                                 int recoveredValue872 = recoveredValue871;
                                 int recoveredValue873 = com.spire.presentation.packages.sprwmb.spr_u00A9__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue868));
                                 int recoveredValue874 = recoveredValue873;
                                 int recoveredValue875 = com.spire.presentation.packages.sprwmb.spr_u2505__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue870));
                                 int recoveredValue876 = recoveredValue875;
                                 com.spire.presentation.packages.sprwmb.spr_u2531__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765));
                                 int recoveredValue877 = com.spire.presentation.packages.sprwmb.spr_u2516__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue776));
                                 int recoveredValue878 = recoveredValue877;
                                 int recoveredValue879 = com.spire.presentation.packages.sprwmb.spr_u2504__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue878));
                                 int recoveredValue880 = recoveredValue879;
                                 com.spire.presentation.packages.sprwmb.spr_u252D__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765));
                                 java.util.Set recoveredValue881 = ((java.security.cert.X509Certificate)(recoveredValue836)).getCriticalExtensionOIDs();
                                 java.util.Set recoveredValue882 = recoveredValue881;
                                 java.util.HashSet recoveredValue911;
                                 joinrecoveredValue884: {
                           if (recoveredValue881 == null) {
                                    java.util.HashSet recoveredValue885 = new java.util.HashSet();
                                    java.util.HashSet recoveredValue886 = recoveredValue885;
                                    recoveredValue911 = (java.util.HashSet)(recoveredValue886);
                                    break joinrecoveredValue884;
                                 } else {
                                    java.util.HashSet recoveredValue888 = new java.util.HashSet((java.util.Collection)(recoveredValue882));
                                    java.util.HashSet recoveredValue889 = recoveredValue888;
                                    java.lang.String recoveredValue890 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                                    boolean recoveredValue891 = ((java.util.Set)(recoveredValue889)).remove((java.lang.Object)(recoveredValue890));
                                    java.lang.String recoveredValue892 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                                    boolean recoveredValue893 = ((java.util.Set)(recoveredValue889)).remove((java.lang.Object)(recoveredValue892));
                                    java.lang.String recoveredValue894 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                                    boolean recoveredValue895 = ((java.util.Set)(recoveredValue889)).remove((java.lang.Object)(recoveredValue894));
                                    java.lang.String recoveredValue896 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                                    boolean recoveredValue897 = ((java.util.Set)(recoveredValue889)).remove((java.lang.Object)(recoveredValue896));
                                    java.lang.String recoveredValue898 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                                    boolean recoveredValue899 = ((java.util.Set)(recoveredValue889)).remove((java.lang.Object)(recoveredValue898));
                                    java.lang.String recoveredValue900 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                                    boolean recoveredValue901 = ((java.util.Set)(recoveredValue889)).remove((java.lang.Object)(recoveredValue900));
                                    java.lang.String recoveredValue902 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                                    boolean recoveredValue903 = ((java.util.Set)(recoveredValue889)).remove((java.lang.Object)(recoveredValue902));
                                    java.lang.String recoveredValue904 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                                    boolean recoveredValue905 = ((java.util.Set)(recoveredValue889)).remove((java.lang.Object)(recoveredValue904));
                                    java.lang.String recoveredValue906 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                                    boolean recoveredValue907 = ((java.util.Set)(recoveredValue889)).remove((java.lang.Object)(recoveredValue906));
                                    java.lang.String recoveredValue908 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                                    boolean recoveredValue909 = ((java.util.Set)(recoveredValue889)).remove((java.lang.Object)(recoveredValue908));
                                    recoveredValue911 = (java.util.HashSet)(recoveredValue889);
                                    break joinrecoveredValue884;
                                 }
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_uFE34__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (java.util.Set)(recoveredValue911), (java.util.List)(recoveredValue755));
                                 java.security.cert.X509Certificate recoveredValue912 = recoveredValue836;
                                 javax.security.auth.x500.X500Principal recoveredValue913 = com.spire.presentation.packages.sprmqa.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue836));
                                 javax.security.auth.x500.X500Principal recoveredValue914 = recoveredValue913;
                                 java.security.PublicKey recoveredValue925;
                                 tryExitrecoveredValue915: {
                           try {
                                    java.util.List recoveredValue916 = ((java.security.cert.CertPath)(arg0)).getCertificates();
                                    java.security.PublicKey recoveredValue917 = com.spire.presentation.packages.sprmqa.spr_u25D0__u2019_((java.util.List)(recoveredValue916), (int)(recoveredValue765));
                                    java.security.PublicKey recoveredValue918 = recoveredValue917;
                                    recoveredValue925 = (java.security.PublicKey)(recoveredValue918);
                                    break tryExitrecoveredValue915;
                                 } catch (java.security.cert.CertPathValidatorException recoveredValue920) {
                                    java.security.cert.CertPathValidatorException recoveredValue924 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u000e78&`%/ +;.5`9%+`1/',6`</&`0%r274 )767$|"))))), (java.lang.Throwable)(recoveredValue920), (java.security.cert.CertPath)(arg0), (int)(recoveredValue765));
                                    throw recoveredValue924;
                                 }
                                 }
                                 com.spire.presentation.packages.sprije recoveredValue926 = com.spire.presentation.packages.sprmqa.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue925));
                                 com.spire.presentation.packages.sprije recoveredValue927 = recoveredValue926;
                                 com.spire.presentation.packages.sprtzd recoveredValue928 = ((com.spire.presentation.packages.sprije)(recoveredValue926)).spr_u250F_();
                                 com.spire.presentation.packages.sprtzd recoveredValue929 = recoveredValue928;
                                 com.spire.presentation.packages.spra recoveredValue930 = ((com.spire.presentation.packages.sprije)(recoveredValue926)).spr_u25D1_();
                                 com.spire.presentation.packages.spra recoveredValue931 = recoveredValue930;
                                 int recoveredValue932 = recoveredValue765 + (-1);
                                 int recoveredValue933 = (int)(recoveredValue932);
                                 com.spire.presentation.packages.sprkpb recoveredValue934 = (com.spire.presentation.packages.sprkpb)(recoveredValue864);
                                 int recoveredValue935 = (int)(recoveredValue872);
                                 int recoveredValue936 = (int)(recoveredValue876);
                                 int recoveredValue937 = (int)(recoveredValue874);
                                 java.security.PublicKey recoveredValue938 = (java.security.PublicKey)(recoveredValue925);
                                 javax.security.auth.x500.X500Principal recoveredValue939 = (javax.security.auth.x500.X500Principal)(recoveredValue914);
                                 java.security.cert.X509Certificate recoveredValue940 = (java.security.cert.X509Certificate)(recoveredValue912);
                                 com.spire.presentation.packages.sprije recoveredValue941 = (com.spire.presentation.packages.sprije)(recoveredValue927);
                                 com.spire.presentation.packages.sprtzd recoveredValue942 = (com.spire.presentation.packages.sprtzd)(recoveredValue929);
                                 com.spire.presentation.packages.spra recoveredValue943 = (com.spire.presentation.packages.spra)(recoveredValue931);
                                 int recoveredValue944 = (int)(recoveredValue880);
                                 java.security.cert.X509Certificate recoveredValue945 = (java.security.cert.X509Certificate)(recoveredValue836);
                                 int recoveredValue946 = (int)(recoveredValue932);
                                 recoveredValue765 = recoveredValue933;
                                 recoveredValue766 = recoveredValue934;
                                 recoveredValue767 = recoveredValue935;
                                 recoveredValue768 = recoveredValue936;
                                 recoveredValue769 = recoveredValue937;
                                 recoveredValue770 = recoveredValue938;
                                 recoveredValue771 = recoveredValue939;
                                 recoveredValue772 = recoveredValue940;
                                 recoveredValue773 = recoveredValue941;
                                 recoveredValue774 = recoveredValue942;
                                 recoveredValue775 = recoveredValue943;
                                 recoveredValue776 = recoveredValue944;
                                 recoveredValue777 = recoveredValue945;
                                 recoveredValue778 = recoveredValue946;
                                 continue looprecoveredValue779;
                              } else {
                                 int recoveredValue947 = ((java.security.cert.X509Certificate)(recoveredValue836)).getVersion();
                                 if (!(recoveredValue947 != 1)) {
                                    java.security.cert.CertPathValidatorException recoveredValue951 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("\n].K5W2\u0018m\u0018?].L5^5[=L9K|[=V{L|Z9\u0018)K9\\|Y/\u0018\u001fy|W2]/\u0016"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(recoveredValue765));
                                    throw recoveredValue951;
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_u222C__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765));
                                 com.spire.presentation.packages.sprkpb recoveredValue952 = com.spire.presentation.packages.sprwmb.spr_u2109__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue847), (int)(recoveredValue769));
                                 com.spire.presentation.packages.sprkpb recoveredValue953 = recoveredValue952;
                                 com.spire.presentation.packages.sprwmb.spr_u2589__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                                 int recoveredValue954 = com.spire.presentation.packages.sprwmb.spr_u25CF__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue767));
                                 int recoveredValue955 = recoveredValue954;
                                 int recoveredValue956 = com.spire.presentation.packages.sprwmb.spr_u2030__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue769));
                                 int recoveredValue957 = recoveredValue956;
                                 int recoveredValue958 = com.spire.presentation.packages.sprwmb.spr_u2046__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue768));
                                 int recoveredValue959 = recoveredValue958;
                                 int recoveredValue960 = com.spire.presentation.packages.sprwmb.spr_u253E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue955));
                                 int recoveredValue961 = recoveredValue960;
                                 int recoveredValue962 = com.spire.presentation.packages.sprwmb.spr_u00A9__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue957));
                                 int recoveredValue963 = recoveredValue962;
                                 int recoveredValue964 = com.spire.presentation.packages.sprwmb.spr_u2505__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue959));
                                 int recoveredValue965 = recoveredValue964;
                                 com.spire.presentation.packages.sprwmb.spr_u2531__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765));
                                 int recoveredValue966 = com.spire.presentation.packages.sprwmb.spr_u2516__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue776));
                                 int recoveredValue967 = recoveredValue966;
                                 int recoveredValue968 = com.spire.presentation.packages.sprwmb.spr_u2504__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (int)(recoveredValue967));
                                 int recoveredValue969 = recoveredValue968;
                                 com.spire.presentation.packages.sprwmb.spr_u252D__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765));
                                 java.util.Set recoveredValue970 = ((java.security.cert.X509Certificate)(recoveredValue836)).getCriticalExtensionOIDs();
                                 java.util.Set recoveredValue971 = recoveredValue970;
                                 java.util.HashSet recoveredValue1000;
                                 joinrecoveredValue973: {
                           if (recoveredValue970 == null) {
                                    java.util.HashSet recoveredValue974 = new java.util.HashSet();
                                    java.util.HashSet recoveredValue975 = recoveredValue974;
                                    recoveredValue1000 = (java.util.HashSet)(recoveredValue975);
                                    break joinrecoveredValue973;
                                 } else {
                                    java.util.HashSet recoveredValue977 = new java.util.HashSet((java.util.Collection)(recoveredValue971));
                                    java.util.HashSet recoveredValue978 = recoveredValue977;
                                    java.lang.String recoveredValue979 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                                    boolean recoveredValue980 = ((java.util.Set)(recoveredValue978)).remove((java.lang.Object)(recoveredValue979));
                                    java.lang.String recoveredValue981 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                                    boolean recoveredValue982 = ((java.util.Set)(recoveredValue978)).remove((java.lang.Object)(recoveredValue981));
                                    java.lang.String recoveredValue983 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                                    boolean recoveredValue984 = ((java.util.Set)(recoveredValue978)).remove((java.lang.Object)(recoveredValue983));
                                    java.lang.String recoveredValue985 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                                    boolean recoveredValue986 = ((java.util.Set)(recoveredValue978)).remove((java.lang.Object)(recoveredValue985));
                                    java.lang.String recoveredValue987 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                                    boolean recoveredValue988 = ((java.util.Set)(recoveredValue978)).remove((java.lang.Object)(recoveredValue987));
                                    java.lang.String recoveredValue989 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                                    boolean recoveredValue990 = ((java.util.Set)(recoveredValue978)).remove((java.lang.Object)(recoveredValue989));
                                    java.lang.String recoveredValue991 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                                    boolean recoveredValue992 = ((java.util.Set)(recoveredValue978)).remove((java.lang.Object)(recoveredValue991));
                                    java.lang.String recoveredValue993 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                                    boolean recoveredValue994 = ((java.util.Set)(recoveredValue978)).remove((java.lang.Object)(recoveredValue993));
                                    java.lang.String recoveredValue995 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                                    boolean recoveredValue996 = ((java.util.Set)(recoveredValue978)).remove((java.lang.Object)(recoveredValue995));
                                    java.lang.String recoveredValue997 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                                    boolean recoveredValue998 = ((java.util.Set)(recoveredValue978)).remove((java.lang.Object)(recoveredValue997));
                                    recoveredValue1000 = (java.util.HashSet)(recoveredValue978);
                                    break joinrecoveredValue973;
                                 }
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_uFE34__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue765), (java.util.Set)(recoveredValue1000), (java.util.List)(recoveredValue755));
                                 java.security.cert.X509Certificate recoveredValue1001 = recoveredValue836;
                                 javax.security.auth.x500.X500Principal recoveredValue1002 = com.spire.presentation.packages.sprmqa.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue836));
                                 javax.security.auth.x500.X500Principal recoveredValue1003 = recoveredValue1002;
                                 java.security.PublicKey recoveredValue1014;
                                 tryExitrecoveredValue1004: {
                           try {
                                    java.util.List recoveredValue1005 = ((java.security.cert.CertPath)(arg0)).getCertificates();
                                    java.security.PublicKey recoveredValue1006 = com.spire.presentation.packages.sprmqa.spr_u25D0__u2019_((java.util.List)(recoveredValue1005), (int)(recoveredValue765));
                                    java.security.PublicKey recoveredValue1007 = recoveredValue1006;
                                    recoveredValue1014 = (java.security.PublicKey)(recoveredValue1007);
                                    break tryExitrecoveredValue1004;
                                 } catch (java.security.cert.CertPathValidatorException recoveredValue1009) {
                                    java.security.cert.CertPathValidatorException recoveredValue1013 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u000e78&`%/ +;.5`9%+`1/',6`</&`0%r274 )767$|"))))), (java.lang.Throwable)(recoveredValue1009), (java.security.cert.CertPath)(arg0), (int)(recoveredValue765));
                                    throw recoveredValue1013;
                                 }
                                 }
                                 com.spire.presentation.packages.sprije recoveredValue1015 = com.spire.presentation.packages.sprmqa.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue1014));
                                 com.spire.presentation.packages.sprije recoveredValue1016 = recoveredValue1015;
                                 com.spire.presentation.packages.sprtzd recoveredValue1017 = ((com.spire.presentation.packages.sprije)(recoveredValue1015)).spr_u250F_();
                                 com.spire.presentation.packages.sprtzd recoveredValue1018 = recoveredValue1017;
                                 com.spire.presentation.packages.spra recoveredValue1019 = ((com.spire.presentation.packages.sprije)(recoveredValue1015)).spr_u25D1_();
                                 com.spire.presentation.packages.spra recoveredValue1020 = recoveredValue1019;
                                 int recoveredValue1021 = recoveredValue765 + (-1);
                                 int recoveredValue1022 = (int)(recoveredValue1021);
                                 com.spire.presentation.packages.sprkpb recoveredValue1023 = (com.spire.presentation.packages.sprkpb)(recoveredValue953);
                                 int recoveredValue1024 = (int)(recoveredValue961);
                                 int recoveredValue1025 = (int)(recoveredValue965);
                                 int recoveredValue1026 = (int)(recoveredValue963);
                                 java.security.PublicKey recoveredValue1027 = (java.security.PublicKey)(recoveredValue1014);
                                 javax.security.auth.x500.X500Principal recoveredValue1028 = (javax.security.auth.x500.X500Principal)(recoveredValue1003);
                                 java.security.cert.X509Certificate recoveredValue1029 = (java.security.cert.X509Certificate)(recoveredValue1001);
                                 com.spire.presentation.packages.sprije recoveredValue1030 = (com.spire.presentation.packages.sprije)(recoveredValue1016);
                                 com.spire.presentation.packages.sprtzd recoveredValue1031 = (com.spire.presentation.packages.sprtzd)(recoveredValue1018);
                                 com.spire.presentation.packages.spra recoveredValue1032 = (com.spire.presentation.packages.spra)(recoveredValue1020);
                                 int recoveredValue1033 = (int)(recoveredValue969);
                                 java.security.cert.X509Certificate recoveredValue1034 = (java.security.cert.X509Certificate)(recoveredValue836);
                                 int recoveredValue1035 = (int)(recoveredValue1021);
                                 recoveredValue765 = recoveredValue1022;
                                 recoveredValue766 = recoveredValue1023;
                                 recoveredValue767 = recoveredValue1024;
                                 recoveredValue768 = recoveredValue1025;
                                 recoveredValue769 = recoveredValue1026;
                                 recoveredValue770 = recoveredValue1027;
                                 recoveredValue771 = recoveredValue1028;
                                 recoveredValue772 = recoveredValue1029;
                                 recoveredValue773 = recoveredValue1030;
                                 recoveredValue774 = recoveredValue1031;
                                 recoveredValue775 = recoveredValue1032;
                                 recoveredValue776 = recoveredValue1033;
                                 recoveredValue777 = recoveredValue1034;
                                 recoveredValue778 = recoveredValue1035;
                                 continue looprecoveredValue779;
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue1036 = ((java.util.Iterator)(recoveredValue757)).next();
                     java.security.cert.PKIXCertPathChecker recoveredValue1037 = (java.security.cert.PKIXCertPathChecker)((java.lang.Object)(recoveredValue1036));
                     ((java.security.cert.PKIXCertPathChecker)(recoveredValue1037)).init((boolean)(((0 & 1) != 0)));
                     java.util.Iterator recoveredValue1038 = (java.util.Iterator)(recoveredValue757);
                     recoveredValue758 = recoveredValue1038;
                     continue looprecoveredValue759;
                  }
               }
            } else {
               com.spire.presentation.packages.sprb recoveredValue1039 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).spr_u2515__u201D_();
               java.lang.Object recoveredValue1040 = ((java.util.List)(recoveredValue32)).get((int)(0));
               java.security.cert.X509Certificate recoveredValue1041 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue1040));
               boolean recoveredValue1042 = ((com.spire.presentation.packages.sprb)(recoveredValue1039)).spr_u2021_((java.lang.Object)(recoveredValue1041));
               if (!((recoveredValue1042 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprgmb recoveredValue1046 = new com.spire.presentation.packages.sprgmb((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u0014325%&`1% 4;&;#347`;.r#72&)4)1!&)=.r034:`6/73r.=4r-341(r4325%&\u0003=.!4 !;.&3|"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(0));
                  throw recoveredValue1046;
               }
               java.util.List recoveredValue1047 = ((com.spire.presentation.packages.sprlsa)(recoveredValue24)).getCertPathCheckers();
               java.util.List recoveredValue1048 = recoveredValue1047;
               java.util.Iterator recoveredValue1049 = ((java.util.List)(recoveredValue1047)).iterator();
               java.util.Iterator recoveredValue1050 = recoveredValue1049;
               java.util.Iterator recoveredValue1051 = (java.util.Iterator)(recoveredValue1049);
               looprecoveredValue1052: while (true) {
                  boolean recoveredValue1053 = ((java.util.Iterator)(recoveredValue1051)).hasNext();
                  if ((recoveredValue1053 ? 1 : 0) == 0) {
                     java.lang.Object recoveredValue1054 = null;
                     int recoveredValue1055 = ((java.util.List)(recoveredValue32)).size();
                     int recoveredValue1056 = (recoveredValue1055 - 1);
                     int recoveredValue1057 = recoveredValue1056;
                     int recoveredValue1058 = (int)(recoveredValue1057);
                     com.spire.presentation.packages.sprkpb recoveredValue1059 = (com.spire.presentation.packages.sprkpb)(recoveredValue84);
                     int recoveredValue1060 = (int)(recoveredValue100);
                     int recoveredValue1061 = (int)(recoveredValue108);
                     int recoveredValue1062 = (int)(recoveredValue116);
                     java.security.PublicKey recoveredValue1063 = (java.security.PublicKey)(recoveredValue138);
                     javax.security.auth.x500.X500Principal recoveredValue1064 = (javax.security.auth.x500.X500Principal)(recoveredValue139);
                     java.security.cert.X509Certificate recoveredValue1065 = (java.security.cert.X509Certificate)(recoveredValue118);
                     com.spire.presentation.packages.sprije recoveredValue1066 = (com.spire.presentation.packages.sprije)(recoveredValue747);
                     com.spire.presentation.packages.sprtzd recoveredValue1067 = (com.spire.presentation.packages.sprtzd)(recoveredValue749);
                     com.spire.presentation.packages.spra recoveredValue1068 = (com.spire.presentation.packages.spra)(recoveredValue751);
                     int recoveredValue1069 = (int)(recoveredValue752);
                     java.security.cert.X509Certificate recoveredValue1070 = (java.security.cert.X509Certificate)((java.security.cert.X509Certificate)(recoveredValue1054));
                     int recoveredValue1071 = (int)(recoveredValue1056);
                     looprecoveredValue1072: while (true) {
                        if (recoveredValue1071 < 0) {
                           int recoveredValue1073 = com.spire.presentation.packages.sprwmb.spr_u21AE__u2031_((int)(recoveredValue1060), (java.security.cert.X509Certificate)(recoveredValue1070));
                           int recoveredValue1074 = recoveredValue1073;
                           int recoveredValue1075 = (recoveredValue1058 + 1);
                           int recoveredValue1076 = com.spire.presentation.packages.sprwmb.spr_u224B__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1075), (int)(recoveredValue1074));
                           int recoveredValue1077 = recoveredValue1076;
                           java.util.Set recoveredValue1078 = ((java.security.cert.X509Certificate)(recoveredValue1070)).getCriticalExtensionOIDs();
                           java.util.Set recoveredValue1079 = recoveredValue1078;
                           java.util.HashSet recoveredValue1110;
                           joinrecoveredValue1081: {
                     if (recoveredValue1078 == null) {
                              java.util.HashSet recoveredValue1082 = new java.util.HashSet();
                              java.util.HashSet recoveredValue1083 = recoveredValue1082;
                              recoveredValue1110 = (java.util.HashSet)(recoveredValue1083);
                              break joinrecoveredValue1081;
                           } else {
                              java.util.HashSet recoveredValue1085 = new java.util.HashSet((java.util.Collection)(recoveredValue1079));
                              java.util.HashSet recoveredValue1086 = recoveredValue1085;
                              java.lang.String recoveredValue1087 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                              boolean recoveredValue1088 = ((java.util.Set)(recoveredValue1086)).remove((java.lang.Object)(recoveredValue1087));
                              java.lang.String recoveredValue1089 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                              boolean recoveredValue1090 = ((java.util.Set)(recoveredValue1086)).remove((java.lang.Object)(recoveredValue1089));
                              java.lang.String recoveredValue1091 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                              boolean recoveredValue1092 = ((java.util.Set)(recoveredValue1086)).remove((java.lang.Object)(recoveredValue1091));
                              java.lang.String recoveredValue1093 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                              boolean recoveredValue1094 = ((java.util.Set)(recoveredValue1086)).remove((java.lang.Object)(recoveredValue1093));
                              java.lang.String recoveredValue1095 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                              boolean recoveredValue1096 = ((java.util.Set)(recoveredValue1086)).remove((java.lang.Object)(recoveredValue1095));
                              java.lang.String recoveredValue1097 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                              boolean recoveredValue1098 = ((java.util.Set)(recoveredValue1086)).remove((java.lang.Object)(recoveredValue1097));
                              java.lang.String recoveredValue1099 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                              boolean recoveredValue1100 = ((java.util.Set)(recoveredValue1086)).remove((java.lang.Object)(recoveredValue1099));
                              java.lang.String recoveredValue1101 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                              boolean recoveredValue1102 = ((java.util.Set)(recoveredValue1086)).remove((java.lang.Object)(recoveredValue1101));
                              java.lang.String recoveredValue1103 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                              boolean recoveredValue1104 = ((java.util.Set)(recoveredValue1086)).remove((java.lang.Object)(recoveredValue1103));
                              java.lang.String recoveredValue1105 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                              boolean recoveredValue1106 = ((java.util.Set)(recoveredValue1086)).remove((java.lang.Object)(recoveredValue1105));
                              java.lang.String recoveredValue1107 = com.spire.presentation.packages.sprwmb.spr_u00B6_;
                              boolean recoveredValue1108 = ((java.util.Set)(recoveredValue1086)).remove((java.lang.Object)(recoveredValue1107));
                              recoveredValue1110 = (java.util.HashSet)(recoveredValue1086);
                              break joinrecoveredValue1081;
                           }
                           }
                           int recoveredValue1111 = (recoveredValue1058 + 1);
                           com.spire.presentation.packages.sprwmb.spr_u2512__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1111), (java.util.List)(recoveredValue1048), (java.util.Set)(recoveredValue1110));
                           int recoveredValue1112 = (recoveredValue1058 + 1);
                           com.spire.presentation.packages.sprkpb recoveredValue1113 = com.spire.presentation.packages.sprwmb.spr_u2242__u2030_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprlsa)(recoveredValue24), (java.util.Set)(recoveredValue41), (int)(recoveredValue1112), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue1059), (java.util.Set)(recoveredValue92));
                           com.spire.presentation.packages.sprkpb recoveredValue1114 = recoveredValue1113;
                           if (recoveredValue1077 > 0) {
                              java.security.cert.PKIXCertPathValidatorResult recoveredValue1117 = new java.security.cert.PKIXCertPathValidatorResult((java.security.cert.TrustAnchor)(recoveredValue58), (java.security.cert.PolicyNode)(recoveredValue1114), (java.security.PublicKey)((((java.security.cert.X509Certificate)(recoveredValue1070)).getPublicKey())));
                              return (java.security.cert.CertPathValidatorResult)(recoveredValue1117);
                           } else {
                              if (!(recoveredValue1114 == null)) {
                                 java.security.cert.PKIXCertPathValidatorResult recoveredValue1120 = new java.security.cert.PKIXCertPathValidatorResult((java.security.cert.TrustAnchor)(recoveredValue58), (java.security.cert.PolicyNode)(recoveredValue1114), (java.security.PublicKey)((((java.security.cert.X509Certificate)(recoveredValue1070)).getPublicKey())));
                                 return (java.security.cert.CertPathValidatorResult)(recoveredValue1120);
                              }
                              java.security.cert.CertPathValidatorException recoveredValue1124 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("h=L4\u0018,J3[9K/Q2_|^=Q0]8\u00183V|H3T5[%\u0016"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(recoveredValue1058));
                              throw recoveredValue1124;
                           }
                        } else {
                           int recoveredValue1125 = (recoveredValue34 - recoveredValue1058);
                           int recoveredValue1126 = recoveredValue1125;
                           java.lang.Object recoveredValue1127 = ((java.util.List)(recoveredValue32)).get((int)(recoveredValue1058));
                           java.security.cert.X509Certificate recoveredValue1128 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue1127));
                           java.security.cert.X509Certificate recoveredValue1129 = recoveredValue1128;
                           int recoveredValue1130 = ((java.util.List)(recoveredValue32)).size();
                           int recoveredValue1131 = (recoveredValue1130 - 1);
                           int recoveredValue1135;
                           joinrecoveredValue1132: {
                     if (recoveredValue1058 != recoveredValue1131) {
                              recoveredValue1135 = (int)(0);
                              break joinrecoveredValue1132;
                           } else {
                              recoveredValue1135 = (int)(1);
                              break joinrecoveredValue1132;
                           }
                           }
                           int recoveredValue1136 = recoveredValue1135;
                           com.spire.presentation.packages.sprwmb.spr_u233C__u2030_((java.security.cert.CertPath)(arg0), (com.spire.presentation.packages.sprlsa)(recoveredValue24), (int)(recoveredValue1058), (java.security.PublicKey)(recoveredValue1063), (boolean)(((recoveredValue1136 & 1) != 0)), (javax.security.auth.x500.X500Principal)(recoveredValue1064), (java.security.cert.X509Certificate)(recoveredValue1065));
                           com.spire.presentation.packages.sprwmb.spr_u233A__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                           com.spire.presentation.packages.sprkpb recoveredValue1137 = com.spire.presentation.packages.sprwmb.spr_u2440__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (java.util.Set)(recoveredValue92), (com.spire.presentation.packages.sprkpb)(recoveredValue1059), (java.util.List[])(recoveredValue66), (int)(recoveredValue1061));
                           com.spire.presentation.packages.sprkpb recoveredValue1138 = recoveredValue1137;
                           com.spire.presentation.packages.sprkpb recoveredValue1139 = com.spire.presentation.packages.sprwmb.spr_u201D__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (com.spire.presentation.packages.sprkpb)(recoveredValue1138));
                           com.spire.presentation.packages.sprkpb recoveredValue1140 = recoveredValue1139;
                           com.spire.presentation.packages.sprwmb.spr_u232E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (com.spire.presentation.packages.sprkpb)(recoveredValue1140), (int)(recoveredValue1060));
                           if (recoveredValue1126 == recoveredValue34) {
                              int recoveredValue1141 = recoveredValue1058 + (-1);
                              int recoveredValue1142 = (int)(recoveredValue1141);
                              com.spire.presentation.packages.sprkpb recoveredValue1143 = (com.spire.presentation.packages.sprkpb)(recoveredValue1140);
                              int recoveredValue1144 = (int)(recoveredValue1060);
                              int recoveredValue1145 = (int)(recoveredValue1061);
                              int recoveredValue1146 = (int)(recoveredValue1062);
                              java.security.PublicKey recoveredValue1147 = (java.security.PublicKey)(recoveredValue1063);
                              javax.security.auth.x500.X500Principal recoveredValue1148 = (javax.security.auth.x500.X500Principal)(recoveredValue1064);
                              java.security.cert.X509Certificate recoveredValue1149 = (java.security.cert.X509Certificate)(recoveredValue1065);
                              com.spire.presentation.packages.sprije recoveredValue1150 = (com.spire.presentation.packages.sprije)(recoveredValue1066);
                              com.spire.presentation.packages.sprtzd recoveredValue1151 = (com.spire.presentation.packages.sprtzd)(recoveredValue1067);
                              com.spire.presentation.packages.spra recoveredValue1152 = (com.spire.presentation.packages.spra)(recoveredValue1068);
                              int recoveredValue1153 = (int)(recoveredValue1069);
                              java.security.cert.X509Certificate recoveredValue1154 = (java.security.cert.X509Certificate)(recoveredValue1129);
                              int recoveredValue1155 = (int)(recoveredValue1141);
                              recoveredValue1058 = recoveredValue1142;
                              recoveredValue1059 = recoveredValue1143;
                              recoveredValue1060 = recoveredValue1144;
                              recoveredValue1061 = recoveredValue1145;
                              recoveredValue1062 = recoveredValue1146;
                              recoveredValue1063 = recoveredValue1147;
                              recoveredValue1064 = recoveredValue1148;
                              recoveredValue1065 = recoveredValue1149;
                              recoveredValue1066 = recoveredValue1150;
                              recoveredValue1067 = recoveredValue1151;
                              recoveredValue1068 = recoveredValue1152;
                              recoveredValue1069 = recoveredValue1153;
                              recoveredValue1070 = recoveredValue1154;
                              recoveredValue1071 = recoveredValue1155;
                              continue looprecoveredValue1072;
                           } else {
                              if (recoveredValue1129 == null) {
                                 com.spire.presentation.packages.sprwmb.spr_u222C__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058));
                                 com.spire.presentation.packages.sprkpb recoveredValue1156 = com.spire.presentation.packages.sprwmb.spr_u2109__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue1140), (int)(recoveredValue1062));
                                 com.spire.presentation.packages.sprkpb recoveredValue1157 = recoveredValue1156;
                                 com.spire.presentation.packages.sprwmb.spr_u2589__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                                 int recoveredValue1158 = com.spire.presentation.packages.sprwmb.spr_u25CF__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1060));
                                 int recoveredValue1159 = recoveredValue1158;
                                 int recoveredValue1160 = com.spire.presentation.packages.sprwmb.spr_u2030__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1062));
                                 int recoveredValue1161 = recoveredValue1160;
                                 int recoveredValue1162 = com.spire.presentation.packages.sprwmb.spr_u2046__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1061));
                                 int recoveredValue1163 = recoveredValue1162;
                                 int recoveredValue1164 = com.spire.presentation.packages.sprwmb.spr_u253E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1159));
                                 int recoveredValue1165 = recoveredValue1164;
                                 int recoveredValue1166 = com.spire.presentation.packages.sprwmb.spr_u00A9__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1161));
                                 int recoveredValue1167 = recoveredValue1166;
                                 int recoveredValue1168 = com.spire.presentation.packages.sprwmb.spr_u2505__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1163));
                                 int recoveredValue1169 = recoveredValue1168;
                                 com.spire.presentation.packages.sprwmb.spr_u2531__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058));
                                 int recoveredValue1170 = com.spire.presentation.packages.sprwmb.spr_u2516__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1069));
                                 int recoveredValue1171 = recoveredValue1170;
                                 int recoveredValue1172 = com.spire.presentation.packages.sprwmb.spr_u2504__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1171));
                                 int recoveredValue1173 = recoveredValue1172;
                                 com.spire.presentation.packages.sprwmb.spr_u252D__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058));
                                 java.util.Set recoveredValue1174 = ((java.security.cert.X509Certificate)(recoveredValue1129)).getCriticalExtensionOIDs();
                                 java.util.Set recoveredValue1175 = recoveredValue1174;
                                 java.util.HashSet recoveredValue1204;
                                 joinrecoveredValue1177: {
                           if (recoveredValue1174 == null) {
                                    java.util.HashSet recoveredValue1178 = new java.util.HashSet();
                                    java.util.HashSet recoveredValue1179 = recoveredValue1178;
                                    recoveredValue1204 = (java.util.HashSet)(recoveredValue1179);
                                    break joinrecoveredValue1177;
                                 } else {
                                    java.util.HashSet recoveredValue1181 = new java.util.HashSet((java.util.Collection)(recoveredValue1175));
                                    java.util.HashSet recoveredValue1182 = recoveredValue1181;
                                    java.lang.String recoveredValue1183 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                                    boolean recoveredValue1184 = ((java.util.Set)(recoveredValue1182)).remove((java.lang.Object)(recoveredValue1183));
                                    java.lang.String recoveredValue1185 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                                    boolean recoveredValue1186 = ((java.util.Set)(recoveredValue1182)).remove((java.lang.Object)(recoveredValue1185));
                                    java.lang.String recoveredValue1187 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                                    boolean recoveredValue1188 = ((java.util.Set)(recoveredValue1182)).remove((java.lang.Object)(recoveredValue1187));
                                    java.lang.String recoveredValue1189 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                                    boolean recoveredValue1190 = ((java.util.Set)(recoveredValue1182)).remove((java.lang.Object)(recoveredValue1189));
                                    java.lang.String recoveredValue1191 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                                    boolean recoveredValue1192 = ((java.util.Set)(recoveredValue1182)).remove((java.lang.Object)(recoveredValue1191));
                                    java.lang.String recoveredValue1193 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                                    boolean recoveredValue1194 = ((java.util.Set)(recoveredValue1182)).remove((java.lang.Object)(recoveredValue1193));
                                    java.lang.String recoveredValue1195 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                                    boolean recoveredValue1196 = ((java.util.Set)(recoveredValue1182)).remove((java.lang.Object)(recoveredValue1195));
                                    java.lang.String recoveredValue1197 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                                    boolean recoveredValue1198 = ((java.util.Set)(recoveredValue1182)).remove((java.lang.Object)(recoveredValue1197));
                                    java.lang.String recoveredValue1199 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                                    boolean recoveredValue1200 = ((java.util.Set)(recoveredValue1182)).remove((java.lang.Object)(recoveredValue1199));
                                    java.lang.String recoveredValue1201 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                                    boolean recoveredValue1202 = ((java.util.Set)(recoveredValue1182)).remove((java.lang.Object)(recoveredValue1201));
                                    recoveredValue1204 = (java.util.HashSet)(recoveredValue1182);
                                    break joinrecoveredValue1177;
                                 }
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_uFE34__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (java.util.Set)(recoveredValue1204), (java.util.List)(recoveredValue1048));
                                 java.security.cert.X509Certificate recoveredValue1205 = recoveredValue1129;
                                 javax.security.auth.x500.X500Principal recoveredValue1206 = com.spire.presentation.packages.sprmqa.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue1129));
                                 javax.security.auth.x500.X500Principal recoveredValue1207 = recoveredValue1206;
                                 java.security.PublicKey recoveredValue1218;
                                 tryExitrecoveredValue1208: {
                           try {
                                    java.util.List recoveredValue1209 = ((java.security.cert.CertPath)(arg0)).getCertificates();
                                    java.security.PublicKey recoveredValue1210 = com.spire.presentation.packages.sprmqa.spr_u25D0__u2019_((java.util.List)(recoveredValue1209), (int)(recoveredValue1058));
                                    java.security.PublicKey recoveredValue1211 = recoveredValue1210;
                                    recoveredValue1218 = (java.security.PublicKey)(recoveredValue1211);
                                    break tryExitrecoveredValue1208;
                                 } catch (java.security.cert.CertPathValidatorException recoveredValue1213) {
                                    java.security.cert.CertPathValidatorException recoveredValue1217 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u000e78&`%/ +;.5`9%+`1/',6`</&`0%r274 )767$|"))))), (java.lang.Throwable)(recoveredValue1213), (java.security.cert.CertPath)(arg0), (int)(recoveredValue1058));
                                    throw recoveredValue1217;
                                 }
                                 }
                                 com.spire.presentation.packages.sprije recoveredValue1219 = com.spire.presentation.packages.sprmqa.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue1218));
                                 com.spire.presentation.packages.sprije recoveredValue1220 = recoveredValue1219;
                                 com.spire.presentation.packages.sprtzd recoveredValue1221 = ((com.spire.presentation.packages.sprije)(recoveredValue1219)).spr_u250F_();
                                 com.spire.presentation.packages.sprtzd recoveredValue1222 = recoveredValue1221;
                                 com.spire.presentation.packages.spra recoveredValue1223 = ((com.spire.presentation.packages.sprije)(recoveredValue1219)).spr_u25D1_();
                                 com.spire.presentation.packages.spra recoveredValue1224 = recoveredValue1223;
                                 int recoveredValue1225 = recoveredValue1058 + (-1);
                                 int recoveredValue1226 = (int)(recoveredValue1225);
                                 com.spire.presentation.packages.sprkpb recoveredValue1227 = (com.spire.presentation.packages.sprkpb)(recoveredValue1157);
                                 int recoveredValue1228 = (int)(recoveredValue1165);
                                 int recoveredValue1229 = (int)(recoveredValue1169);
                                 int recoveredValue1230 = (int)(recoveredValue1167);
                                 java.security.PublicKey recoveredValue1231 = (java.security.PublicKey)(recoveredValue1218);
                                 javax.security.auth.x500.X500Principal recoveredValue1232 = (javax.security.auth.x500.X500Principal)(recoveredValue1207);
                                 java.security.cert.X509Certificate recoveredValue1233 = (java.security.cert.X509Certificate)(recoveredValue1205);
                                 com.spire.presentation.packages.sprije recoveredValue1234 = (com.spire.presentation.packages.sprije)(recoveredValue1220);
                                 com.spire.presentation.packages.sprtzd recoveredValue1235 = (com.spire.presentation.packages.sprtzd)(recoveredValue1222);
                                 com.spire.presentation.packages.spra recoveredValue1236 = (com.spire.presentation.packages.spra)(recoveredValue1224);
                                 int recoveredValue1237 = (int)(recoveredValue1173);
                                 java.security.cert.X509Certificate recoveredValue1238 = (java.security.cert.X509Certificate)(recoveredValue1129);
                                 int recoveredValue1239 = (int)(recoveredValue1225);
                                 recoveredValue1058 = recoveredValue1226;
                                 recoveredValue1059 = recoveredValue1227;
                                 recoveredValue1060 = recoveredValue1228;
                                 recoveredValue1061 = recoveredValue1229;
                                 recoveredValue1062 = recoveredValue1230;
                                 recoveredValue1063 = recoveredValue1231;
                                 recoveredValue1064 = recoveredValue1232;
                                 recoveredValue1065 = recoveredValue1233;
                                 recoveredValue1066 = recoveredValue1234;
                                 recoveredValue1067 = recoveredValue1235;
                                 recoveredValue1068 = recoveredValue1236;
                                 recoveredValue1069 = recoveredValue1237;
                                 recoveredValue1070 = recoveredValue1238;
                                 recoveredValue1071 = recoveredValue1239;
                                 continue looprecoveredValue1072;
                              } else {
                                 int recoveredValue1240 = ((java.security.cert.X509Certificate)(recoveredValue1129)).getVersion();
                                 if (!(recoveredValue1240 != 1)) {
                                    java.security.cert.CertPathValidatorException recoveredValue1244 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprisga.spr_u2156__u201C_((java.lang.String)(("\n].K5W2\u0018m\u0018?].L5^5[=L9K|[=V{L|Z9\u0018)K9\\|Y/\u0018\u001fy|W2]/\u0016"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)(arg0), (int)(recoveredValue1058));
                                    throw recoveredValue1244;
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_u222C__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058));
                                 com.spire.presentation.packages.sprkpb recoveredValue1245 = com.spire.presentation.packages.sprwmb.spr_u2109__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (java.util.List[])(recoveredValue66), (com.spire.presentation.packages.sprkpb)(recoveredValue1140), (int)(recoveredValue1062));
                                 com.spire.presentation.packages.sprkpb recoveredValue1246 = recoveredValue1245;
                                 com.spire.presentation.packages.sprwmb.spr_u2589__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (com.spire.presentation.packages.sprkmb)(recoveredValue89));
                                 int recoveredValue1247 = com.spire.presentation.packages.sprwmb.spr_u25CF__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1060));
                                 int recoveredValue1248 = recoveredValue1247;
                                 int recoveredValue1249 = com.spire.presentation.packages.sprwmb.spr_u2030__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1062));
                                 int recoveredValue1250 = recoveredValue1249;
                                 int recoveredValue1251 = com.spire.presentation.packages.sprwmb.spr_u2046__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1061));
                                 int recoveredValue1252 = recoveredValue1251;
                                 int recoveredValue1253 = com.spire.presentation.packages.sprwmb.spr_u253E__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1248));
                                 int recoveredValue1254 = recoveredValue1253;
                                 int recoveredValue1255 = com.spire.presentation.packages.sprwmb.spr_u00A9__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1250));
                                 int recoveredValue1256 = recoveredValue1255;
                                 int recoveredValue1257 = com.spire.presentation.packages.sprwmb.spr_u2505__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1252));
                                 int recoveredValue1258 = recoveredValue1257;
                                 com.spire.presentation.packages.sprwmb.spr_u2531__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058));
                                 int recoveredValue1259 = com.spire.presentation.packages.sprwmb.spr_u2516__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1069));
                                 int recoveredValue1260 = recoveredValue1259;
                                 int recoveredValue1261 = com.spire.presentation.packages.sprwmb.spr_u2504__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (int)(recoveredValue1260));
                                 int recoveredValue1262 = recoveredValue1261;
                                 com.spire.presentation.packages.sprwmb.spr_u252D__u2030_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058));
                                 java.util.Set recoveredValue1263 = ((java.security.cert.X509Certificate)(recoveredValue1129)).getCriticalExtensionOIDs();
                                 java.util.Set recoveredValue1264 = recoveredValue1263;
                                 java.util.HashSet recoveredValue1293;
                                 joinrecoveredValue1266: {
                           if (recoveredValue1263 == null) {
                                    java.util.HashSet recoveredValue1267 = new java.util.HashSet();
                                    java.util.HashSet recoveredValue1268 = recoveredValue1267;
                                    recoveredValue1293 = (java.util.HashSet)(recoveredValue1268);
                                    break joinrecoveredValue1266;
                                 } else {
                                    java.util.HashSet recoveredValue1270 = new java.util.HashSet((java.util.Collection)(recoveredValue1264));
                                    java.util.HashSet recoveredValue1271 = recoveredValue1270;
                                    java.lang.String recoveredValue1272 = com.spire.presentation.packages.sprwmb.spr_u2046_;
                                    boolean recoveredValue1273 = ((java.util.Set)(recoveredValue1271)).remove((java.lang.Object)(recoveredValue1272));
                                    java.lang.String recoveredValue1274 = com.spire.presentation.packages.sprwmb.spr_u201C_;
                                    boolean recoveredValue1275 = ((java.util.Set)(recoveredValue1271)).remove((java.lang.Object)(recoveredValue1274));
                                    java.lang.String recoveredValue1276 = com.spire.presentation.packages.sprwmb.spr_u2026_;
                                    boolean recoveredValue1277 = ((java.util.Set)(recoveredValue1271)).remove((java.lang.Object)(recoveredValue1276));
                                    java.lang.String recoveredValue1278 = com.spire.presentation.packages.sprwmb.spr_u00AE_;
                                    boolean recoveredValue1279 = ((java.util.Set)(recoveredValue1271)).remove((java.lang.Object)(recoveredValue1278));
                                    java.lang.String recoveredValue1280 = com.spire.presentation.packages.sprwmb.spr_u2022_;
                                    boolean recoveredValue1281 = ((java.util.Set)(recoveredValue1271)).remove((java.lang.Object)(recoveredValue1280));
                                    java.lang.String recoveredValue1282 = com.spire.presentation.packages.sprwmb.spr_u2020_;
                                    boolean recoveredValue1283 = ((java.util.Set)(recoveredValue1271)).remove((java.lang.Object)(recoveredValue1282));
                                    java.lang.String recoveredValue1284 = com.spire.presentation.packages.sprwmb.spr_uFE3B_;
                                    boolean recoveredValue1285 = ((java.util.Set)(recoveredValue1271)).remove((java.lang.Object)(recoveredValue1284));
                                    java.lang.String recoveredValue1286 = com.spire.presentation.packages.sprwmb.spr_u201D_;
                                    boolean recoveredValue1287 = ((java.util.Set)(recoveredValue1271)).remove((java.lang.Object)(recoveredValue1286));
                                    java.lang.String recoveredValue1288 = com.spire.presentation.packages.sprwmb.spr_u2122_;
                                    boolean recoveredValue1289 = ((java.util.Set)(recoveredValue1271)).remove((java.lang.Object)(recoveredValue1288));
                                    java.lang.String recoveredValue1290 = com.spire.presentation.packages.sprwmb.spr_u203B_;
                                    boolean recoveredValue1291 = ((java.util.Set)(recoveredValue1271)).remove((java.lang.Object)(recoveredValue1290));
                                    recoveredValue1293 = (java.util.HashSet)(recoveredValue1271);
                                    break joinrecoveredValue1266;
                                 }
                                 }
                                 com.spire.presentation.packages.sprwmb.spr_uFE34__u2031_((java.security.cert.CertPath)(arg0), (int)(recoveredValue1058), (java.util.Set)(recoveredValue1293), (java.util.List)(recoveredValue1048));
                                 java.security.cert.X509Certificate recoveredValue1294 = recoveredValue1129;
                                 javax.security.auth.x500.X500Principal recoveredValue1295 = com.spire.presentation.packages.sprmqa.spr_u2449__u201C_((java.security.cert.X509Certificate)(recoveredValue1129));
                                 javax.security.auth.x500.X500Principal recoveredValue1296 = recoveredValue1295;
                                 java.security.PublicKey recoveredValue1307;
                                 tryExitrecoveredValue1297: {
                           try {
                                    java.util.List recoveredValue1298 = ((java.security.cert.CertPath)(arg0)).getCertificates();
                                    java.security.PublicKey recoveredValue1299 = com.spire.presentation.packages.sprmqa.spr_u25D0__u2019_((java.util.List)(recoveredValue1298), (int)(recoveredValue1058));
                                    java.security.PublicKey recoveredValue1300 = recoveredValue1299;
                                    recoveredValue1307 = (java.security.PublicKey)(recoveredValue1300);
                                    break tryExitrecoveredValue1297;
                                 } catch (java.security.cert.CertPathValidatorException recoveredValue1302) {
                                    java.security.cert.CertPathValidatorException recoveredValue1306 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprkrl.spr_u2156__u201C_((java.lang.String)(("\u000e78&`%/ +;.5`9%+`1/',6`</&`0%r274 )767$|"))))), (java.lang.Throwable)(recoveredValue1302), (java.security.cert.CertPath)(arg0), (int)(recoveredValue1058));
                                    throw recoveredValue1306;
                                 }
                                 }
                                 com.spire.presentation.packages.sprije recoveredValue1308 = com.spire.presentation.packages.sprmqa.spr_u2121__u201C_((java.security.PublicKey)(recoveredValue1307));
                                 com.spire.presentation.packages.sprije recoveredValue1309 = recoveredValue1308;
                                 com.spire.presentation.packages.sprtzd recoveredValue1310 = ((com.spire.presentation.packages.sprije)(recoveredValue1308)).spr_u250F_();
                                 com.spire.presentation.packages.sprtzd recoveredValue1311 = recoveredValue1310;
                                 com.spire.presentation.packages.spra recoveredValue1312 = ((com.spire.presentation.packages.sprije)(recoveredValue1308)).spr_u25D1_();
                                 com.spire.presentation.packages.spra recoveredValue1313 = recoveredValue1312;
                                 int recoveredValue1314 = recoveredValue1058 + (-1);
                                 int recoveredValue1315 = (int)(recoveredValue1314);
                                 com.spire.presentation.packages.sprkpb recoveredValue1316 = (com.spire.presentation.packages.sprkpb)(recoveredValue1246);
                                 int recoveredValue1317 = (int)(recoveredValue1254);
                                 int recoveredValue1318 = (int)(recoveredValue1258);
                                 int recoveredValue1319 = (int)(recoveredValue1256);
                                 java.security.PublicKey recoveredValue1320 = (java.security.PublicKey)(recoveredValue1307);
                                 javax.security.auth.x500.X500Principal recoveredValue1321 = (javax.security.auth.x500.X500Principal)(recoveredValue1296);
                                 java.security.cert.X509Certificate recoveredValue1322 = (java.security.cert.X509Certificate)(recoveredValue1294);
                                 com.spire.presentation.packages.sprije recoveredValue1323 = (com.spire.presentation.packages.sprije)(recoveredValue1309);
                                 com.spire.presentation.packages.sprtzd recoveredValue1324 = (com.spire.presentation.packages.sprtzd)(recoveredValue1311);
                                 com.spire.presentation.packages.spra recoveredValue1325 = (com.spire.presentation.packages.spra)(recoveredValue1313);
                                 int recoveredValue1326 = (int)(recoveredValue1262);
                                 java.security.cert.X509Certificate recoveredValue1327 = (java.security.cert.X509Certificate)(recoveredValue1129);
                                 int recoveredValue1328 = (int)(recoveredValue1314);
                                 recoveredValue1058 = recoveredValue1315;
                                 recoveredValue1059 = recoveredValue1316;
                                 recoveredValue1060 = recoveredValue1317;
                                 recoveredValue1061 = recoveredValue1318;
                                 recoveredValue1062 = recoveredValue1319;
                                 recoveredValue1063 = recoveredValue1320;
                                 recoveredValue1064 = recoveredValue1321;
                                 recoveredValue1065 = recoveredValue1322;
                                 recoveredValue1066 = recoveredValue1323;
                                 recoveredValue1067 = recoveredValue1324;
                                 recoveredValue1068 = recoveredValue1325;
                                 recoveredValue1069 = recoveredValue1326;
                                 recoveredValue1070 = recoveredValue1327;
                                 recoveredValue1071 = recoveredValue1328;
                                 continue looprecoveredValue1072;
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue1329 = ((java.util.Iterator)(recoveredValue1050)).next();
                     java.security.cert.PKIXCertPathChecker recoveredValue1330 = (java.security.cert.PKIXCertPathChecker)((java.lang.Object)(recoveredValue1329));
                     ((java.security.cert.PKIXCertPathChecker)(recoveredValue1330)).init((boolean)(((0 & 1) != 0)));
                     java.util.Iterator recoveredValue1331 = (java.util.Iterator)(recoveredValue1050);
                     recoveredValue1051 = recoveredValue1331;
                     continue looprecoveredValue1052;
                  }
               }
            }
         } else {
            java.util.ArrayList recoveredValue1333 = new java.util.ArrayList();
            int recoveredValue1334 = recoveredValue68 + (1);
            ((java.lang.Object[])(recoveredValue66))[recoveredValue68] = recoveredValue1333;
            int recoveredValue1335 = (int)(recoveredValue1334);
            int recoveredValue1336 = (int)(recoveredValue1334);
            recoveredValue68 = recoveredValue1335;
            recoveredValue69 = recoveredValue1336;
            continue looprecoveredValue70;
         }
      }
   }


   public sprsrb() {
      super();
      return;
   }
}
