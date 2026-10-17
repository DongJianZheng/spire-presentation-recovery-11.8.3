package com.spire.presentation.packages;

import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

public class sprlhr {
   private static final Pattern spr_u2031_ = Pattern.compile(
      spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0005/\r#6n5\"\u0012u\u0014o6 \u001b'\u0004#6n5\"\u0012s\u0014o5h\u0019(\u000e")
   );

   public static int spr_u250D__u2540_/* $VF was: spr┍╀ */(String s) {
      File a;
      if ((a = new File(s)).exists() && a.isDirectory()) {
         List ax;
         if ((ax = spr_u25D1__u2540_/* $VF was: spr◑╀ */(a)).isEmpty()) {
            sprsyia.spr_u222F__u2326__uFEFF__u2014_/* $VF was: spr∯⌦﻿— */(s);
            throw new IllegalStateException(spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000+\b!\f\u0000\u0000*\f5I/\u001af\f+\u00192\u0010"));
         }

         Collections.sort(ax);
         int i = 0;

         int axx;
         for (int k = axx = 0; k < ax.size(); k = ++axx) {
            sprvhr sprvhr = (sprvhr)ax.get(axx);
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = axx;
            String s1 = String.format("frame_%06d.png", aobject);
            File axxx;
            if ((axxx = new File(a, s1)).exists()) {
               throw new IllegalStateException();
            }

            if (sprvhr.spr_u250F__u250E_/* $VF was: spr┏┎ */().renameTo(axxx)) {
               i++;
            }
         }

         return i;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static java.util.List<com.spire.presentation.packages.sprvhr> spr_u25D1__u2540_(java.io.File arg0) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      java.io.File[] recoveredValue3 = ((java.io.File)(arg0)).listFiles();
      java.io.File[] recoveredValue4 = recoveredValue3;
      if (recoveredValue3 == null) {
         return (java.util.List<com.spire.presentation.packages.sprvhr>)((java.util.List)(recoveredValue2));
      } else {
         java.io.File[] recoveredValue5 = recoveredValue4;
         int recoveredValue6 = recoveredValue4.length;
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = 0;
         int recoveredValue9 = (int)(recoveredValue8);
         int recoveredValue10 = (int)(0);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 >= recoveredValue7) {
               return (java.util.List<com.spire.presentation.packages.sprvhr>)((java.util.List)(recoveredValue2));
            } else {
               java.io.File recoveredValue12 = recoveredValue5[recoveredValue9];
               java.io.File recoveredValue13 = recoveredValue12;
               boolean recoveredValue14 = ((java.io.File)(recoveredValue12)).isFile();
               if ((recoveredValue14 ? 1 : 0) == 0) {
                  int recoveredValue15 = recoveredValue9 + (1);
                  int recoveredValue16 = (int)(recoveredValue15);
                  int recoveredValue17 = (int)(recoveredValue15);
                  recoveredValue9 = recoveredValue16;
                  recoveredValue10 = recoveredValue17;
                  continue looprecoveredValue11;
               } else {
                  java.lang.String recoveredValue18 = ((java.io.File)(recoveredValue13)).getName();
                  java.lang.String recoveredValue19 = ((java.lang.String)(recoveredValue18)).toLowerCase();
                  java.lang.String recoveredValue20 = "='}0";
                  java.lang.String recoveredValue21 = com.spire.presentation.packages.sprhcb.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
                  boolean recoveredValue22 = ((java.lang.String)(recoveredValue19)).endsWith((java.lang.String)(recoveredValue21));
                  if ((recoveredValue22 ? 1 : 0) == 0) {
                     int recoveredValue23 = recoveredValue9 + (1);
                     int recoveredValue24 = (int)(recoveredValue23);
                     int recoveredValue25 = (int)(recoveredValue23);
                     recoveredValue9 = recoveredValue24;
                     recoveredValue10 = recoveredValue25;
                     continue looprecoveredValue11;
                  } else {
                     java.util.regex.Pattern recoveredValue26 = com.spire.presentation.packages.sprlhr.spr_u2031_;
                     java.lang.String recoveredValue27 = ((java.io.File)(recoveredValue13)).getName();
                     java.util.regex.Matcher recoveredValue28 = ((java.util.regex.Pattern)(recoveredValue26)).matcher((java.lang.CharSequence)(recoveredValue27));
                     java.util.regex.Matcher recoveredValue29 = recoveredValue28;
                     boolean recoveredValue30 = ((java.util.regex.Matcher)(recoveredValue28)).matches();
                     if ((recoveredValue30 ? 1 : 0) == 0) {
                        int recoveredValue31 = recoveredValue9 + (1);
                        int recoveredValue32 = (int)(recoveredValue31);
                        int recoveredValue33 = (int)(recoveredValue31);
                        recoveredValue9 = recoveredValue32;
                        recoveredValue10 = recoveredValue33;
                        continue looprecoveredValue11;
                     } else {
                        java.lang.String recoveredValue34 = ((java.util.regex.Matcher)(recoveredValue29)).group((int)(1));
                        int recoveredValue35 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue34));
                        int recoveredValue36 = recoveredValue35;
                        java.lang.String recoveredValue37 = ((java.util.regex.Matcher)(recoveredValue29)).group((int)(2));
                        int recoveredValue38 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue37));
                        int recoveredValue39 = recoveredValue38;
                        com.spire.presentation.packages.sprvhr recoveredValue41 = new com.spire.presentation.packages.sprvhr((java.io.File)(recoveredValue13), (int)(recoveredValue36), (int)(recoveredValue39));
                        boolean recoveredValue42 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue41));
                        int recoveredValue43 = recoveredValue9 + (1);
                        int recoveredValue44 = (int)(recoveredValue43);
                        int recoveredValue45 = (int)(recoveredValue43);
                        recoveredValue9 = recoveredValue44;
                        recoveredValue10 = recoveredValue45;
                        continue looprecoveredValue11;
                     }
                  }
               }
            }
         }
      }
   }
}
