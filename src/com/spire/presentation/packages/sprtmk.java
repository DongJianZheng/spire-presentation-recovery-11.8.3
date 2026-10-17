package com.spire.presentation.packages;

public class sprtmk implements sprnu {
   @Override
   public String spr_u322B__u20E1_/* $VF was: spr㈫⃡ */(String s) {
      return this.spr_u25CF__uFEFF__u2014_/* $VF was: spr●﻿— */(s);
   }

   @Override
   public String spr_u25CF__uFEFF__u2014_/* $VF was: spr●﻿— */(String s) {
      StringBuffer stringbuffer = new StringBuffer(s);

      byte b0;
      for (byte b1 = b0 = 0; b1 < stringbuffer.length(); b1 = b0) {
         switch (stringbuffer.charAt(b0)) {
            case '"':

               stringbuffer.replace(b0, b0 + 1, sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014z\u0001m"));
               break;
            case '#':
               stringbuffer.replace(b0, b0 + 1, sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014z\u0001l"));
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
               stringbuffer.replace(b0, b0 + 1, sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014z\u0001n"));
               break;
            case '&':
               stringbuffer.replace(b0, b0 + 1, sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\n\u0000\u0011"));
               break;
            case '\'':
               stringbuffer.replace(b0, b0 + 1, sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\n\u0000\u0010"));
               break;
            case '(':
               stringbuffer.replace(b0, b0 + 1, sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014z\u0006i"));
               break;
            case ')':
               stringbuffer.replace(b0, b0 + 1, sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\n\u0007\u0018"));
               break;
            case '+':
               stringbuffer.replace(b0, b0 + 1, sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014z\u0006j"));
               break;
            case '-':
               stringbuffer.replace(b0, b0 + 1, sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\n\u0007\u001c"));
               break;
            case ';':
               stringbuffer.replace(b0, b0 + 1, sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\n\u0006\u0010"));
               break;
            case '<':
               stringbuffer.replace(b0, b0 + 1, sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014z\u0004i"));
               break;
            case '>':
               stringbuffer.replace(b0, b0 + 1, sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\n\u0005\u001b"));
         }

         b0 += 4;
      }

      return stringbuffer.toString();
   }
}
