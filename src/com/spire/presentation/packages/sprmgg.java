package com.spire.presentation.packages;


import com.spire.presentation.packages.spragg;
import com.spire.presentation.packages.sprarg;
import com.spire.presentation.packages.sprbfb;
import com.spire.presentation.packages.sprcah;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprwr;
import com.spire.presentation.packages.sprxgf;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class sprmgg {
   private static final Map spr_u201C_ = new HashMap();
   private static final Map spr_u2018_ = new HashMap();
   private static final Map spr_u2020_ = new HashMap();
   private static final Set spr_u2026_ = new HashSet();
   private static final Map spr_u203C_ = new HashMap();
   private static final Map spr_u201D_ = new HashMap();
   private static final Set spr_u2031_ = new HashSet();

   public static boolean spr_u25A8__u2326_/* $VF was: spr▨⌦ */(sprlem sprlem) {
      return spr_u2031_.contains(sprlem);
   }

   public static boolean spr_u2589__u2327_/* $VF was: spr▉⌧ */(sprlem sprlem) {
      return sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */().startsWith(sprdl.spr_u2530__uFEFF__u2014_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public static int spr_u2501__u203B_/* $VF was: spr━※ */(String s) {
      if (!spr_u203C_.containsKey(s)) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("HD\u0006@CR\u0006XOQC\u000b@DT\u000bGGADTBRCK\u0011\u0006")).append(s).toString()
         );
      } else {
         return (Integer)spr_u203C_.get(s);
      }
   }

   static {
      spr_u2031_.add(sprdl.spr_u00AE_);
      spr_u2031_.add(sprdl.spr_u2447_);
      spr_u2031_.add(sprdl.spr_u2525__uFEFF__u2014_);
      spr_u2031_.add(sprdl.spr_u2020_);
      spr_u2031_.add(sprdl.spr_u2500_);
      spr_u2031_.add(sprdl.spr_u232C_);
      spr_u2026_.add(sprdl.spr_u00B6_);
      spr_u2026_.add(sprdl.spr_u252F_);
      spr_u2026_.add(sprwr.spr_uFE3C_);
      spr_u2026_.add(sprwr.spr_u2503_);
      spr_u2026_.add(sprwr.spr_u232D_);
      spr_u203C_.put(sprdl.spr_u252F_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u203C_.put(sprwr.spr_uFE3C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u203C_.put(sprwr.spr_u2503_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u203C_.put(sprwr.spr_u232D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(256));
      spr_u203C_.put(sprdl.spr_u2013_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u203C_.put(sprdl.spr_u222F__uFEFF__u2014_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(40));
      spr_u203C_.put(sprdl.spr_u21AE_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u203C_.put(sprdl.spr_u21C7_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(192));
      spr_u203C_.put(sprdl.spr_u232E_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(128));
      spr_u203C_.put(sprdl.spr_u203C_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(40));
      spr_u2018_.put(sprdl.spr_u2526_, sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\rv\u000b{}J&I'u\u0002|\fn\u0007|~"));
      spr_u2018_.put(sprdl.spr_u2247_, sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("{d`bm\u0014\\O_Nckjexnj\u0014\u001e\u0010"));
      spr_u2018_.put(sprdl.spr_u2585_, sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\rv\u000b{}J&I'u\u0002|\fn\u0007|z\f}"));
      spr_u2018_.put(sprdl.spr_u250C__uFEFF__u2014_, sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("{d`bm\u0014\\O_Nckjexnj\u0014\u0019\u0012"));
      spr_u2018_.put(sprdl.spr_u2503_, sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\rv\u000b{}J&I'u\u0002|\fn\u0007||\u0005{"));
      spr_u2018_.put(sprwr.spr_u203B_, sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("{d`bm\u0014\\O_Nckjexnj\u0015\u0006\u0014\u0019\u0012"));
      spr_u2018_.put(sprwr.spr_u222C_, sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\rv\u000b{}J&I'u\u0002|\fn\u0007||\u0010}\by"));
      spr_u2018_.put(sprwr.spr_uFEFF__u2014_, sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("{d`bm\u0014\\O_Nckjexnj\u0015\u0006\u0015\u0013\u0012"));
      spr_u2018_.put(sprwr.spr_u201C_, sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\rv\u000b{}J&I'u\u0002|\fn\u0007||\u0010z\f}"));
      spr_u2018_.put(sprqo.spr_u2031_, sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("{d`bm\u0014\\O_Nckjelixr\u0018\u0012\u001a\u0017"));
      spr_u2020_.put(sprdl.spr_u2526_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(20));
      spr_u2020_.put(sprdl.spr_u2247_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u2020_.put(sprdl.spr_u2585_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2020_.put(sprdl.spr_u250C__uFEFF__u2014_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(28));
      spr_u2020_.put(sprdl.spr_u2503_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(48));
      spr_u2020_.put(sprwr.spr_u203B_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(28));
      spr_u2020_.put(sprwr.spr_u222C_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u2020_.put(sprwr.spr_uFEFF__u2014_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(48));
      spr_u2020_.put(sprwr.spr_u201C_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(64));
      spr_u2020_.put(sprqo.spr_u2031_, spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(32));
      spr_u201C_.put(sprdl.spr_u252F_, sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bx\u001cx\u000bx`~\r~`m\u0004~\u001c\b\u001f\\+Y&S("));
      spr_u201C_.put(sprwr.spr_uFE3C_, sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("jcx\thdh\t{MHU\u001cvJBOOEA"));
      spr_u201C_.put(sprwr.spr_u2503_, sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\nn`~\r~`m$^<\n\u001f\\+Y&S("));
      spr_u201C_.put(sprwr.spr_u232D_, sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("jcx\thdh\t{MHU\u001cvJBOOEA"));
      spr_u201D_.put(sprdl.spr_u252F_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\nn\ny\n"));
      spr_u201D_.put(sprwr.spr_uFE3C_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("gnu"));
      spr_u201D_.put(sprwr.spr_u2503_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ex\u001c"));
      spr_u201D_.put(sprwr.spr_u232D_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("gnu"));
   }

   public static byte[] spr_u2581__u2326_(boolean arg0, com.spire.presentation.packages.sprrr arg1, byte[] arg2, char[] arg3, java.lang.String arg4, byte[] arg5) throws com.spire.presentation.packages.spragg {
      javax.crypto.spec.IvParameterSpec recoveredValue1 = new javax.crypto.spec.IvParameterSpec((byte[])(arg5));
      javax.crypto.spec.IvParameterSpec recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "\f\u007f\f";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      java.lang.String recoveredValue5 = recoveredValue4;
      java.lang.String recoveredValue6 = "{mhu\u001evJBOOEA";
      java.lang.String recoveredValue7 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
      java.lang.String recoveredValue8 = recoveredValue7;
      java.lang.String recoveredValue9 = "\u0010\f{\r";
      java.lang.String recoveredValue10 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
      boolean recoveredValue11 = ((java.lang.String)(arg4)).endsWith((java.lang.String)(recoveredValue10));
      java.lang.String recoveredValue21;
      java.lang.String recoveredValue22;
      joinrecoveredValue12: {
if ((recoveredValue11 ? 1 : 0) == 0) {
         recoveredValue21 = (java.lang.String)(recoveredValue5);
recoveredValue22 = (java.lang.String)(recoveredValue8);
         break joinrecoveredValue12;
      } else {
         java.lang.String recoveredValue14 = "emd";
         java.lang.String recoveredValue15 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
         java.lang.String recoveredValue16 = recoveredValue15;
         java.lang.String recoveredValue17 = "\u0001R\u001f\\+Y&S(";
         java.lang.String recoveredValue18 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
         java.lang.String recoveredValue19 = recoveredValue18;
         recoveredValue21 = (java.lang.String)(recoveredValue16);
recoveredValue22 = (java.lang.String)(recoveredValue19);
         break joinrecoveredValue12;
      }
      }
      java.lang.String recoveredValue23 = "\u0006chd";
      java.lang.String recoveredValue24 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
      boolean recoveredValue25 = ((java.lang.String)(arg4)).endsWith((java.lang.String)(recoveredValue24));
      javax.crypto.spec.IvParameterSpec recoveredValue49;
      java.lang.String recoveredValue50;
      joinrecoveredValue26: {
if ((recoveredValue25 ? 1 : 0) != 0) {
         java.lang.String recoveredValue27 = "\n~\r";
         java.lang.String recoveredValue28 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
         java.lang.String recoveredValue29 = recoveredValue28;
         java.lang.Object recoveredValue30 = null;
         recoveredValue49 = (javax.crypto.spec.IvParameterSpec)((javax.crypto.spec.IvParameterSpec)(recoveredValue30));
recoveredValue50 = (java.lang.String)(recoveredValue29);
         break joinrecoveredValue26;
      } else {
         java.lang.String recoveredValue32 = "\u000bx\u001c\u0010\ny\n";
         java.lang.String recoveredValue33 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
         boolean recoveredValue34 = ((java.lang.String)(recoveredValue33)).equals((java.lang.Object)(arg4));
         if ((recoveredValue34 ? 1 : 0) != 0) {
            java.lang.String recoveredValue35 = "\n~\r";
            java.lang.String recoveredValue36 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue35));
            java.lang.String recoveredValue37 = recoveredValue36;
            java.lang.Object recoveredValue38 = null;
            recoveredValue49 = (javax.crypto.spec.IvParameterSpec)((javax.crypto.spec.IvParameterSpec)(recoveredValue38));
recoveredValue50 = (java.lang.String)(recoveredValue37);
            break joinrecoveredValue26;
         } else {
            java.lang.String recoveredValue40 = "ocx\u000bnbn\u0015";
            java.lang.String recoveredValue41 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue40));
            boolean recoveredValue42 = ((java.lang.String)(recoveredValue41)).equals((java.lang.Object)(arg4));
            if ((recoveredValue42 ? 1 : 0) == 0) {
               recoveredValue49 = (javax.crypto.spec.IvParameterSpec)(recoveredValue2);
recoveredValue50 = (java.lang.String)(recoveredValue21);
               break joinrecoveredValue26;
            } else {
               java.lang.String recoveredValue44 = "\n~\r";
               java.lang.String recoveredValue45 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue44));
               java.lang.String recoveredValue46 = recoveredValue45;
               java.lang.Object recoveredValue47 = null;
               recoveredValue49 = (javax.crypto.spec.IvParameterSpec)((javax.crypto.spec.IvParameterSpec)(recoveredValue47));
recoveredValue50 = (java.lang.String)(recoveredValue46);
               break joinrecoveredValue26;
            }
         }
      }
      }
      java.lang.String recoveredValue51 = "\u0006imd";
      java.lang.String recoveredValue52 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue51));
      boolean recoveredValue53 = ((java.lang.String)(arg4)).endsWith((java.lang.String)(recoveredValue52));
      java.lang.String recoveredValue63;
      java.lang.String recoveredValue64;
      joinrecoveredValue54: {
if ((recoveredValue53 ? 1 : 0) == 0) {
         recoveredValue63 = (java.lang.String)(recoveredValue50);
recoveredValue64 = (java.lang.String)(recoveredValue22);
         break joinrecoveredValue54;
      } else {
         java.lang.String recoveredValue56 = "\u0000{\r";
         java.lang.String recoveredValue57 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
         java.lang.String recoveredValue58 = recoveredValue57;
         java.lang.String recoveredValue59 = "hDvJBOOEA";
         java.lang.String recoveredValue60 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue59));
         java.lang.String recoveredValue61 = recoveredValue60;
         recoveredValue63 = (java.lang.String)(recoveredValue58);
recoveredValue64 = (java.lang.String)(recoveredValue61);
         break joinrecoveredValue54;
      }
      }
      java.lang.String recoveredValue65 = "\u000bx\u001c\u0010\ny\n";
      java.lang.String recoveredValue66 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue65));
      boolean recoveredValue67 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue66));
      if ((recoveredValue67 ? 1 : 0) == 0) {
         java.lang.String recoveredValue68 = "ocx\u000b";
         java.lang.String recoveredValue69 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue68));
         boolean recoveredValue70 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue69));
         if ((recoveredValue70 ? 1 : 0) == 0) {
            java.lang.String recoveredValue71 = "\r{b";
            java.lang.String recoveredValue72 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue71));
            boolean recoveredValue73 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue72));
            if ((recoveredValue73 ? 1 : 0) == 0) {
               java.lang.String recoveredValue74 = "o\f\u000fb";
               java.lang.String recoveredValue75 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue74));
               boolean recoveredValue76 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue75));
               if ((recoveredValue76 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue77 = "jcx\u000b";
                  java.lang.String recoveredValue78 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue77));
                  boolean recoveredValue79 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue78));
                  if ((recoveredValue79 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprcah recoveredValue83 = new com.spire.presentation.packages.sprcah((java.lang.String)((com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)((":S$S J!\u001d*S,O6M;T SoJ&I'\u001d?O&K.I*\u001d$X6"))))));
                     throw recoveredValue83;
                  } else {
                     java.lang.String recoveredValue84 = "\u000ex\u001c";
                     java.lang.String recoveredValue85 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue84));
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
                     java.lang.String recoveredValue95 = "jcx\u000b\u001a\u0014\u0013\u000b";
                     java.lang.String recoveredValue96 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue95));
                     boolean recoveredValue97 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue96));
                     if ((recoveredValue97 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue98 = "|\nnb\fv\u000fb";
                        java.lang.String recoveredValue99 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue98));
                        boolean recoveredValue100 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue99));
                        if ((recoveredValue100 ? 1 : 0) == 0) {
                           java.lang.String recoveredValue101 = "jcx\u000b\u0019\u0013\u001d\u000b";
                           java.lang.String recoveredValue102 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue101));
                           boolean recoveredValue103 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue102));
                           if ((recoveredValue103 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprcah recoveredValue107 = new com.spire.presentation.packages.sprcah((java.lang.String)((com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)((":S$S J!\u001d\u000ex\u001c\u001d*S,O6M;T SoJ&I'\u001d?O&K.I*\u001d$X6"))))));
                              throw recoveredValue107;
                           } else {
                              int recoveredValue108 = 256;
                              java.lang.String recoveredValue109 = "gnu";
                              java.lang.String recoveredValue110 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue109));
                              int recoveredValue111 = (recoveredValue108 / 8);
                              javax.crypto.SecretKey recoveredValue112 = com.spire.presentation.packages.sprmgg.spr_u2539__u232B_((com.spire.presentation.packages.sprrr)(arg1), (char[])(arg3), (java.lang.String)(recoveredValue110), (int)(recoveredValue111), (byte[])(recoveredValue94));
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
                                 javax.crypto.Cipher recoveredValue125 = ((com.spire.presentation.packages.sprrr)(arg1)).spr_u2121_((java.lang.String)(recoveredValue124));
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
                                 com.spire.presentation.packages.sprcah recoveredValue140 = new com.spire.presentation.packages.sprcah((java.lang.String)((com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(("N^HC[RBIE\u0006^UBHL\u0006HO[NNT\u000b\u000b\u000bVGCJUN\u0006HNNE@\u0006[GXU\\IYB\u000bGEB\u000bBJRJ\b"))))), (java.lang.Throwable)(recoveredValue136));
                                 throw recoveredValue140;
                              }
                           }
                        } else {
                           int recoveredValue141 = 192;
                           java.lang.String recoveredValue142 = "gnu";
                           java.lang.String recoveredValue143 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue142));
                           int recoveredValue144 = (recoveredValue141 / 8);
                           javax.crypto.SecretKey recoveredValue145 = com.spire.presentation.packages.sprmgg.spr_u2539__u232B_((com.spire.presentation.packages.sprrr)(arg1), (char[])(arg3), (java.lang.String)(recoveredValue143), (int)(recoveredValue144), (byte[])(recoveredValue94));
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
                              javax.crypto.Cipher recoveredValue158 = ((com.spire.presentation.packages.sprrr)(arg1)).spr_u2121_((java.lang.String)(recoveredValue157));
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
                              com.spire.presentation.packages.sprcah recoveredValue173 = new com.spire.presentation.packages.sprcah((java.lang.String)((com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(("N^HC[RBIE\u0006^UBHL\u0006HO[NNT\u000b\u000b\u000bVGCJUN\u0006HNNE@\u0006[GXU\\IYB\u000bGEB\u000bBJRJ\b"))))), (java.lang.Throwable)(recoveredValue169));
                              throw recoveredValue173;
                           }
                        }
                     } else {
                        int recoveredValue174 = 128;
                        java.lang.String recoveredValue175 = "gnu";
                        java.lang.String recoveredValue176 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue175));
                        int recoveredValue177 = (recoveredValue174 / 8);
                        javax.crypto.SecretKey recoveredValue178 = com.spire.presentation.packages.sprmgg.spr_u2539__u232B_((com.spire.presentation.packages.sprrr)(arg1), (char[])(arg3), (java.lang.String)(recoveredValue176), (int)(recoveredValue177), (byte[])(recoveredValue94));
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
                           javax.crypto.Cipher recoveredValue191 = ((com.spire.presentation.packages.sprrr)(arg1)).spr_u2121_((java.lang.String)(recoveredValue190));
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
                           com.spire.presentation.packages.sprcah recoveredValue206 = new com.spire.presentation.packages.sprcah((java.lang.String)((com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(("N^HC[RBIE\u0006^UBHL\u0006HO[NNT\u000b\u000b\u000bVGCJUN\u0006HNNE@\u0006[GXU\\IYB\u000bGEB\u000bBJRJ\b"))))), (java.lang.Throwable)(recoveredValue202));
                           throw recoveredValue206;
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue207 = "RC2";
                  java.lang.String recoveredValue208 = recoveredValue207;
                  int recoveredValue209 = 128;
                  java.lang.String recoveredValue210 = "th\u0014\u0006\u0012\u001b\u000b";
                  java.lang.String recoveredValue211 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue210));
                  boolean recoveredValue212 = ((java.lang.String)(arg4)).startsWith((java.lang.String)(recoveredValue211));
                  int recoveredValue225;
                  joinrecoveredValue213: {
            if ((recoveredValue212 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue214 = "\u001d~}\u0010y\tb";
                     java.lang.String recoveredValue215 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue214));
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
                  javax.crypto.SecretKey recoveredValue227 = com.spire.presentation.packages.sprmgg.spr_u2539__u232B_((com.spire.presentation.packages.sprrr)(arg1), (char[])(arg3), (java.lang.String)(recoveredValue208), (int)(recoveredValue226), (byte[])(arg5));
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
                     javax.crypto.Cipher recoveredValue249 = ((com.spire.presentation.packages.sprrr)(arg1)).spr_u2121_((java.lang.String)(recoveredValue248));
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
                     com.spire.presentation.packages.sprcah recoveredValue264 = new com.spire.presentation.packages.sprcah((java.lang.String)((com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(("N^HC[RBIE\u0006^UBHL\u0006HO[NNT\u000b\u000b\u000bVGCJUN\u0006HNNE@\u0006[GXU\\IYB\u000bGEB\u000bBJRJ\b"))))), (java.lang.Throwable)(recoveredValue260));
                     throw recoveredValue264;
                  }
               }
            } else {
               java.lang.String recoveredValue265 = "iJDQMOXN";
               java.lang.String recoveredValue266 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue265));
               java.lang.String recoveredValue267 = recoveredValue266;
               javax.crypto.SecretKey recoveredValue268 = com.spire.presentation.packages.sprmgg.spr_u2539__u232B_((com.spire.presentation.packages.sprrr)(arg1), (char[])(arg3), (java.lang.String)(recoveredValue267), (int)(16), (byte[])(arg5));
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
                  javax.crypto.Cipher recoveredValue281 = ((com.spire.presentation.packages.sprrr)(arg1)).spr_u2121_((java.lang.String)(recoveredValue280));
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
                  com.spire.presentation.packages.sprcah recoveredValue296 = new com.spire.presentation.packages.sprcah((java.lang.String)((com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(("N^HC[RBIE\u0006^UBHL\u0006HO[NNT\u000b\u000b\u000bVGCJUN\u0006HNNE@\u0006[GXU\\IYB\u000bGEB\u000bBJRJ\b"))))), (java.lang.Throwable)(recoveredValue292));
                  throw recoveredValue296;
               }
            }
         } else {
            java.lang.String recoveredValue297 = "DES";
            java.lang.String recoveredValue298 = recoveredValue297;
            javax.crypto.SecretKey recoveredValue299 = com.spire.presentation.packages.sprmgg.spr_u2539__u232B_((com.spire.presentation.packages.sprrr)(arg1), (char[])(arg3), (java.lang.String)(recoveredValue298), (int)(8), (byte[])(arg5));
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
               javax.crypto.Cipher recoveredValue312 = ((com.spire.presentation.packages.sprrr)(arg1)).spr_u2121_((java.lang.String)(recoveredValue311));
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
               com.spire.presentation.packages.sprcah recoveredValue327 = new com.spire.presentation.packages.sprcah((java.lang.String)((com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(("N^HC[RBIE\u0006^UBHL\u0006HO[NNT\u000b\u000b\u000bVGCJUN\u0006HNNE@\u0006[GXU\\IYB\u000bGEB\u000bBJRJ\b"))))), (java.lang.Throwable)(recoveredValue323));
               throw recoveredValue327;
            }
         }
      } else {
         java.lang.String recoveredValue328 = "ocxCOC";
         java.lang.String recoveredValue329 = com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(recoveredValue328));
         java.lang.String recoveredValue330 = recoveredValue329;
         java.lang.String recoveredValue331 = "y\nnbx\u000bx|";
         java.lang.String recoveredValue332 = com.spire.presentation.packages.sprbfb.spr_u2156__u201C_((java.lang.String)(recoveredValue331));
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
         javax.crypto.SecretKey recoveredValue339 = com.spire.presentation.packages.sprmgg.spr_u2514__u2326_((com.spire.presentation.packages.sprrr)(arg1), (char[])(arg3), (java.lang.String)(recoveredValue330), (int)(24), (byte[])(arg5), (boolean)(((recoveredValue338 & 1) != 0)));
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
            javax.crypto.Cipher recoveredValue352 = ((com.spire.presentation.packages.sprrr)(arg1)).spr_u2121_((java.lang.String)(recoveredValue351));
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
            com.spire.presentation.packages.sprcah recoveredValue367 = new com.spire.presentation.packages.sprcah((java.lang.String)((com.spire.presentation.packages.sprarg.spr_u2156__u201C_((java.lang.String)(("N^HC[RBIE\u0006^UBHL\u0006HO[NNT\u000b\u000b\u000bVGCJUN\u0006HNNE@\u0006[GXU\\IYB\u000bGEB\u000bBJRJ\b"))))), (java.lang.Throwable)(recoveredValue363));
            throw recoveredValue367;
         }
      }
   }

   public static boolean spr_u25CF__u2326_/* $VF was: spr●⌦ */(sprddm sprddm) {
      return sprddm == null || sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u2526_);
   }

   public static int spr_u258D__u2327_/* $VF was: spr▍⌧ */(sprlem sprlem) {
      if (!spr_u2020_.containsKey(sprlem)) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("S \u001d<\\#IoN&G*\u001d)R=\u001d.Q(R=T;U\"\u0007o")).append(sprlem).toString()
         );
      } else {
         return (Integer)spr_u2020_.get(sprlem);
      }
   }

   public static String spr_u2524__u232B_/* $VF was: spr┤⌫ */(sprlem sprlem) {
      String s;
      return (s = (String)spr_u201C_.get(sprlem)) != null ? s : sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public static SecretKey spr_u252B__u2326_/* $VF was: spr┫⌦ */(sprrr sprrr, String s, char[] achar, byte[] abyte, int i, sprddm sprddm) throws NoSuchProviderException, NoSuchAlgorithmException, InvalidKeySpecException {
      String s1;
      if ((s1 = (String)spr_u2018_.get(sprddm.spr_u250F_/* $VF was: spr┏ */())) == null) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("SEMEI\\H\u000bvy`\u000bOE\u0006{mhu\b\u0014\u0011\u0006"))
               .append(sprddm.spr_u250F_/* $VF was: spr┏ */())
               .toString()
         );
      }

      SecretKeyFactory secretkeyfactory = sprrr.spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(s1);
      SecretKey secretkey = secretkeyfactory.generateSecret(new PBEKeySpec(achar, abyte, i, spr_u2501__u203B_/* $VF was: spr━※ */(s)));
      return new SecretKeySpec(secretkey.getEncoded(), s);
   }

   public static SecretKey spr_u253E__u2326_/* $VF was: spr┾⌦ */(sprrr sprrr, String s, char[] achar, byte[] abyte, int i) throws NoSuchProviderException, NoSuchAlgorithmException, InvalidKeySpecException {
      SecretKeyFactory secretkeyfactory = sprrr.spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\rv\u000b{}J&I'\u0005\rt\u001b"));
      SecretKey secretkey = secretkeyfactory.generateSecret(new PBEKeySpec(achar, abyte, i, spr_u2501__u203B_/* $VF was: spr━※ */(s)));
      return new SecretKeySpec(secretkey.getEncoded(), spr_u2440__u232B_/* $VF was: spr⑀⌫ */(s));
   }

   public static String spr_u2440__u232B_/* $VF was: spr⑀⌫ */(String s) {
      String s1;
      return (s1 = (String)spr_u201D_.get(s)) != null ? s1 : s;
   }

   public static boolean spr_u244A__u2326_/* $VF was: spr⑊⌦ */(sprlem sprlem) {
      return spr_u2026_.contains(sprlem);
   }

   private static SecretKey spr_u2539__u232B_(sprrr arg0, char[] arg1, String arg2, int arg3, byte[] arg4) throws spragg {
      return spr_u2514__u2326_(arg0, arg1, arg2, arg3, arg4, false);
   }

   private static /* synthetic */ SecretKey spr_u2514__u2326_(sprrr arg0, char[] arg1, String arg2, int arg3, byte[] arg4, boolean arg5) throws spragg {
        try {
            PBEKeySpec pBEKeySpec = new PBEKeySpec(arg1, arg4, 1, arg3 * 8);
            byte[] byArray = arg0.spr_u25CD__uFEFF__u2014_(sprbfb.spr_u2156__u201C_((String)"\u001f\u007f\u0004y\t\u0010\u0000M*S\u001cn\u0003")).generateSecret(pBEKeySpec).getEncoded();
            if (arg5 && byArray.length >= 24) {
                System.arraycopy(byArray, 0, byArray, 16, 8);
            }
            return new SecretKeySpec(byArray, arg2);
        }
        catch (GeneralSecurityException generalSecurityException) {
            throw new spragg(new StringBuilder().insert(0, sprarg.spr_u2156__u201C_((String)"~HJDGC\u000bRD\u0006HTNG_C\u000bi[CEuxj\u000bvib``\u0011\u0006")).append(generalSecurityException.getMessage()).toString(), (Exception)generalSecurityException);
        }
    }


   public sprmgg() {
      super();
      return;
   }
}
