package com.spire.presentation.packages;

import java.io.File;
import java.security.Security;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.NoSuchProviderException;

public class sprasg {
   public static void main(String[] astring) throws Exception {
      Security.addProvider(new sprsci());
      if (astring.length == 0) {
         System.err
            .println(
               sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "c\u001fw\u000bsV6's\u0015T\re\tr w\u001eq\tP\u0005z\tF\u001ey\u000fs\u001fe\u0003dL;\tjArLMAw\u0010w\u0005KLp\u0005z\t67e\tu\u001es\u0018]\to*\u007f\u0000sLf\re\u001fF\u0004d\re\tj\u001cc\u000e]\to*\u007f\u0000s1"
               )
            );
      } else if (astring[0].equals(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0019"))) {
         if (!astring[1].equals(sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\r"))
            && !astring[1].equals(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\f\u0015"))
            && !astring[1].equals(sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u007f\r"))) {
            boolean flag = astring[1].equals(sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u0005"));
            StringBuilder stringbuilder = new StringBuilder();
            if (flag) {
               stringbuilder = new StringBuilder();
               spr_u233E__u2326_/* $VF was: spr⌾⌦ */(
                  stringbuilder.insert(0, astring[2]).append(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u001e\u001d\u001b")).toString(),
                  astring[2],
                  astring[3],
                  false,
                  true
               );
            } else {
               stringbuilder = new StringBuilder();
               spr_u233E__u2326_/* $VF was: spr⌾⌦ */(
                  stringbuilder.insert(0, astring[1]).append(sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u000ef\u000b")).toString(),
                  astring[1],
                  astring[2],
                  false,
                  false
               );
            }
         } else {
            spr_u233E__u2326_/* $VF was: spr⌾⌦ */(
               new StringBuilder().insert(0, astring[2]).append(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u001d\u001e\u001f")).toString(),
               astring[2],
               astring[3],
               true,
               astring[1].indexOf(105) > 0
            );
         }
      } else if (astring[0].equals(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0018"))) {
         spr_u2507__u2326_/* $VF was: spr┇⌦ */(
            astring[1],
            astring[2],
            astring[3].toCharArray(),
            new StringBuilder().insert(0, new File(astring[1]).getName()).append(sprkgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0003c\u0018")).toString()
         );
      } else {
         System.err
            .println(
               sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0018\u000f\f\u001b\bFM7\b\u0005/\u001d\u001e\u0019\t0\f\u000e\n\u0019+\u0015\u0001\u0019=\u000e\u0002\u001f\b\u000f\u001e\u0013\u001f\\@\u0018\u0011Q\b\\6Q\f\u0000\f\u00150\\\u000b\u0015\u0001\u0019M'\u001e\u0019\u000e\u000e\b\b&\u0019\u0014:\u0004\u0010\b\\\u001d\u001d\u001e\u000f=\u0014\u001f\u001d\u001e\u0019\u0011\f\u0018\u001e&\u0019\u0014:\u0004\u0010\b!"
               )
            );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3;
      int l1 = 4 << 4 ^ 3 << 2 ^ 1;
      int i2 = (2 ^ 5) << 3 ^ 2;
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

   private static void spr_u233E__u2326_(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, boolean arg3, boolean arg4) throws java.io.IOException, java.security.NoSuchProviderException, com.spire.presentation.packages.sprtqg {
      java.io.BufferedOutputStream recoveredValue3 = new java.io.BufferedOutputStream((java.io.OutputStream)((new java.io.FileOutputStream((java.lang.String)(arg0)))));
      java.io.BufferedOutputStream recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprvbh recoveredValue5 = com.spire.presentation.packages.sprazg.spr_u2512__u232B_((java.lang.String)(arg2));
      com.spire.presentation.packages.sprvbh recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprasg.spr_u2590__u2326_((java.io.OutputStream)(recoveredValue4), (java.lang.String)(arg1), (com.spire.presentation.packages.sprvbh)(recoveredValue6), (boolean)(arg3), (boolean)(arg4));
      ((java.io.OutputStream)(recoveredValue4)).close();
      return;
   }

   private static void spr_u2507__u2326_(java.lang.String arg0, java.lang.String arg1, char[] arg2, java.lang.String arg3) throws java.io.IOException, java.security.NoSuchProviderException {
      java.io.BufferedInputStream recoveredValue3 = new java.io.BufferedInputStream((java.io.InputStream)((new java.io.FileInputStream((java.lang.String)(arg0)))));
      java.io.BufferedInputStream recoveredValue4 = recoveredValue3;
      java.io.BufferedInputStream recoveredValue8 = new java.io.BufferedInputStream((java.io.InputStream)((new java.io.FileInputStream((java.lang.String)(arg1)))));
      java.io.BufferedInputStream recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprasg.spr_u257A__u2326_((java.io.InputStream)(recoveredValue4), (java.io.InputStream)(recoveredValue9), (char[])(arg2), (java.lang.String)(arg3));
      ((java.io.InputStream)(recoveredValue8)).close();
      ((java.io.InputStream)(recoveredValue4)).close();
      return;
   }

   private static void spr_u2590__u2326_(java.io.OutputStream arg0, java.lang.String arg1, com.spire.presentation.packages.sprvbh arg2, boolean arg3, boolean arg4) throws java.io.IOException, java.security.NoSuchProviderException {
      java.io.OutputStream recoveredValue6;
      joinrecoveredValue0: {
if ((arg3 ? 1 : 0) == 0) {
         recoveredValue6 = (java.io.OutputStream)(arg0);
         break joinrecoveredValue0;
      } else {
         com.spire.presentation.packages.sprczl recoveredValue3 = new com.spire.presentation.packages.sprczl((java.io.OutputStream)(arg0));
         com.spire.presentation.packages.sprczl recoveredValue4 = recoveredValue3;
         recoveredValue6 = (java.io.OutputStream)(recoveredValue4);
         break joinrecoveredValue0;
      }
      }
      try {
         com.spire.presentation.packages.sprlbh recoveredValue8 = new com.spire.presentation.packages.sprlbh((int)(3));
         java.lang.String recoveredValue9 = "BC";
         com.spire.presentation.packages.sprlbh recoveredValue10 = ((com.spire.presentation.packages.sprlbh)(recoveredValue8)).spr_u253B__u2042_((java.lang.String)(recoveredValue9));
         java.security.SecureRandom recoveredValue12 = new java.security.SecureRandom();
         com.spire.presentation.packages.sprlbh recoveredValue13 = ((com.spire.presentation.packages.sprlbh)(recoveredValue10)).spr_u2159__u2042_((java.security.SecureRandom)(recoveredValue12));
         com.spire.presentation.packages.sprlbh recoveredValue14 = ((com.spire.presentation.packages.sprlbh)(recoveredValue13)).spr_u2154__u2013_((boolean)(arg4));
         com.spire.presentation.packages.sprlbh recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprgvg recoveredValue17 = new com.spire.presentation.packages.sprgvg((com.spire.presentation.packages.sprvd)(recoveredValue15));
         com.spire.presentation.packages.sprgvg recoveredValue18 = recoveredValue17;
         com.spire.presentation.packages.sprurg recoveredValue20 = new com.spire.presentation.packages.sprurg((com.spire.presentation.packages.sprvbh)(arg2));
         java.lang.String recoveredValue21 = "BC";
         com.spire.presentation.packages.sprurg recoveredValue22 = ((com.spire.presentation.packages.sprurg)(recoveredValue20)).spr_u253B__u2042_((java.lang.String)(recoveredValue21));
         ((com.spire.presentation.packages.sprgvg)(recoveredValue18)).spr_u251B__u232C_((com.spire.presentation.packages.spryvg)(recoveredValue22));
         byte[] recoveredValue23 = new byte[65536];
         java.io.OutputStream recoveredValue24 = ((com.spire.presentation.packages.sprgvg)(recoveredValue18)).spr_u233B__u232C_((java.io.OutputStream)(recoveredValue6), (byte[])(recoveredValue23));
         java.io.OutputStream recoveredValue25 = recoveredValue24;
         com.spire.presentation.packages.sprnwg recoveredValue27 = new com.spire.presentation.packages.sprnwg((int)(1));
         com.spire.presentation.packages.sprnwg recoveredValue28 = recoveredValue27;
         java.io.OutputStream recoveredValue29 = ((com.spire.presentation.packages.sprnwg)(recoveredValue28)).spr_u252D__u21A0_((java.io.OutputStream)(recoveredValue25));
         java.io.File recoveredValue31 = new java.io.File((java.lang.String)(arg1));
         byte[] recoveredValue32 = new byte[65536];
         com.spire.presentation.packages.sprmxg.spr_u251A__u232B_((java.io.OutputStream)(recoveredValue29), (char)((char)(98)), (java.io.File)(recoveredValue31), (byte[])(recoveredValue32));
         ((com.spire.presentation.packages.sprnwg)(recoveredValue28)).spr_u222C__uFEFF__u2014_();
         ((java.io.OutputStream)(recoveredValue25)).close();
         if (!((arg3 ? 1 : 0) == 0)) {
            ((java.io.OutputStream)(recoveredValue6)).close();
            return;
         }
         return;
      } catch (com.spire.presentation.packages.sprtqg recoveredValue33) {
         java.io.PrintStream recoveredValue34 = java.lang.System.err;
         ((java.io.PrintStream)(recoveredValue34)).println((java.lang.Object)(recoveredValue33));
         java.lang.Exception recoveredValue35 = ((com.spire.presentation.packages.sprtqg)(recoveredValue33)).spr_u251F__u201D_();
         if (recoveredValue35 == null) {
            return;
         } else {
            java.lang.Exception recoveredValue36 = ((com.spire.presentation.packages.sprtqg)(recoveredValue33)).spr_u251F__u201D_();
            ((java.lang.Exception)(recoveredValue36)).printStackTrace();
            return;
         }
      }
   }

   private static void spr_u257A__u2326_(java.io.InputStream arg0, java.io.InputStream arg1, char[] arg2, java.lang.String arg3) throws java.io.IOException, java.security.NoSuchProviderException {
      java.io.InputStream recoveredValue0 = com.spire.presentation.packages.sprmxg.spr_u250D__u232B_((java.io.InputStream)(arg0));
      java.io.InputStream recoveredValue1 = recoveredValue0;
      try {
         com.spire.presentation.packages.sprwvg recoveredValue3 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue1));
         com.spire.presentation.packages.sprwvg recoveredValue4 = recoveredValue3;
         java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprwvg)(recoveredValue3)).spr_u203C__u232B_();
         java.lang.Object recoveredValue6 = recoveredValue5;
         boolean recoveredValue7 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprkbh);
         if ((recoveredValue7 ? 1 : 0) == 0) {
            java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprwvg)(recoveredValue4)).spr_u203C__u232B_();
            com.spire.presentation.packages.sprkbh recoveredValue9 = (com.spire.presentation.packages.sprkbh)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprkbh recoveredValue10 = recoveredValue9;
            java.util.Iterator recoveredValue11 = ((com.spire.presentation.packages.sprkbh)(recoveredValue9)).spr_u2524__u232C_();
            java.util.Iterator recoveredValue12 = recoveredValue11;
            java.lang.Object recoveredValue13 = null;
            java.lang.Object recoveredValue14 = null;
            com.spire.presentation.packages.sprlsg recoveredValue19 = new com.spire.presentation.packages.sprlsg((java.io.InputStream)((com.spire.presentation.packages.sprmxg.spr_u250D__u232B_((java.io.InputStream)(arg1)))), (com.spire.presentation.packages.sprrk)((new com.spire.presentation.packages.sprmwg())));
            com.spire.presentation.packages.sprlsg recoveredValue20 = recoveredValue19;
            com.spire.presentation.packages.sprmah recoveredValue21 = (com.spire.presentation.packages.sprmah)((com.spire.presentation.packages.sprmah)(recoveredValue13));
            com.spire.presentation.packages.sprgzg recoveredValue22 = (com.spire.presentation.packages.sprgzg)((com.spire.presentation.packages.sprgzg)(recoveredValue14));
            com.spire.presentation.packages.sprmah recoveredValue23 = (com.spire.presentation.packages.sprmah)((com.spire.presentation.packages.sprmah)(recoveredValue13));
            looprecoveredValue24: while (true) {
               if (recoveredValue23 != null) {
                  if (!(recoveredValue21 != null)) {
                     java.lang.IllegalArgumentException recoveredValue28 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(("\u001fs\u000fd\tbL}\toLp\u0003dL{\te\u001fw\u000bsLx\u0003bLp\u0003c\u0002rB"))))));
                     throw recoveredValue28;
                  }
                  com.spire.presentation.packages.sprktg recoveredValue30 = new com.spire.presentation.packages.sprktg();
                  java.lang.String recoveredValue31 = "BC";
                  com.spire.presentation.packages.sprktg recoveredValue32 = ((com.spire.presentation.packages.sprktg)(recoveredValue30)).spr_u253B__u2042_((java.lang.String)(recoveredValue31));
                  com.spire.presentation.packages.sprti recoveredValue33 = ((com.spire.presentation.packages.sprktg)(recoveredValue32)).spr_u253C__u2326_((com.spire.presentation.packages.sprmah)(recoveredValue21));
                  java.io.InputStream recoveredValue34 = ((com.spire.presentation.packages.sprgzg)(recoveredValue22)).spr_u2553__u232C_((com.spire.presentation.packages.sprti)(recoveredValue33));
                  java.io.InputStream recoveredValue35 = recoveredValue34;
                  com.spire.presentation.packages.sprwvg recoveredValue37 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue35));
                  java.lang.Object recoveredValue38 = ((com.spire.presentation.packages.sprwvg)(recoveredValue37)).spr_u203C__u232B_();
                  com.spire.presentation.packages.sprftg recoveredValue39 = (com.spire.presentation.packages.sprftg)((java.lang.Object)(recoveredValue38));
                  com.spire.presentation.packages.sprftg recoveredValue40 = recoveredValue39;
                  java.io.BufferedInputStream recoveredValue43 = new java.io.BufferedInputStream((java.io.InputStream)((((com.spire.presentation.packages.sprftg)(recoveredValue40)).spr_u2514__u232C_())));
                  java.io.BufferedInputStream recoveredValue44 = recoveredValue43;
                  com.spire.presentation.packages.sprwvg recoveredValue46 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue44));
                  java.lang.Object recoveredValue47 = ((com.spire.presentation.packages.sprwvg)(recoveredValue46)).spr_u203C__u232B_();
                  java.lang.Object recoveredValue48 = recoveredValue47;
                  boolean recoveredValue49 = ((java.lang.Object)(recoveredValue47) instanceof com.spire.presentation.packages.sprpzg);
                  if ((recoveredValue49 ? 1 : 0) == 0) {
                     boolean recoveredValue50 = ((java.lang.Object)(recoveredValue48) instanceof com.spire.presentation.packages.sprwsg);
                     if (!((recoveredValue50 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprtqg recoveredValue54 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(("\u0019\u0003\u001f\u001f\u0005\u001d\b\b\u0018M\u0011\b\u000f\u001e\u001d\n\u0019M\u001f\u0002\u0012\u0019\u001d\u0004\u0012\u001e\\\f\\\u001e\u0015\n\u0012\b\u0018M\u0011\b\u000f\u001e\u001d\n\u0019MQM\u0012\u0002\bM\u0010\u0004\b\b\u000e\f\u0010M\u0018\f\b\fR"))))));
                        throw recoveredValue54;
                     }
                     com.spire.presentation.packages.sprtqg recoveredValue58 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(("{\te\u001fw\u000bsL\u007f\u001f6\u0002y\u00186\r6\u001f\u007f\u0001f\u0000sLs\u0002u\u001eo\u001cb\trLp\u0005z\t6A6\u0018o\u001csLc\u0002}\u0002y\u001bxB"))))));
                     throw recoveredValue58;
                  } else {
                     com.spire.presentation.packages.sprpzg recoveredValue59 = (com.spire.presentation.packages.sprpzg)((java.lang.Object)(recoveredValue48));
                     com.spire.presentation.packages.sprpzg recoveredValue60 = recoveredValue59;
                     java.lang.String recoveredValue61 = ((com.spire.presentation.packages.sprpzg)(recoveredValue59)).spr_u2509__u2021_();
                     java.lang.String recoveredValue62 = recoveredValue61;
                     int recoveredValue63 = ((java.lang.String)(recoveredValue61)).length();
                     if (recoveredValue63 != 0) {
                        java.io.InputStream recoveredValue64 = ((com.spire.presentation.packages.sprpzg)(recoveredValue60)).spr_u2530__uFEFF__u2014_();
                        java.io.InputStream recoveredValue65 = recoveredValue64;
                        java.io.FileOutputStream recoveredValue67 = new java.io.FileOutputStream((java.lang.String)(recoveredValue62));
                        java.io.FileOutputStream recoveredValue68 = recoveredValue67;
                        com.spire.presentation.packages.sprkqe.spr_u252D__u222C_((java.io.InputStream)(recoveredValue65), (java.io.OutputStream)(recoveredValue68), (int)(8192));
                        ((java.io.OutputStream)(recoveredValue68)).close();
                        boolean recoveredValue69 = ((com.spire.presentation.packages.sprgzg)(recoveredValue22)).spr_u3020__u232B_();
                        if (!((recoveredValue69 ? 1 : 0) == 0)) {
                           boolean recoveredValue70 = ((com.spire.presentation.packages.sprgzg)(recoveredValue22)).spr_u2508__u2042_();
                           if (!((recoveredValue70 ? 1 : 0) != 0)) {
                              java.io.PrintStream recoveredValue71 = java.lang.System.err;
                              java.lang.String recoveredValue72 = "\u0000\u0019\u001e\u000f\f\u001b\b\\\u000b\u001d\u0004\u0010\b\u0018M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                              java.lang.String recoveredValue73 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue72));
                              ((java.io.PrintStream)(recoveredValue71)).println((java.lang.String)(recoveredValue73));
                              return;
                           }
                           java.io.PrintStream recoveredValue74 = java.lang.System.err;
                           java.lang.String recoveredValue75 = "{\te\u001fw\u000bsL\u007f\u0002b\tq\u001e\u007f\u0018oLu\u0004s\u000f}Lf\re\u001fs\b";
                           java.lang.String recoveredValue76 = com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(recoveredValue75));
                           ((java.io.PrintStream)(recoveredValue74)).println((java.lang.String)(recoveredValue76));
                           return;
                        }
                        java.io.PrintStream recoveredValue77 = java.lang.System.err;
                        java.lang.String recoveredValue78 = "\u0003\u0013M\u0011\b\u000f\u001e\u001d\n\u0019M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                        java.lang.String recoveredValue79 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue78));
                        ((java.io.PrintStream)(recoveredValue77)).println((java.lang.String)(recoveredValue79));
                        return;
                     } else {
                        java.lang.String recoveredValue80 = arg3;
                        java.io.InputStream recoveredValue81 = ((com.spire.presentation.packages.sprpzg)(recoveredValue60)).spr_u2530__uFEFF__u2014_();
                        java.io.InputStream recoveredValue82 = recoveredValue81;
                        java.io.FileOutputStream recoveredValue84 = new java.io.FileOutputStream((java.lang.String)(recoveredValue80));
                        java.io.FileOutputStream recoveredValue85 = recoveredValue84;
                        com.spire.presentation.packages.sprkqe.spr_u252D__u222C_((java.io.InputStream)(recoveredValue82), (java.io.OutputStream)(recoveredValue85), (int)(8192));
                        ((java.io.OutputStream)(recoveredValue85)).close();
                        boolean recoveredValue86 = ((com.spire.presentation.packages.sprgzg)(recoveredValue22)).spr_u3020__u232B_();
                        if (!((recoveredValue86 ? 1 : 0) == 0)) {
                           boolean recoveredValue87 = ((com.spire.presentation.packages.sprgzg)(recoveredValue22)).spr_u2508__u2042_();
                           if (!((recoveredValue87 ? 1 : 0) != 0)) {
                              java.io.PrintStream recoveredValue88 = java.lang.System.err;
                              java.lang.String recoveredValue89 = "\u0000\u0019\u001e\u000f\f\u001b\b\\\u000b\u001d\u0004\u0010\b\u0018M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                              java.lang.String recoveredValue90 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue89));
                              ((java.io.PrintStream)(recoveredValue88)).println((java.lang.String)(recoveredValue90));
                              return;
                           }
                           java.io.PrintStream recoveredValue91 = java.lang.System.err;
                           java.lang.String recoveredValue92 = "{\te\u001fw\u000bsL\u007f\u0002b\tq\u001e\u007f\u0018oLu\u0004s\u000f}Lf\re\u001fs\b";
                           java.lang.String recoveredValue93 = com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(recoveredValue92));
                           ((java.io.PrintStream)(recoveredValue91)).println((java.lang.String)(recoveredValue93));
                           return;
                        }
                        java.io.PrintStream recoveredValue94 = java.lang.System.err;
                        java.lang.String recoveredValue95 = "\u0003\u0013M\u0011\b\u000f\u001e\u001d\n\u0019M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                        java.lang.String recoveredValue96 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue95));
                        ((java.io.PrintStream)(recoveredValue94)).println((java.lang.String)(recoveredValue96));
                        return;
                     }
                  }
               } else {
                  boolean recoveredValue97 = ((java.util.Iterator)(recoveredValue12)).hasNext();
                  if ((recoveredValue97 ? 1 : 0) == 0) {
                     if (!(recoveredValue21 != null)) {
                        java.lang.IllegalArgumentException recoveredValue101 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(("\u001fs\u000fd\tbL}\toLp\u0003dL{\te\u001fw\u000bsLx\u0003bLp\u0003c\u0002rB"))))));
                        throw recoveredValue101;
                     }
                     com.spire.presentation.packages.sprktg recoveredValue103 = new com.spire.presentation.packages.sprktg();
                     java.lang.String recoveredValue104 = "BC";
                     com.spire.presentation.packages.sprktg recoveredValue105 = ((com.spire.presentation.packages.sprktg)(recoveredValue103)).spr_u253B__u2042_((java.lang.String)(recoveredValue104));
                     com.spire.presentation.packages.sprti recoveredValue106 = ((com.spire.presentation.packages.sprktg)(recoveredValue105)).spr_u253C__u2326_((com.spire.presentation.packages.sprmah)(recoveredValue21));
                     java.io.InputStream recoveredValue107 = ((com.spire.presentation.packages.sprgzg)(recoveredValue22)).spr_u2553__u232C_((com.spire.presentation.packages.sprti)(recoveredValue106));
                     java.io.InputStream recoveredValue108 = recoveredValue107;
                     com.spire.presentation.packages.sprwvg recoveredValue110 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue108));
                     java.lang.Object recoveredValue111 = ((com.spire.presentation.packages.sprwvg)(recoveredValue110)).spr_u203C__u232B_();
                     com.spire.presentation.packages.sprftg recoveredValue112 = (com.spire.presentation.packages.sprftg)((java.lang.Object)(recoveredValue111));
                     com.spire.presentation.packages.sprftg recoveredValue113 = recoveredValue112;
                     java.io.BufferedInputStream recoveredValue116 = new java.io.BufferedInputStream((java.io.InputStream)((((com.spire.presentation.packages.sprftg)(recoveredValue113)).spr_u2514__u232C_())));
                     java.io.BufferedInputStream recoveredValue117 = recoveredValue116;
                     com.spire.presentation.packages.sprwvg recoveredValue119 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue117));
                     java.lang.Object recoveredValue120 = ((com.spire.presentation.packages.sprwvg)(recoveredValue119)).spr_u203C__u232B_();
                     java.lang.Object recoveredValue121 = recoveredValue120;
                     boolean recoveredValue122 = ((java.lang.Object)(recoveredValue120) instanceof com.spire.presentation.packages.sprpzg);
                     if ((recoveredValue122 ? 1 : 0) == 0) {
                        boolean recoveredValue123 = ((java.lang.Object)(recoveredValue121) instanceof com.spire.presentation.packages.sprwsg);
                        if (!((recoveredValue123 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprtqg recoveredValue127 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(("\u0019\u0003\u001f\u001f\u0005\u001d\b\b\u0018M\u0011\b\u000f\u001e\u001d\n\u0019M\u001f\u0002\u0012\u0019\u001d\u0004\u0012\u001e\\\f\\\u001e\u0015\n\u0012\b\u0018M\u0011\b\u000f\u001e\u001d\n\u0019MQM\u0012\u0002\bM\u0010\u0004\b\b\u000e\f\u0010M\u0018\f\b\fR"))))));
                           throw recoveredValue127;
                        }
                        com.spire.presentation.packages.sprtqg recoveredValue131 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(("{\te\u001fw\u000bsL\u007f\u001f6\u0002y\u00186\r6\u001f\u007f\u0001f\u0000sLs\u0002u\u001eo\u001cb\trLp\u0005z\t6A6\u0018o\u001csLc\u0002}\u0002y\u001bxB"))))));
                        throw recoveredValue131;
                     } else {
                        com.spire.presentation.packages.sprpzg recoveredValue132 = (com.spire.presentation.packages.sprpzg)((java.lang.Object)(recoveredValue121));
                        com.spire.presentation.packages.sprpzg recoveredValue133 = recoveredValue132;
                        java.lang.String recoveredValue134 = ((com.spire.presentation.packages.sprpzg)(recoveredValue132)).spr_u2509__u2021_();
                        java.lang.String recoveredValue135 = recoveredValue134;
                        int recoveredValue136 = ((java.lang.String)(recoveredValue134)).length();
                        if (recoveredValue136 != 0) {
                           java.io.InputStream recoveredValue137 = ((com.spire.presentation.packages.sprpzg)(recoveredValue133)).spr_u2530__uFEFF__u2014_();
                           java.io.InputStream recoveredValue138 = recoveredValue137;
                           java.io.FileOutputStream recoveredValue140 = new java.io.FileOutputStream((java.lang.String)(recoveredValue135));
                           java.io.FileOutputStream recoveredValue141 = recoveredValue140;
                           com.spire.presentation.packages.sprkqe.spr_u252D__u222C_((java.io.InputStream)(recoveredValue138), (java.io.OutputStream)(recoveredValue141), (int)(8192));
                           ((java.io.OutputStream)(recoveredValue141)).close();
                           boolean recoveredValue142 = ((com.spire.presentation.packages.sprgzg)(recoveredValue22)).spr_u3020__u232B_();
                           if (!((recoveredValue142 ? 1 : 0) == 0)) {
                              boolean recoveredValue143 = ((com.spire.presentation.packages.sprgzg)(recoveredValue22)).spr_u2508__u2042_();
                              if (!((recoveredValue143 ? 1 : 0) != 0)) {
                                 java.io.PrintStream recoveredValue144 = java.lang.System.err;
                                 java.lang.String recoveredValue145 = "\u0000\u0019\u001e\u000f\f\u001b\b\\\u000b\u001d\u0004\u0010\b\u0018M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                                 java.lang.String recoveredValue146 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue145));
                                 ((java.io.PrintStream)(recoveredValue144)).println((java.lang.String)(recoveredValue146));
                                 return;
                              }
                              java.io.PrintStream recoveredValue147 = java.lang.System.err;
                              java.lang.String recoveredValue148 = "{\te\u001fw\u000bsL\u007f\u0002b\tq\u001e\u007f\u0018oLu\u0004s\u000f}Lf\re\u001fs\b";
                              java.lang.String recoveredValue149 = com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(recoveredValue148));
                              ((java.io.PrintStream)(recoveredValue147)).println((java.lang.String)(recoveredValue149));
                              return;
                           }
                           java.io.PrintStream recoveredValue150 = java.lang.System.err;
                           java.lang.String recoveredValue151 = "\u0003\u0013M\u0011\b\u000f\u001e\u001d\n\u0019M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                           java.lang.String recoveredValue152 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue151));
                           ((java.io.PrintStream)(recoveredValue150)).println((java.lang.String)(recoveredValue152));
                           return;
                        } else {
                           java.lang.String recoveredValue153 = arg3;
                           java.io.InputStream recoveredValue154 = ((com.spire.presentation.packages.sprpzg)(recoveredValue133)).spr_u2530__uFEFF__u2014_();
                           java.io.InputStream recoveredValue155 = recoveredValue154;
                           java.io.FileOutputStream recoveredValue157 = new java.io.FileOutputStream((java.lang.String)(recoveredValue153));
                           java.io.FileOutputStream recoveredValue158 = recoveredValue157;
                           com.spire.presentation.packages.sprkqe.spr_u252D__u222C_((java.io.InputStream)(recoveredValue155), (java.io.OutputStream)(recoveredValue158), (int)(8192));
                           ((java.io.OutputStream)(recoveredValue158)).close();
                           boolean recoveredValue159 = ((com.spire.presentation.packages.sprgzg)(recoveredValue22)).spr_u3020__u232B_();
                           if (!((recoveredValue159 ? 1 : 0) == 0)) {
                              boolean recoveredValue160 = ((com.spire.presentation.packages.sprgzg)(recoveredValue22)).spr_u2508__u2042_();
                              if (!((recoveredValue160 ? 1 : 0) != 0)) {
                                 java.io.PrintStream recoveredValue161 = java.lang.System.err;
                                 java.lang.String recoveredValue162 = "\u0000\u0019\u001e\u000f\f\u001b\b\\\u000b\u001d\u0004\u0010\b\u0018M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                                 java.lang.String recoveredValue163 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue162));
                                 ((java.io.PrintStream)(recoveredValue161)).println((java.lang.String)(recoveredValue163));
                                 return;
                              }
                              java.io.PrintStream recoveredValue164 = java.lang.System.err;
                              java.lang.String recoveredValue165 = "{\te\u001fw\u000bsL\u007f\u0002b\tq\u001e\u007f\u0018oLu\u0004s\u000f}Lf\re\u001fs\b";
                              java.lang.String recoveredValue166 = com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(recoveredValue165));
                              ((java.io.PrintStream)(recoveredValue164)).println((java.lang.String)(recoveredValue166));
                              return;
                           }
                           java.io.PrintStream recoveredValue167 = java.lang.System.err;
                           java.lang.String recoveredValue168 = "\u0003\u0013M\u0011\b\u000f\u001e\u001d\n\u0019M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                           java.lang.String recoveredValue169 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue168));
                           ((java.io.PrintStream)(recoveredValue167)).println((java.lang.String)(recoveredValue169));
                           return;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue170 = ((java.util.Iterator)(recoveredValue12)).next();
                     com.spire.presentation.packages.sprgzg recoveredValue171 = (com.spire.presentation.packages.sprgzg)((java.lang.Object)(recoveredValue170));
                     com.spire.presentation.packages.sprgzg recoveredValue172 = recoveredValue171;
                     long recoveredValue173 = ((com.spire.presentation.packages.sprgzg)(recoveredValue172)).spr_u2595__u2013_();
                     com.spire.presentation.packages.sprmah recoveredValue174 = com.spire.presentation.packages.sprazg.spr_u2328__u232B_((com.spire.presentation.packages.sprlsg)(recoveredValue20), (long)(recoveredValue173), (char[])(arg2));
                     com.spire.presentation.packages.sprmah recoveredValue175 = recoveredValue174;
                     com.spire.presentation.packages.sprmah recoveredValue176 = (com.spire.presentation.packages.sprmah)(recoveredValue175);
                     com.spire.presentation.packages.sprgzg recoveredValue177 = (com.spire.presentation.packages.sprgzg)(recoveredValue172);
                     com.spire.presentation.packages.sprmah recoveredValue178 = (com.spire.presentation.packages.sprmah)(recoveredValue174);
                     recoveredValue21 = recoveredValue176;
                     recoveredValue22 = recoveredValue177;
                     recoveredValue23 = recoveredValue178;
                     continue looprecoveredValue24;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprkbh recoveredValue179 = (com.spire.presentation.packages.sprkbh)((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprkbh recoveredValue180 = recoveredValue179;
            java.util.Iterator recoveredValue181 = ((com.spire.presentation.packages.sprkbh)(recoveredValue179)).spr_u2524__u232C_();
            java.util.Iterator recoveredValue182 = recoveredValue181;
            java.lang.Object recoveredValue183 = null;
            java.lang.Object recoveredValue184 = null;
            com.spire.presentation.packages.sprlsg recoveredValue189 = new com.spire.presentation.packages.sprlsg((java.io.InputStream)((com.spire.presentation.packages.sprmxg.spr_u250D__u232B_((java.io.InputStream)(arg1)))), (com.spire.presentation.packages.sprrk)((new com.spire.presentation.packages.sprmwg())));
            com.spire.presentation.packages.sprlsg recoveredValue190 = recoveredValue189;
            com.spire.presentation.packages.sprmah recoveredValue191 = (com.spire.presentation.packages.sprmah)((com.spire.presentation.packages.sprmah)(recoveredValue183));
            com.spire.presentation.packages.sprgzg recoveredValue192 = (com.spire.presentation.packages.sprgzg)((com.spire.presentation.packages.sprgzg)(recoveredValue184));
            com.spire.presentation.packages.sprmah recoveredValue193 = (com.spire.presentation.packages.sprmah)((com.spire.presentation.packages.sprmah)(recoveredValue183));
            looprecoveredValue194: while (true) {
               if (recoveredValue193 != null) {
                  if (!(recoveredValue191 != null)) {
                     java.lang.IllegalArgumentException recoveredValue198 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(("\u001fs\u000fd\tbL}\toLp\u0003dL{\te\u001fw\u000bsLx\u0003bLp\u0003c\u0002rB"))))));
                     throw recoveredValue198;
                  }
                  com.spire.presentation.packages.sprktg recoveredValue200 = new com.spire.presentation.packages.sprktg();
                  java.lang.String recoveredValue201 = "BC";
                  com.spire.presentation.packages.sprktg recoveredValue202 = ((com.spire.presentation.packages.sprktg)(recoveredValue200)).spr_u253B__u2042_((java.lang.String)(recoveredValue201));
                  com.spire.presentation.packages.sprti recoveredValue203 = ((com.spire.presentation.packages.sprktg)(recoveredValue202)).spr_u253C__u2326_((com.spire.presentation.packages.sprmah)(recoveredValue191));
                  java.io.InputStream recoveredValue204 = ((com.spire.presentation.packages.sprgzg)(recoveredValue192)).spr_u2553__u232C_((com.spire.presentation.packages.sprti)(recoveredValue203));
                  java.io.InputStream recoveredValue205 = recoveredValue204;
                  com.spire.presentation.packages.sprwvg recoveredValue207 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue205));
                  java.lang.Object recoveredValue208 = ((com.spire.presentation.packages.sprwvg)(recoveredValue207)).spr_u203C__u232B_();
                  com.spire.presentation.packages.sprftg recoveredValue209 = (com.spire.presentation.packages.sprftg)((java.lang.Object)(recoveredValue208));
                  com.spire.presentation.packages.sprftg recoveredValue210 = recoveredValue209;
                  java.io.BufferedInputStream recoveredValue213 = new java.io.BufferedInputStream((java.io.InputStream)((((com.spire.presentation.packages.sprftg)(recoveredValue210)).spr_u2514__u232C_())));
                  java.io.BufferedInputStream recoveredValue214 = recoveredValue213;
                  com.spire.presentation.packages.sprwvg recoveredValue216 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue214));
                  java.lang.Object recoveredValue217 = ((com.spire.presentation.packages.sprwvg)(recoveredValue216)).spr_u203C__u232B_();
                  java.lang.Object recoveredValue218 = recoveredValue217;
                  boolean recoveredValue219 = ((java.lang.Object)(recoveredValue217) instanceof com.spire.presentation.packages.sprpzg);
                  if ((recoveredValue219 ? 1 : 0) == 0) {
                     boolean recoveredValue220 = ((java.lang.Object)(recoveredValue218) instanceof com.spire.presentation.packages.sprwsg);
                     if (!((recoveredValue220 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprtqg recoveredValue224 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(("\u0019\u0003\u001f\u001f\u0005\u001d\b\b\u0018M\u0011\b\u000f\u001e\u001d\n\u0019M\u001f\u0002\u0012\u0019\u001d\u0004\u0012\u001e\\\f\\\u001e\u0015\n\u0012\b\u0018M\u0011\b\u000f\u001e\u001d\n\u0019MQM\u0012\u0002\bM\u0010\u0004\b\b\u000e\f\u0010M\u0018\f\b\fR"))))));
                        throw recoveredValue224;
                     }
                     com.spire.presentation.packages.sprtqg recoveredValue228 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(("{\te\u001fw\u000bsL\u007f\u001f6\u0002y\u00186\r6\u001f\u007f\u0001f\u0000sLs\u0002u\u001eo\u001cb\trLp\u0005z\t6A6\u0018o\u001csLc\u0002}\u0002y\u001bxB"))))));
                     throw recoveredValue228;
                  } else {
                     com.spire.presentation.packages.sprpzg recoveredValue229 = (com.spire.presentation.packages.sprpzg)((java.lang.Object)(recoveredValue218));
                     com.spire.presentation.packages.sprpzg recoveredValue230 = recoveredValue229;
                     java.lang.String recoveredValue231 = ((com.spire.presentation.packages.sprpzg)(recoveredValue229)).spr_u2509__u2021_();
                     java.lang.String recoveredValue232 = recoveredValue231;
                     int recoveredValue233 = ((java.lang.String)(recoveredValue231)).length();
                     if (recoveredValue233 != 0) {
                        java.io.InputStream recoveredValue234 = ((com.spire.presentation.packages.sprpzg)(recoveredValue230)).spr_u2530__uFEFF__u2014_();
                        java.io.InputStream recoveredValue235 = recoveredValue234;
                        java.io.FileOutputStream recoveredValue237 = new java.io.FileOutputStream((java.lang.String)(recoveredValue232));
                        java.io.FileOutputStream recoveredValue238 = recoveredValue237;
                        com.spire.presentation.packages.sprkqe.spr_u252D__u222C_((java.io.InputStream)(recoveredValue235), (java.io.OutputStream)(recoveredValue238), (int)(8192));
                        ((java.io.OutputStream)(recoveredValue238)).close();
                        boolean recoveredValue239 = ((com.spire.presentation.packages.sprgzg)(recoveredValue192)).spr_u3020__u232B_();
                        if (!((recoveredValue239 ? 1 : 0) == 0)) {
                           boolean recoveredValue240 = ((com.spire.presentation.packages.sprgzg)(recoveredValue192)).spr_u2508__u2042_();
                           if (!((recoveredValue240 ? 1 : 0) != 0)) {
                              java.io.PrintStream recoveredValue241 = java.lang.System.err;
                              java.lang.String recoveredValue242 = "\u0000\u0019\u001e\u000f\f\u001b\b\\\u000b\u001d\u0004\u0010\b\u0018M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                              java.lang.String recoveredValue243 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue242));
                              ((java.io.PrintStream)(recoveredValue241)).println((java.lang.String)(recoveredValue243));
                              return;
                           }
                           java.io.PrintStream recoveredValue244 = java.lang.System.err;
                           java.lang.String recoveredValue245 = "{\te\u001fw\u000bsL\u007f\u0002b\tq\u001e\u007f\u0018oLu\u0004s\u000f}Lf\re\u001fs\b";
                           java.lang.String recoveredValue246 = com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(recoveredValue245));
                           ((java.io.PrintStream)(recoveredValue244)).println((java.lang.String)(recoveredValue246));
                           return;
                        }
                        java.io.PrintStream recoveredValue247 = java.lang.System.err;
                        java.lang.String recoveredValue248 = "\u0003\u0013M\u0011\b\u000f\u001e\u001d\n\u0019M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                        java.lang.String recoveredValue249 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue248));
                        ((java.io.PrintStream)(recoveredValue247)).println((java.lang.String)(recoveredValue249));
                        return;
                     } else {
                        java.lang.String recoveredValue250 = arg3;
                        java.io.InputStream recoveredValue251 = ((com.spire.presentation.packages.sprpzg)(recoveredValue230)).spr_u2530__uFEFF__u2014_();
                        java.io.InputStream recoveredValue252 = recoveredValue251;
                        java.io.FileOutputStream recoveredValue254 = new java.io.FileOutputStream((java.lang.String)(recoveredValue250));
                        java.io.FileOutputStream recoveredValue255 = recoveredValue254;
                        com.spire.presentation.packages.sprkqe.spr_u252D__u222C_((java.io.InputStream)(recoveredValue252), (java.io.OutputStream)(recoveredValue255), (int)(8192));
                        ((java.io.OutputStream)(recoveredValue255)).close();
                        boolean recoveredValue256 = ((com.spire.presentation.packages.sprgzg)(recoveredValue192)).spr_u3020__u232B_();
                        if (!((recoveredValue256 ? 1 : 0) == 0)) {
                           boolean recoveredValue257 = ((com.spire.presentation.packages.sprgzg)(recoveredValue192)).spr_u2508__u2042_();
                           if (!((recoveredValue257 ? 1 : 0) != 0)) {
                              java.io.PrintStream recoveredValue258 = java.lang.System.err;
                              java.lang.String recoveredValue259 = "\u0000\u0019\u001e\u000f\f\u001b\b\\\u000b\u001d\u0004\u0010\b\u0018M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                              java.lang.String recoveredValue260 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue259));
                              ((java.io.PrintStream)(recoveredValue258)).println((java.lang.String)(recoveredValue260));
                              return;
                           }
                           java.io.PrintStream recoveredValue261 = java.lang.System.err;
                           java.lang.String recoveredValue262 = "{\te\u001fw\u000bsL\u007f\u0002b\tq\u001e\u007f\u0018oLu\u0004s\u000f}Lf\re\u001fs\b";
                           java.lang.String recoveredValue263 = com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(recoveredValue262));
                           ((java.io.PrintStream)(recoveredValue261)).println((java.lang.String)(recoveredValue263));
                           return;
                        }
                        java.io.PrintStream recoveredValue264 = java.lang.System.err;
                        java.lang.String recoveredValue265 = "\u0003\u0013M\u0011\b\u000f\u001e\u001d\n\u0019M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                        java.lang.String recoveredValue266 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue265));
                        ((java.io.PrintStream)(recoveredValue264)).println((java.lang.String)(recoveredValue266));
                        return;
                     }
                  }
               } else {
                  boolean recoveredValue267 = ((java.util.Iterator)(recoveredValue182)).hasNext();
                  if ((recoveredValue267 ? 1 : 0) == 0) {
                     if (!(recoveredValue191 != null)) {
                        java.lang.IllegalArgumentException recoveredValue271 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(("\u001fs\u000fd\tbL}\toLp\u0003dL{\te\u001fw\u000bsLx\u0003bLp\u0003c\u0002rB"))))));
                        throw recoveredValue271;
                     }
                     com.spire.presentation.packages.sprktg recoveredValue273 = new com.spire.presentation.packages.sprktg();
                     java.lang.String recoveredValue274 = "BC";
                     com.spire.presentation.packages.sprktg recoveredValue275 = ((com.spire.presentation.packages.sprktg)(recoveredValue273)).spr_u253B__u2042_((java.lang.String)(recoveredValue274));
                     com.spire.presentation.packages.sprti recoveredValue276 = ((com.spire.presentation.packages.sprktg)(recoveredValue275)).spr_u253C__u2326_((com.spire.presentation.packages.sprmah)(recoveredValue191));
                     java.io.InputStream recoveredValue277 = ((com.spire.presentation.packages.sprgzg)(recoveredValue192)).spr_u2553__u232C_((com.spire.presentation.packages.sprti)(recoveredValue276));
                     java.io.InputStream recoveredValue278 = recoveredValue277;
                     com.spire.presentation.packages.sprwvg recoveredValue280 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue278));
                     java.lang.Object recoveredValue281 = ((com.spire.presentation.packages.sprwvg)(recoveredValue280)).spr_u203C__u232B_();
                     com.spire.presentation.packages.sprftg recoveredValue282 = (com.spire.presentation.packages.sprftg)((java.lang.Object)(recoveredValue281));
                     com.spire.presentation.packages.sprftg recoveredValue283 = recoveredValue282;
                     java.io.BufferedInputStream recoveredValue286 = new java.io.BufferedInputStream((java.io.InputStream)((((com.spire.presentation.packages.sprftg)(recoveredValue283)).spr_u2514__u232C_())));
                     java.io.BufferedInputStream recoveredValue287 = recoveredValue286;
                     com.spire.presentation.packages.sprwvg recoveredValue289 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue287));
                     java.lang.Object recoveredValue290 = ((com.spire.presentation.packages.sprwvg)(recoveredValue289)).spr_u203C__u232B_();
                     java.lang.Object recoveredValue291 = recoveredValue290;
                     boolean recoveredValue292 = ((java.lang.Object)(recoveredValue290) instanceof com.spire.presentation.packages.sprpzg);
                     if ((recoveredValue292 ? 1 : 0) == 0) {
                        boolean recoveredValue293 = ((java.lang.Object)(recoveredValue291) instanceof com.spire.presentation.packages.sprwsg);
                        if (!((recoveredValue293 ? 1 : 0) == 0)) {
                           com.spire.presentation.packages.sprtqg recoveredValue297 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(("\u0019\u0003\u001f\u001f\u0005\u001d\b\b\u0018M\u0011\b\u000f\u001e\u001d\n\u0019M\u001f\u0002\u0012\u0019\u001d\u0004\u0012\u001e\\\f\\\u001e\u0015\n\u0012\b\u0018M\u0011\b\u000f\u001e\u001d\n\u0019MQM\u0012\u0002\bM\u0010\u0004\b\b\u000e\f\u0010M\u0018\f\b\fR"))))));
                           throw recoveredValue297;
                        }
                        com.spire.presentation.packages.sprtqg recoveredValue301 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(("{\te\u001fw\u000bsL\u007f\u001f6\u0002y\u00186\r6\u001f\u007f\u0001f\u0000sLs\u0002u\u001eo\u001cb\trLp\u0005z\t6A6\u0018o\u001csLc\u0002}\u0002y\u001bxB"))))));
                        throw recoveredValue301;
                     } else {
                        com.spire.presentation.packages.sprpzg recoveredValue302 = (com.spire.presentation.packages.sprpzg)((java.lang.Object)(recoveredValue291));
                        com.spire.presentation.packages.sprpzg recoveredValue303 = recoveredValue302;
                        java.lang.String recoveredValue304 = ((com.spire.presentation.packages.sprpzg)(recoveredValue302)).spr_u2509__u2021_();
                        java.lang.String recoveredValue305 = recoveredValue304;
                        int recoveredValue306 = ((java.lang.String)(recoveredValue304)).length();
                        if (recoveredValue306 != 0) {
                           java.io.InputStream recoveredValue307 = ((com.spire.presentation.packages.sprpzg)(recoveredValue303)).spr_u2530__uFEFF__u2014_();
                           java.io.InputStream recoveredValue308 = recoveredValue307;
                           java.io.FileOutputStream recoveredValue310 = new java.io.FileOutputStream((java.lang.String)(recoveredValue305));
                           java.io.FileOutputStream recoveredValue311 = recoveredValue310;
                           com.spire.presentation.packages.sprkqe.spr_u252D__u222C_((java.io.InputStream)(recoveredValue308), (java.io.OutputStream)(recoveredValue311), (int)(8192));
                           ((java.io.OutputStream)(recoveredValue311)).close();
                           boolean recoveredValue312 = ((com.spire.presentation.packages.sprgzg)(recoveredValue192)).spr_u3020__u232B_();
                           if (!((recoveredValue312 ? 1 : 0) == 0)) {
                              boolean recoveredValue313 = ((com.spire.presentation.packages.sprgzg)(recoveredValue192)).spr_u2508__u2042_();
                              if (!((recoveredValue313 ? 1 : 0) != 0)) {
                                 java.io.PrintStream recoveredValue314 = java.lang.System.err;
                                 java.lang.String recoveredValue315 = "\u0000\u0019\u001e\u000f\f\u001b\b\\\u000b\u001d\u0004\u0010\b\u0018M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                                 java.lang.String recoveredValue316 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue315));
                                 ((java.io.PrintStream)(recoveredValue314)).println((java.lang.String)(recoveredValue316));
                                 return;
                              }
                              java.io.PrintStream recoveredValue317 = java.lang.System.err;
                              java.lang.String recoveredValue318 = "{\te\u001fw\u000bsL\u007f\u0002b\tq\u001e\u007f\u0018oLu\u0004s\u000f}Lf\re\u001fs\b";
                              java.lang.String recoveredValue319 = com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(recoveredValue318));
                              ((java.io.PrintStream)(recoveredValue317)).println((java.lang.String)(recoveredValue319));
                              return;
                           }
                           java.io.PrintStream recoveredValue320 = java.lang.System.err;
                           java.lang.String recoveredValue321 = "\u0003\u0013M\u0011\b\u000f\u001e\u001d\n\u0019M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                           java.lang.String recoveredValue322 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue321));
                           ((java.io.PrintStream)(recoveredValue320)).println((java.lang.String)(recoveredValue322));
                           return;
                        } else {
                           java.lang.String recoveredValue323 = arg3;
                           java.io.InputStream recoveredValue324 = ((com.spire.presentation.packages.sprpzg)(recoveredValue303)).spr_u2530__uFEFF__u2014_();
                           java.io.InputStream recoveredValue325 = recoveredValue324;
                           java.io.FileOutputStream recoveredValue327 = new java.io.FileOutputStream((java.lang.String)(recoveredValue323));
                           java.io.FileOutputStream recoveredValue328 = recoveredValue327;
                           com.spire.presentation.packages.sprkqe.spr_u252D__u222C_((java.io.InputStream)(recoveredValue325), (java.io.OutputStream)(recoveredValue328), (int)(8192));
                           ((java.io.OutputStream)(recoveredValue328)).close();
                           boolean recoveredValue329 = ((com.spire.presentation.packages.sprgzg)(recoveredValue192)).spr_u3020__u232B_();
                           if (!((recoveredValue329 ? 1 : 0) == 0)) {
                              boolean recoveredValue330 = ((com.spire.presentation.packages.sprgzg)(recoveredValue192)).spr_u2508__u2042_();
                              if (!((recoveredValue330 ? 1 : 0) != 0)) {
                                 java.io.PrintStream recoveredValue331 = java.lang.System.err;
                                 java.lang.String recoveredValue332 = "\u0000\u0019\u001e\u000f\f\u001b\b\\\u000b\u001d\u0004\u0010\b\u0018M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                                 java.lang.String recoveredValue333 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue332));
                                 ((java.io.PrintStream)(recoveredValue331)).println((java.lang.String)(recoveredValue333));
                                 return;
                              }
                              java.io.PrintStream recoveredValue334 = java.lang.System.err;
                              java.lang.String recoveredValue335 = "{\te\u001fw\u000bsL\u007f\u0002b\tq\u001e\u007f\u0018oLu\u0004s\u000f}Lf\re\u001fs\b";
                              java.lang.String recoveredValue336 = com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(recoveredValue335));
                              ((java.io.PrintStream)(recoveredValue334)).println((java.lang.String)(recoveredValue336));
                              return;
                           }
                           java.io.PrintStream recoveredValue337 = java.lang.System.err;
                           java.lang.String recoveredValue338 = "\u0003\u0013M\u0011\b\u000f\u001e\u001d\n\u0019M\u0015\u0003\b\b\u001b\u001f\u0015\u0019\u0005M\u001f\u0005\u0019\u000e\u0017";
                           java.lang.String recoveredValue339 = com.spire.presentation.packages.sprqks.spr_u2156__u201C_((java.lang.String)(recoveredValue338));
                           ((java.io.PrintStream)(recoveredValue337)).println((java.lang.String)(recoveredValue339));
                           return;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue340 = ((java.util.Iterator)(recoveredValue182)).next();
                     com.spire.presentation.packages.sprgzg recoveredValue341 = (com.spire.presentation.packages.sprgzg)((java.lang.Object)(recoveredValue340));
                     com.spire.presentation.packages.sprgzg recoveredValue342 = recoveredValue341;
                     long recoveredValue343 = ((com.spire.presentation.packages.sprgzg)(recoveredValue342)).spr_u2595__u2013_();
                     com.spire.presentation.packages.sprmah recoveredValue344 = com.spire.presentation.packages.sprazg.spr_u2328__u232B_((com.spire.presentation.packages.sprlsg)(recoveredValue190), (long)(recoveredValue343), (char[])(arg2));
                     com.spire.presentation.packages.sprmah recoveredValue345 = recoveredValue344;
                     com.spire.presentation.packages.sprmah recoveredValue346 = (com.spire.presentation.packages.sprmah)(recoveredValue345);
                     com.spire.presentation.packages.sprgzg recoveredValue347 = (com.spire.presentation.packages.sprgzg)(recoveredValue342);
                     com.spire.presentation.packages.sprmah recoveredValue348 = (com.spire.presentation.packages.sprmah)(recoveredValue344);
                     recoveredValue191 = recoveredValue346;
                     recoveredValue192 = recoveredValue347;
                     recoveredValue193 = recoveredValue348;
                     continue looprecoveredValue194;
                  }
               }
            }
         }
      } catch (com.spire.presentation.packages.sprtqg recoveredValue349) {
         java.io.PrintStream recoveredValue350 = java.lang.System.err;
         ((java.io.PrintStream)(recoveredValue350)).println((java.lang.Object)(recoveredValue349));
         java.lang.Exception recoveredValue351 = ((com.spire.presentation.packages.sprtqg)(recoveredValue349)).spr_u251F__u201D_();
         if (recoveredValue351 == null) {
            return;
         } else {
            java.lang.Exception recoveredValue352 = ((com.spire.presentation.packages.sprtqg)(recoveredValue349)).spr_u251F__u201D_();
            ((java.lang.Exception)(recoveredValue352)).printStackTrace();
            return;
         }
      }
   }
}
