package com.spire.presentation.packages;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;

public class sprqzfa extends Charset {
   public String[] spr_u2528__u2042__uFEFF__u2014_/* $VF was: spr┨⁂﻿— */() {
      return sprqgga.spr_u00B6_;
   }

   public short[] spr_u2543__u2042__uFEFF__u2014_/* $VF was: spr╃⁂﻿— */() {
      return sprkcga.spr_u2587__uFE3B_/* $VF was: spr▇︻ */();
   }

   public sprqzfa() {
      String s = sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0006\u0017~\u001f\u0001");
      String[] astring = new String[9];
      boolean flag = true;
      astring[0] = sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u007fjUbx");
      astring[1] = sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("8'0aedb");
      astring[2] = sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("o|ibx");
      astring[3] = sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("? \u000b0\u000bfbce~ejld");
      astring[4] = sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("byj??:8'831=");
      astring[5] = sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("? 7fbce\fejld");
      astring[6] = sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("byjU<<9;");
      astring[7] = sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("0'\u0016\u0001\u0010\u001f\u0001");
      astring[8] = sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("<<9;");
      super(s, astring);
   }

   @Override
   public boolean contains(Charset charset) {
      return charset instanceof sprqzfa || charset.name().equals(sprrhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u0000y\u0012\u0007\u0010\u001d\u001a"));
   }

   public String spr_u2500__u203B__uFEFF__u2014_/* $VF was: spr─※﻿— */() {
      return sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("L_JUBX");
   }

   @Override
   public CharsetEncoder newEncoder() {
      return new sprkcga(this);
   }

   public String[] spr_u00A9__u203B__uFEFF__u2014_/* $VF was: spr©※﻿— */() {
      return sprkcga.spr_u2018_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 4;
      int k1 = 4 << 4 ^ 1 << 1;
      int l1 = 5 << 4 ^ 3 << 2 ^ 3;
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

   @Override
   public CharsetDecoder newDecoder() {
      return new sprqgga(this);
   }

   public short[] spr_u2109__u2042__uFEFF__u2014_/* $VF was: spr℉⁂﻿— */() {
      return sprqgga.spr_u2584__u2022_/* $VF was: spr▄• */();
   }
}
