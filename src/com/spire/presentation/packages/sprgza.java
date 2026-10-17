package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcuca;
import com.spire.presentation.packages.sprdbfa;
import com.spire.presentation.packages.sprdg;
import com.spire.presentation.packages.sprdso;
import com.spire.presentation.packages.sprhn;
import com.spire.presentation.packages.spriwa;
import com.spire.presentation.packages.sprkza;
import com.spire.presentation.packages.sprm;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprqza;
import com.spire.presentation.packages.sprryca;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprxsb;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprgza {
   private static final Set spr_u203C_ = new HashSet();
   private static final Set spr_u201D_ = new HashSet();
   private static final Map spr_u2031_ = new HashMap();

   public static SecretKey spr_u322E__u20DE__u2042_/* $VF was: spr㈮⃞⁂ */(String s, char[] achar, byte[] abyte, int i) {
      sprryca sprryca;
      (sprryca = new sprryca()).spr_u2508__u2031_/* $VF was: spr┈‱ */(sprxsb.spr_u2444__u2031_/* $VF was: spr⑄‱ */(achar), abyte, i);
      return new SecretKeySpec(((sprnld)sprryca.spr_u2122__u2031_/* $VF was: spr™‱ */(spr_u2501__u203B_/* $VF was: spr━※ */(s))).spr_u2447_/* $VF was: spr⑇ */(), s);
   }

   public static boolean spr_u203B__u203B_/* $VF was: spr※※ */(sprtzd sprtzd) {
      return sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */().startsWith(sprm.spr_u2525_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   static {
      spr_u201D_.add(sprm.spr_u2242__uFEFF__u2014_);
      spr_u201D_.add(sprm.spr_u2447_);
      spr_u201D_.add(sprm.spr_u2339_);
      spr_u201D_.add(sprm.spr_u2031_);
      spr_u201D_.add(sprm.spr_u00B6_);
      spr_u201D_.add(sprm.spr_u2243_);
      spr_u203C_.add(sprm.spr_u2524_);
      spr_u203C_.add(sprm.spr_u246B_);
      spr_u203C_.add(sprdg.spr_u224C_);
      spr_u203C_.add(sprdg.spr_u2019_);
      spr_u203C_.add(sprdg.spr_u2022_);
      spr_u2031_.put(sprm.spr_u246B_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u2031_.put(sprdg.spr_u224C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u2031_.put(sprdg.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u2031_.put(sprdg.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
   }

   public static byte[] spr_u2157__u2042_(boolean arg0, com.spire.presentation.packages.sprhn arg1, byte[] arg2, char[] arg3, java.lang.String arg4, byte[] arg5) throws com.spire.presentation.packages.sprkza {
      javax.crypto.spec.IvParameterSpec recoveredValue1 = new javax.crypto.spec.IvParameterSpec((byte[])(arg5));
      javax.crypto.spec.IvParameterSpec recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "L\u0016L";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue5 = recoveredValue4;
      java.lang.String recoveredValue6 = "F'U?#<w\br\u0005x\u000b";
      java.lang.String recoveredValue7 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
      java.lang.String recoveredValue8 = recoveredValue7;
      java.lang.String recoveredValue9 = "yL\u0012M";
      java.lang.String recoveredValue10 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
      boolean recoveredValue11 = ((java.lang.String)(arg4)).endsWith((java.lang.String)(recoveredValue10));
      java.lang.String recoveredValue21;
      java.lang.String recoveredValue22;
      joinrecoveredValue12: {
if ((recoveredValue11 ? 1 : 0) == 0) {
         recoveredValue21 = (java.lang.String)(recoveredValue5);
recoveredValue22 = (java.lang.String)(recoveredValue8);
         break joinrecoveredValue12;
      } else {
         java.lang.String recoveredValue14 = "/P.";
         java.lang.String recoveredValue15 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
         java.lang.String recoveredValue16 = recoveredValue15;
         java.lang.String recoveredValue17 = "A;_5k0f:h";
         java.lang.String recoveredValue18 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
         java.lang.String recoveredValue19 = recoveredValue18;
         recoveredValue21 = (java.lang.String)(recoveredValue16);
recoveredValue22 = (java.lang.String)(recoveredValue19);
         break joinrecoveredValue12;
      }
      }
      java.lang.String recoveredValue23 = ";)U.";
      java.lang.String recoveredValue24 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
      boolean recoveredValue25 = ((java.lang.String)(arg4)).endsWith((java.lang.String)(recoveredValue24));
      javax.crypto.spec.IvParameterSpec recoveredValue49;
      java.lang.String recoveredValue50;
      joinrecoveredValue26: {
if ((recoveredValue25 ? 1 : 0) != 0) {
         java.lang.String recoveredValue27 = "J\u0017M";
         java.lang.String recoveredValue28 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
         java.lang.String recoveredValue29 = recoveredValue28;
         java.lang.Object recoveredValue30 = null;
         recoveredValue49 = (javax.crypto.spec.IvParameterSpec)((javax.crypto.spec.IvParameterSpec)(recoveredValue30));
recoveredValue50 = (java.lang.String)(recoveredValue29);
         break joinrecoveredValue26;
      } else {
         java.lang.String recoveredValue32 = "K\u0011\\yJ\u0010J";
         java.lang.String recoveredValue33 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
         boolean recoveredValue34 = ((java.lang.String)(recoveredValue33)).equals((java.lang.Object)(arg4));
         if ((recoveredValue34 ? 1 : 0) != 0) {
            java.lang.String recoveredValue35 = "J\u0017M";
            java.lang.String recoveredValue36 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue35));
            java.lang.String recoveredValue37 = recoveredValue36;
            java.lang.Object recoveredValue38 = null;
            recoveredValue49 = (javax.crypto.spec.IvParameterSpec)((javax.crypto.spec.IvParameterSpec)(recoveredValue38));
recoveredValue50 = (java.lang.String)(recoveredValue37);
            break joinrecoveredValue26;
         } else {
            java.lang.String recoveredValue40 = "R)EAS(S_";
            java.lang.String recoveredValue41 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue40));
            boolean recoveredValue42 = ((java.lang.String)(recoveredValue41)).equals((java.lang.Object)(arg4));
            if ((recoveredValue42 ? 1 : 0) == 0) {
               recoveredValue49 = (javax.crypto.spec.IvParameterSpec)(recoveredValue2);
recoveredValue50 = (java.lang.String)(recoveredValue21);
               break joinrecoveredValue26;
            } else {
               java.lang.String recoveredValue44 = "J\u0017M";
               java.lang.String recoveredValue45 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue44));
               java.lang.String recoveredValue46 = recoveredValue45;
               java.lang.Object recoveredValue47 = null;
               recoveredValue49 = (javax.crypto.spec.IvParameterSpec)((javax.crypto.spec.IvParameterSpec)(recoveredValue47));
recoveredValue50 = (java.lang.String)(recoveredValue46);
               break joinrecoveredValue26;
            }
         }
      }
      }
      java.lang.String recoveredValue51 = ";#P.";
      java.lang.String recoveredValue52 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue51));
      boolean recoveredValue53 = ((java.lang.String)(arg4)).endsWith((java.lang.String)(recoveredValue52));
      java.lang.String recoveredValue63;
      java.lang.String recoveredValue64;
      joinrecoveredValue54: {
if ((recoveredValue53 ? 1 : 0) == 0) {
         recoveredValue63 = (java.lang.String)(recoveredValue50);
recoveredValue64 = (java.lang.String)(recoveredValue22);
         break joinrecoveredValue54;
      } else {
         java.lang.String recoveredValue56 = "@\u0012M";
         java.lang.String recoveredValue57 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
         java.lang.String recoveredValue58 = recoveredValue57;
         java.lang.String recoveredValue59 = "\"y<w\br\u0005x\u000b";
         java.lang.String recoveredValue60 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue59));
         java.lang.String recoveredValue61 = recoveredValue60;
         recoveredValue63 = (java.lang.String)(recoveredValue58);
