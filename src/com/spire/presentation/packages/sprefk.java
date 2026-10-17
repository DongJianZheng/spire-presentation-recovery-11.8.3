package com.spire.presentation.packages;

import com.spire.presentation.ShapeAlignmentEnum;

public class sprefk implements sprnu {
   @Override
   public String spr_u322B__u20E1_/* $VF was: spr㈫⃡ */(String s) {
      return this.spr_u25CF__uFEFF__u2014_/* $VF was: spr●﻿— */(s);
   }

   @Override
   public String spr_u25CF__uFEFF__u2014_/* $VF was: spr●﻿— */(String s) {
      StringBuffer stringbuffer = new StringBuffer(s);

      int i;
      for (int j4 = i = 0; j4 < stringbuffer.length(); j4 = ++i) {
         switch (stringbuffer.charAt(i)) {
            case '\n':

               int i2 = i;
               int i4 = i + 1;
               i++;
               stringbuffer.replace(i2, i4, sprxra.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0016"));
               break;
            case '\r':
               int l1 = i;
               int l3 = i + 1;
               i++;
               stringbuffer.replace(l1, l3, ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("jy"));
               break;
            case '"':
               int k1 = i;
               int k3 = i + 1;
               i++;
               stringbuffer.replace(k1, k3, ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("j)"));
               break;
            case '\'':
               int j1 = i;
               int j3 = i + 1;
               i++;
               stringbuffer.replace(j1, j3, sprxra.spr_u2156__u201C_/* $VF was: spr⅖“ */("^_"));
               break;
            case '-':
               int i1 = i;
               int i3 = i + 1;
               i++;
               stringbuffer.replace(i1, i3, ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("j&"));
               break;
            case '/':
               int l = i;
               int l2 = i + 1;
               i++;
               stringbuffer.replace(l, l2, sprxra.spr_u2156__u201C_/* $VF was: spr⅖“ */("^W"));
               break;
            case ';':
               int k = i;
               int k2 = i + 1;
               i++;
               stringbuffer.replace(k, k2, sprxra.spr_u2156__u201C_/* $VF was: spr⅖“ */("^C"));
               break;
            case '=':
               int j = i;
               int j2 = i + 1;
               i++;
               stringbuffer.replace(j, j2, sprxra.spr_u2156__u201C_/* $VF was: spr⅖“ */("^E"));
               break;
            case '\\':
               int k4 = i;
               int l4 = i + 1;
               i++;
               stringbuffer.replace(k4, l4, ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("jW"));
         }
      }

      return stringbuffer.toString();
   }
}
