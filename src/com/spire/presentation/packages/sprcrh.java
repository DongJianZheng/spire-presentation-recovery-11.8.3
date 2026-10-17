package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprcrh {
   private final String spr_u2026_;
   private final String spr_u203C_;
   private final String spr_u201D_;
   private final String spr_u2031_;

   public sprcrh(String s) {
      this.spr_u2026_ = "-----BEGIN " + s + "-----";
      this.spr_u2031_ = new StringBuilder().insert(0, sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u001eA\u001eAq)t%}LkY\u0003U\u0013")).append(s).append("-----").toString();
      this.spr_u203C_ = new StringBuilder().insert(0, "-----END ").append(s).append("-----").toString();
      this.spr_u201D_ = new StringBuilder().insert(0, sprdbfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\"y\"yJ\u001aKtWa?m/")).append(s).append("-----").toString();
   }

   public sprszm spr_u2022__u2030_/* $VF was: spr•‰ */(InputStream inputstream) throws IOException {
      StringBuffer stringbuffer = new StringBuffer();

      sprcrh sprcrh;
      while (true) {
         String s;
         if ((s = this.spr_u2590__u2030_/* $VF was: spr▐‰ */(inputstream)) != null && !s.startsWith(this.spr_u2026_)) {
            if (!s.startsWith(this.spr_u2031_)) {
               continue;
            }

            sprcrh = this;
            break;
         }

         sprcrh = this;
         break;
      }

      while (true) {
         String s1;
         if ((s1 = sprcrh.spr_u2590__u2030_/* $VF was: spr▐‰ */(inputstream)) == null || s1.startsWith(this.spr_u203C_)) {
            break;
         }

         if (s1.startsWith(this.spr_u201D_)) {
            break;
         }

         stringbuffer.append(s1);
         sprcrh = this;
      }

      if (stringbuffer.length() != 0) {
         sprxgf sprxgf;
         if (!((sprxgf = new sprrzm(sprtue.spr_u250A__u201D_/* $VF was: spr┊” */(stringbuffer.toString())).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) instanceof sprszm)) {
            throw new IOException(sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001R\u0000U\u0003A\u0001V\b\u0013<v!\u0013\bR\u0018RLV\u0002P\u0003F\u0002G\tA\tW"));
         } else {
            return (sprszm)sprxgf;
         }
      } else {
         return null;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 1;
      int k1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int l1 = 4 << 4 ^ (2 ^ 5) << 1;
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
