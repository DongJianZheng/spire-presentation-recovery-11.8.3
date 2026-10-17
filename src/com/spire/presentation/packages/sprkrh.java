package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.security.cert.CertPathValidatorException;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import sun.security.x509.Extension;

public class sprkrh {
   private static final int spr_u203C_ = 15000;
   private static Map<URI, WeakReference<Map<sprssm, sprmom>>> spr_u201D_ = Collections.synchronizedMap(new WeakHashMap<>());
   private static final int spr_u2031_ = 32768;

   public static com.spire.presentation.packages.sprmom spr_u2515__u233E_(com.spire.presentation.packages.sprssm arg0, com.spire.presentation.packages.sprwzj arg1, java.net.URI arg2, java.security.cert.X509Certificate arg3, java.util.List<sun.security.x509.Extension> arg4, com.spire.presentation.packages.sprrr arg5) throws java.security.cert.CertPathValidatorException {
      java.lang.Object recoveredValue0 = null;
      java.util.Map recoveredValue1 = com.spire.presentation.packages.sprkrh.spr_u201D_;
      java.lang.Object recoveredValue2 = ((java.util.Map)(recoveredValue1)).get((java.lang.Object)(arg2));
      java.lang.ref.WeakReference recoveredValue3 = (java.lang.ref.WeakReference)((java.lang.Object)(recoveredValue2));
      java.lang.ref.WeakReference recoveredValue4 = recoveredValue3;
      java.util.Map recoveredValue11;
      joinrecoveredValue5: {
if (recoveredValue3 == null) {
         recoveredValue11 = (java.util.Map)((java.util.Map)(recoveredValue0));
         break joinrecoveredValue5;
      } else {
         java.lang.Object recoveredValue7 = ((java.lang.ref.WeakReference)(recoveredValue4)).get();
         java.util.Map recoveredValue8 = (java.util.Map)((java.lang.Object)(recoveredValue7));
         java.util.Map recoveredValue9 = recoveredValue8;
         recoveredValue11 = (java.util.Map)(recoveredValue9);
         break joinrecoveredValue5;
      }
      }
      if (recoveredValue11 == null) {
         java.net.URL recoveredValue29;
         tryExitrecoveredValue12: {
   try {
            java.net.URL recoveredValue13 = ((java.net.URI)(arg2)).toURL();
            java.net.URL recoveredValue14 = recoveredValue13;
            recoveredValue29 = (java.net.URL)(recoveredValue14);
            break tryExitrecoveredValue12;
         } catch (java.net.MalformedURLException recoveredValue16) {
            java.security.cert.CertPathValidatorException recoveredValue28 = new java.security.cert.CertPathValidatorException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(("Z\u0004W\rP\fL\u0019X\u001fP\u0004WK\\\u0019K\u0004KQ\u0019"))))))))).append((java.lang.String)((((java.net.MalformedURLException)(recoveredValue16)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue16), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
            throw recoveredValue28;
         }
         }
         com.spire.presentation.packages.sprrvm recoveredValue31 = new com.spire.presentation.packages.sprrvm();
         com.spire.presentation.packages.sprrvm recoveredValue32 = recoveredValue31;
         com.spire.presentation.packages.sprpsm recoveredValue34 = new com.spire.presentation.packages.sprpsm((com.spire.presentation.packages.sprssm)(arg0), (com.spire.presentation.packages.sprhgm)(null));
         ((com.spire.presentation.packages.sprrvm)(recoveredValue32)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue34));
         java.util.List recoveredValue35 = arg4;
         com.spire.presentation.packages.sprrvm recoveredValue37 = new com.spire.presentation.packages.sprrvm();
         com.spire.presentation.packages.sprrvm recoveredValue38 = recoveredValue37;
         java.lang.Object recoveredValue39 = null;
         int recoveredValue40 = 0;
         byte[] recoveredValue41 = (byte[])((byte[])(recoveredValue39));
         int recoveredValue42 = (int)(recoveredValue40);
         int recoveredValue43 = (int)(0);
         looprecoveredValue44: while (true) {
            int recoveredValue45 = ((java.util.List)(recoveredValue35)).size();
            if (recoveredValue43 == recoveredValue45) {
               com.spire.presentation.packages.sprtpm recoveredValue52 = new com.spire.presentation.packages.sprtpm((com.spire.presentation.packages.sprigm)(null), (com.spire.presentation.packages.sprszm)((new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue32)))), (com.spire.presentation.packages.sprhgm)((com.spire.presentation.packages.sprhgm.spr_u2531__u201C_((java.lang.Object)((new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue38))))))));
               com.spire.presentation.packages.sprtpm recoveredValue53 = recoveredValue52;
               java.lang.Object recoveredValue54 = null;
               try {
                  com.spire.presentation.packages.sprwrm recoveredValue56 = new com.spire.presentation.packages.sprwrm((com.spire.presentation.packages.sprtpm)(recoveredValue53), (com.spire.presentation.packages.sprglm)((com.spire.presentation.packages.sprglm)(recoveredValue54)));
                  byte[] recoveredValue57 = ((com.spire.presentation.packages.sprwrm)(recoveredValue56)).spr_u2018_();
                  byte[] recoveredValue58 = recoveredValue57;
                  java.net.URLConnection recoveredValue59 = ((java.net.URL)(recoveredValue29)).openConnection();
                  java.net.HttpURLConnection recoveredValue60 = (java.net.HttpURLConnection)((java.lang.Object)(recoveredValue59));
                  java.net.HttpURLConnection recoveredValue61 = recoveredValue60;
                  java.lang.String recoveredValue62 = "(V\u0005M\u000eW\u001f\u0014\u0007\\\u0005^\u001fQ";
                  java.lang.String recoveredValue63 = "(V\u0005M\u000eW\u001f\u0014\u001f@\u001b\\";
                  java.lang.String recoveredValue64 = "R7Q,";
                  ((java.net.HttpURLConnection)(recoveredValue61)).setConnectTimeout((int)(15000));
                  ((java.net.HttpURLConnection)(recoveredValue61)).setReadTimeout((int)(15000));
                  ((java.net.HttpURLConnection)(recoveredValue61)).setDoOutput((boolean)(((1 & 1) != 0)));
                  ((java.net.HttpURLConnection)(recoveredValue61)).setDoInput((boolean)(((1 & 1) != 0)));
                  java.lang.String recoveredValue65 = com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(recoveredValue64));
                  ((java.net.HttpURLConnection)(recoveredValue61)).setRequestMethod((java.lang.String)(recoveredValue65));
                  java.lang.String recoveredValue66 = com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(recoveredValue63));
                  java.lang.String recoveredValue67 = "c\br\u0014k\u001bc\fk\u0017lWm\u001bq\b/\ng\tw\u001dq\f";
                  java.lang.String recoveredValue68 = com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(recoveredValue67));
                  ((java.net.HttpURLConnection)(recoveredValue61)).setRequestProperty((java.lang.String)(recoveredValue66), (java.lang.String)(recoveredValue68));
                  java.lang.String recoveredValue69 = com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(recoveredValue62));
                  int recoveredValue70 = recoveredValue58.length;
                  java.lang.String recoveredValue71 = java.lang.String.valueOf((int)(recoveredValue70));
                  ((java.net.HttpURLConnection)(recoveredValue61)).setRequestProperty((java.lang.String)(recoveredValue69), (java.lang.String)(recoveredValue71));
                  java.io.OutputStream recoveredValue72 = ((java.net.HttpURLConnection)(recoveredValue61)).getOutputStream();
                  ((java.io.OutputStream)(recoveredValue72)).write((byte[])(recoveredValue58));
                  ((java.io.OutputStream)(recoveredValue72)).flush();
                  java.io.InputStream recoveredValue73 = ((java.net.HttpURLConnection)(recoveredValue61)).getInputStream();
                  java.io.InputStream recoveredValue74 = recoveredValue73;
                  int recoveredValue75 = ((java.net.HttpURLConnection)(recoveredValue61)).getContentLength();
                  int recoveredValue76 = recoveredValue75;
                  int recoveredValue81;
                  joinrecoveredValue77: {
            if (recoveredValue75 >= 0) {
                     recoveredValue81 = (int)(recoveredValue76);
                     break joinrecoveredValue77;
                  } else {
                     int recoveredValue79 = 32768;
                     recoveredValue81 = (int)(recoveredValue79);
                     break joinrecoveredValue77;
                  }
                  }
                  byte[] recoveredValue82 = com.spire.presentation.packages.sprkqe.spr_u232E__u2021_((java.io.InputStream)(recoveredValue74), (int)(recoveredValue81));
                  com.spire.presentation.packages.sprmom recoveredValue83 = com.spire.presentation.packages.sprmom.spr_u2531__u201C_((java.lang.Object)(recoveredValue82));
                  com.spire.presentation.packages.sprmom recoveredValue84 = recoveredValue83;
                  com.spire.presentation.packages.sprivm recoveredValue85 = ((com.spire.presentation.packages.sprmom)(recoveredValue84)).spr_u2529__u21C6_();
                  int recoveredValue86 = ((com.spire.presentation.packages.sprivm)(recoveredValue85)).spr_u25A9__u2500_();
                  if (!(0 != recoveredValue86)) {
                     int recoveredValue87 = 0;
                     com.spire.presentation.packages.sprlom recoveredValue88 = ((com.spire.presentation.packages.sprmom)(recoveredValue84)).spr_u252C__u21C7_();
                     com.spire.presentation.packages.sprlom recoveredValue89 = com.spire.presentation.packages.sprlom.spr_u2531__u201C_((java.lang.Object)(recoveredValue88));
                     com.spire.presentation.packages.sprlom recoveredValue90 = recoveredValue89;
                     com.spire.presentation.packages.sprlem recoveredValue91 = ((com.spire.presentation.packages.sprlom)(recoveredValue89)).spr_u2595__u21C7_();
                     com.spire.presentation.packages.sprlem recoveredValue92 = com.spire.presentation.packages.spriu.spr_u00B6_;
                     boolean recoveredValue93 = ((com.spire.presentation.packages.sprlem)(recoveredValue91)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue92));
                     int recoveredValue102;
                     joinrecoveredValue94: {
               if ((recoveredValue93 ? 1 : 0) == 0) {
                        recoveredValue102 = (int)(recoveredValue87);
                        break joinrecoveredValue94;
                     } else {
                        com.spire.presentation.packages.sproug recoveredValue96 = ((com.spire.presentation.packages.sprlom)(recoveredValue90)).spr_u2502__uFE34_();
                        byte[] recoveredValue97 = ((com.spire.presentation.packages.sproug)(recoveredValue96)).spr_u222D__u21C6_();
                        com.spire.presentation.packages.sprzmm recoveredValue98 = com.spire.presentation.packages.sprzmm.spr_u2531__u201C_((java.lang.Object)(recoveredValue97));
                        boolean recoveredValue99 = com.spire.presentation.packages.sprlyh.spr_u253A__u233E_((com.spire.presentation.packages.sprzmm)(recoveredValue98), (com.spire.presentation.packages.sprwzj)(arg1), (byte[])(recoveredValue41), (java.security.cert.X509Certificate)(arg3), (com.spire.presentation.packages.sprrr)(arg5));
                        boolean recoveredValue100 = recoveredValue99;
                        recoveredValue102 = (int)((recoveredValue100 ? 1 : 0));
                        break joinrecoveredValue94;
                     }
                     }
                     if (!(recoveredValue102 != 0)) {
                        java.security.cert.CertPathValidatorException recoveredValue108 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(("M;Q(\"\ng\u000br\u0017l\u000bgXd\u0019k\u0014g\u001c\"\fmXt\u0019n\u0011f\u0019v\u001d"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
                        throw recoveredValue108;
                     }
                     java.util.Map recoveredValue109 = com.spire.presentation.packages.sprkrh.spr_u201D_;
                     java.lang.Object recoveredValue110 = ((java.util.Map)(recoveredValue109)).get((java.lang.Object)(arg2));
                     java.lang.ref.WeakReference recoveredValue111 = (java.lang.ref.WeakReference)((java.lang.Object)(recoveredValue110));
                     java.lang.ref.WeakReference recoveredValue112 = recoveredValue111;
                     if (!(recoveredValue111 == null)) {
                        java.lang.Object recoveredValue113 = ((java.lang.ref.WeakReference)(recoveredValue112)).get();
                        java.util.Map recoveredValue114 = (java.util.Map)((java.lang.Object)(recoveredValue113));
                        java.util.Map recoveredValue115 = recoveredValue114;
                        java.lang.Object recoveredValue116 = ((java.util.Map)(recoveredValue114)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue84));
                        return (com.spire.presentation.packages.sprmom)(recoveredValue84);
                     }
                     java.util.HashMap recoveredValue118 = new java.util.HashMap();
                     java.util.HashMap recoveredValue119 = recoveredValue118;
                     java.lang.Object recoveredValue120 = ((java.util.Map)(recoveredValue118)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue84));
                     java.util.Map recoveredValue121 = com.spire.presentation.packages.sprkrh.spr_u201D_;
                     java.lang.ref.WeakReference recoveredValue123 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue119));
                     java.lang.Object recoveredValue124 = ((java.util.Map)(recoveredValue121)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue123));
                     return (com.spire.presentation.packages.sprmom)(recoveredValue84);
                  }
                  java.security.cert.CertPathValidatorException recoveredValue137 = new java.security.cert.CertPathValidatorException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(("v(j;\u0019\u0019\\\u0018I\u0004W\u000f\\\u0019\u0019\rX\u0002U\u000e]Q\u0019"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprivm)((((com.spire.presentation.packages.sprmom)(recoveredValue84)).spr_u2529__u21C6_()))).spr_u2540_())))))).toString())), (java.lang.Throwable)(null), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
                  throw recoveredValue137;
               } catch (java.io.IOException recoveredValue138) {
                  java.security.cert.CertPathValidatorException recoveredValue150 = new java.security.cert.CertPathValidatorException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(("\u001bm\u0016d\u0011e\rp\u0019v\u0011m\u0016\"\u001dp\nm\n8X"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue138)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue138), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
                  throw recoveredValue150;
               }
            } else {
               java.lang.Object recoveredValue151 = ((java.util.List)(recoveredValue35)).get((int)(recoveredValue42));
               sun.security.x509.Extension recoveredValue152 = (sun.security.x509.Extension)((java.lang.Object)(recoveredValue151));
               sun.security.x509.Extension recoveredValue153 = recoveredValue152;
               byte[] recoveredValue154 = ((sun.security.x509.Extension)(recoveredValue152)).getExtensionValue();
               byte[] recoveredValue155 = recoveredValue154;
               com.spire.presentation.packages.sprlem recoveredValue156 = com.spire.presentation.packages.spriu.spr_u2031_;
               java.lang.String recoveredValue157 = ((com.spire.presentation.packages.sprlem)(recoveredValue156)).spr_u2539__u2018_();
               sun.security.util.ObjectIdentifier recoveredValue158 = ((sun.security.x509.Extension)(recoveredValue153)).getExtensionId();
               boolean recoveredValue159 = ((java.lang.String)(recoveredValue157)).equals((java.lang.Object)(recoveredValue158));
               byte[] recoveredValue164;
               joinrecoveredValue160: {
         if ((recoveredValue159 ? 1 : 0) == 0) {
                  recoveredValue164 = (byte[])(recoveredValue41);
                  break joinrecoveredValue160;
               } else {
                  byte[] recoveredValue162 = recoveredValue155;
                  recoveredValue164 = (byte[])(recoveredValue162);
                  break joinrecoveredValue160;
               }
               }
               com.spire.presentation.packages.sprlem recoveredValue169;
               boolean recoveredValue170;
               int recoveredValue171;
               com.spire.presentation.packages.sprrdm recoveredValue172 = new com.spire.presentation.packages.sprrdm((switch (0) { default -> {
                  recoveredValue169 = new com.spire.presentation.packages.sprlem((java.lang.String)((((sun.security.util.ObjectIdentifier)((((sun.security.x509.Extension)(recoveredValue153)).getExtensionId()))).toString())));
                  recoveredValue170 = ((sun.security.x509.Extension)(recoveredValue153)).isCritical();
                  recoveredValue171 = recoveredValue42 + (1);
                  yield (com.spire.presentation.packages.sprlem)(recoveredValue169);
               } }), (boolean)(recoveredValue170), (byte[])(recoveredValue155));
               ((com.spire.presentation.packages.sprrvm)(recoveredValue38)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue172));
               byte[] recoveredValue173 = (byte[])(recoveredValue164);
               int recoveredValue174 = (int)(recoveredValue171);
               int recoveredValue175 = (int)(recoveredValue171);
               recoveredValue41 = recoveredValue173;
               recoveredValue42 = recoveredValue174;
               recoveredValue43 = recoveredValue175;
               continue looprecoveredValue44;
            }
         }
      } else {
         java.lang.Object recoveredValue176 = ((java.util.Map)(recoveredValue11)).get((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprmom recoveredValue177 = (com.spire.presentation.packages.sprmom)((java.lang.Object)(recoveredValue176));
         com.spire.presentation.packages.sprmom recoveredValue178 = recoveredValue177;
         if (recoveredValue177 == null) {
            java.net.URL recoveredValue196;
            tryExitrecoveredValue179: {
      try {
               java.net.URL recoveredValue180 = ((java.net.URI)(arg2)).toURL();
               java.net.URL recoveredValue181 = recoveredValue180;
               recoveredValue196 = (java.net.URL)(recoveredValue181);
               break tryExitrecoveredValue179;
            } catch (java.net.MalformedURLException recoveredValue183) {
               java.security.cert.CertPathValidatorException recoveredValue195 = new java.security.cert.CertPathValidatorException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(("Z\u0004W\rP\fL\u0019X\u001fP\u0004WK\\\u0019K\u0004KQ\u0019"))))))))).append((java.lang.String)((((java.net.MalformedURLException)(recoveredValue183)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue183), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
               throw recoveredValue195;
            }
            }
            com.spire.presentation.packages.sprrvm recoveredValue198 = new com.spire.presentation.packages.sprrvm();
            com.spire.presentation.packages.sprrvm recoveredValue199 = recoveredValue198;
            com.spire.presentation.packages.sprpsm recoveredValue201 = new com.spire.presentation.packages.sprpsm((com.spire.presentation.packages.sprssm)(arg0), (com.spire.presentation.packages.sprhgm)(null));
            ((com.spire.presentation.packages.sprrvm)(recoveredValue199)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue201));
            java.util.List recoveredValue202 = arg4;
            com.spire.presentation.packages.sprrvm recoveredValue204 = new com.spire.presentation.packages.sprrvm();
            com.spire.presentation.packages.sprrvm recoveredValue205 = recoveredValue204;
            java.lang.Object recoveredValue206 = null;
            int recoveredValue207 = 0;
            byte[] recoveredValue208 = (byte[])((byte[])(recoveredValue206));
            int recoveredValue209 = (int)(recoveredValue207);
            int recoveredValue210 = (int)(0);
            looprecoveredValue211: while (true) {
               int recoveredValue212 = ((java.util.List)(recoveredValue202)).size();
               if (recoveredValue210 == recoveredValue212) {
                  com.spire.presentation.packages.sprtpm recoveredValue219 = new com.spire.presentation.packages.sprtpm((com.spire.presentation.packages.sprigm)(null), (com.spire.presentation.packages.sprszm)((new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue199)))), (com.spire.presentation.packages.sprhgm)((com.spire.presentation.packages.sprhgm.spr_u2531__u201C_((java.lang.Object)((new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue205))))))));
                  com.spire.presentation.packages.sprtpm recoveredValue220 = recoveredValue219;
                  java.lang.Object recoveredValue221 = null;
                  try {
                     com.spire.presentation.packages.sprwrm recoveredValue223 = new com.spire.presentation.packages.sprwrm((com.spire.presentation.packages.sprtpm)(recoveredValue220), (com.spire.presentation.packages.sprglm)((com.spire.presentation.packages.sprglm)(recoveredValue221)));
                     byte[] recoveredValue224 = ((com.spire.presentation.packages.sprwrm)(recoveredValue223)).spr_u2018_();
                     byte[] recoveredValue225 = recoveredValue224;
                     java.net.URLConnection recoveredValue226 = ((java.net.URL)(recoveredValue196)).openConnection();
                     java.net.HttpURLConnection recoveredValue227 = (java.net.HttpURLConnection)((java.lang.Object)(recoveredValue226));
                     java.net.HttpURLConnection recoveredValue228 = recoveredValue227;
                     java.lang.String recoveredValue229 = "(V\u0005M\u000eW\u001f\u0014\u0007\\\u0005^\u001fQ";
                     java.lang.String recoveredValue230 = "(V\u0005M\u000eW\u001f\u0014\u001f@\u001b\\";
                     java.lang.String recoveredValue231 = "R7Q,";
                     ((java.net.HttpURLConnection)(recoveredValue228)).setConnectTimeout((int)(15000));
                     ((java.net.HttpURLConnection)(recoveredValue228)).setReadTimeout((int)(15000));
                     ((java.net.HttpURLConnection)(recoveredValue228)).setDoOutput((boolean)(((1 & 1) != 0)));
                     ((java.net.HttpURLConnection)(recoveredValue228)).setDoInput((boolean)(((1 & 1) != 0)));
                     java.lang.String recoveredValue232 = com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(recoveredValue231));
                     ((java.net.HttpURLConnection)(recoveredValue228)).setRequestMethod((java.lang.String)(recoveredValue232));
                     java.lang.String recoveredValue233 = com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(recoveredValue230));
                     java.lang.String recoveredValue234 = "c\br\u0014k\u001bc\fk\u0017lWm\u001bq\b/\ng\tw\u001dq\f";
                     java.lang.String recoveredValue235 = com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(recoveredValue234));
                     ((java.net.HttpURLConnection)(recoveredValue228)).setRequestProperty((java.lang.String)(recoveredValue233), (java.lang.String)(recoveredValue235));
                     java.lang.String recoveredValue236 = com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(recoveredValue229));
                     int recoveredValue237 = recoveredValue225.length;
                     java.lang.String recoveredValue238 = java.lang.String.valueOf((int)(recoveredValue237));
                     ((java.net.HttpURLConnection)(recoveredValue228)).setRequestProperty((java.lang.String)(recoveredValue236), (java.lang.String)(recoveredValue238));
                     java.io.OutputStream recoveredValue239 = ((java.net.HttpURLConnection)(recoveredValue228)).getOutputStream();
                     ((java.io.OutputStream)(recoveredValue239)).write((byte[])(recoveredValue225));
                     ((java.io.OutputStream)(recoveredValue239)).flush();
                     java.io.InputStream recoveredValue240 = ((java.net.HttpURLConnection)(recoveredValue228)).getInputStream();
                     java.io.InputStream recoveredValue241 = recoveredValue240;
                     int recoveredValue242 = ((java.net.HttpURLConnection)(recoveredValue228)).getContentLength();
                     int recoveredValue243 = recoveredValue242;
                     int recoveredValue248;
                     joinrecoveredValue244: {
               if (recoveredValue242 >= 0) {
                        recoveredValue248 = (int)(recoveredValue243);
                        break joinrecoveredValue244;
                     } else {
                        int recoveredValue246 = 32768;
                        recoveredValue248 = (int)(recoveredValue246);
                        break joinrecoveredValue244;
                     }
                     }
                     byte[] recoveredValue249 = com.spire.presentation.packages.sprkqe.spr_u232E__u2021_((java.io.InputStream)(recoveredValue241), (int)(recoveredValue248));
                     com.spire.presentation.packages.sprmom recoveredValue250 = com.spire.presentation.packages.sprmom.spr_u2531__u201C_((java.lang.Object)(recoveredValue249));
                     com.spire.presentation.packages.sprmom recoveredValue251 = recoveredValue250;
                     com.spire.presentation.packages.sprivm recoveredValue252 = ((com.spire.presentation.packages.sprmom)(recoveredValue251)).spr_u2529__u21C6_();
                     int recoveredValue253 = ((com.spire.presentation.packages.sprivm)(recoveredValue252)).spr_u25A9__u2500_();
                     if (!(0 != recoveredValue253)) {
                        int recoveredValue254 = 0;
                        com.spire.presentation.packages.sprlom recoveredValue255 = ((com.spire.presentation.packages.sprmom)(recoveredValue251)).spr_u252C__u21C7_();
                        com.spire.presentation.packages.sprlom recoveredValue256 = com.spire.presentation.packages.sprlom.spr_u2531__u201C_((java.lang.Object)(recoveredValue255));
                        com.spire.presentation.packages.sprlom recoveredValue257 = recoveredValue256;
                        com.spire.presentation.packages.sprlem recoveredValue258 = ((com.spire.presentation.packages.sprlom)(recoveredValue256)).spr_u2595__u21C7_();
                        com.spire.presentation.packages.sprlem recoveredValue259 = com.spire.presentation.packages.spriu.spr_u00B6_;
                        boolean recoveredValue260 = ((com.spire.presentation.packages.sprlem)(recoveredValue258)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue259));
                        int recoveredValue269;
                        joinrecoveredValue261: {
                  if ((recoveredValue260 ? 1 : 0) == 0) {
                           recoveredValue269 = (int)(recoveredValue254);
                           break joinrecoveredValue261;
                        } else {
                           com.spire.presentation.packages.sproug recoveredValue263 = ((com.spire.presentation.packages.sprlom)(recoveredValue257)).spr_u2502__uFE34_();
                           byte[] recoveredValue264 = ((com.spire.presentation.packages.sproug)(recoveredValue263)).spr_u222D__u21C6_();
                           com.spire.presentation.packages.sprzmm recoveredValue265 = com.spire.presentation.packages.sprzmm.spr_u2531__u201C_((java.lang.Object)(recoveredValue264));
                           boolean recoveredValue266 = com.spire.presentation.packages.sprlyh.spr_u253A__u233E_((com.spire.presentation.packages.sprzmm)(recoveredValue265), (com.spire.presentation.packages.sprwzj)(arg1), (byte[])(recoveredValue208), (java.security.cert.X509Certificate)(arg3), (com.spire.presentation.packages.sprrr)(arg5));
                           boolean recoveredValue267 = recoveredValue266;
                           recoveredValue269 = (int)((recoveredValue267 ? 1 : 0));
                           break joinrecoveredValue261;
                        }
                        }
                        if (!(recoveredValue269 != 0)) {
                           java.security.cert.CertPathValidatorException recoveredValue275 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(("M;Q(\"\ng\u000br\u0017l\u000bgXd\u0019k\u0014g\u001c\"\fmXt\u0019n\u0011f\u0019v\u001d"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
                           throw recoveredValue275;
                        }
                        java.util.Map recoveredValue276 = com.spire.presentation.packages.sprkrh.spr_u201D_;
                        java.lang.Object recoveredValue277 = ((java.util.Map)(recoveredValue276)).get((java.lang.Object)(arg2));
                        java.lang.ref.WeakReference recoveredValue278 = (java.lang.ref.WeakReference)((java.lang.Object)(recoveredValue277));
                        java.lang.ref.WeakReference recoveredValue279 = recoveredValue278;
                        if (!(recoveredValue278 == null)) {
                           java.lang.Object recoveredValue280 = ((java.lang.ref.WeakReference)(recoveredValue279)).get();
                           java.util.Map recoveredValue281 = (java.util.Map)((java.lang.Object)(recoveredValue280));
                           java.util.Map recoveredValue282 = recoveredValue281;
                           java.lang.Object recoveredValue283 = ((java.util.Map)(recoveredValue281)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue251));
                           return (com.spire.presentation.packages.sprmom)(recoveredValue251);
                        }
                        java.util.HashMap recoveredValue285 = new java.util.HashMap();
                        java.util.HashMap recoveredValue286 = recoveredValue285;
                        java.lang.Object recoveredValue287 = ((java.util.Map)(recoveredValue285)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue251));
                        java.util.Map recoveredValue288 = com.spire.presentation.packages.sprkrh.spr_u201D_;
                        java.lang.ref.WeakReference recoveredValue290 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue286));
                        java.lang.Object recoveredValue291 = ((java.util.Map)(recoveredValue288)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue290));
                        return (com.spire.presentation.packages.sprmom)(recoveredValue251);
                     }
                     java.security.cert.CertPathValidatorException recoveredValue304 = new java.security.cert.CertPathValidatorException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(("v(j;\u0019\u0019\\\u0018I\u0004W\u000f\\\u0019\u0019\rX\u0002U\u000e]Q\u0019"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprivm)((((com.spire.presentation.packages.sprmom)(recoveredValue251)).spr_u2529__u21C6_()))).spr_u2540_())))))).toString())), (java.lang.Throwable)(null), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
                     throw recoveredValue304;
                  } catch (java.io.IOException recoveredValue305) {
                     java.security.cert.CertPathValidatorException recoveredValue317 = new java.security.cert.CertPathValidatorException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(("\u001bm\u0016d\u0011e\rp\u0019v\u0011m\u0016\"\u001dp\nm\n8X"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue305)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue305), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
                     throw recoveredValue317;
                  }
               } else {
                  java.lang.Object recoveredValue318 = ((java.util.List)(recoveredValue202)).get((int)(recoveredValue209));
                  sun.security.x509.Extension recoveredValue319 = (sun.security.x509.Extension)((java.lang.Object)(recoveredValue318));
                  sun.security.x509.Extension recoveredValue320 = recoveredValue319;
                  byte[] recoveredValue321 = ((sun.security.x509.Extension)(recoveredValue319)).getExtensionValue();
                  byte[] recoveredValue322 = recoveredValue321;
                  com.spire.presentation.packages.sprlem recoveredValue323 = com.spire.presentation.packages.spriu.spr_u2031_;
                  java.lang.String recoveredValue324 = ((com.spire.presentation.packages.sprlem)(recoveredValue323)).spr_u2539__u2018_();
                  sun.security.util.ObjectIdentifier recoveredValue325 = ((sun.security.x509.Extension)(recoveredValue320)).getExtensionId();
                  boolean recoveredValue326 = ((java.lang.String)(recoveredValue324)).equals((java.lang.Object)(recoveredValue325));
                  byte[] recoveredValue331;
                  joinrecoveredValue327: {
            if ((recoveredValue326 ? 1 : 0) == 0) {
                     recoveredValue331 = (byte[])(recoveredValue208);
                     break joinrecoveredValue327;
                  } else {
                     byte[] recoveredValue329 = recoveredValue322;
                     recoveredValue331 = (byte[])(recoveredValue329);
                     break joinrecoveredValue327;
                  }
                  }
                  com.spire.presentation.packages.sprlem recoveredValue336;
                  boolean recoveredValue337;
                  int recoveredValue338;
                  com.spire.presentation.packages.sprrdm recoveredValue339 = new com.spire.presentation.packages.sprrdm((switch (0) { default -> {
                     recoveredValue336 = new com.spire.presentation.packages.sprlem((java.lang.String)((((sun.security.util.ObjectIdentifier)((((sun.security.x509.Extension)(recoveredValue320)).getExtensionId()))).toString())));
                     recoveredValue337 = ((sun.security.x509.Extension)(recoveredValue320)).isCritical();
                     recoveredValue338 = recoveredValue209 + (1);
                     yield (com.spire.presentation.packages.sprlem)(recoveredValue336);
                  } }), (boolean)(recoveredValue337), (byte[])(recoveredValue322));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue205)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue339));
                  byte[] recoveredValue340 = (byte[])(recoveredValue331);
                  int recoveredValue341 = (int)(recoveredValue338);
                  int recoveredValue342 = (int)(recoveredValue338);
                  recoveredValue208 = recoveredValue340;
                  recoveredValue209 = recoveredValue341;
                  recoveredValue210 = recoveredValue342;
                  continue looprecoveredValue211;
               }
            }
         } else {
            com.spire.presentation.packages.sprlom recoveredValue343 = ((com.spire.presentation.packages.sprmom)(recoveredValue178)).spr_u252C__u21C7_();
            com.spire.presentation.packages.sproug recoveredValue344 = ((com.spire.presentation.packages.sprlom)(recoveredValue343)).spr_u2502__uFE34_();
            com.spire.presentation.packages.sproug recoveredValue345 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue344));
            byte[] recoveredValue346 = ((com.spire.presentation.packages.sproug)(recoveredValue345)).spr_u222D__u21C6_();
            com.spire.presentation.packages.sprzmm recoveredValue347 = com.spire.presentation.packages.sprzmm.spr_u2531__u201C_((java.lang.Object)(recoveredValue346));
            com.spire.presentation.packages.sprzmm recoveredValue348 = recoveredValue347;
            com.spire.presentation.packages.sprxsm recoveredValue349 = ((com.spire.presentation.packages.sprzmm)(recoveredValue347)).spr_u2446__u21C6_();
            com.spire.presentation.packages.sprxsm recoveredValue350 = com.spire.presentation.packages.sprxsm.spr_u2531__u201C_((java.lang.Object)(recoveredValue349));
            com.spire.presentation.packages.sprxsm recoveredValue351 = recoveredValue350;
            com.spire.presentation.packages.sprszm recoveredValue352 = ((com.spire.presentation.packages.sprxsm)(recoveredValue350)).spr_u251E__u21A1_();
            com.spire.presentation.packages.sprszm recoveredValue353 = recoveredValue352;
            int recoveredValue354 = 0;
            com.spire.presentation.packages.sprmom recoveredValue355 = (com.spire.presentation.packages.sprmom)(recoveredValue178);
            int recoveredValue356 = (int)(recoveredValue354);
            int recoveredValue357 = (int)(0);
            looprecoveredValue358: while (true) {
               int recoveredValue359 = ((com.spire.presentation.packages.sprszm)(recoveredValue353)).spr_u2339_();
               if (recoveredValue357 == recoveredValue359) {
                  if (!(recoveredValue355 == null)) {
                     return (com.spire.presentation.packages.sprmom)(recoveredValue355);
                  }
                  java.net.URL recoveredValue377;
                  tryExitrecoveredValue360: {
            try {
                     java.net.URL recoveredValue361 = ((java.net.URI)(arg2)).toURL();
                     java.net.URL recoveredValue362 = recoveredValue361;
                     recoveredValue377 = (java.net.URL)(recoveredValue362);
                     break tryExitrecoveredValue360;
                  } catch (java.net.MalformedURLException recoveredValue364) {
                     java.security.cert.CertPathValidatorException recoveredValue376 = new java.security.cert.CertPathValidatorException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(("Z\u0004W\rP\fL\u0019X\u001fP\u0004WK\\\u0019K\u0004KQ\u0019"))))))))).append((java.lang.String)((((java.net.MalformedURLException)(recoveredValue364)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue364), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
                     throw recoveredValue376;
                  }
                  }
                  com.spire.presentation.packages.sprrvm recoveredValue379 = new com.spire.presentation.packages.sprrvm();
                  com.spire.presentation.packages.sprrvm recoveredValue380 = recoveredValue379;
                  com.spire.presentation.packages.sprpsm recoveredValue382 = new com.spire.presentation.packages.sprpsm((com.spire.presentation.packages.sprssm)(arg0), (com.spire.presentation.packages.sprhgm)(null));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue380)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue382));
                  java.util.List recoveredValue383 = arg4;
                  com.spire.presentation.packages.sprrvm recoveredValue385 = new com.spire.presentation.packages.sprrvm();
                  com.spire.presentation.packages.sprrvm recoveredValue386 = recoveredValue385;
                  java.lang.Object recoveredValue387 = null;
                  int recoveredValue388 = 0;
                  byte[] recoveredValue389 = (byte[])((byte[])(recoveredValue387));
                  int recoveredValue390 = (int)(recoveredValue388);
                  int recoveredValue391 = (int)(0);
                  looprecoveredValue392: while (true) {
                     int recoveredValue393 = ((java.util.List)(recoveredValue383)).size();
                     if (recoveredValue391 == recoveredValue393) {
                        com.spire.presentation.packages.sprtpm recoveredValue400 = new com.spire.presentation.packages.sprtpm((com.spire.presentation.packages.sprigm)(null), (com.spire.presentation.packages.sprszm)((new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue380)))), (com.spire.presentation.packages.sprhgm)((com.spire.presentation.packages.sprhgm.spr_u2531__u201C_((java.lang.Object)((new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue386))))))));
                        com.spire.presentation.packages.sprtpm recoveredValue401 = recoveredValue400;
                        java.lang.Object recoveredValue402 = null;
                        try {
                           com.spire.presentation.packages.sprwrm recoveredValue404 = new com.spire.presentation.packages.sprwrm((com.spire.presentation.packages.sprtpm)(recoveredValue401), (com.spire.presentation.packages.sprglm)((com.spire.presentation.packages.sprglm)(recoveredValue402)));
                           byte[] recoveredValue405 = ((com.spire.presentation.packages.sprwrm)(recoveredValue404)).spr_u2018_();
                           byte[] recoveredValue406 = recoveredValue405;
                           java.net.URLConnection recoveredValue407 = ((java.net.URL)(recoveredValue377)).openConnection();
                           java.net.HttpURLConnection recoveredValue408 = (java.net.HttpURLConnection)((java.lang.Object)(recoveredValue407));
                           java.net.HttpURLConnection recoveredValue409 = recoveredValue408;
                           java.lang.String recoveredValue410 = "(V\u0005M\u000eW\u001f\u0014\u0007\\\u0005^\u001fQ";
                           java.lang.String recoveredValue411 = "(V\u0005M\u000eW\u001f\u0014\u001f@\u001b\\";
                           java.lang.String recoveredValue412 = "R7Q,";
                           ((java.net.HttpURLConnection)(recoveredValue409)).setConnectTimeout((int)(15000));
                           ((java.net.HttpURLConnection)(recoveredValue409)).setReadTimeout((int)(15000));
                           ((java.net.HttpURLConnection)(recoveredValue409)).setDoOutput((boolean)(((1 & 1) != 0)));
                           ((java.net.HttpURLConnection)(recoveredValue409)).setDoInput((boolean)(((1 & 1) != 0)));
                           java.lang.String recoveredValue413 = com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(recoveredValue412));
                           ((java.net.HttpURLConnection)(recoveredValue409)).setRequestMethod((java.lang.String)(recoveredValue413));
                           java.lang.String recoveredValue414 = com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(recoveredValue411));
                           java.lang.String recoveredValue415 = "c\br\u0014k\u001bc\fk\u0017lWm\u001bq\b/\ng\tw\u001dq\f";
                           java.lang.String recoveredValue416 = com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(recoveredValue415));
                           ((java.net.HttpURLConnection)(recoveredValue409)).setRequestProperty((java.lang.String)(recoveredValue414), (java.lang.String)(recoveredValue416));
                           java.lang.String recoveredValue417 = com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(recoveredValue410));
                           int recoveredValue418 = recoveredValue406.length;
                           java.lang.String recoveredValue419 = java.lang.String.valueOf((int)(recoveredValue418));
                           ((java.net.HttpURLConnection)(recoveredValue409)).setRequestProperty((java.lang.String)(recoveredValue417), (java.lang.String)(recoveredValue419));
                           java.io.OutputStream recoveredValue420 = ((java.net.HttpURLConnection)(recoveredValue409)).getOutputStream();
                           ((java.io.OutputStream)(recoveredValue420)).write((byte[])(recoveredValue406));
                           ((java.io.OutputStream)(recoveredValue420)).flush();
                           java.io.InputStream recoveredValue421 = ((java.net.HttpURLConnection)(recoveredValue409)).getInputStream();
                           java.io.InputStream recoveredValue422 = recoveredValue421;
                           int recoveredValue423 = ((java.net.HttpURLConnection)(recoveredValue409)).getContentLength();
                           int recoveredValue424 = recoveredValue423;
                           int recoveredValue429;
                           joinrecoveredValue425: {
                     if (recoveredValue423 >= 0) {
                              recoveredValue429 = (int)(recoveredValue424);
                              break joinrecoveredValue425;
                           } else {
                              int recoveredValue427 = 32768;
                              recoveredValue429 = (int)(recoveredValue427);
                              break joinrecoveredValue425;
                           }
                           }
                           byte[] recoveredValue430 = com.spire.presentation.packages.sprkqe.spr_u232E__u2021_((java.io.InputStream)(recoveredValue422), (int)(recoveredValue429));
                           com.spire.presentation.packages.sprmom recoveredValue431 = com.spire.presentation.packages.sprmom.spr_u2531__u201C_((java.lang.Object)(recoveredValue430));
                           com.spire.presentation.packages.sprmom recoveredValue432 = recoveredValue431;
                           com.spire.presentation.packages.sprivm recoveredValue433 = ((com.spire.presentation.packages.sprmom)(recoveredValue432)).spr_u2529__u21C6_();
                           int recoveredValue434 = ((com.spire.presentation.packages.sprivm)(recoveredValue433)).spr_u25A9__u2500_();
                           if (!(0 != recoveredValue434)) {
                              int recoveredValue435 = 0;
                              com.spire.presentation.packages.sprlom recoveredValue436 = ((com.spire.presentation.packages.sprmom)(recoveredValue432)).spr_u252C__u21C7_();
                              com.spire.presentation.packages.sprlom recoveredValue437 = com.spire.presentation.packages.sprlom.spr_u2531__u201C_((java.lang.Object)(recoveredValue436));
                              com.spire.presentation.packages.sprlom recoveredValue438 = recoveredValue437;
                              com.spire.presentation.packages.sprlem recoveredValue439 = ((com.spire.presentation.packages.sprlom)(recoveredValue437)).spr_u2595__u21C7_();
                              com.spire.presentation.packages.sprlem recoveredValue440 = com.spire.presentation.packages.spriu.spr_u00B6_;
                              boolean recoveredValue441 = ((com.spire.presentation.packages.sprlem)(recoveredValue439)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue440));
                              int recoveredValue450;
                              joinrecoveredValue442: {
                        if ((recoveredValue441 ? 1 : 0) == 0) {
                                 recoveredValue450 = (int)(recoveredValue435);
                                 break joinrecoveredValue442;
                              } else {
                                 com.spire.presentation.packages.sproug recoveredValue444 = ((com.spire.presentation.packages.sprlom)(recoveredValue438)).spr_u2502__uFE34_();
                                 byte[] recoveredValue445 = ((com.spire.presentation.packages.sproug)(recoveredValue444)).spr_u222D__u21C6_();
                                 com.spire.presentation.packages.sprzmm recoveredValue446 = com.spire.presentation.packages.sprzmm.spr_u2531__u201C_((java.lang.Object)(recoveredValue445));
                                 boolean recoveredValue447 = com.spire.presentation.packages.sprlyh.spr_u253A__u233E_((com.spire.presentation.packages.sprzmm)(recoveredValue446), (com.spire.presentation.packages.sprwzj)(arg1), (byte[])(recoveredValue389), (java.security.cert.X509Certificate)(arg3), (com.spire.presentation.packages.sprrr)(arg5));
                                 boolean recoveredValue448 = recoveredValue447;
                                 recoveredValue450 = (int)((recoveredValue448 ? 1 : 0));
                                 break joinrecoveredValue442;
                              }
                              }
                              if (!(recoveredValue450 != 0)) {
                                 java.security.cert.CertPathValidatorException recoveredValue456 = new java.security.cert.CertPathValidatorException((java.lang.String)((com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(("M;Q(\"\ng\u000br\u0017l\u000bgXd\u0019k\u0014g\u001c\"\fmXt\u0019n\u0011f\u0019v\u001d"))))), (java.lang.Throwable)(null), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
                                 throw recoveredValue456;
                              }
                              java.util.Map recoveredValue457 = com.spire.presentation.packages.sprkrh.spr_u201D_;
                              java.lang.Object recoveredValue458 = ((java.util.Map)(recoveredValue457)).get((java.lang.Object)(arg2));
                              java.lang.ref.WeakReference recoveredValue459 = (java.lang.ref.WeakReference)((java.lang.Object)(recoveredValue458));
                              java.lang.ref.WeakReference recoveredValue460 = recoveredValue459;
                              if (!(recoveredValue459 == null)) {
                                 java.lang.Object recoveredValue461 = ((java.lang.ref.WeakReference)(recoveredValue460)).get();
                                 java.util.Map recoveredValue462 = (java.util.Map)((java.lang.Object)(recoveredValue461));
                                 java.util.Map recoveredValue463 = recoveredValue462;
                                 java.lang.Object recoveredValue464 = ((java.util.Map)(recoveredValue462)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue432));
                                 return (com.spire.presentation.packages.sprmom)(recoveredValue432);
                              }
                              java.util.HashMap recoveredValue466 = new java.util.HashMap();
                              java.util.HashMap recoveredValue467 = recoveredValue466;
                              java.lang.Object recoveredValue468 = ((java.util.Map)(recoveredValue466)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue432));
                              java.util.Map recoveredValue469 = com.spire.presentation.packages.sprkrh.spr_u201D_;
                              java.lang.ref.WeakReference recoveredValue471 = new java.lang.ref.WeakReference((java.lang.Object)(recoveredValue467));
                              java.lang.Object recoveredValue472 = ((java.util.Map)(recoveredValue469)).put((java.lang.Object)(arg2), (java.lang.Object)(recoveredValue471));
                              return (com.spire.presentation.packages.sprmom)(recoveredValue432);
                           }
                           java.security.cert.CertPathValidatorException recoveredValue485 = new java.security.cert.CertPathValidatorException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjzo.spr_u2156__u201C_((java.lang.String)(("v(j;\u0019\u0019\\\u0018I\u0004W\u000f\\\u0019\u0019\rX\u0002U\u000e]Q\u0019"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprivm)((((com.spire.presentation.packages.sprmom)(recoveredValue432)).spr_u2529__u21C6_()))).spr_u2540_())))))).toString())), (java.lang.Throwable)(null), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
                           throw recoveredValue485;
                        } catch (java.io.IOException recoveredValue486) {
                           java.security.cert.CertPathValidatorException recoveredValue498 = new java.security.cert.CertPathValidatorException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxra.spr_u2156__u201C_((java.lang.String)(("\u001bm\u0016d\u0011e\rp\u0019v\u0011m\u0016\"\u001dp\nm\n8X"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue486)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue486), (java.security.cert.CertPath)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u3027__u2019_())), (int)((((com.spire.presentation.packages.sprwzj)(arg1)).spr_u250D__uFEFF__u2014_())));
                           throw recoveredValue498;
                        }
                     } else {
                        java.lang.Object recoveredValue499 = ((java.util.List)(recoveredValue383)).get((int)(recoveredValue390));
                        sun.security.x509.Extension recoveredValue500 = (sun.security.x509.Extension)((java.lang.Object)(recoveredValue499));
                        sun.security.x509.Extension recoveredValue501 = recoveredValue500;
                        byte[] recoveredValue502 = ((sun.security.x509.Extension)(recoveredValue500)).getExtensionValue();
                        byte[] recoveredValue503 = recoveredValue502;
                        com.spire.presentation.packages.sprlem recoveredValue504 = com.spire.presentation.packages.spriu.spr_u2031_;
                        java.lang.String recoveredValue505 = ((com.spire.presentation.packages.sprlem)(recoveredValue504)).spr_u2539__u2018_();
                        sun.security.util.ObjectIdentifier recoveredValue506 = ((sun.security.x509.Extension)(recoveredValue501)).getExtensionId();
                        boolean recoveredValue507 = ((java.lang.String)(recoveredValue505)).equals((java.lang.Object)(recoveredValue506));
                        byte[] recoveredValue512;
                        joinrecoveredValue508: {
                  if ((recoveredValue507 ? 1 : 0) == 0) {
                           recoveredValue512 = (byte[])(recoveredValue389);
                           break joinrecoveredValue508;
                        } else {
                           byte[] recoveredValue510 = recoveredValue503;
                           recoveredValue512 = (byte[])(recoveredValue510);
                           break joinrecoveredValue508;
                        }
                        }
                        com.spire.presentation.packages.sprlem recoveredValue517;
                        boolean recoveredValue518;
                        int recoveredValue519;
                        com.spire.presentation.packages.sprrdm recoveredValue520 = new com.spire.presentation.packages.sprrdm((switch (0) { default -> {
                           recoveredValue517 = new com.spire.presentation.packages.sprlem((java.lang.String)((((sun.security.util.ObjectIdentifier)((((sun.security.x509.Extension)(recoveredValue501)).getExtensionId()))).toString())));
                           recoveredValue518 = ((sun.security.x509.Extension)(recoveredValue501)).isCritical();
                           recoveredValue519 = recoveredValue390 + (1);
                           yield (com.spire.presentation.packages.sprlem)(recoveredValue517);
                        } }), (boolean)(recoveredValue518), (byte[])(recoveredValue503));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue386)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue520));
                        byte[] recoveredValue521 = (byte[])(recoveredValue512);
                        int recoveredValue522 = (int)(recoveredValue519);
                        int recoveredValue523 = (int)(recoveredValue519);
                        recoveredValue389 = recoveredValue521;
                        recoveredValue390 = recoveredValue522;
                        recoveredValue391 = recoveredValue523;
                        continue looprecoveredValue392;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprco recoveredValue524 = ((com.spire.presentation.packages.sprszm)(recoveredValue353)).spr_u2026__u222B_((int)(recoveredValue356));
                  com.spire.presentation.packages.sprvqm recoveredValue525 = com.spire.presentation.packages.sprvqm.spr_u2531__u201C_((java.lang.Object)(recoveredValue524));
                  com.spire.presentation.packages.sprvqm recoveredValue526 = recoveredValue525;
                  com.spire.presentation.packages.sprssm recoveredValue527 = ((com.spire.presentation.packages.sprvqm)(recoveredValue526)).spr_u258E__u21A1_();
                  boolean recoveredValue528 = ((com.spire.presentation.packages.sprssm)(arg0)).equals((java.lang.Object)(recoveredValue527));
                  com.spire.presentation.packages.sprmom recoveredValue551;
                  joinrecoveredValue529: {
            if ((recoveredValue528 ? 1 : 0) == 0) {
                     recoveredValue551 = (com.spire.presentation.packages.sprmom)(recoveredValue355);
                     break joinrecoveredValue529;
                  } else {
                     com.spire.presentation.packages.sprjfn recoveredValue531 = ((com.spire.presentation.packages.sprvqm)(recoveredValue526)).spr_u250B__u21A0_();
                     com.spire.presentation.packages.sprjfn recoveredValue532 = recoveredValue531;
                     java.lang.Object recoveredValue547;
                     com.spire.presentation.packages.sprmom recoveredValue548;
                     tryExitrecoveredValue533: {
               tryExitrecoveredValue534: {
               try {
                        if (recoveredValue532 == null) {
                           recoveredValue548 = (com.spire.presentation.packages.sprmom)(recoveredValue355);
                           break tryExitrecoveredValue534;
                        } else {
                           java.util.Date recoveredValue536 = ((com.spire.presentation.packages.sprwzj)(arg1)).spr_u232D__u2444_();
                           java.util.Date recoveredValue537 = ((com.spire.presentation.packages.sprjfn)(recoveredValue532)).spr_u2557__u2031_();
                           boolean recoveredValue538 = ((java.util.Date)(recoveredValue536)).after((java.util.Date)(recoveredValue537));
                           if ((recoveredValue538 ? 1 : 0) == 0) {
                              recoveredValue548 = (com.spire.presentation.packages.sprmom)(recoveredValue355);
                              break tryExitrecoveredValue534;
                           } else {
                              java.lang.Object recoveredValue540 = ((java.util.Map)(recoveredValue11)).remove((java.lang.Object)(arg0));
                              java.lang.Object recoveredValue541 = null;
                              recoveredValue547 = (java.lang.Object)((java.lang.Object)(recoveredValue541));
                              break tryExitrecoveredValue533;
                           }
                        }
                     } catch (java.text.ParseException recoveredValue543) {
                        java.lang.Object recoveredValue544 = ((java.util.Map)(recoveredValue11)).remove((java.lang.Object)(arg0));
                        java.lang.Object recoveredValue545 = null;
                        recoveredValue548 = (com.spire.presentation.packages.sprmom)((com.spire.presentation.packages.sprmom)(recoveredValue545));
                        break tryExitrecoveredValue534;
                     }
                     }
                     recoveredValue551 = (com.spire.presentation.packages.sprmom)(recoveredValue548);
                     break joinrecoveredValue529;
               
                     }
                     recoveredValue551 = (com.spire.presentation.packages.sprmom)((com.spire.presentation.packages.sprmom)(recoveredValue547));
                     break joinrecoveredValue529;
                  }
                  }
                  int recoveredValue552 = recoveredValue356 + (1);
                  com.spire.presentation.packages.sprmom recoveredValue553 = (com.spire.presentation.packages.sprmom)(recoveredValue551);
                  int recoveredValue554 = (int)(recoveredValue552);
                  int recoveredValue555 = (int)(recoveredValue552);
                  recoveredValue355 = recoveredValue553;
                  recoveredValue356 = recoveredValue554;
                  recoveredValue357 = recoveredValue555;
                  continue looprecoveredValue358;
               }
            }
         }
      }
   }


   public sprkrh() {
      super();
      return;
   }
}
