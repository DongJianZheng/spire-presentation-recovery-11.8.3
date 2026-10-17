package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcrz;
import com.spire.presentation.packages.sprdmp;
import com.spire.presentation.packages.sprerz;
import com.spire.presentation.packages.sprjxz;
import com.spire.presentation.packages.sprkda;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprlbaa;
import com.spire.presentation.packages.sprnxga;
import com.spire.presentation.packages.sprqwq;
import com.spire.presentation.packages.sprriia;
import com.spire.presentation.packages.sprsnaa;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprwrz;
import com.spire.presentation.packages.sprwvj;
import com.spire.presentation.packages.sprywq;
@sprtea
public final class sprrzz {
   public static final String spr_u201D_ = "annotation";
   public static final String spr_u2031_ = "annotation-xml";

   public static sprerz spr_u2525__u25D0_/* $VF was: spr┥◐ */(sprqwq sprqwq) {
      spr_u25A8__u25D0_/* $VF was: spr▨◐ */(sprqwq);
      sprkgr a;
      if ((a = sprqwq.spr_u2500__u253B_/* $VF was: spr─┻ */()) != null && spr_u06E9__u25CF_/* $VF was: spr۩● */(a, sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("#f=b>w9`#"))) {
         sprerz ax = new sprerz();
         ax.spr_u322E__u20DE__u25D0_/* $VF was: spr㈮⃞◐ */(sprqwq);
         sprnxga axx;
         if ((axx = ((sprqwq)a).spr_u25CF__u253A_/* $VF was: spr●┺ */()).spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0) {
            return null;
         }

         ax.spr_u246B__u25CF_/* $VF was: spr⑫● */((sprqwq)axx.spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(0));
         int i = 1;
         int j = axx.spr_u2593__u00AC_/* $VF was: spr▓¬ */();

         for (int k = i; k < j; k = ++i) {
            if (spr_u2526__u25CF_/* $VF was: spr┦● */(a = axx.spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(i))) {
               sprqwq sprqwqx = (sprqwq)a;
               if ("annotation".equals(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  ax.spr_u2030__u25CF_/* $VF was: spr‰● */()
                     .spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprqwqx.spr_u251B__u253B_/* $VF was: spr┛┻ */("encoding"), sprcrz.spr_u258F__u25D0_/* $VF was: spr▏◐ */(sprqwqx));
               } else if ("annotation-xml".equals(a.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  ax.spr_u2019__u25CF_/* $VF was: spr’● */().spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprqwqx.spr_u251B__u253B_/* $VF was: spr┛┻ */("encoding"), sprqwqx.spr_u25CF__u253A_/* $VF was: spr●┺ */());
               }
            }
         }

         return ax;
      } else {
         return null;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 1 << 1;
      int l1 = 1 << 3 ^ 3 ^ 5;
      int i2 = 4 << 3 ^ 3 ^ 5;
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

   public static boolean spr_u06E9__u25CF_/* $VF was: spr۩● */(sprkgr sprkgr, String s) {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprkgr, sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0000(\n"));
      return sprkgr.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1
         && sprkgr.spr_u25A0__u250E_/* $VF was: spr■┎ */().equals(sprsnaa.spr_u2026_)
         && (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s, null) || s.equals(sprkgr.spr_u25A7__u253B_/* $VF was: spr▧┻ */()));
   }

   public static String spr_u2539__u25D0_/* $VF was: spr┹◐ */(sprqwq sprqwq, sprkda sprkda) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprqwq, "element");
      return spr_u2339__u25D0_/* $VF was: spr⌹◐ */(sprqwq, sprkda);
   }

   public static com.spire.presentation.packages.sprnxga spr_u2518__u25CF_(com.spire.presentation.packages.sprqwq arg0, java.lang.String arg1) {
      java.lang.String recoveredValue0 = "annotation-xml";
      com.spire.presentation.packages.sprqwq recoveredValue1 = com.spire.presentation.packages.sprrzz.spr_u2520__u25CF_((com.spire.presentation.packages.sprqwq)(arg0), (java.lang.String)(recoveredValue0), (java.lang.String)(arg1));
      com.spire.presentation.packages.sprqwq recoveredValue2 = recoveredValue1;
      if (!(recoveredValue1 == null)) {
         com.spire.presentation.packages.sprnxga recoveredValue3 = ((com.spire.presentation.packages.sprqwq)(recoveredValue2)).spr_u25CF__u253A_();
         return (com.spire.presentation.packages.sprnxga)(recoveredValue3);
      }
      return (com.spire.presentation.packages.sprnxga)(null);
   }

