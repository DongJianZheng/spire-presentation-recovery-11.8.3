package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprdrl extends sprhql {
   private final sprco spr_u2031_;

   public sprco spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u252E__u21A1_/* $VF was: spr┮↡ */() throws IOException {
      this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public sprdrl(sprlem sprlem, sprco sprco) throws IOException {
      super(sprlem);
      this.spr_u2031_ = sprco;
   }

   @Override
   public InputStream spr_u232D__u21A0_/* $VF was: spr⌭↠ */() {
      try {
         return this.spr_u25A1__u244A_/* $VF was: spr□⑊ */(this.spr_u2031_);
      } catch (IOException ioexception) {
         throw new sprcol(
            new StringBuilder()
               .insert(0, sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("#_7S:TvE9\u00115^8G3C\"\u00115^8E3_\"\u0011\"^vB\"C3P;\u000bv"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   private java.io.InputStream spr_u25A1__u244A_(com.spire.presentation.packages.sprco arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprxgf recoveredValue0 = ((com.spire.presentation.packages.sprco)(arg0)).spr_u201C_();
      java.lang.String recoveredValue1 = "DER";
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprxgf)(recoveredValue0)).spr_u2339__u201C_((java.lang.String)(recoveredValue1));
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      byte recoveredValue5 = recoveredValue3[recoveredValue4];
      int recoveredValue6 = (recoveredValue5 & 31);
      int recoveredValue7 = recoveredValue4 + (1);
      if (recoveredValue6 != 31) {
         byte recoveredValue8 = recoveredValue3[recoveredValue7];
         byte recoveredValue9 = recoveredValue8;
         int recoveredValue10 = recoveredValue7 + (1);
         int recoveredValue11 = (recoveredValue8 & 128);
         if (recoveredValue11 == 0) {
            java.io.ByteArrayInputStream recoveredValue15 = new java.io.ByteArrayInputStream((byte[])(recoveredValue3), (int)(recoveredValue10), (int)((((recoveredValue3.length) - recoveredValue10))));
            return (java.io.InputStream)(recoveredValue15);
         } else {
            int recoveredValue16 = (recoveredValue9 & 127);
            int recoveredValue17 = (recoveredValue10 + recoveredValue16);
            int recoveredValue18 = recoveredValue17;
            java.io.ByteArrayInputStream recoveredValue22 = new java.io.ByteArrayInputStream((byte[])(recoveredValue3), (int)(recoveredValue18), (int)((((recoveredValue3.length) - recoveredValue18))));
            return (java.io.InputStream)(recoveredValue22);
         }
      } else {
         int recoveredValue23 = (int)(recoveredValue7);
         byte[] recoveredValue24 = (byte[])(recoveredValue3);
         looprecoveredValue25: while (true) {
            byte recoveredValue26 = recoveredValue24[recoveredValue23];
            int recoveredValue27 = (recoveredValue26 & 128);
            int recoveredValue28 = recoveredValue23 + (1);
            if (recoveredValue27 == 0) {
               byte recoveredValue29 = recoveredValue3[recoveredValue28];
               byte recoveredValue30 = recoveredValue29;
               int recoveredValue31 = recoveredValue28 + (1);
               int recoveredValue32 = (recoveredValue29 & 128);
               if (recoveredValue32 == 0) {
                  java.io.ByteArrayInputStream recoveredValue36 = new java.io.ByteArrayInputStream((byte[])(recoveredValue3), (int)(recoveredValue31), (int)((((recoveredValue3.length) - recoveredValue31))));
                  return (java.io.InputStream)(recoveredValue36);
               } else {
                  int recoveredValue37 = (recoveredValue30 & 127);
                  int recoveredValue38 = (recoveredValue31 + recoveredValue37);
                  int recoveredValue39 = recoveredValue38;
                  java.io.ByteArrayInputStream recoveredValue43 = new java.io.ByteArrayInputStream((byte[])(recoveredValue3), (int)(recoveredValue39), (int)((((recoveredValue3.length) - recoveredValue39))));
                  return (java.io.InputStream)(recoveredValue43);
               }
            } else {
               int recoveredValue44 = (int)(recoveredValue28);
               byte[] recoveredValue45 = (byte[])(recoveredValue3);
               recoveredValue23 = recoveredValue44;
               recoveredValue24 = recoveredValue45;
               continue looprecoveredValue25;
            }
         }
      }
   }
}
