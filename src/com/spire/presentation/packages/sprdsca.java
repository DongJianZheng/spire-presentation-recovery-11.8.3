package com.spire.presentation.packages;

import java.util.Iterator;

public class sprdsca {
   private static sprruha spr_u2031_ = new sprruha(sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("qs:blNt:\u000bv|;l"));

   public static String spr_u2525__u2157_/* $VF was: spr┥⅗ */(String s) {
      return s.replace(sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("q"), sprjkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("+f`w6"));
   }

   public static String spr_u253D__u2157_/* $VF was: spr┽⅗ */(String s) {
      Iterator a;
      for (Iterator iterator1 = a = spr_u2031_.spr_uFE3C__u06E9__uFEFF__u2014_/* $VF was: spr︼۩﻿— */(s).iterator(); iterator1.hasNext(); iterator1 = a) {
         sprxwha ax = (sprxwha)a.next();
         int axx = (char)sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(ax.spr_u2120__uFE34__uFEFF__u2014_/* $VF was: spr℠︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(1).spr_u2540_/* $VF was: spr╀ */());
         s = s.replace(ax.spr_u2540_/* $VF was: spr╀ */(), String.valueOf(axx));
      }

      return s;
   }

   public static sprpdja spr_u00A7__u2158_/* $VF was: spr§⅘ */(sprpdja sprpdja) {
      sprpdja sprpdjax = new sprpdja();
      sprqnca sprqnca = new sprqnca(sprpdja);
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      Boolean obool = false;

      while (true) {
         int a = sprqnca.spr_u2519__u2158_/* $VF was: spr┙⅘ */(abyte);
         if (sprqnca.spr_u2503__u25D1_/* $VF was: spr┃◑ */()) {
            sprpdjax = sprpdjax;
            break;
         }

         sprqnca sprqncax;
         if (!obool && a == 92) {
            spr_u25A5__u2157_/* $VF was: spr▥⅗ */(abyte, sprqnca, sprpdjax);
            obool = true;
            sprqncax = sprqnca;
         } else {
            spr_u2508__u2158_/* $VF was: spr┈⅘ */(abyte, sprqnca, sprpdjax);
            sprqncax = sprqnca;
         }

         if (sprqncax.spr_u2503__u25D1_/* $VF was: spr┃◑ */()) {
            sprpdjax = sprpdjax;
            break;
         }
      }

      sprpdjax.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      return sprpdjax;
   }

   public static Boolean spr_u2579__u2157_/* $VF was: spr╹⅗ */(String s) {
      return s.equals(sprjkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Dxu\u007fbcs-R~b\u007f"));
   }

   private static void spr_u2508__u2158_(byte[] arg0, com.spire.presentation.packages.sprqnca arg1, com.spire.presentation.packages.sprpdja arg2) {
      int recoveredValue0 = arg0.length;
      ((com.spire.presentation.packages.sprpdja)(arg2)).spr_u215F__u00A9_((byte[])(arg0), (int)(0), (int)(recoveredValue0));
      byte[] recoveredValue1 = new byte[2];
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprqnca)(arg1)).spr_u2519__u2158_((byte[])(recoveredValue2));
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = recoveredValue2.length;
      ((com.spire.presentation.packages.sprpdja)(arg2)).spr_u215F__u00A9_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue5));
      if (recoveredValue4 == 0) {
         return;
      } else {
         byte[] recoveredValue6 = new byte[recoveredValue4];
         byte[] recoveredValue7 = recoveredValue6;
         int recoveredValue8 = ((com.spire.presentation.packages.sprqnca)(arg1)).spr_u251F__u2157_((byte[])(recoveredValue7));
         int recoveredValue9 = recoveredValue7.length;
         ((com.spire.presentation.packages.sprpdja)(arg2)).spr_u215F__u00A9_((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue9));
         return;
      }
   }

   private static void spr_u25A5__u2157_(byte[] arg0, com.spire.presentation.packages.sprqnca arg1, com.spire.presentation.packages.sprpdja arg2) {
      int recoveredValue0 = arg0.length;
      ((com.spire.presentation.packages.sprpdja)(arg2)).spr_u215F__u00A9_((byte[])(arg0), (int)(0), (int)(recoveredValue0));
      byte[] recoveredValue1 = new byte[2];
      byte[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprqnca)(arg1)).spr_u2519__u2158_((byte[])(recoveredValue2));
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = recoveredValue2.length;
      ((com.spire.presentation.packages.sprpdja)(arg2)).spr_u215F__u00A9_((byte[])(recoveredValue2), (int)(0), (int)(recoveredValue5));
      ((com.spire.presentation.packages.sprqnca)(arg1)).spr_u203C__u2157_((int)(recoveredValue4));
      return;
   }
}
