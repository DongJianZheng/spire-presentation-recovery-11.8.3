package com.spire.presentation.packages;

public class spruzc implements sprqc {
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
               stringbuffer.replace(i2, i4, spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("e="));
               break;
            case '\r':
               int l1 = i;
               int l3 = i + 1;
               i++;
               stringbuffer.replace(l1, l3, sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("CI"));
               break;
            case '"':
               int k1 = i;
               int k3 = i + 1;
               i++;
               stringbuffer.replace(k1, k3, sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0019"));
               break;
            case '\'':
               int j1 = i;
               int j3 = i + 1;
               i++;
               stringbuffer.replace(j1, j3, spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("et"));
               break;
            case '-':
               int i1 = i;
               int i3 = i + 1;
               i++;
               stringbuffer.replace(i1, i3, sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0016"));
               break;
            case '/':
               int l = i;
               int l2 = i + 1;
               i++;
               stringbuffer.replace(l, l2, spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("e|"));
               break;
            case ';':
               int k = i;
               int k2 = i + 1;
               i++;
               stringbuffer.replace(k, k2, spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("eh"));
               break;
            case '=':
               int j = i;
               int j2 = i + 1;
               i++;
               stringbuffer.replace(j, j2, spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("en"));
               break;
            case '\\':
               int k4 = i;
               int l4 = i + 1;
               i++;
               stringbuffer.replace(k4, l4, sprgeh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cg"));
         }
      }

      return stringbuffer.toString();
   }

   @Override
   public String spr_u322B__u20E1_/* $VF was: spr㈫⃡ */(String s) {
      return this.spr_u25CF__uFEFF__u2014_/* $VF was: spr●﻿— */(s);
   }
}
