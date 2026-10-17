package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprjmb {
   private final String spr_u2026_;
   private final String spr_u203C_;
   private final String spr_u201D_;
   private final String spr_u2031_;

   public sprjmb(String s) {
      this.spr_u203C_ = "-----BEGIN " + s + "-----";
      this.spr_u201D_ = new StringBuilder().insert(0, spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */("LqLqL\u001e$\u001b(\u0012A\u0004TlX|")).append(s).append("-----").toString();
      this.spr_u2031_ = new StringBuilder().insert(0, "-----END ").append(s).append("-----").toString();
      this.spr_u2026_ = new StringBuilder().insert(0, sprsvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0011Y\u0011Yy:xTdA\fM\u001c")).append(s).append("-----").toString();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int k1 = (3 ^ 5) << 4 ^ 2 << 1;
      int l1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprbne spr_u2022__u2030_/* $VF was: spr•‰ */(InputStream inputstream) throws IOException {
      StringBuffer stringbuffer = new StringBuffer();

      sprjmb sprjmb;
      while (true) {
         String s;
         if ((s = this.spr_u2590__u2030_/* $VF was: spr▐‰ */(inputstream)) != null && !s.startsWith(this.spr_u203C_)) {
            if (!s.startsWith(this.spr_u201D_)) {
               continue;
            }

            sprjmb = this;
            break;
         }

         sprjmb = this;
         break;
      }

      while (true) {
         String s1;
         if ((s1 = sprjmb.spr_u2590__u2030_/* $VF was: spr▐‰ */(inputstream)) == null || s1.startsWith(this.spr_u2031_)) {
            break;
         }

         if (s1.startsWith(this.spr_u2026_)) {
            break;
         }

         stringbuffer.append(s1);
         sprjmb = this;
      }

      if (stringbuffer.length() != 0) {
         sprvva sprvva;
         if (!((sprvva = new sprgle(spryqa.spr_u250A__u201D_/* $VF was: spr┊” */(stringbuffer.toString())).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) instanceof sprbne)) {
            throw new IOException(spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f=\r:\u000e.\f9\u0005|1\u0019,|\u0005=\u0015=A9\u000f?\u000e)\u000f(\u0004.\u00048"));
         } else {
            return (sprbne)sprvva;
         }
      } else {
         return null;
      }
   }
   private String spr_u2590__u2030_(java.io.InputStream inputstream) throws java.io.IOException {
      StringBuffer stringbuffer = new StringBuffer();
      int value;
      do {
         while ((value = inputstream.read()) != 13 && value != 10 && value >= 0) {
            stringbuffer.append((char)value);
         }
      } while (value >= 0 && stringbuffer.length() == 0);

      if (value < 0) {
         return stringbuffer.length() == 0 ? null : stringbuffer.toString();
      }

      if (value == 13) {
         inputstream.mark(1);
         if ((value = inputstream.read()) == 10) {
            inputstream.mark(1);
         }
         if (value > 0) {
            inputstream.reset();
         }
      }

      return stringbuffer.toString();
   }

}
