package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.security.cert.CRLException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CRL;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public class sprdxh {
   private static Map<URI, WeakReference<sprkl>> spr_u201D_ = Collections.synchronizedMap(new WeakHashMap<>());
   private static final int spr_u2031_ = 15000;

   public static synchronized com.spire.presentation.packages.sprkl spr_u2585__u2327_(java.security.cert.CertificateFactory arg0, java.util.Date arg1, java.net.URI arg2) throws java.io.IOException, java.security.cert.CRLException {
      java.lang.Object recoveredValue0 = null;
      java.util.Map recoveredValue1 = com.spire.presentation.packages.sprdxh.spr_u201D_;
      java.lang.Object recoveredValue2 = ((java.util.Map)(recoveredValue1)).get((java.lang.Object)(arg2));
      java.lang.ref.WeakReference recoveredValue3 = (java.lang.ref.WeakReference)((java.lang.Object)(recoveredValue2));
      java.lang.ref.WeakReference recoveredValue4 = recoveredValue3;
      if (recoveredValue3 == null) {
         if (recoveredValue0 == null) {
            java.lang.String recoveredValue5 = ((java.net.URI)(arg2)).getScheme();
            java.lang.String recoveredValue6 = " i-}";
            java.lang.String recoveredValue7 = com.spire.presentation.packages.sprsjo.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
            boolean recoveredValue8 = ((java.lang.String)(recoveredValue5)).equals((java.lang.Object)(recoveredValue7));
            if ((recoveredValue8 ? 1 : 0) == 0) {
               java.util.Collection recoveredValue9 = com.spire.presentation.packages.sprdxh.spr_u3028__u2328_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
               java.util.Collection recoveredValue10 = recoveredValue9;
               com.spire.presentation.packages.sprpoh recoveredValue14 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue10)))));
               com.spire.presentation.packages.sprpoh recoveredValue15 = recoveredValue14;
               java.util.Map recoveredValue16 = com.spire.presentation.packages.sprdxh.spr_u201D_;
               java.lang.ref.WeakReference recoveredValue18 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue15));
               java.lang.Object recoveredValue19 = ((java.util.Map)(recoveredValue16)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue18));
               return (com.spire.presentation.packages.sprkl)(recoveredValue15);
            } else {
               java.util.Collection recoveredValue20 = com.spire.presentation.packages.sprdxh.spr_u2156__u2327_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
               java.util.Collection recoveredValue21 = recoveredValue20;
               com.spire.presentation.packages.sprpoh recoveredValue25 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue21)))));
               com.spire.presentation.packages.sprpoh recoveredValue26 = recoveredValue25;
               java.util.Map recoveredValue27 = com.spire.presentation.packages.sprdxh.spr_u201D_;
               java.lang.ref.WeakReference recoveredValue29 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue26));
               java.lang.Object recoveredValue30 = ((java.util.Map)(recoveredValue27)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue29));
               return (com.spire.presentation.packages.sprkl)(recoveredValue26);
            }
         } else {
            int recoveredValue31 = 0;
            java.util.Collection recoveredValue32 = ((com.spire.presentation.packages.sprkl)(recoveredValue0)).spr_u2159_((com.spire.presentation.packages.sprhd)(null));
            java.util.Iterator recoveredValue33 = ((java.util.Collection)(recoveredValue32)).iterator();
            java.util.Iterator recoveredValue34 = recoveredValue33;
            int recoveredValue35 = (int)(recoveredValue31);
            looprecoveredValue36: while (true) {
               boolean recoveredValue37 = ((java.util.Iterator)(recoveredValue34)).hasNext();
               if ((recoveredValue37 ? 1 : 0) == 0) {
                  if (!(recoveredValue35 != 0)) {
                     return (com.spire.presentation.packages.sprkl)((com.spire.presentation.packages.sprkl)(recoveredValue0));
                  }
                  java.lang.String recoveredValue38 = ((java.net.URI)(arg2)).getScheme();
                  java.lang.String recoveredValue39 = " i-}";
                  java.lang.String recoveredValue40 = com.spire.presentation.packages.sprsjo.spr_u2156__u201C_((java.lang.String)(recoveredValue39));
                  boolean recoveredValue41 = ((java.lang.String)(recoveredValue38)).equals((java.lang.Object)(recoveredValue40));
                  if ((recoveredValue41 ? 1 : 0) == 0) {
                     java.util.Collection recoveredValue42 = com.spire.presentation.packages.sprdxh.spr_u3028__u2328_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
                     java.util.Collection recoveredValue43 = recoveredValue42;
                     com.spire.presentation.packages.sprpoh recoveredValue47 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue43)))));
                     com.spire.presentation.packages.sprpoh recoveredValue48 = recoveredValue47;
                     java.util.Map recoveredValue49 = com.spire.presentation.packages.sprdxh.spr_u201D_;
                     java.lang.ref.WeakReference recoveredValue51 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue48));
                     java.lang.Object recoveredValue52 = ((java.util.Map)(recoveredValue49)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue51));
                     return (com.spire.presentation.packages.sprkl)(recoveredValue48);
                  } else {
                     java.util.Collection recoveredValue53 = com.spire.presentation.packages.sprdxh.spr_u2156__u2327_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
                     java.util.Collection recoveredValue54 = recoveredValue53;
                     com.spire.presentation.packages.sprpoh recoveredValue58 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue54)))));
                     com.spire.presentation.packages.sprpoh recoveredValue59 = recoveredValue58;
                     java.util.Map recoveredValue60 = com.spire.presentation.packages.sprdxh.spr_u201D_;
                     java.lang.ref.WeakReference recoveredValue62 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue59));
                     java.lang.Object recoveredValue63 = ((java.util.Map)(recoveredValue60)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue62));
                     return (com.spire.presentation.packages.sprkl)(recoveredValue59);
                  }
               } else {
                  java.lang.Object recoveredValue64 = ((java.util.Iterator)(recoveredValue34)).next();
                  java.security.cert.X509CRL recoveredValue65 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue64));
                  java.util.Date recoveredValue66 = ((java.security.cert.X509CRL)(recoveredValue65)).getNextUpdate();
                  java.util.Date recoveredValue67 = recoveredValue66;
                  if (recoveredValue66 == null) {
                     int recoveredValue68 = (int)(recoveredValue35);
                     recoveredValue35 = recoveredValue68;
                     continue looprecoveredValue36;
                  } else {
                     boolean recoveredValue69 = ((java.util.Date)(recoveredValue67)).before((java.util.Date)(arg1));
                     if ((recoveredValue69 ? 1 : 0) == 0) {
                        int recoveredValue70 = (int)(recoveredValue35);
                        recoveredValue35 = recoveredValue70;
                        continue looprecoveredValue36;
                     } else {
                        int recoveredValue71 = 1;
                        if (!(1 != 0)) {
                           return (com.spire.presentation.packages.sprkl)((com.spire.presentation.packages.sprkl)(recoveredValue0));
                        }
                        java.lang.String recoveredValue72 = ((java.net.URI)(arg2)).getScheme();
                        java.lang.String recoveredValue73 = " i-}";
                        java.lang.String recoveredValue74 = com.spire.presentation.packages.sprsjo.spr_u2156__u201C_((java.lang.String)(recoveredValue73));
                        boolean recoveredValue75 = ((java.lang.String)(recoveredValue72)).equals((java.lang.Object)(recoveredValue74));
                        if ((recoveredValue75 ? 1 : 0) == 0) {
                           java.util.Collection recoveredValue76 = com.spire.presentation.packages.sprdxh.spr_u3028__u2328_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
                           java.util.Collection recoveredValue77 = recoveredValue76;
                           com.spire.presentation.packages.sprpoh recoveredValue81 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue77)))));
                           com.spire.presentation.packages.sprpoh recoveredValue82 = recoveredValue81;
                           java.util.Map recoveredValue83 = com.spire.presentation.packages.sprdxh.spr_u201D_;
                           java.lang.ref.WeakReference recoveredValue85 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue82));
                           java.lang.Object recoveredValue86 = ((java.util.Map)(recoveredValue83)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue85));
                           return (com.spire.presentation.packages.sprkl)(recoveredValue82);
                        } else {
                           java.util.Collection recoveredValue87 = com.spire.presentation.packages.sprdxh.spr_u2156__u2327_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
                           java.util.Collection recoveredValue88 = recoveredValue87;
                           com.spire.presentation.packages.sprpoh recoveredValue92 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue88)))));
                           com.spire.presentation.packages.sprpoh recoveredValue93 = recoveredValue92;
                           java.util.Map recoveredValue94 = com.spire.presentation.packages.sprdxh.spr_u201D_;
                           java.lang.ref.WeakReference recoveredValue96 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue93));
                           java.lang.Object recoveredValue97 = ((java.util.Map)(recoveredValue94)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue96));
                           return (com.spire.presentation.packages.sprkl)(recoveredValue93);
                        }
                     }
                  }
               }
            }
         }
      } else {
         java.lang.Object recoveredValue98 = ((java.lang.ref.WeakReference)(recoveredValue4)).get();
         com.spire.presentation.packages.sprkl recoveredValue99 = (com.spire.presentation.packages.sprkl)((java.lang.Object)(recoveredValue98));
         com.spire.presentation.packages.sprkl recoveredValue100 = recoveredValue99;
         if (recoveredValue100 == null) {
            java.lang.String recoveredValue101 = ((java.net.URI)(arg2)).getScheme();
            java.lang.String recoveredValue102 = " i-}";
            java.lang.String recoveredValue103 = com.spire.presentation.packages.sprsjo.spr_u2156__u201C_((java.lang.String)(recoveredValue102));
            boolean recoveredValue104 = ((java.lang.String)(recoveredValue101)).equals((java.lang.Object)(recoveredValue103));
            if ((recoveredValue104 ? 1 : 0) == 0) {
               java.util.Collection recoveredValue105 = com.spire.presentation.packages.sprdxh.spr_u3028__u2328_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
               java.util.Collection recoveredValue106 = recoveredValue105;
               com.spire.presentation.packages.sprpoh recoveredValue110 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue106)))));
               com.spire.presentation.packages.sprpoh recoveredValue111 = recoveredValue110;
               java.util.Map recoveredValue112 = com.spire.presentation.packages.sprdxh.spr_u201D_;
               java.lang.ref.WeakReference recoveredValue114 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue111));
               java.lang.Object recoveredValue115 = ((java.util.Map)(recoveredValue112)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue114));
               return (com.spire.presentation.packages.sprkl)(recoveredValue111);
            } else {
               java.util.Collection recoveredValue116 = com.spire.presentation.packages.sprdxh.spr_u2156__u2327_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
               java.util.Collection recoveredValue117 = recoveredValue116;
               com.spire.presentation.packages.sprpoh recoveredValue121 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue117)))));
               com.spire.presentation.packages.sprpoh recoveredValue122 = recoveredValue121;
               java.util.Map recoveredValue123 = com.spire.presentation.packages.sprdxh.spr_u201D_;
               java.lang.ref.WeakReference recoveredValue125 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue122));
               java.lang.Object recoveredValue126 = ((java.util.Map)(recoveredValue123)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue125));
               return (com.spire.presentation.packages.sprkl)(recoveredValue122);
            }
         } else {
            int recoveredValue127 = 0;
            java.util.Collection recoveredValue128 = ((com.spire.presentation.packages.sprkl)(recoveredValue100)).spr_u2159_((com.spire.presentation.packages.sprhd)(null));
            java.util.Iterator recoveredValue129 = ((java.util.Collection)(recoveredValue128)).iterator();
            java.util.Iterator recoveredValue130 = recoveredValue129;
            int recoveredValue131 = (int)(recoveredValue127);
            looprecoveredValue132: while (true) {
               boolean recoveredValue133 = ((java.util.Iterator)(recoveredValue130)).hasNext();
               if ((recoveredValue133 ? 1 : 0) == 0) {
                  if (!(recoveredValue131 != 0)) {
                     return (com.spire.presentation.packages.sprkl)(recoveredValue100);
                  }
                  java.lang.String recoveredValue134 = ((java.net.URI)(arg2)).getScheme();
                  java.lang.String recoveredValue135 = " i-}";
                  java.lang.String recoveredValue136 = com.spire.presentation.packages.sprsjo.spr_u2156__u201C_((java.lang.String)(recoveredValue135));
                  boolean recoveredValue137 = ((java.lang.String)(recoveredValue134)).equals((java.lang.Object)(recoveredValue136));
                  if ((recoveredValue137 ? 1 : 0) == 0) {
                     java.util.Collection recoveredValue138 = com.spire.presentation.packages.sprdxh.spr_u3028__u2328_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
                     java.util.Collection recoveredValue139 = recoveredValue138;
                     com.spire.presentation.packages.sprpoh recoveredValue143 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue139)))));
                     com.spire.presentation.packages.sprpoh recoveredValue144 = recoveredValue143;
                     java.util.Map recoveredValue145 = com.spire.presentation.packages.sprdxh.spr_u201D_;
                     java.lang.ref.WeakReference recoveredValue147 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue144));
                     java.lang.Object recoveredValue148 = ((java.util.Map)(recoveredValue145)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue147));
                     return (com.spire.presentation.packages.sprkl)(recoveredValue144);
                  } else {
                     java.util.Collection recoveredValue149 = com.spire.presentation.packages.sprdxh.spr_u2156__u2327_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
                     java.util.Collection recoveredValue150 = recoveredValue149;
                     com.spire.presentation.packages.sprpoh recoveredValue154 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue150)))));
                     com.spire.presentation.packages.sprpoh recoveredValue155 = recoveredValue154;
                     java.util.Map recoveredValue156 = com.spire.presentation.packages.sprdxh.spr_u201D_;
                     java.lang.ref.WeakReference recoveredValue158 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue155));
                     java.lang.Object recoveredValue159 = ((java.util.Map)(recoveredValue156)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue158));
                     return (com.spire.presentation.packages.sprkl)(recoveredValue155);
                  }
               } else {
                  java.lang.Object recoveredValue160 = ((java.util.Iterator)(recoveredValue130)).next();
                  java.security.cert.X509CRL recoveredValue161 = (java.security.cert.X509CRL)((java.lang.Object)(recoveredValue160));
                  java.util.Date recoveredValue162 = ((java.security.cert.X509CRL)(recoveredValue161)).getNextUpdate();
                  java.util.Date recoveredValue163 = recoveredValue162;
                  if (recoveredValue162 == null) {
                     int recoveredValue164 = (int)(recoveredValue131);
                     recoveredValue131 = recoveredValue164;
                     continue looprecoveredValue132;
                  } else {
                     boolean recoveredValue165 = ((java.util.Date)(recoveredValue163)).before((java.util.Date)(arg1));
                     if ((recoveredValue165 ? 1 : 0) == 0) {
                        int recoveredValue166 = (int)(recoveredValue131);
                        recoveredValue131 = recoveredValue166;
                        continue looprecoveredValue132;
                     } else {
                        int recoveredValue167 = 1;
                        if (!(1 != 0)) {
                           return (com.spire.presentation.packages.sprkl)(recoveredValue100);
                        }
                        java.lang.String recoveredValue168 = ((java.net.URI)(arg2)).getScheme();
                        java.lang.String recoveredValue169 = " i-}";
                        java.lang.String recoveredValue170 = com.spire.presentation.packages.sprsjo.spr_u2156__u201C_((java.lang.String)(recoveredValue169));
                        boolean recoveredValue171 = ((java.lang.String)(recoveredValue168)).equals((java.lang.Object)(recoveredValue170));
                        if ((recoveredValue171 ? 1 : 0) == 0) {
                           java.util.Collection recoveredValue172 = com.spire.presentation.packages.sprdxh.spr_u3028__u2328_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
                           java.util.Collection recoveredValue173 = recoveredValue172;
                           com.spire.presentation.packages.sprpoh recoveredValue177 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue173)))));
                           com.spire.presentation.packages.sprpoh recoveredValue178 = recoveredValue177;
                           java.util.Map recoveredValue179 = com.spire.presentation.packages.sprdxh.spr_u201D_;
                           java.lang.ref.WeakReference recoveredValue181 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue178));
                           java.lang.Object recoveredValue182 = ((java.util.Map)(recoveredValue179)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue181));
                           return (com.spire.presentation.packages.sprkl)(recoveredValue178);
                        } else {
                           java.util.Collection recoveredValue183 = com.spire.presentation.packages.sprdxh.spr_u2156__u2327_((java.security.cert.CertificateFactory)(arg0), (java.net.URI)(arg2));
                           java.util.Collection recoveredValue184 = recoveredValue183;
                           com.spire.presentation.packages.sprpoh recoveredValue188 = new com.spire.presentation.packages.sprpoh((com.spire.presentation.packages.sprug)((new com.spire.presentation.packages.sprtul((java.util.Collection)(recoveredValue184)))));
                           com.spire.presentation.packages.sprpoh recoveredValue189 = recoveredValue188;
                           java.util.Map recoveredValue190 = com.spire.presentation.packages.sprdxh.spr_u201D_;
                           java.lang.ref.WeakReference recoveredValue192 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue189));
                           java.lang.Object recoveredValue193 = ((java.util.Map)(recoveredValue190)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue192));
                           return (com.spire.presentation.packages.sprkl)(recoveredValue189);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static java.util.Collection spr_u3028__u2328_(java.security.cert.CertificateFactory arg0, java.net.URI arg1) throws java.io.IOException, java.security.cert.CRLException {
      java.net.URL recoveredValue0 = ((java.net.URI)(arg1)).toURL();
      java.net.URLConnection recoveredValue1 = ((java.net.URL)(recoveredValue0)).openConnection();
      java.net.HttpURLConnection recoveredValue2 = (java.net.HttpURLConnection)(recoveredValue1);
      java.net.HttpURLConnection recoveredValue3 = recoveredValue2;
      ((java.net.HttpURLConnection)(recoveredValue3)).setConnectTimeout((int)(15000));
      ((java.net.HttpURLConnection)(recoveredValue3)).setReadTimeout((int)(15000));
      java.io.InputStream recoveredValue6 = ((java.net.HttpURLConnection)(recoveredValue3)).getInputStream();
      java.io.InputStream recoveredValue7 = recoveredValue6;
      java.util.Collection recoveredValue8 = ((java.security.cert.CertificateFactory)(arg0)).generateCRLs((java.io.InputStream)(recoveredValue7));
      ((java.io.InputStream)(recoveredValue7)).close();
      return (java.util.Collection)(recoveredValue8);
   }

   private static java.util.Collection spr_u2156__u2327_(java.security.cert.CertificateFactory arg0, java.net.URI arg1) throws java.io.IOException, java.security.cert.CRLException {
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      java.util.Hashtable recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "![=[eT*W\"T,\u0014-[(N$H2\u0014\"T\"N\"['";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue5 = "com.sun.jndi.ldap.LdapCtxFactory";
      java.lang.Object recoveredValue6 = ((java.util.Map)(recoveredValue1)).put((java.lang.Object)(recoveredValue4), (java.lang.Object)(recoveredValue5));
      java.lang.String recoveredValue7 = "&l:lbc-`%c+#<\u007f#{%i)\u007fbx>a";
      java.lang.String recoveredValue8 = com.spire.presentation.packages.sprsjo.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
      java.lang.String recoveredValue9 = ((java.net.URI)(arg1)).toString();
      java.lang.Object recoveredValue10 = ((java.util.Map)(recoveredValue2)).put((java.lang.Object)(recoveredValue8), (java.lang.Object)(recoveredValue9));
      java.lang.Object recoveredValue11 = null;
      byte[] recoveredValue38;
      javax.naming.directory.InitialDirContext recoveredValue39;
      tryExitrecoveredValue12: {
try {
         javax.naming.directory.InitialDirContext recoveredValue15 = new javax.naming.directory.InitialDirContext((java.util.Hashtable)(((java.util.Hashtable)((java.lang.Object)(recoveredValue2)))));
         javax.naming.directory.InitialDirContext recoveredValue16 = recoveredValue15;
         java.lang.String recoveredValue17 = "";
         javax.naming.directory.Attributes recoveredValue18 = ((javax.naming.directory.DirContext)(recoveredValue15)).getAttributes((java.lang.String)(recoveredValue17));
         java.lang.String recoveredValue19 = "Y.H?S-S([?_\u0019_=U([?S$T\u0007S8NpX\"T*H2";
         java.lang.String recoveredValue20 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
         javax.naming.directory.Attribute recoveredValue21 = ((javax.naming.directory.Attributes)(recoveredValue18)).get((java.lang.String)(recoveredValue20));
         java.lang.Object recoveredValue22 = ((javax.naming.directory.Attribute)(recoveredValue21)).get();
         byte[] recoveredValue23 = (byte[])((java.lang.Object)(recoveredValue22));
         byte[] recoveredValue24 = (byte[])((java.lang.Object)(recoveredValue23));
         byte[] recoveredValue25 = recoveredValue24;
         recoveredValue38 = (byte[])(recoveredValue25);
recoveredValue39 = (javax.naming.directory.InitialDirContext)(recoveredValue16);
         break tryExitrecoveredValue12;
      } catch (javax.naming.NamingException recoveredValue27) {
         java.security.cert.CRLException recoveredValue37 = new java.security.cert.CRLException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsjo.spr_u2156__u201C_((java.lang.String)(("d?~9hln#c\"h/y%c+-8bv-"))))))))).append((java.lang.String)((((java.net.URI)(arg1)).toString())))))).toString())), (java.lang.Throwable)(recoveredValue27));
         throw recoveredValue37;
      }
      }
      if (recoveredValue38 == null) {
         java.security.cert.CRLException recoveredValue48 = new java.security.cert.CRLException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(("T$\u001a\bh\u0007\u001a9_?O9T.^k\\9U&\u0000k"))))))))).append((java.lang.Object)(arg1))))).toString())));
         throw recoveredValue48;
      } else {
         int recoveredValue49 = recoveredValue38.length;
         if (!(recoveredValue49 != 0)) {
            java.security.cert.CRLException recoveredValue58 = new java.security.cert.CRLException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(("T$\u001a\bh\u0007\u001a9_?O9T.^k\\9U&\u0000k"))))))))).append((java.lang.Object)(arg1))))).toString())));
            throw recoveredValue58;
         }
         java.io.ByteArrayInputStream recoveredValue60 = new java.io.ByteArrayInputStream((byte[])(recoveredValue38));
         java.util.Collection recoveredValue61 = ((java.security.cert.CertificateFactory)(arg0)).generateCRLs((java.io.InputStream)(recoveredValue60));
         return (java.util.Collection)(recoveredValue61);
      }
   }
}
