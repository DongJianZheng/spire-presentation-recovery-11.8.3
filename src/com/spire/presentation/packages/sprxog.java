package com.spire.presentation.packages;

public class sprxog implements sprtl {
   @Override
   public String spr_u25CF__uFEFF__u2014_/* $VF was: spr●﻿— */(String s) {
      StringBuffer stringbuffer = new StringBuffer(s);

      byte b0;
      for (byte b1 = b0 = 0; b1 < stringbuffer.length(); b1 = b0) {
         switch (stringbuffer.charAt(b0)) {
            case '"':

               stringbuffer.replace(b0, b0 + 1, sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("yMlZ"));
               break;
            case '#':
               stringbuffer.replace(b0, b0 + 1, sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("yMl["));
               break;
            case '$':
            case '*':
            case ',':
            case '.':
            case '/':
            case '0':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9':
            case ':':
            case '=':
            default:
               b0 -= 3;
               break;
            case '%':
               stringbuffer.replace(b0, b0 + 1, sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("yMlY"));
               break;
            case '&':
               stringbuffer.replace(b0, b0 + 1, sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010F\u0005]"));
               break;
            case '\'':
               stringbuffer.replace(b0, b0 + 1, sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010F\u0005\\"));
               break;
            case '(':
               stringbuffer.replace(b0, b0 + 1, sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("yMk^"));
               break;
            case ')':
               stringbuffer.replace(b0, b0 + 1, sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010F\u0002T"));
               break;
            case '+':
               stringbuffer.replace(b0, b0 + 1, sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("yMk]"));
               break;
            case '-':
               stringbuffer.replace(b0, b0 + 1, sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010F\u0002P"));
               break;
            case ';':
               stringbuffer.replace(b0, b0 + 1, sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010F\u0003\\"));
               break;
            case '<':
               stringbuffer.replace(b0, b0 + 1, sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("yMi^"));
               break;
            case '>':
               stringbuffer.replace(b0, b0 + 1, sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010F\u0000W"));
         }

         b0 += 4;
      }

      return stringbuffer.toString();
   }

   @Override
   public String spr_u322B__u20E1_/* $VF was: spr㈫⃡ */(String s) {
      return this.spr_u25CF__uFEFF__u2014_/* $VF was: spr●﻿— */(s);
   }
}
