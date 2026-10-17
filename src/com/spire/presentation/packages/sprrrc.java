package com.spire.presentation.packages;

public class sprrrc implements sprqc {
   @Override
   public String spr_u25CF__uFEFF__u2014_/* $VF was: spr●﻿— */(String s) {
      StringBuffer stringbuffer = new StringBuffer(s);

      byte b0;
      for (byte b1 = b0 = 0; b1 < stringbuffer.length(); b1 = b0) {
         switch (stringbuffer.charAt(b0)) {
            case '"':

               stringbuffer.replace(b0, b0 + 1, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u001fG\b"));
               break;
            case '#':
               stringbuffer.replace(b0, b0 + 1, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u001fG\t"));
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
               stringbuffer.replace(b0, b0 + 1, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u001fG\u000b"));
               break;
            case '&':
               stringbuffer.replace(b0, b0 + 1, sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("*9?\""));
               break;
            case '\'':
               stringbuffer.replace(b0, b0 + 1, sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("*9?#"));
               break;
            case '(':
               stringbuffer.replace(b0, b0 + 1, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u001f@\f"));
               break;
            case ')':
               stringbuffer.replace(b0, b0 + 1, sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("*98+"));
               break;
            case '+':
               stringbuffer.replace(b0, b0 + 1, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u001f@\u000f"));
               break;
            case '-':
               stringbuffer.replace(b0, b0 + 1, sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("*98/"));
               break;
            case ';':
               stringbuffer.replace(b0, b0 + 1, sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("*99#"));
               break;
            case '<':
               stringbuffer.replace(b0, b0 + 1, sprhdca.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u001fB\f"));
               break;
            case '>':
               stringbuffer.replace(b0, b0 + 1, sprcgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("*9:("));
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