   public static sprywq spr_u2328__u25D0_/* $VF was: spr⌨◐ */(sprerz sprerz) {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprerz, sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("V>t\"b s5g\u0000b\"b<o5o\u001db$k\u001dO\u0014L\u001d"));
      sprqwq a;
      return (a = sprerz.spr_u250E__u25D0_/* $VF was: spr┎◐ */()) != null ? spr_u2521__u25D0_/* $VF was: spr┡◐ */(sprerz.spr_u2502__u25CF_/* $VF was: spr│● */(), a) : null;
   }

   public static String spr_u2511__u25CF_/* $VF was: spr┑● */(sprqwq sprqwq) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprqwq, "element");
      return spr_u251A__u25D0_/* $VF was: spr┚◐ */(sprqwq, "UTF-8", true, true);
   }

   public static sprywq spr_u222F__u25D0_/* $VF was: spr∯◐ */(sprqwq sprqwq) {
      sprqwq sprqwqx;
      return (sprqwqx = spr_u222C__u25CF_/* $VF was: spr∬● */(sprqwq)) != null ? spr_u2521__u25D0_/* $VF was: spr┡◐ */(sprqwq, sprqwqx) : null;
   }

   public static String spr_u251E__u25D0_/* $VF was: spr┞◐ */(sprqwq sprqwq, sprkda sprkda, sprlbaa sprlbaa) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprqwq, "element");
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprlbaa, sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c8\u0016 \n?\u0007)\n8\"-\u0001-\b)\u001d"));
      return spr_u2031__u25CF_/* $VF was: spr‱● */(sprlbaa, sprqwq, sprkda);
   }

   public static void spr_u25A8__u25D0_/* $VF was: spr▨◐ */(sprqwq sprqwq) {
      if (!spr_u06E9__u25CF_/* $VF was: spr۩● */(sprqwq, "math")) {
         throw new IllegalArgumentException(sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("M?wpbpN1w8N\u001c#ln1w8,n#5o5n5m$"));
      }
   }

   public static com.spire.presentation.packages.sprywq spr_u2506__u25CF_(com.spire.presentation.packages.sprerz arg0, java.lang.String arg1) {
      java.lang.String recoveredValue0 = "\u0019\u0001;\u001d-\u001f<\n(?-\u001d-\u0003 \n \"-\u001b$\"\u0000+\u0003\"";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprwvj.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprwrz.spr_u201D__u25CD_((java.lang.Object)(arg0), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprtyo recoveredValue2 = ((com.spire.presentation.packages.sprerz)(arg0)).spr_u2019__u25CF_();
      java.lang.Object recoveredValue3 = ((com.spire.presentation.packages.sprtyo)(recoveredValue2)).spr_u2447__u00A9_((java.lang.Object)(arg1));
      com.spire.presentation.packages.sprnxga recoveredValue4 = (com.spire.presentation.packages.sprnxga)((java.lang.Object)(recoveredValue3));
      com.spire.presentation.packages.sprnxga recoveredValue5 = recoveredValue4;
      if (!(recoveredValue4 == null)) {
         com.spire.presentation.packages.sprqwq recoveredValue6 = ((com.spire.presentation.packages.sprerz)(arg0)).spr_u2502__u25CF_();
         com.spire.presentation.packages.sprywq recoveredValue7 = com.spire.presentation.packages.sprrzz.spr_u2583__u25D0_((com.spire.presentation.packages.sprqwq)(recoveredValue6), (com.spire.presentation.packages.sprnxga)(recoveredValue5));
         return (com.spire.presentation.packages.sprywq)(recoveredValue7);
      }
      return (com.spire.presentation.packages.sprywq)(null);
   }

   public static com.spire.presentation.packages.sprywq spr_u2547__u25D0_(com.spire.presentation.packages.sprqwq arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprnxga recoveredValue0 = com.spire.presentation.packages.sprrzz.spr_u2518__u25CF_((com.spire.presentation.packages.sprqwq)(arg0), (java.lang.String)(arg1));
      com.spire.presentation.packages.sprnxga recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return (com.spire.presentation.packages.sprywq)(null);
      } else {
         com.spire.presentation.packages.sprywq recoveredValue2 = com.spire.presentation.packages.sprrzz.spr_u2583__u25D0_((com.spire.presentation.packages.sprqwq)(arg0), (com.spire.presentation.packages.sprnxga)(recoveredValue1));
         return (com.spire.presentation.packages.sprywq)(recoveredValue2);
      }
   }

   public static String spr_u2529__u25CF_/* $VF was: spr┩● */(sprywq sprywq) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprywq, "document");
      return spr_u251A__u25D0_/* $VF was: spr┚◐ */(sprywq, "UTF-8", true, true);
   }

   public static java.lang.String spr_u251A__u25CF_(com.spire.presentation.packages.sprqwq arg0, java.lang.String arg1) {
      java.lang.String recoveredValue0 = "annotation";
      com.spire.presentation.packages.sprqwq recoveredValue1 = com.spire.presentation.packages.sprrzz.spr_u2520__u25CF_((com.spire.presentation.packages.sprqwq)(arg0), (java.lang.String)(recoveredValue0), (java.lang.String)(arg1));
      com.spire.presentation.packages.sprqwq recoveredValue2 = recoveredValue1;
      if (!(recoveredValue1 == null)) {
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprcrz.spr_u258F__u25D0_((com.spire.presentation.packages.sprqwq)(recoveredValue2));
         return (java.lang.String)(recoveredValue3);
      }
      return (java.lang.String)(null);
   }

   public static String spr_u2500__u25D0_/* $VF was: spr─◐ */(sprqwq sprqwq, String s, boolean i) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprqwq, "element");
      return spr_u251A__u25D0_/* $VF was: spr┚◐ */(sprqwq, s, (boolean)i, true);
   }

   public static String spr_u222E__u25CF_/* $VF was: spr∮● */(sprqwq sprqwq, String s) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprqwq, "element");
      return spr_u251A__u25D0_/* $VF was: spr┚◐ */(sprqwq, s, true, true);
   }

   public static String spr_uFEFF__u2014__u25CF_/* $VF was: spr﻿—● */(sprywq sprywq, String s, boolean i) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprywq, "document");
      return spr_u251A__u25D0_/* $VF was: spr┚◐ */(sprywq, s, (boolean)i, true);
   }

   public static String spr_u2515__u25CF_/* $VF was: spr┕● */(sprywq sprywq, String s) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprywq, "document");
      return spr_u251A__u25D0_/* $VF was: spr┚◐ */(sprywq, s, true, true);
   }

   @Deprecated
   public static String spr_u252A__u25D0_/* $VF was: spr┪◐ */(sprqwq sprqwq, boolean i, boolean j) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprqwq, "element");
      return spr_u251A__u25D0_/* $VF was: spr┚◐ */(sprqwq, null, (boolean)i, (boolean)j);
   }

   public static sprqwq spr_u222C__u25CF_/* $VF was: spr∬● */(sprqwq sprqwq) {
      spr_u25A8__u25D0_/* $VF was: spr▨◐ */(sprqwq);
      sprkgr a;
      if ((a = sprqwq.spr_u2500__u253B_/* $VF was: spr─┻ */()) != null && spr_u06E9__u25CF_/* $VF was: spr۩● */(a, sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("#f=b>w9`#"))) {
         sprnxga ax;
         return (ax = ((sprqwq)a).spr_u25CF__u253A_/* $VF was: spr●┺ */()).spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0 ? null : (sprqwq)ax.spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(0);
      } else {
         return null;
      }
   }

   public static sprqwq spr_u2507__u25D0_/* $VF was: spr┇◐ */(sprywq sprywq) {
      sprqwq a;
      if ((a = sprywq.spr_u252F__u253B_/* $VF was: spr┯┻ */()) == null) {
         throw new IllegalArgumentException(sprdmp.spr_u2156__u201C_/* $VF was: spr⅖“ */("4l3v=f>wpg?f##>l$#8b&fpbpg?`%n5m$#5o5n5m$"));
      }

      spr_u25A8__u25D0_/* $VF was: spr▨◐ */(a);
      return a;
   }

   @Deprecated
   public static String spr_u250D__u25CF_/* $VF was: spr┍● */(sprywq sprywq, String s, boolean i, boolean j) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprywq, "document");
      return spr_u251A__u25D0_/* $VF was: spr┚◐ */(sprywq, s, (boolean)i, (boolean)j);
   }

   public static String spr_u25A6__u25D0_/* $VF was: spr▦◐ */(sprqwq sprqwq, String s, boolean i, boolean j) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprqwq, "element");
      return spr_u251A__u25D0_/* $VF was: spr┚◐ */(sprqwq, s, (boolean)i, (boolean)j);
   }

   public static boolean spr_u2526__u25CF_/* $VF was: spr┦● */(sprkgr sprkgr) {
      return spr_u06E9__u25CF_/* $VF was: spr۩● */(sprkgr, null);
   }

   public static String spr_u253E__u25D0_/* $VF was: spr┾◐ */(sprqwq sprqwq, boolean i) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprqwq, "element");
      return spr_u251A__u25D0_/* $VF was: spr┚◐ */(sprqwq, null, (boolean)i, true);
   }

   @Deprecated
   public static String spr_u257A__u25D0_/* $VF was: spr╺◐ */(sprywq sprywq, boolean i, boolean j) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprywq, "document");
      return spr_u251A__u25D0_/* $VF was: spr┚◐ */(sprywq, null, (boolean)i, (boolean)j);
   }

   public static String spr_u21C7__u25D0_/* $VF was: spr⇇◐ */(sprywq sprywq, sprkda sprkda) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprywq, "document");
      return spr_u2339__u25D0_/* $VF was: spr⌹◐ */(sprywq, sprkda);
   }

   public static String spr_u322D__u20DF__u25D0_/* $VF was: spr㈭⃟◐ */(sprywq sprywq, sprkda sprkda, sprlbaa sprlbaa) throws Exception {
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprlbaa, sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c8\u0016 \n?\u0007)\n8\"-\u0001-\b)\u001d"));
      sprwrz.spr_u201D__u25CD_/* $VF was: spr”◍ */(sprywq, "document");
      return spr_u2031__u25CF_/* $VF was: spr‱● */(sprlbaa, sprywq, sprkda);
   }

   private static String spr_u251A__u25D0_(sprkgr node, String encoding, boolean indent, boolean omitXMLDeclaration) throws Exception {
      sprjxz a;
      (a = new sprjxz()).spr_u201D__u00A7_(!sprriia.spr_u250F__u2242__uFEFF__u2014_(encoding, (Object)null) ? encoding : "UTF-8");
      a.spr_u2242__u2122_((boolean)indent);
      a.spr_u2526__u2122_(!omitXMLDeclaration);
      return sprcrz.spr_u2339__u25D0_(node, a);
   }


   private static java.lang.String spr_u2031__u25CF_(com.spire.presentation.packages.sprlbaa arg0, com.spire.presentation.packages.sprkgr arg1, com.spire.presentation.packages.sprkda arg2) throws java.lang.Exception {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprcrz.spr_u2031__u25CF_((com.spire.presentation.packages.sprlbaa)(arg0), (com.spire.presentation.packages.sprkgr)(arg1), (com.spire.presentation.packages.sprkda)(arg2));
      return recoveredValue0;
   }

   private static java.lang.String spr_u2339__u25D0_(com.spire.presentation.packages.sprkgr arg0, com.spire.presentation.packages.sprkda arg1) throws java.lang.Exception {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprcrz.spr_u2339__u25D0_((com.spire.presentation.packages.sprkgr)(arg0), (com.spire.presentation.packages.sprkda)(arg1));
      return recoveredValue0;
   }

   private static com.spire.presentation.packages.sprywq spr_u2521__u25D0_(com.spire.presentation.packages.sprqwq arg0, com.spire.presentation.packages.sprqwq arg1) {
      com.spire.presentation.packages.sprywq recoveredValue1 = new com.spire.presentation.packages.sprywq();
      com.spire.presentation.packages.sprywq recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprkgr recoveredValue3 = ((com.spire.presentation.packages.sprqwq)(arg0)).spr_u2242__u253B_((boolean)(((0 & 1) != 0)));
      com.spire.presentation.packages.sprqwq recoveredValue4 = (com.spire.presentation.packages.sprqwq)(recoveredValue3);
      com.spire.presentation.packages.sprqwq recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprkgr recoveredValue6 = ((com.spire.presentation.packages.sprywq)(recoveredValue2)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue5));
      com.spire.presentation.packages.sprkgr recoveredValue7 = ((com.spire.presentation.packages.sprqwq)(arg1)).spr_u2242__u253B_((boolean)(((1 & 1) != 0)));
      com.spire.presentation.packages.sprqwq recoveredValue8 = (com.spire.presentation.packages.sprqwq)(recoveredValue7);
      com.spire.presentation.packages.sprqwq recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprkgr recoveredValue10 = ((com.spire.presentation.packages.sprqwq)(recoveredValue5)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue9));
      return (com.spire.presentation.packages.sprywq)(recoveredValue2);
   }

   private static com.spire.presentation.packages.sprywq spr_u2583__u25D0_(com.spire.presentation.packages.sprqwq arg0, com.spire.presentation.packages.sprnxga arg1) {
      com.spire.presentation.packages.sprywq recoveredValue1 = new com.spire.presentation.packages.sprywq();
      com.spire.presentation.packages.sprywq recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprkgr recoveredValue3 = ((com.spire.presentation.packages.sprqwq)(arg0)).spr_u2242__u253B_((boolean)(((0 & 1) != 0)));
      com.spire.presentation.packages.sprqwq recoveredValue4 = (com.spire.presentation.packages.sprqwq)(recoveredValue3);
      com.spire.presentation.packages.sprqwq recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprkgr recoveredValue6 = ((com.spire.presentation.packages.sprywq)(recoveredValue2)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue5));
      int recoveredValue7 = 0;
      int recoveredValue8 = ((com.spire.presentation.packages.sprnxga)(arg1)).spr_u2593__u00AC_();
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = (int)(recoveredValue7);
      int recoveredValue11 = (int)(recoveredValue7);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 >= recoveredValue9) {
            return (com.spire.presentation.packages.sprywq)(recoveredValue2);
         } else {
            com.spire.presentation.packages.sprkgr recoveredValue13 = ((com.spire.presentation.packages.sprnxga)(arg1)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(recoveredValue10));
            com.spire.presentation.packages.sprkgr recoveredValue14 = ((com.spire.presentation.packages.sprkgr)(recoveredValue13)).spr_u2242__u253B_((boolean)(((1 & 1) != 0)));
            com.spire.presentation.packages.sprkgr recoveredValue15 = recoveredValue14;
            int recoveredValue16 = recoveredValue10 + (1);
            com.spire.presentation.packages.sprkgr recoveredValue17 = ((com.spire.presentation.packages.sprqwq)(recoveredValue5)).spr_u2554__u253B_((com.spire.presentation.packages.sprkgr)(recoveredValue15));
            int recoveredValue18 = (int)(recoveredValue16);
            int recoveredValue19 = (int)(recoveredValue16);
            recoveredValue10 = recoveredValue18;
            recoveredValue11 = recoveredValue19;
            continue looprecoveredValue12;
         }
      }
   }

   private static com.spire.presentation.packages.sprqwq spr_u2520__u25CF_(com.spire.presentation.packages.sprqwq arg0, java.lang.String arg1, java.lang.String arg2) {
      java.lang.String recoveredValue0 = "encoding";
      com.spire.presentation.packages.sprrzz.spr_u25A8__u25D0_((com.spire.presentation.packages.sprqwq)(arg0));
      com.spire.presentation.packages.sprwrz.spr_u201D__u25CD_((java.lang.Object)(arg2), (java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprkgr recoveredValue1 = ((com.spire.presentation.packages.sprqwq)(arg0)).spr_u2500__u253B_();
      com.spire.presentation.packages.sprkgr recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (com.spire.presentation.packages.sprqwq)(null);
      } else {
         java.lang.String recoveredValue3 = "\u001c)\u0002-\u00018\u0006/\u001c";
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprwvj.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
         boolean recoveredValue5 = com.spire.presentation.packages.sprrzz.spr_u06E9__u25CF_((com.spire.presentation.packages.sprkgr)(recoveredValue2), (java.lang.String)(recoveredValue4));
         if (!((recoveredValue5 ? 1 : 0) != 0)) {
            return (com.spire.presentation.packages.sprqwq)(null);
         }
         com.spire.presentation.packages.sprqwq recoveredValue6 = (com.spire.presentation.packages.sprqwq)((java.lang.Object)(recoveredValue2));
         com.spire.presentation.packages.sprnxga recoveredValue7 = ((com.spire.presentation.packages.sprqwq)(recoveredValue6)).spr_u25CF__u253A_();
         com.spire.presentation.packages.sprnxga recoveredValue8 = recoveredValue7;
         int recoveredValue9 = 0;
         int recoveredValue10 = ((com.spire.presentation.packages.sprnxga)(recoveredValue8)).spr_u2593__u00AC_();
         int recoveredValue11 = recoveredValue10;
         com.spire.presentation.packages.sprkgr recoveredValue12 = (com.spire.presentation.packages.sprkgr)(recoveredValue2);
         int recoveredValue13 = (int)(recoveredValue9);
         int recoveredValue14 = (int)(recoveredValue9);
         looprecoveredValue15: while (true) {
            if (recoveredValue14 >= recoveredValue11) {
               return (com.spire.presentation.packages.sprqwq)(null);
            } else {
               com.spire.presentation.packages.sprkgr recoveredValue16 = ((com.spire.presentation.packages.sprnxga)(recoveredValue8)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(recoveredValue13));
               com.spire.presentation.packages.sprkgr recoveredValue17 = recoveredValue16;
               boolean recoveredValue18 = com.spire.presentation.packages.sprrzz.spr_u06E9__u25CF_((com.spire.presentation.packages.sprkgr)(recoveredValue16), (java.lang.String)(arg1));
               if ((recoveredValue18 ? 1 : 0) == 0) {
                  int recoveredValue19 = recoveredValue13 + (1);
                  com.spire.presentation.packages.sprkgr recoveredValue20 = (com.spire.presentation.packages.sprkgr)(recoveredValue17);
                  int recoveredValue21 = (int)(recoveredValue19);
                  int recoveredValue22 = (int)(recoveredValue19);
                  recoveredValue12 = recoveredValue20;
                  recoveredValue13 = recoveredValue21;
                  recoveredValue14 = recoveredValue22;
                  continue looprecoveredValue15;
               } else {
                  com.spire.presentation.packages.sprqwq recoveredValue23 = (com.spire.presentation.packages.sprqwq)((java.lang.Object)(recoveredValue17));
                  java.lang.String recoveredValue24 = "encoding";
                  java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprqwq)(recoveredValue23)).spr_u251B__u253B_((java.lang.String)(recoveredValue24));
                  boolean recoveredValue26 = ((java.lang.String)(arg2)).equals((java.lang.Object)(recoveredValue25));
                  if (!((recoveredValue26 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprqwq recoveredValue27 = (com.spire.presentation.packages.sprqwq)((java.lang.Object)(recoveredValue17));
                     return (com.spire.presentation.packages.sprqwq)(recoveredValue27);
                  }
                  int recoveredValue28 = recoveredValue13 + (1);
                  com.spire.presentation.packages.sprkgr recoveredValue29 = (com.spire.presentation.packages.sprkgr)(recoveredValue17);
                  int recoveredValue30 = (int)(recoveredValue28);
                  int recoveredValue31 = (int)(recoveredValue28);
                  recoveredValue12 = recoveredValue29;
                  recoveredValue13 = recoveredValue30;
                  recoveredValue14 = recoveredValue31;
                  continue looprecoveredValue15;
               }
            }
         }
      }
   }
}
