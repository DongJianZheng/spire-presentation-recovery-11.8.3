package com.spire.presentation.packages;

import java.io.File;
import java.security.Security;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.NoSuchProviderException;

public class sprjvg {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 4;
      int k1 = (2 ^ 5) << 4;
      int l1 = (2 ^ 5) << 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static void main(String[] astring) throws Exception {
      Security.addProvider(new sprsci());
      if (astring.length == 0) {
         System.err
            .println(
               sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u001ac\u000ew\n*O[\ni-q\u001cu\u000bV\u0006|\n@\u001d\u007f\fu\u001cc\u0000bO=\nlBtOKBq\u0013q\u0006MOv\u0006|\n04c\ns\u001du\u001b[\ni)y\u0003uO`\u000ec\u001c@\u0007b\u000ec\nl\u001fe\r[\ni)y\u0003u2"
               )
            );
      } else if (astring[0].equals(sprnlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jv"))) {
         if (!astring[1].equals(sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u000e"))
            && !astring[1].equals(sprnlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u0006z"))
            && !astring[1].equals(sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("By\u000e"))) {
            boolean flag = astring[1].equals(sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0006"));
            StringBuilder stringbuilder = new StringBuilder();
            if (flag) {
               stringbuilder = new StringBuilder();
               spr_u233E__u2326_/* $VF was: spr⌾⌦ */(
                  stringbuilder.insert(0, astring[2]).append(sprnlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Iq\u0017t")).toString(), astring[2], astring[3], false, true
               );
            } else {
               stringbuilder = new StringBuilder();
               spr_u233E__u2326_/* $VF was: spr⌾⌦ */(
                  stringbuilder.insert(0, astring[1]).append(sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\r`\b")).toString(), astring[1], astring[2], false, false
               );
            }
         } else {
            spr_u233E__u2326_/* $VF was: spr⌾⌦ */(
               new StringBuilder().insert(0, astring[2]).append(sprnlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ir\u0014p")).toString(),
               astring[2],
               astring[3],
               true,
               astring[1].indexOf(105) > 0
            );
         }
      } else if (astring[0].equals(sprnlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jw"))) {
         spr_u2507__u2326_/* $VF was: spr┇⌦ */(
            astring[1],
            astring[2],
            astring[3].toCharArray(),
            new StringBuilder().insert(0, new File(astring[1]).getName()).append(sprrdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u0000e\u001b")).toString()
         );
      } else {
         System.err
            .println(
               sprnlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "f\u0014r\u0000v]3,v\u001eQ\u0006`\u0002w!z\u000bv7a\bp\u0002`\u0014|\u00153Jw\u001b>\u00023<>\u0006o\u0006z:3\u0001z\u000bvGH\u0014v\u0004a\u0002g,v\u001eU\u000e\u007f\u00023\u0017r\u0014`7{\u0015r\u0014v\u001bc\u0012q,v\u001eU\u000e\u007f\u0002N"
               )
            );
      }
   }

   private static void spr_u233E__u2326_(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, boolean arg3, boolean arg4) throws java.io.IOException, java.security.NoSuchProviderException, com.spire.presentation.packages.sprtqg {
      java.io.BufferedOutputStream recoveredValue3 = new java.io.BufferedOutputStream((java.io.OutputStream)((new java.io.FileOutputStream((java.lang.String)(arg0)))));
      java.io.BufferedOutputStream recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprvbh recoveredValue5 = com.spire.presentation.packages.sprazg.spr_u2512__u232B_((java.lang.String)(arg2));
      com.spire.presentation.packages.sprvbh recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprjvg.spr_u2590__u2326_((java.io.OutputStream)(recoveredValue4), (java.lang.String)(arg1), (com.spire.presentation.packages.sprvbh)(recoveredValue6), (boolean)(arg3), (boolean)(arg4));
      ((java.io.OutputStream)(recoveredValue4)).close();
      return;
   }

   private static void spr_u2507__u2326_(java.lang.String arg0, java.lang.String arg1, char[] arg2, java.lang.String arg3) throws java.io.IOException, java.security.NoSuchProviderException {
      java.io.BufferedInputStream recoveredValue3 = new java.io.BufferedInputStream((java.io.InputStream)((new java.io.FileInputStream((java.lang.String)(arg0)))));
      java.io.BufferedInputStream recoveredValue4 = recoveredValue3;
      java.io.BufferedInputStream recoveredValue8 = new java.io.BufferedInputStream((java.io.InputStream)((new java.io.FileInputStream((java.lang.String)(arg1)))));
      java.io.BufferedInputStream recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprjvg.spr_u257A__u2326_((java.io.InputStream)(recoveredValue4), (java.io.InputStream)(recoveredValue9), (char[])(arg2), (java.lang.String)(arg3));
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
         byte[] recoveredValue7 = com.spire.presentation.packages.sprazg.spr_u25A9__u2326_((java.lang.String)(arg1), (int)(1));
         byte[] recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprlbh recoveredValue10 = new com.spire.presentation.packages.sprlbh((int)(3));
         java.lang.String recoveredValue11 = "BC";
         com.spire.presentation.packages.sprlbh recoveredValue12 = ((com.spire.presentation.packages.sprlbh)(recoveredValue10)).spr_u253B__u2042_((java.lang.String)(recoveredValue11));
         java.security.SecureRandom recoveredValue14 = new java.security.SecureRandom();
         com.spire.presentation.packages.sprlbh recoveredValue15 = ((com.spire.presentation.packages.sprlbh)(recoveredValue12)).spr_u2159__u2042_((java.security.SecureRandom)(recoveredValue14));
         com.spire.presentation.packages.sprlbh recoveredValue16 = ((com.spire.presentation.packages.sprlbh)(recoveredValue15)).spr_u2154__u2013_((boolean)(arg4));
         com.spire.presentation.packages.sprlbh recoveredValue17 = recoveredValue16;
         com.spire.presentation.packages.sprgvg recoveredValue19 = new com.spire.presentation.packages.sprgvg((com.spire.presentation.packages.sprvd)(recoveredValue17));
         com.spire.presentation.packages.sprgvg recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprurg recoveredValue22 = new com.spire.presentation.packages.sprurg((com.spire.presentation.packages.sprvbh)(arg2));
         java.lang.String recoveredValue23 = "BC";
         com.spire.presentation.packages.sprurg recoveredValue24 = ((com.spire.presentation.packages.sprurg)(recoveredValue22)).spr_u253B__u2042_((java.lang.String)(recoveredValue23));
         ((com.spire.presentation.packages.sprgvg)(recoveredValue20)).spr_u251B__u232C_((com.spire.presentation.packages.spryvg)(recoveredValue24));
         int recoveredValue25 = recoveredValue8.length;
         long recoveredValue26 = (long)(recoveredValue25);
         java.io.OutputStream recoveredValue27 = ((com.spire.presentation.packages.sprgvg)(recoveredValue20)).spr_u2554__u232B_((java.io.OutputStream)(recoveredValue6), (long)(recoveredValue26));
         java.io.OutputStream recoveredValue28 = recoveredValue27;
         ((java.io.OutputStream)(recoveredValue28)).write((byte[])(recoveredValue8));
         ((java.io.OutputStream)(recoveredValue28)).close();
         if (!((arg3 ? 1 : 0) == 0)) {
            ((java.io.OutputStream)(recoveredValue6)).close();
            return;
         }
         return;
      } catch (com.spire.presentation.packages.sprtqg recoveredValue29) {
         java.io.PrintStream recoveredValue30 = java.lang.System.err;
         ((java.io.PrintStream)(recoveredValue30)).println((java.lang.Object)(recoveredValue29));
         java.lang.Exception recoveredValue31 = ((com.spire.presentation.packages.sprtqg)(recoveredValue29)).spr_u251F__u201D_();
         if (recoveredValue31 == null) {
            return;
         } else {
            java.lang.Exception recoveredValue32 = ((com.spire.presentation.packages.sprtqg)(recoveredValue29)).spr_u251F__u201D_();
            ((java.lang.Exception)(recoveredValue32)).printStackTrace();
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
         com.spire.presentation.packages.sprkbh recoveredValue16;
         com.spire.presentation.packages.sprkbh recoveredValue17;
         joinrecoveredValue8: {
   if ((recoveredValue7 ? 1 : 0) == 0) {
            java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprwvg)(recoveredValue4)).spr_u203C__u232B_();
            com.spire.presentation.packages.sprkbh recoveredValue10 = (com.spire.presentation.packages.sprkbh)((java.lang.Object)(recoveredValue9));
            com.spire.presentation.packages.sprkbh recoveredValue11 = recoveredValue10;
            recoveredValue16 = (com.spire.presentation.packages.sprkbh)(recoveredValue11);
   recoveredValue17 = (com.spire.presentation.packages.sprkbh)(recoveredValue10);
            break joinrecoveredValue8;
         } else {
            com.spire.presentation.packages.sprkbh recoveredValue13 = (com.spire.presentation.packages.sprkbh)((java.lang.Object)(recoveredValue6));
            com.spire.presentation.packages.sprkbh recoveredValue14 = recoveredValue13;
            recoveredValue16 = (com.spire.presentation.packages.sprkbh)(recoveredValue14);
   recoveredValue17 = (com.spire.presentation.packages.sprkbh)(recoveredValue13);
            break joinrecoveredValue8;
         }
         }
         java.util.Iterator recoveredValue18 = ((com.spire.presentation.packages.sprkbh)(recoveredValue17)).spr_u2524__u232C_();
         java.util.Iterator recoveredValue19 = recoveredValue18;
         java.lang.Object recoveredValue20 = null;
         java.lang.Object recoveredValue21 = null;
         com.spire.presentation.packages.sprlsg recoveredValue26 = new com.spire.presentation.packages.sprlsg((java.io.InputStream)((com.spire.presentation.packages.sprmxg.spr_u250D__u232B_((java.io.InputStream)(arg1)))), (com.spire.presentation.packages.sprrk)((new com.spire.presentation.packages.sprmwg())));
         com.spire.presentation.packages.sprlsg recoveredValue27 = recoveredValue26;
         com.spire.presentation.packages.sprmah recoveredValue28 = (com.spire.presentation.packages.sprmah)((com.spire.presentation.packages.sprmah)(recoveredValue20));
         com.spire.presentation.packages.sprgzg recoveredValue29 = (com.spire.presentation.packages.sprgzg)((com.spire.presentation.packages.sprgzg)(recoveredValue21));
         com.spire.presentation.packages.sprmah recoveredValue30 = (com.spire.presentation.packages.sprmah)((com.spire.presentation.packages.sprmah)(recoveredValue20));
         looprecoveredValue31: while (true) {
            if (recoveredValue30 != null) {
               if (!(recoveredValue28 != null)) {
                  java.lang.IllegalArgumentException recoveredValue35 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrdz.spr_u2156__u201C_((java.lang.String)(("\u001cu\fb\ndO{\niOv\u0000bO}\nc\u001cq\buO~\u0000dOv\u0000e\u0001tA"))))));
                  throw recoveredValue35;
               }
               com.spire.presentation.packages.sprktg recoveredValue37 = new com.spire.presentation.packages.sprktg();
               java.lang.String recoveredValue38 = "BC";
               com.spire.presentation.packages.sprktg recoveredValue39 = ((com.spire.presentation.packages.sprktg)(recoveredValue37)).spr_u253B__u2042_((java.lang.String)(recoveredValue38));
               com.spire.presentation.packages.sprti recoveredValue40 = ((com.spire.presentation.packages.sprktg)(recoveredValue39)).spr_u253C__u2326_((com.spire.presentation.packages.sprmah)(recoveredValue28));
               java.io.InputStream recoveredValue41 = ((com.spire.presentation.packages.sprgzg)(recoveredValue29)).spr_u2553__u232C_((com.spire.presentation.packages.sprti)(recoveredValue40));
               java.io.InputStream recoveredValue42 = recoveredValue41;
               com.spire.presentation.packages.sprwvg recoveredValue44 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue42));
               java.lang.Object recoveredValue45 = ((com.spire.presentation.packages.sprwvg)(recoveredValue44)).spr_u203C__u232B_();
               java.lang.Object recoveredValue46 = recoveredValue45;
               boolean recoveredValue47 = ((java.lang.Object)(recoveredValue45) instanceof com.spire.presentation.packages.sprftg);
               java.lang.Object recoveredValue59;
               joinrecoveredValue48: {
         if ((recoveredValue47 ? 1 : 0) == 0) {
                  recoveredValue59 = (java.lang.Object)(recoveredValue46);
                  break joinrecoveredValue48;
               } else {
                  com.spire.presentation.packages.sprftg recoveredValue50 = (com.spire.presentation.packages.sprftg)((java.lang.Object)(recoveredValue46));
                  com.spire.presentation.packages.sprftg recoveredValue51 = recoveredValue50;
                  com.spire.presentation.packages.sprwvg recoveredValue54 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)((((com.spire.presentation.packages.sprftg)(recoveredValue51)).spr_u2514__u232C_())));
                  com.spire.presentation.packages.sprwvg recoveredValue55 = recoveredValue54;
                  java.lang.Object recoveredValue56 = ((com.spire.presentation.packages.sprwvg)(recoveredValue54)).spr_u203C__u232B_();
                  java.lang.Object recoveredValue57 = recoveredValue56;
                  recoveredValue59 = (java.lang.Object)(recoveredValue57);
                  break joinrecoveredValue48;
               }
               }
               boolean recoveredValue60 = ((java.lang.Object)(recoveredValue59) instanceof com.spire.presentation.packages.sprpzg);
               if ((recoveredValue60 ? 1 : 0) == 0) {
                  boolean recoveredValue61 = ((java.lang.Object)(recoveredValue59) instanceof com.spire.presentation.packages.sprwsg);
                  if (!((recoveredValue61 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprtqg recoveredValue65 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprnlaa.spr_u2156__u201C_((java.lang.String)(("v\tp\u0015j\u0017g\u0002wG~\u0002`\u0014r\u0000vGp\b}\u0013r\u000e}\u00143\u00063\u0014z\u0000}\u0002wG~\u0002`\u0014r\u0000vG>G}\bgG\u007f\u000eg\u0002a\u0006\u007fGw\u0006g\u0006="))))));
                     throw recoveredValue65;
                  }
                  com.spire.presentation.packages.sprtqg recoveredValue69 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprrdz.spr_u2156__u201C_((java.lang.String)(("}\nc\u001cq\buOy\u001c0\u0001\u007f\u001b0\u000e0\u001cy\u0002`\u0003uOu\u0001s\u001di\u001fd\ntOv\u0006|\n0B0\u001bi\u001fuOe\u0001{\u0001\u007f\u0018~A"))))));
                  throw recoveredValue69;
               } else {
                  com.spire.presentation.packages.sprpzg recoveredValue70 = (com.spire.presentation.packages.sprpzg)((java.lang.Object)(recoveredValue59));
                  com.spire.presentation.packages.sprpzg recoveredValue71 = recoveredValue70;
                  java.lang.String recoveredValue72 = ((com.spire.presentation.packages.sprpzg)(recoveredValue70)).spr_u2509__u2021_();
                  java.lang.String recoveredValue73 = recoveredValue72;
                  int recoveredValue74 = ((java.lang.String)(recoveredValue72)).length();
                  java.lang.String recoveredValue79;
                  joinrecoveredValue75: {
            if (recoveredValue74 != 0) {
                     recoveredValue79 = (java.lang.String)(recoveredValue73);
                     break joinrecoveredValue75;
                  } else {
                     java.lang.String recoveredValue77 = arg3;
                     recoveredValue79 = (java.lang.String)(recoveredValue77);
                     break joinrecoveredValue75;
                  }
                  }
                  java.io.InputStream recoveredValue80 = ((com.spire.presentation.packages.sprpzg)(recoveredValue71)).spr_u2530__uFEFF__u2014_();
                  java.io.InputStream recoveredValue81 = recoveredValue80;
                  java.io.FileOutputStream recoveredValue83 = new java.io.FileOutputStream((java.lang.String)(recoveredValue79));
                  java.io.FileOutputStream recoveredValue84 = recoveredValue83;
                  com.spire.presentation.packages.sprkqe.spr_u252D__u222C_((java.io.InputStream)(recoveredValue81), (java.io.OutputStream)(recoveredValue84), (int)(8192));
                  ((java.io.OutputStream)(recoveredValue84)).close();
                  boolean recoveredValue85 = ((com.spire.presentation.packages.sprgzg)(recoveredValue29)).spr_u3020__u232B_();
                  if (!((recoveredValue85 ? 1 : 0) == 0)) {
                     boolean recoveredValue86 = ((com.spire.presentation.packages.sprgzg)(recoveredValue29)).spr_u2508__u2042_();
                     if (!((recoveredValue86 ? 1 : 0) != 0)) {
                        java.io.PrintStream recoveredValue87 = java.lang.System.err;
                        java.lang.String recoveredValue88 = "\nv\u0014`\u0006t\u00023\u0001r\u000e\u007f\u0002wGz\tg\u0002t\u0015z\u0013jGp\u000fv\u0004x";
                        java.lang.String recoveredValue89 = com.spire.presentation.packages.sprnlaa.spr_u2156__u201C_((java.lang.String)(recoveredValue88));
                        ((java.io.PrintStream)(recoveredValue87)).println((java.lang.String)(recoveredValue89));
                        return;
                     }
                     java.io.PrintStream recoveredValue90 = java.lang.System.err;
                     java.lang.String recoveredValue91 = "}\nc\u001cq\buOy\u0001d\nw\u001dy\u001biOs\u0007u\f{O`\u000ec\u001cu\u000b";
                     java.lang.String recoveredValue92 = com.spire.presentation.packages.sprrdz.spr_u2156__u201C_((java.lang.String)(recoveredValue91));
                     ((java.io.PrintStream)(recoveredValue90)).println((java.lang.String)(recoveredValue92));
                     return;
                  }
                  java.io.PrintStream recoveredValue93 = java.lang.System.err;
                  java.lang.String recoveredValue94 = "\t|G~\u0002`\u0014r\u0000vGz\tg\u0002t\u0015z\u0013jGp\u000fv\u0004x";
                  java.lang.String recoveredValue95 = com.spire.presentation.packages.sprnlaa.spr_u2156__u201C_((java.lang.String)(recoveredValue94));
                  ((java.io.PrintStream)(recoveredValue93)).println((java.lang.String)(recoveredValue95));
                  return;
               }
            } else {
               boolean recoveredValue96 = ((java.util.Iterator)(recoveredValue19)).hasNext();
               if ((recoveredValue96 ? 1 : 0) == 0) {
                  if (!(recoveredValue28 != null)) {
                     java.lang.IllegalArgumentException recoveredValue100 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrdz.spr_u2156__u201C_((java.lang.String)(("\u001cu\fb\ndO{\niOv\u0000bO}\nc\u001cq\buO~\u0000dOv\u0000e\u0001tA"))))));
                     throw recoveredValue100;
                  }
                  com.spire.presentation.packages.sprktg recoveredValue102 = new com.spire.presentation.packages.sprktg();
                  java.lang.String recoveredValue103 = "BC";
                  com.spire.presentation.packages.sprktg recoveredValue104 = ((com.spire.presentation.packages.sprktg)(recoveredValue102)).spr_u253B__u2042_((java.lang.String)(recoveredValue103));
                  com.spire.presentation.packages.sprti recoveredValue105 = ((com.spire.presentation.packages.sprktg)(recoveredValue104)).spr_u253C__u2326_((com.spire.presentation.packages.sprmah)(recoveredValue28));
                  java.io.InputStream recoveredValue106 = ((com.spire.presentation.packages.sprgzg)(recoveredValue29)).spr_u2553__u232C_((com.spire.presentation.packages.sprti)(recoveredValue105));
                  java.io.InputStream recoveredValue107 = recoveredValue106;
                  com.spire.presentation.packages.sprwvg recoveredValue109 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)(recoveredValue107));
                  java.lang.Object recoveredValue110 = ((com.spire.presentation.packages.sprwvg)(recoveredValue109)).spr_u203C__u232B_();
                  java.lang.Object recoveredValue111 = recoveredValue110;
                  boolean recoveredValue112 = ((java.lang.Object)(recoveredValue110) instanceof com.spire.presentation.packages.sprftg);
                  java.lang.Object recoveredValue124;
                  joinrecoveredValue113: {
            if ((recoveredValue112 ? 1 : 0) == 0) {
                     recoveredValue124 = (java.lang.Object)(recoveredValue111);
                     break joinrecoveredValue113;
                  } else {
                     com.spire.presentation.packages.sprftg recoveredValue115 = (com.spire.presentation.packages.sprftg)((java.lang.Object)(recoveredValue111));
                     com.spire.presentation.packages.sprftg recoveredValue116 = recoveredValue115;
                     com.spire.presentation.packages.sprwvg recoveredValue119 = new com.spire.presentation.packages.sprwvg((java.io.InputStream)((((com.spire.presentation.packages.sprftg)(recoveredValue116)).spr_u2514__u232C_())));
                     com.spire.presentation.packages.sprwvg recoveredValue120 = recoveredValue119;
                     java.lang.Object recoveredValue121 = ((com.spire.presentation.packages.sprwvg)(recoveredValue119)).spr_u203C__u232B_();
                     java.lang.Object recoveredValue122 = recoveredValue121;
                     recoveredValue124 = (java.lang.Object)(recoveredValue122);
                     break joinrecoveredValue113;
                  }
                  }
                  boolean recoveredValue125 = ((java.lang.Object)(recoveredValue124) instanceof com.spire.presentation.packages.sprpzg);
                  if ((recoveredValue125 ? 1 : 0) == 0) {
                     boolean recoveredValue126 = ((java.lang.Object)(recoveredValue124) instanceof com.spire.presentation.packages.sprwsg);
                     if (!((recoveredValue126 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprtqg recoveredValue130 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprnlaa.spr_u2156__u201C_((java.lang.String)(("v\tp\u0015j\u0017g\u0002wG~\u0002`\u0014r\u0000vGp\b}\u0013r\u000e}\u00143\u00063\u0014z\u0000}\u0002wG~\u0002`\u0014r\u0000vG>G}\bgG\u007f\u000eg\u0002a\u0006\u007fGw\u0006g\u0006="))))));
                        throw recoveredValue130;
                     }
                     com.spire.presentation.packages.sprtqg recoveredValue134 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprrdz.spr_u2156__u201C_((java.lang.String)(("}\nc\u001cq\buOy\u001c0\u0001\u007f\u001b0\u000e0\u001cy\u0002`\u0003uOu\u0001s\u001di\u001fd\ntOv\u0006|\n0B0\u001bi\u001fuOe\u0001{\u0001\u007f\u0018~A"))))));
                     throw recoveredValue134;
                  } else {
                     com.spire.presentation.packages.sprpzg recoveredValue135 = (com.spire.presentation.packages.sprpzg)((java.lang.Object)(recoveredValue124));
                     com.spire.presentation.packages.sprpzg recoveredValue136 = recoveredValue135;
                     java.lang.String recoveredValue137 = ((com.spire.presentation.packages.sprpzg)(recoveredValue135)).spr_u2509__u2021_();
                     java.lang.String recoveredValue138 = recoveredValue137;
                     int recoveredValue139 = ((java.lang.String)(recoveredValue137)).length();
                     java.lang.String recoveredValue144;
                     joinrecoveredValue140: {
               if (recoveredValue139 != 0) {
                        recoveredValue144 = (java.lang.String)(recoveredValue138);
                        break joinrecoveredValue140;
                     } else {
                        java.lang.String recoveredValue142 = arg3;
                        recoveredValue144 = (java.lang.String)(recoveredValue142);
                        break joinrecoveredValue140;
                     }
                     }
                     java.io.InputStream recoveredValue145 = ((com.spire.presentation.packages.sprpzg)(recoveredValue136)).spr_u2530__uFEFF__u2014_();
                     java.io.InputStream recoveredValue146 = recoveredValue145;
                     java.io.FileOutputStream recoveredValue148 = new java.io.FileOutputStream((java.lang.String)(recoveredValue144));
                     java.io.FileOutputStream recoveredValue149 = recoveredValue148;
                     com.spire.presentation.packages.sprkqe.spr_u252D__u222C_((java.io.InputStream)(recoveredValue146), (java.io.OutputStream)(recoveredValue149), (int)(8192));
                     ((java.io.OutputStream)(recoveredValue149)).close();
                     boolean recoveredValue150 = ((com.spire.presentation.packages.sprgzg)(recoveredValue29)).spr_u3020__u232B_();
                     if (!((recoveredValue150 ? 1 : 0) == 0)) {
                        boolean recoveredValue151 = ((com.spire.presentation.packages.sprgzg)(recoveredValue29)).spr_u2508__u2042_();
                        if (!((recoveredValue151 ? 1 : 0) != 0)) {
                           java.io.PrintStream recoveredValue152 = java.lang.System.err;
                           java.lang.String recoveredValue153 = "\nv\u0014`\u0006t\u00023\u0001r\u000e\u007f\u0002wGz\tg\u0002t\u0015z\u0013jGp\u000fv\u0004x";
                           java.lang.String recoveredValue154 = com.spire.presentation.packages.sprnlaa.spr_u2156__u201C_((java.lang.String)(recoveredValue153));
                           ((java.io.PrintStream)(recoveredValue152)).println((java.lang.String)(recoveredValue154));
                           return;
                        }
                        java.io.PrintStream recoveredValue155 = java.lang.System.err;
                        java.lang.String recoveredValue156 = "}\nc\u001cq\buOy\u0001d\nw\u001dy\u001biOs\u0007u\f{O`\u000ec\u001cu\u000b";
                        java.lang.String recoveredValue157 = com.spire.presentation.packages.sprrdz.spr_u2156__u201C_((java.lang.String)(recoveredValue156));
                        ((java.io.PrintStream)(recoveredValue155)).println((java.lang.String)(recoveredValue157));
                        return;
                     }
                     java.io.PrintStream recoveredValue158 = java.lang.System.err;
                     java.lang.String recoveredValue159 = "\t|G~\u0002`\u0014r\u0000vGz\tg\u0002t\u0015z\u0013jGp\u000fv\u0004x";
                     java.lang.String recoveredValue160 = com.spire.presentation.packages.sprnlaa.spr_u2156__u201C_((java.lang.String)(recoveredValue159));
                     ((java.io.PrintStream)(recoveredValue158)).println((java.lang.String)(recoveredValue160));
                     return;
                  }
               } else {
                  java.lang.Object recoveredValue161 = ((java.util.Iterator)(recoveredValue19)).next();
                  com.spire.presentation.packages.sprgzg recoveredValue162 = (com.spire.presentation.packages.sprgzg)((java.lang.Object)(recoveredValue161));
                  com.spire.presentation.packages.sprgzg recoveredValue163 = recoveredValue162;
                  long recoveredValue164 = ((com.spire.presentation.packages.sprgzg)(recoveredValue163)).spr_u2595__u2013_();
                  com.spire.presentation.packages.sprmah recoveredValue165 = com.spire.presentation.packages.sprazg.spr_u2328__u232B_((com.spire.presentation.packages.sprlsg)(recoveredValue27), (long)(recoveredValue164), (char[])(arg2));
                  com.spire.presentation.packages.sprmah recoveredValue166 = recoveredValue165;
                  com.spire.presentation.packages.sprmah recoveredValue167 = (com.spire.presentation.packages.sprmah)(recoveredValue166);
                  com.spire.presentation.packages.sprgzg recoveredValue168 = (com.spire.presentation.packages.sprgzg)(recoveredValue163);
                  com.spire.presentation.packages.sprmah recoveredValue169 = (com.spire.presentation.packages.sprmah)(recoveredValue165);
                  recoveredValue28 = recoveredValue167;
                  recoveredValue29 = recoveredValue168;
                  recoveredValue30 = recoveredValue169;
                  continue looprecoveredValue31;
               }
            }
         }
      } catch (com.spire.presentation.packages.sprtqg recoveredValue170) {
         java.io.PrintStream recoveredValue171 = java.lang.System.err;
         ((java.io.PrintStream)(recoveredValue171)).println((java.lang.Object)(recoveredValue170));
         java.lang.Exception recoveredValue172 = ((com.spire.presentation.packages.sprtqg)(recoveredValue170)).spr_u251F__u201D_();
         joinrecoveredValue173: {
   if (recoveredValue172 == null) {
            
            break joinrecoveredValue173;
         } else {
            java.lang.Exception recoveredValue175 = ((com.spire.presentation.packages.sprtqg)(recoveredValue170)).spr_u251F__u201D_();
            ((java.lang.Exception)(recoveredValue175)).printStackTrace();
            
            break joinrecoveredValue173;
         }
         }
         return;
      }
   }
}