recoveredValue64 = (java.lang.String)(recoveredValue61);
         break joinrecoveredValue54;
      }
      }
      java.lang.String recoveredValue65 = "K\u0011\\yJ\u0010J";
      java.lang.String recoveredValue66 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue65));
      boolean recoveredValue67 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue66));
      if ((recoveredValue67 ? 1 : 0) == 0) {
         java.lang.String recoveredValue68 = "R)EA";
         java.lang.String recoveredValue69 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue68));
         boolean recoveredValue70 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue69));
         if ((recoveredValue70 ? 1 : 0) == 0) {
            java.lang.String recoveredValue71 = "M\u0012\"";
            java.lang.String recoveredValue72 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue71));
            boolean recoveredValue73 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue72));
            if ((recoveredValue73 ? 1 : 0) == 0) {
               java.lang.String recoveredValue74 = "\u0006Lf\"";
               java.lang.String recoveredValue75 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue74));
               boolean recoveredValue76 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue75));
               if ((recoveredValue76 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue77 = "W)EA";
                  java.lang.String recoveredValue78 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue77));
                  boolean recoveredValue79 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue78));
                  if ((recoveredValue79 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprqza recoveredValue83 = new com.spire.presentation.packages.sprqza((java.lang.String)((com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(("z:d:`#atj:l&v${=`:/#f gt\u007f&f\"n jtd1v"))))));
                     throw recoveredValue83;
                  } else {
                     java.lang.String recoveredValue84 = "N\u0011\\";
                     java.lang.String recoveredValue85 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue84));
                     java.lang.String recoveredValue86 = recoveredValue85;
                     byte[] recoveredValue87 = arg5;
                     int recoveredValue88 = arg5.length;
                     byte[] recoveredValue94;
                     joinrecoveredValue89: {
               if (recoveredValue88 <= 8) {
                        recoveredValue94 = (byte[])(recoveredValue87);
                        break joinrecoveredValue89;
                     } else {
                        byte[] recoveredValue91 = new byte[8];
                        byte[] recoveredValue92 = recoveredValue91;
                        java.lang.System.arraycopy((java.lang.Object)(arg5), (int)(0), (java.lang.Object)(recoveredValue92), (int)(0), (int)(8));
                        recoveredValue94 = (byte[])(recoveredValue92);
                        break joinrecoveredValue89;
                     }
                     }
                     java.lang.String recoveredValue95 = "W)EA'^.A";
                     java.lang.String recoveredValue96 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue95));
                     boolean recoveredValue97 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue96));
                     if ((recoveredValue97 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue98 = "\u0015J\u0007\"e6f\"";
                        java.lang.String recoveredValue99 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue98));
                        boolean recoveredValue100 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue99));
                        if ((recoveredValue100 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue101 = "W)EA$Y A";
                           java.lang.String recoveredValue102 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue101));
                           boolean recoveredValue103 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue102));
                           if ((recoveredValue103 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprqza recoveredValue107 = new com.spire.presentation.packages.sprqza((java.lang.String)((com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(("z:d:`#atN\u0011\\tj:l&v${=`:/#f gt\u007f&f\"n jtd1v"))))));
                              throw recoveredValue107;
                           } else {
                              int recoveredValue108 = 256;
                              java.lang.String recoveredValue109 = "-S?";
                              java.lang.String recoveredValue110 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue109));
                              int recoveredValue111 = (recoveredValue108 / 8);
                              javax.crypto.SecretKey recoveredValue112 = com.spire.presentation.packages.sprgza.spr_u2042__u203B_((char[])(arg3), (java.lang.String)(recoveredValue110), (int)(recoveredValue111), (byte[])(recoveredValue94));
                              javax.crypto.SecretKey recoveredValue113 = recoveredValue112;
                              java.lang.StringBuilder recoveredValue115 = new java.lang.StringBuilder();
                              java.lang.StringBuilder recoveredValue116 = ((java.lang.StringBuilder)(recoveredValue115)).insert((int)(0), (java.lang.String)(recoveredValue86));
                              java.lang.String recoveredValue117 = "/";
                              java.lang.StringBuilder recoveredValue118 = ((java.lang.StringBuilder)(recoveredValue116)).append((java.lang.String)(recoveredValue117));
                              java.lang.StringBuilder recoveredValue119 = ((java.lang.StringBuilder)(recoveredValue118)).append((java.lang.String)(recoveredValue63));
                              java.lang.String recoveredValue120 = "/";
                              java.lang.StringBuilder recoveredValue121 = ((java.lang.StringBuilder)(recoveredValue119)).append((java.lang.String)(recoveredValue120));
                              java.lang.StringBuilder recoveredValue122 = ((java.lang.StringBuilder)(recoveredValue121)).append((java.lang.String)(recoveredValue64));
                              java.lang.String recoveredValue123 = ((java.lang.StringBuilder)(recoveredValue122)).toString();
                              java.lang.String recoveredValue124 = recoveredValue123;
                              try {
                                 javax.crypto.Cipher recoveredValue125 = ((com.spire.presentation.packages.sprhn)(arg1)).spr_u2121_((java.lang.String)(recoveredValue124));
                                 javax.crypto.Cipher recoveredValue126 = recoveredValue125;
                                 int recoveredValue130;
                                 joinrecoveredValue127: {
                           if ((arg0 ? 1 : 0) == 0) {
                                    recoveredValue130 = (int)(2);
                                    break joinrecoveredValue127;
                                 } else {
                                    recoveredValue130 = (int)(1);
                                    break joinrecoveredValue127;
                                 }
                                 }
                                 int recoveredValue131 = recoveredValue130;
                                 joinrecoveredValue132: {
                           if (recoveredValue49 != null) {
                                    ((javax.crypto.Cipher)(recoveredValue126)).init((int)(recoveredValue131), (java.security.Key)(recoveredValue113), (java.security.spec.AlgorithmParameterSpec)(recoveredValue49));
                                    
                                    break joinrecoveredValue132;
                                 } else {
                                    ((javax.crypto.Cipher)(recoveredValue126)).init((int)(recoveredValue131), (java.security.Key)(recoveredValue113));
                                    
                                    break joinrecoveredValue132;
                                 }
                                 }
                                 byte[] recoveredValue135 = ((javax.crypto.Cipher)(recoveredValue126)).doFinal((byte[])(arg2));
                                 return (byte[])(recoveredValue135);
                              } catch (java.lang.Exception recoveredValue136) {
                                 com.spire.presentation.packages.sprqza recoveredValue140 = new com.spire.presentation.packages.sprqza((java.lang.String)((com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(("s\u0014u\tf\u0018\u007f\u0003xLc\u001f\u007f\u0002qLu\u0005f\u0004s\u001e6A6\u001cz\tw\u001fsLu\u0004s\u000f}Lf\re\u001fa\u0003d\b6\rx\b6\bw\u0018wB"))))), (java.lang.Throwable)(recoveredValue136));
                                 throw recoveredValue140;
                              }
                           }
                        } else {
                           int recoveredValue141 = 192;
                           java.lang.String recoveredValue142 = "-S?";
                           java.lang.String recoveredValue143 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue142));
                           int recoveredValue144 = (recoveredValue141 / 8);
                           javax.crypto.SecretKey recoveredValue145 = com.spire.presentation.packages.sprgza.spr_u2042__u203B_((char[])(arg3), (java.lang.String)(recoveredValue143), (int)(recoveredValue144), (byte[])(recoveredValue94));
                           javax.crypto.SecretKey recoveredValue146 = recoveredValue145;
                           java.lang.StringBuilder recoveredValue148 = new java.lang.StringBuilder();
                           java.lang.StringBuilder recoveredValue149 = ((java.lang.StringBuilder)(recoveredValue148)).insert((int)(0), (java.lang.String)(recoveredValue86));
                           java.lang.String recoveredValue150 = "/";
                           java.lang.StringBuilder recoveredValue151 = ((java.lang.StringBuilder)(recoveredValue149)).append((java.lang.String)(recoveredValue150));
                           java.lang.StringBuilder recoveredValue152 = ((java.lang.StringBuilder)(recoveredValue151)).append((java.lang.String)(recoveredValue63));
                           java.lang.String recoveredValue153 = "/";
                           java.lang.StringBuilder recoveredValue154 = ((java.lang.StringBuilder)(recoveredValue152)).append((java.lang.String)(recoveredValue153));
                           java.lang.StringBuilder recoveredValue155 = ((java.lang.StringBuilder)(recoveredValue154)).append((java.lang.String)(recoveredValue64));
                           java.lang.String recoveredValue156 = ((java.lang.StringBuilder)(recoveredValue155)).toString();
                           java.lang.String recoveredValue157 = recoveredValue156;
                           try {
                              javax.crypto.Cipher recoveredValue158 = ((com.spire.presentation.packages.sprhn)(arg1)).spr_u2121_((java.lang.String)(recoveredValue157));
                              javax.crypto.Cipher recoveredValue159 = recoveredValue158;
                              int recoveredValue163;
                              joinrecoveredValue160: {
                        if ((arg0 ? 1 : 0) == 0) {
                                 recoveredValue163 = (int)(2);
                                 break joinrecoveredValue160;
                              } else {
                                 recoveredValue163 = (int)(1);
                                 break joinrecoveredValue160;
                              }
                              }
                              int recoveredValue164 = recoveredValue163;
                              joinrecoveredValue165: {
                        if (recoveredValue49 != null) {
                                 ((javax.crypto.Cipher)(recoveredValue159)).init((int)(recoveredValue164), (java.security.Key)(recoveredValue146), (java.security.spec.AlgorithmParameterSpec)(recoveredValue49));
                                 
                                 break joinrecoveredValue165;
                              } else {
                                 ((javax.crypto.Cipher)(recoveredValue159)).init((int)(recoveredValue164), (java.security.Key)(recoveredValue146));
                                 
                                 break joinrecoveredValue165;
                              }
                              }
                              byte[] recoveredValue168 = ((javax.crypto.Cipher)(recoveredValue159)).doFinal((byte[])(arg2));
                              return (byte[])(recoveredValue168);
                           } catch (java.lang.Exception recoveredValue169) {
                              com.spire.presentation.packages.sprqza recoveredValue173 = new com.spire.presentation.packages.sprqza((java.lang.String)((com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(("s\u0014u\tf\u0018\u007f\u0003xLc\u001f\u007f\u0002qLu\u0005f\u0004s\u001e6A6\u001cz\tw\u001fsLu\u0004s\u000f}Lf\re\u001fa\u0003d\b6\rx\b6\bw\u0018wB"))))), (java.lang.Throwable)(recoveredValue169));
                              throw recoveredValue173;
                           }
                        }
                     } else {
                        int recoveredValue174 = 128;
                        java.lang.String recoveredValue175 = "-S?";
                        java.lang.String recoveredValue176 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue175));
                        int recoveredValue177 = (recoveredValue174 / 8);
                        javax.crypto.SecretKey recoveredValue178 = com.spire.presentation.packages.sprgza.spr_u2042__u203B_((char[])(arg3), (java.lang.String)(recoveredValue176), (int)(recoveredValue177), (byte[])(recoveredValue94));
                        javax.crypto.SecretKey recoveredValue179 = recoveredValue178;
                        java.lang.StringBuilder recoveredValue181 = new java.lang.StringBuilder();
                        java.lang.StringBuilder recoveredValue182 = ((java.lang.StringBuilder)(recoveredValue181)).insert((int)(0), (java.lang.String)(recoveredValue86));
                        java.lang.String recoveredValue183 = "/";
                        java.lang.StringBuilder recoveredValue184 = ((java.lang.StringBuilder)(recoveredValue182)).append((java.lang.String)(recoveredValue183));
                        java.lang.StringBuilder recoveredValue185 = ((java.lang.StringBuilder)(recoveredValue184)).append((java.lang.String)(recoveredValue63));
                        java.lang.String recoveredValue186 = "/";
                        java.lang.StringBuilder recoveredValue187 = ((java.lang.StringBuilder)(recoveredValue185)).append((java.lang.String)(recoveredValue186));
                        java.lang.StringBuilder recoveredValue188 = ((java.lang.StringBuilder)(recoveredValue187)).append((java.lang.String)(recoveredValue64));
                        java.lang.String recoveredValue189 = ((java.lang.StringBuilder)(recoveredValue188)).toString();
                        java.lang.String recoveredValue190 = recoveredValue189;
                        try {
                           javax.crypto.Cipher recoveredValue191 = ((com.spire.presentation.packages.sprhn)(arg1)).spr_u2121_((java.lang.String)(recoveredValue190));
                           javax.crypto.Cipher recoveredValue192 = recoveredValue191;
                           int recoveredValue196;
                           joinrecoveredValue193: {
                     if ((arg0 ? 1 : 0) == 0) {
                              recoveredValue196 = (int)(2);
                              break joinrecoveredValue193;
                           } else {
                              recoveredValue196 = (int)(1);
                              break joinrecoveredValue193;
                           }
                           }
                           int recoveredValue197 = recoveredValue196;
                           joinrecoveredValue198: {
                     if (recoveredValue49 != null) {
                              ((javax.crypto.Cipher)(recoveredValue192)).init((int)(recoveredValue197), (java.security.Key)(recoveredValue179), (java.security.spec.AlgorithmParameterSpec)(recoveredValue49));
                              
                              break joinrecoveredValue198;
                           } else {
                              ((javax.crypto.Cipher)(recoveredValue192)).init((int)(recoveredValue197), (java.security.Key)(recoveredValue179));
                              
                              break joinrecoveredValue198;
                           }
                           }
                           byte[] recoveredValue201 = ((javax.crypto.Cipher)(recoveredValue192)).doFinal((byte[])(arg2));
                           return (byte[])(recoveredValue201);
                        } catch (java.lang.Exception recoveredValue202) {
                           com.spire.presentation.packages.sprqza recoveredValue206 = new com.spire.presentation.packages.sprqza((java.lang.String)((com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(("s\u0014u\tf\u0018\u007f\u0003xLc\u001f\u007f\u0002qLu\u0005f\u0004s\u001e6A6\u001cz\tw\u001fsLu\u0004s\u000f}Lf\re\u001fa\u0003d\b6\rx\b6\bw\u0018wB"))))), (java.lang.Throwable)(recoveredValue202));
                           throw recoveredValue206;
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue207 = "RC2";
                  java.lang.String recoveredValue208 = recoveredValue207;
                  int recoveredValue209 = 128;
                  java.lang.String recoveredValue210 = ">U^;X&A";
                  java.lang.String recoveredValue211 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue210));
                  boolean recoveredValue212 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue211));
                  int recoveredValue225;
                  joinrecoveredValue213: {
            if ((recoveredValue212 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue214 = "]\u0017=y9`\"";
                     java.lang.String recoveredValue215 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue214));
                     boolean recoveredValue216 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue215));
                     int recoveredValue221;
                     joinrecoveredValue217: {
               if ((recoveredValue216 ? 1 : 0) == 0) {
                        recoveredValue221 = (int)(recoveredValue209);
                        break joinrecoveredValue217;
                     } else {
                        int recoveredValue219 = 64;
                        recoveredValue221 = (int)(recoveredValue219);
                        break joinrecoveredValue217;
                     }
                     }
                     recoveredValue225 = (int)(recoveredValue221);
                     break joinrecoveredValue213;
                  } else {
                     int recoveredValue223 = 40;
                     recoveredValue225 = (int)(recoveredValue223);
                     break joinrecoveredValue213;
                  }
                  }
                  int recoveredValue226 = (recoveredValue225 / 8);
                  javax.crypto.SecretKey recoveredValue227 = com.spire.presentation.packages.sprgza.spr_u2042__u203B_((char[])(arg3), (java.lang.String)(recoveredValue208), (int)(recoveredValue226), (byte[])(arg5));
                  javax.crypto.SecretKey recoveredValue228 = recoveredValue227;
                  java.lang.Object recoveredValue237;
                  joinrecoveredValue230: {
            if (recoveredValue49 != null) {
                     javax.crypto.spec.RC2ParameterSpec recoveredValue231 = new javax.crypto.spec.RC2ParameterSpec((int)(recoveredValue225), (byte[])(arg5));
                     javax.crypto.spec.RC2ParameterSpec recoveredValue232 = recoveredValue231;
                     recoveredValue237 = (java.lang.Object)(recoveredValue232);
                     break joinrecoveredValue230;
                  } else {
                     javax.crypto.spec.RC2ParameterSpec recoveredValue234 = new javax.crypto.spec.RC2ParameterSpec((int)(recoveredValue225));
                     javax.crypto.spec.RC2ParameterSpec recoveredValue235 = recoveredValue234;
                     recoveredValue237 = (java.lang.Object)(recoveredValue235);
                     break joinrecoveredValue230;
                  }
                  }
                  java.lang.StringBuilder recoveredValue239 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue240 = ((java.lang.StringBuilder)(recoveredValue239)).insert((int)(0), (java.lang.String)(recoveredValue208));
                  java.lang.String recoveredValue241 = "/";
                  java.lang.StringBuilder recoveredValue242 = ((java.lang.StringBuilder)(recoveredValue240)).append((java.lang.String)(recoveredValue241));
                  java.lang.StringBuilder recoveredValue243 = ((java.lang.StringBuilder)(recoveredValue242)).append((java.lang.String)(recoveredValue63));
                  java.lang.String recoveredValue244 = "/";
                  java.lang.StringBuilder recoveredValue245 = ((java.lang.StringBuilder)(recoveredValue243)).append((java.lang.String)(recoveredValue244));
                  java.lang.StringBuilder recoveredValue246 = ((java.lang.StringBuilder)(recoveredValue245)).append((java.lang.String)(recoveredValue64));
                  java.lang.String recoveredValue247 = ((java.lang.StringBuilder)(recoveredValue246)).toString();
                  java.lang.String recoveredValue248 = recoveredValue247;
                  try {
                     javax.crypto.Cipher recoveredValue249 = ((com.spire.presentation.packages.sprhn)(arg1)).spr_u2121_((java.lang.String)(recoveredValue248));
                     javax.crypto.Cipher recoveredValue250 = recoveredValue249;
                     int recoveredValue254;
                     joinrecoveredValue251: {
               if ((arg0 ? 1 : 0) == 0) {
                        recoveredValue254 = (int)(2);
                        break joinrecoveredValue251;
                     } else {
                        recoveredValue254 = (int)(1);
                        break joinrecoveredValue251;
                     }
                     }
                     int recoveredValue255 = recoveredValue254;
                     joinrecoveredValue256: {
               if (recoveredValue237 != null) {
                        ((javax.crypto.Cipher)(recoveredValue250)).init((int)(recoveredValue255), (java.security.Key)(recoveredValue228), (java.security.spec.AlgorithmParameterSpec)(recoveredValue237));
                        
                        break joinrecoveredValue256;
                     } else {
                        ((javax.crypto.Cipher)(recoveredValue250)).init((int)(recoveredValue255), (java.security.Key)(recoveredValue228));
                        
                        break joinrecoveredValue256;
                     }
                     }
                     byte[] recoveredValue259 = ((javax.crypto.Cipher)(recoveredValue250)).doFinal((byte[])(arg2));
                     return (byte[])(recoveredValue259);
                  } catch (java.lang.Exception recoveredValue260) {
                     com.spire.presentation.packages.sprqza recoveredValue264 = new com.spire.presentation.packages.sprqza((java.lang.String)((com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(("s\u0014u\tf\u0018\u007f\u0003xLc\u001f\u007f\u0002qLu\u0005f\u0004s\u001e6A6\u001cz\tw\u001fsLu\u0004s\u000f}Lf\re\u001fa\u0003d\b6\rx\b6\bw\u0018wB"))))), (java.lang.Throwable)(recoveredValue260));
                     throw recoveredValue264;
                  }
               }
            } else {
               java.lang.String recoveredValue265 = "T\u0000y\u001bp\u0005e\u0004";
               java.lang.String recoveredValue266 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue265));
               java.lang.String recoveredValue267 = recoveredValue266;
               javax.crypto.SecretKey recoveredValue268 = com.spire.presentation.packages.sprgza.spr_u2042__u203B_((char[])(arg3), (java.lang.String)(recoveredValue267), (int)(16), (byte[])(arg5));
               javax.crypto.SecretKey recoveredValue269 = recoveredValue268;
               java.lang.StringBuilder recoveredValue271 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue272 = ((java.lang.StringBuilder)(recoveredValue271)).insert((int)(0), (java.lang.String)(recoveredValue267));
               java.lang.String recoveredValue273 = "/";
               java.lang.StringBuilder recoveredValue274 = ((java.lang.StringBuilder)(recoveredValue272)).append((java.lang.String)(recoveredValue273));
               java.lang.StringBuilder recoveredValue275 = ((java.lang.StringBuilder)(recoveredValue274)).append((java.lang.String)(recoveredValue63));
               java.lang.String recoveredValue276 = "/";
               java.lang.StringBuilder recoveredValue277 = ((java.lang.StringBuilder)(recoveredValue275)).append((java.lang.String)(recoveredValue276));
               java.lang.StringBuilder recoveredValue278 = ((java.lang.StringBuilder)(recoveredValue277)).append((java.lang.String)(recoveredValue64));
               java.lang.String recoveredValue279 = ((java.lang.StringBuilder)(recoveredValue278)).toString();
               java.lang.String recoveredValue280 = recoveredValue279;
               try {
                  javax.crypto.Cipher recoveredValue281 = ((com.spire.presentation.packages.sprhn)(arg1)).spr_u2121_((java.lang.String)(recoveredValue280));
                  javax.crypto.Cipher recoveredValue282 = recoveredValue281;
                  int recoveredValue286;
                  joinrecoveredValue283: {
            if ((arg0 ? 1 : 0) == 0) {
                     recoveredValue286 = (int)(2);
                     break joinrecoveredValue283;
                  } else {
                     recoveredValue286 = (int)(1);
                     break joinrecoveredValue283;
                  }
                  }
                  int recoveredValue287 = recoveredValue286;
                  joinrecoveredValue288: {
            if (recoveredValue49 != null) {
                     ((javax.crypto.Cipher)(recoveredValue282)).init((int)(recoveredValue287), (java.security.Key)(recoveredValue269), (java.security.spec.AlgorithmParameterSpec)(recoveredValue49));
                     
                     break joinrecoveredValue288;
                  } else {
                     ((javax.crypto.Cipher)(recoveredValue282)).init((int)(recoveredValue287), (java.security.Key)(recoveredValue269));
                     
                     break joinrecoveredValue288;
                  }
                  }
                  byte[] recoveredValue291 = ((javax.crypto.Cipher)(recoveredValue282)).doFinal((byte[])(arg2));
                  return (byte[])(recoveredValue291);
               } catch (java.lang.Exception recoveredValue292) {
                  com.spire.presentation.packages.sprqza recoveredValue296 = new com.spire.presentation.packages.sprqza((java.lang.String)((com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(("s\u0014u\tf\u0018\u007f\u0003xLc\u001f\u007f\u0002qLu\u0005f\u0004s\u001e6A6\u001cz\tw\u001fsLu\u0004s\u000f}Lf\re\u001fa\u0003d\b6\rx\b6\bw\u0018wB"))))), (java.lang.Throwable)(recoveredValue292));
                  throw recoveredValue296;
               }
            }
         } else {
            java.lang.String recoveredValue297 = "DES";
            java.lang.String recoveredValue298 = recoveredValue297;
            javax.crypto.SecretKey recoveredValue299 = com.spire.presentation.packages.sprgza.spr_u2042__u203B_((char[])(arg3), (java.lang.String)(recoveredValue298), (int)(8), (byte[])(arg5));
            javax.crypto.SecretKey recoveredValue300 = recoveredValue299;
            java.lang.StringBuilder recoveredValue302 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue303 = ((java.lang.StringBuilder)(recoveredValue302)).insert((int)(0), (java.lang.String)(recoveredValue298));
            java.lang.String recoveredValue304 = "/";
            java.lang.StringBuilder recoveredValue305 = ((java.lang.StringBuilder)(recoveredValue303)).append((java.lang.String)(recoveredValue304));
            java.lang.StringBuilder recoveredValue306 = ((java.lang.StringBuilder)(recoveredValue305)).append((java.lang.String)(recoveredValue63));
            java.lang.String recoveredValue307 = "/";
            java.lang.StringBuilder recoveredValue308 = ((java.lang.StringBuilder)(recoveredValue306)).append((java.lang.String)(recoveredValue307));
            java.lang.StringBuilder recoveredValue309 = ((java.lang.StringBuilder)(recoveredValue308)).append((java.lang.String)(recoveredValue64));
            java.lang.String recoveredValue310 = ((java.lang.StringBuilder)(recoveredValue309)).toString();
            java.lang.String recoveredValue311 = recoveredValue310;
            try {
               javax.crypto.Cipher recoveredValue312 = ((com.spire.presentation.packages.sprhn)(arg1)).spr_u2121_((java.lang.String)(recoveredValue311));
               javax.crypto.Cipher recoveredValue313 = recoveredValue312;
               int recoveredValue317;
               joinrecoveredValue314: {
         if ((arg0 ? 1 : 0) == 0) {
                  recoveredValue317 = (int)(2);
                  break joinrecoveredValue314;
               } else {
                  recoveredValue317 = (int)(1);
                  break joinrecoveredValue314;
               }
               }
               int recoveredValue318 = recoveredValue317;
               joinrecoveredValue319: {
         if (recoveredValue49 != null) {
                  ((javax.crypto.Cipher)(recoveredValue313)).init((int)(recoveredValue318), (java.security.Key)(recoveredValue300), (java.security.spec.AlgorithmParameterSpec)(recoveredValue49));
                  
                  break joinrecoveredValue319;
               } else {
                  ((javax.crypto.Cipher)(recoveredValue313)).init((int)(recoveredValue318), (java.security.Key)(recoveredValue300));
                  
                  break joinrecoveredValue319;
               }
               }
               byte[] recoveredValue322 = ((javax.crypto.Cipher)(recoveredValue313)).doFinal((byte[])(arg2));
               return (byte[])(recoveredValue322);
            } catch (java.lang.Exception recoveredValue323) {
               com.spire.presentation.packages.sprqza recoveredValue327 = new com.spire.presentation.packages.sprqza((java.lang.String)((com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(("s\u0014u\tf\u0018\u007f\u0003xLc\u001f\u007f\u0002qLu\u0005f\u0004s\u001e6A6\u001cz\tw\u001fsLu\u0004s\u000f}Lf\re\u001fa\u0003d\b6\rx\b6\bw\u0018wB"))))), (java.lang.Throwable)(recoveredValue323));
               throw recoveredValue327;
            }
         }
      } else {
         java.lang.String recoveredValue328 = "R)E\tr\t";
         java.lang.String recoveredValue329 = com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(recoveredValue328));
         java.lang.String recoveredValue330 = recoveredValue329;
         java.lang.String recoveredValue331 = "\u0010J\u0007\"\u0011K\u0011<";
         java.lang.String recoveredValue332 = com.spire.presentation.packages.sprdbfa.spr_u2156__u201C_((java.lang.String)(recoveredValue331));
         boolean recoveredValue333 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue332));
         int recoveredValue337;
         joinrecoveredValue334: {
   if ((recoveredValue333 ? 1 : 0) != 0) {
            recoveredValue337 = (int)(0);
            break joinrecoveredValue334;
         } else {
            recoveredValue337 = (int)(1);
            break joinrecoveredValue334;
         }
         }
         int recoveredValue338 = recoveredValue337;
         javax.crypto.SecretKey recoveredValue339 = com.spire.presentation.packages.sprgza.spr_u2501__u2042_((char[])(arg3), (java.lang.String)(recoveredValue330), (int)(24), (byte[])(arg5), (boolean)(((recoveredValue338 & 1) != 0)));
         javax.crypto.SecretKey recoveredValue340 = recoveredValue339;
         java.lang.StringBuilder recoveredValue342 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue343 = ((java.lang.StringBuilder)(recoveredValue342)).insert((int)(0), (java.lang.String)(recoveredValue330));
         java.lang.String recoveredValue344 = "/";
         java.lang.StringBuilder recoveredValue345 = ((java.lang.StringBuilder)(recoveredValue343)).append((java.lang.String)(recoveredValue344));
         java.lang.StringBuilder recoveredValue346 = ((java.lang.StringBuilder)(recoveredValue345)).append((java.lang.String)(recoveredValue63));
         java.lang.String recoveredValue347 = "/";
         java.lang.StringBuilder recoveredValue348 = ((java.lang.StringBuilder)(recoveredValue346)).append((java.lang.String)(recoveredValue347));
         java.lang.StringBuilder recoveredValue349 = ((java.lang.StringBuilder)(recoveredValue348)).append((java.lang.String)(recoveredValue64));
         java.lang.String recoveredValue350 = ((java.lang.StringBuilder)(recoveredValue349)).toString();
         java.lang.String recoveredValue351 = recoveredValue350;
         try {
            javax.crypto.Cipher recoveredValue352 = ((com.spire.presentation.packages.sprhn)(arg1)).spr_u2121_((java.lang.String)(recoveredValue351));
            javax.crypto.Cipher recoveredValue353 = recoveredValue352;
            int recoveredValue357;
            joinrecoveredValue354: {
      if ((arg0 ? 1 : 0) == 0) {
               recoveredValue357 = (int)(2);
               break joinrecoveredValue354;
            } else {
               recoveredValue357 = (int)(1);
               break joinrecoveredValue354;
            }
            }
            int recoveredValue358 = recoveredValue357;
            joinrecoveredValue359: {
      if (recoveredValue49 != null) {
               ((javax.crypto.Cipher)(recoveredValue353)).init((int)(recoveredValue358), (java.security.Key)(recoveredValue340), (java.security.spec.AlgorithmParameterSpec)(recoveredValue49));
               
               break joinrecoveredValue359;
            } else {
               ((javax.crypto.Cipher)(recoveredValue353)).init((int)(recoveredValue358), (java.security.Key)(recoveredValue340));
               
               break joinrecoveredValue359;
            }
            }
            byte[] recoveredValue362 = ((javax.crypto.Cipher)(recoveredValue353)).doFinal((byte[])(arg2));
            return (byte[])(recoveredValue362);
         } catch (java.lang.Exception recoveredValue363) {
            com.spire.presentation.packages.sprqza recoveredValue367 = new com.spire.presentation.packages.sprqza((java.lang.String)((com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)(("s\u0014u\tf\u0018\u007f\u0003xLc\u001f\u007f\u0002qLu\u0005f\u0004s\u001e6A6\u001cz\tw\u001fsLu\u0004s\u000f}Lf\re\u001fa\u0003d\b6\rx\b6\bw\u0018wB"))))), (java.lang.Throwable)(recoveredValue363));
            throw recoveredValue367;
         }
      }
   }

   public static int spr_u2501__u203B_/* $VF was: spr━※ */(String s) {
      if (!spr_u2031_.containsKey(s)) {
         throw new IllegalStateException(new StringBuilder().insert(0, sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("a;/?j-/'f.jti;}tn8h;}={<bn/")).append(s).toString());
      } else {
         return (Integer)spr_u2031_.get(s);
      }
   }

   public static boolean spr_u2026__u203B_/* $VF was: spr…※ */(sprtzd sprtzd) {
      return spr_u201D_.contains(sprtzd);
   }

   public static boolean spr_u2584__u2042_/* $VF was: spr▄⁂ */(sprtzd sprtzd) {
      return spr_u203C_.contains(sprtzd);
   }

   private static SecretKey spr_u2042__u203B_(char[] arg0, String arg1, int arg2, byte[] arg3) {
      return spr_u2501__u2042_(arg0, arg1, arg2, arg3, false);
   }

   private static /* synthetic */ SecretKey spr_u2501__u2042_(char[] arg0, String arg1, int arg2, byte[] arg3, boolean arg4) {
        sprcuca sprcuca2;
        sprcuca sprcuca3 = sprcuca2 = new sprcuca();
        sprcuca3.spr_u2517__u2447_(sprxsb.spr_u2444__u2031_((char[])arg0), arg3);
        byte[] byArray = ((sprnld)sprcuca3.spr_u2122__u2031_(arg2 * 8)).spr_u2447_();
        if (arg4 && byArray.length >= 24) {
            System.arraycopy(byArray, 0, byArray, 16, 8);
        }
        return new SecretKeySpec(byArray, arg1);
    }


   public sprgza() {
      super();
      return;
   }
}
