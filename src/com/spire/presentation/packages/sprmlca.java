package com.spire.presentation.packages;


import com.spire.presentation.packages.sprazia;
import com.spire.presentation.packages.sprbhja;
import com.spire.presentation.packages.sprdjca;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.spremca;
import com.spire.presentation.packages.sprgfja;
import com.spire.presentation.packages.sprizda;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprplc;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprtzja;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class sprmlca {
      public static void spr_u2590__u2159_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1, int arg2) {
      byte[] recoveredValue0 = new byte[arg2];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(arg2);
      int recoveredValue4 = (int)(recoveredValue2);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue3));
         int recoveredValue7 = recoveredValue6;
         if (recoveredValue6 <= 0) {
            if (!(recoveredValue3 <= 0)) {
               java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprplc.spr_u2156__u201C_((java.lang.String)(("$\b=\u00139F>\u0012?\u0003,\u000bm\n(\b*\u0012%F!\u0003>\u0015m\u0012%\u0003#F\u000e\t8\b9"))))));
               throw recoveredValue11;
            }
            return;
         } else {
            ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue7));
            int recoveredValue12 = (recoveredValue3 - recoveredValue7);
            int recoveredValue13 = recoveredValue12;
            if (recoveredValue12 > 0) {
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue7);
               recoveredValue3 = recoveredValue14;
               recoveredValue4 = recoveredValue15;
               continue looprecoveredValue5;
            } else {
               return;
            }
         }
      }
   }


   public static sprdjca spr_u2585__u2158_/* $VF was: spr▅⅘ */(spreen spreen, String s) {
      byte[] abyte7 = new byte["PAK".length()];
      boolean flag = true;
      byte[] abyte = abyte7;
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, "PAK".length());
      String s1 = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte);
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */("PAK", s1)) {
         throw new IllegalArgumentException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("w.i.m7l`d/p-c4"));
      }

      abyte7 = new byte[8];
      flag = true;
      byte[] abyte1 = abyte7;
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, 8);
      long i = sprtzja.spr_u203C__u2447__uFEFF__u2014_/* $VF was: spr‼⑇﻿— */(abyte1, 0);
      byte[] abyte8 = new byte[4];
      boolean flag1 = true;
      byte[] abyte2 = abyte8;
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte2, 0, 4);
      int j = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(abyte2, 0);
      int k = 0;

      for (int j1 = k; j1 < j; j1 = ++k) {
         abyte7 = new byte[4];
         flag = true;
         byte[] abyte3 = abyte7;
         spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte3, 0, 4);
         int l;
         abyte8 = new byte[l = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(abyte3, 0)];
         flag1 = true;
         byte[] abyte4 = abyte8;
         spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte4, 0, l);
         String s2 = sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte4);
         byte[] abyte6 = new byte[4];
         boolean flag2 = true;
         byte[] abyte5 = abyte6;
         spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte5, 0, 4);
         int i1 = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(abyte5, 0);
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, s2)) {
            sprpdja sprpdja = spr_u2590__u2158_/* $VF was: spr▐⅘ */(spreen, i1);
            return new sprdjca(s2, sprpdja);
         }

         spr_u2580__u2158_/* $VF was: spr▀⅘ */(spreen, i1);
      }

      return null;
   }

      public static void spr_u25A5__u2516_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) {
      long recoveredValue0 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2031__u2013_();
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = new byte[recoveredValue1];
      byte[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue2);
      int recoveredValue7 = (int)(recoveredValue5);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue4), (int)(0), (int)(recoveredValue6));
         int recoveredValue10 = recoveredValue9;
         if (recoveredValue9 <= 0) {
            if (!(recoveredValue6 <= 0)) {
               java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprplc.spr_u2156__u201C_((java.lang.String)(("$\b=\u00139F>\u0012?\u0003,\u000bm\n(\b*\u0012%F!\u0003>\u0015m\u0012%\u0003#F\u000e\t8\b9"))))));
               throw recoveredValue14;
            }
            return;
         } else {
            ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue4), (int)(0), (int)(recoveredValue10));
            int recoveredValue15 = (recoveredValue6 - recoveredValue10);
            int recoveredValue16 = recoveredValue15;
            if (recoveredValue15 > 0) {
               int recoveredValue17 = (int)(recoveredValue16);
               int recoveredValue18 = (int)(recoveredValue10);
               recoveredValue6 = recoveredValue17;
               recoveredValue7 = recoveredValue18;
               continue looprecoveredValue8;
            } else {
               return;
            }
         }
      }
   }


   public static void spr_u2556__u2159_/* $VF was: spr╖⅙ */(List<sprdjca> list, String s) {
      Iterator iterator;
      Iterator iterator1 = iterator = list.iterator();

      while (iterator1.hasNext()) {
         sprdjca sprdjca = (sprdjca)iterator.next();
         sprgfja sprgfja = sprbhja.spr_u201C__u232B__uFEFF__u2014_/* $VF was: spr“⌫﻿— */(sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(s, sprdjca.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()));
         iterator1 = iterator;
         spr_u25A5__u2516_/* $VF was: spr▥┖ */(sprdjca.spr_u2534__u00AE_/* $VF was: spr┴® */(), sprgfja);
         sprgfja.spr_u222D__u00AE_/* $VF was: spr∭® */();
      }
   }

   public static List<sprdjca> spr_u2339__u2159_/* $VF was: spr⌹⅙ */(spreen spreen) {
      byte[] abyte7 = new byte["PAK".length()];
      boolean flag = true;
      byte[] abyte = abyte7;
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, "PAK".length());
      String s = sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte);
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */("PAK", s)) {
         throw new IllegalArgumentException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("w.i.m7l`d/p-c4"));
      }

      abyte7 = new byte[8];
      flag = true;
      byte[] abyte1 = abyte7;
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, 8);
      long i = sprtzja.spr_u203C__u2447__uFEFF__u2014_/* $VF was: spr‼⑇﻿— */(abyte1, 0);
      ArrayList arraylist = new ArrayList();
      byte[] abyte8 = new byte[4];
      boolean flag1 = true;
      byte[] abyte2 = abyte8;
      spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte2, 0, 4);
      int j = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(abyte2, 0);
      int k = 0;

      for (int i1 = k; i1 < j; i1 = k) {
         abyte7 = new byte[4];
         flag = true;
         byte[] abyte3 = abyte7;
         spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte3, 0, 4);
         int l;
         abyte8 = new byte[l = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(abyte3, 0)];
         flag1 = true;
         byte[] abyte4 = abyte8;
         spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte4, 0, l);
         String s1 = sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte4);
         byte[] abyte6 = new byte[4];
         boolean flag2 = true;
         byte[] abyte5 = abyte6;
         spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte5, 0, 4);
         sprpdja sprpdja = spr_u2590__u2158_/* $VF was: spr▐⅘ */(spreen, sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(abyte5, 0));
         sprdjca sprdjca = new sprdjca(s1, sprpdja);
         k++;
         arraylist.add(sprdjca);
      }

      return arraylist;
   }

   private static com.spire.presentation.packages.sprpdja spr_u2590__u2158_(com.spire.presentation.packages.spreen arg0, int arg1) {
      com.spire.presentation.packages.sprpdja recoveredValue1 = new com.spire.presentation.packages.sprpdja((int)(arg1));
      com.spire.presentation.packages.sprpdja recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprmlca.spr_u2590__u2159_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.spreen)(recoveredValue2), (int)(arg1));
      ((com.spire.presentation.packages.sprpdja)(recoveredValue1)).spr_u25CF__u2501_((long)(0L));
      com.spire.presentation.packages.sprpdja recoveredValue4 = new com.spire.presentation.packages.sprpdja((int)(arg1));
      com.spire.presentation.packages.sprpdja recoveredValue5 = recoveredValue4;
      tryExitrecoveredValue6: {
try {
         com.spire.presentation.packages.sprmlca.spr_u257C__u2159_((com.spire.presentation.packages.spreen)(recoveredValue2), (com.spire.presentation.packages.spreen)(recoveredValue5));
         
         break tryExitrecoveredValue6;
      } catch (java.lang.Throwable recoveredValue8) {
         ((com.spire.presentation.packages.sprpdja)(recoveredValue2)).spr_u222C__uFEFF__u2014_();
         throw recoveredValue8;
      }
      }
      ((com.spire.presentation.packages.sprpdja)(recoveredValue2)).spr_u222C__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u25CF__u2501_((long)(0L));
      return (com.spire.presentation.packages.sprpdja)(recoveredValue5);
   }

   private static void spr_u2580__u2158_(com.spire.presentation.packages.spreen arg0, int arg1) {
      long recoveredValue0 = (long)(arg1);
      long recoveredValue1 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2509__u2502_((long)(recoveredValue0), (int)(1));
      return;
   }

   private static void spr_u257C__u2159_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) {
      com.spire.presentation.packages.spremca recoveredValue1 = new com.spire.presentation.packages.spremca((com.spire.presentation.packages.spreen)(arg0), (int)(1), (boolean)(((1 & 1) != 0)));
      com.spire.presentation.packages.spremca recoveredValue2 = recoveredValue1;
      byte[] recoveredValue12;
      int recoveredValue13;
      tryExitrecoveredValue3: {
try {
         byte[] recoveredValue4 = new byte[65536];
         byte[] recoveredValue5 = recoveredValue4;
         looprecoveredValue6: while (true) {
            int recoveredValue7 = recoveredValue5.length;
            int recoveredValue8 = ((com.spire.presentation.packages.spreen)(recoveredValue2)).spr_u2586__u00AC_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue7));
            int recoveredValue9 = recoveredValue8;
            if (recoveredValue8 <= 0) {
               recoveredValue12 = (byte[])(recoveredValue5);
recoveredValue13 = (int)(recoveredValue9);
               break tryExitrecoveredValue3;
            } else {
               ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue9));
               continue looprecoveredValue6;
            }
         }
      } catch (java.lang.Throwable recoveredValue11) {
         ((com.spire.presentation.packages.spreen)(recoveredValue2)).spr_u222C__uFEFF__u2014_();
         throw recoveredValue11;
      }
      }
      ((com.spire.presentation.packages.spreen)(recoveredValue2)).spr_u222C__uFEFF__u2014_();
      return;
   }
}
