package com.spire.presentation.packages;

public class sprreha extends IllegalArgumentException {
   private final String spr_u2026_;
   private final int spr_u203C_;
   private final String spr_u201D_;
   private static final long spr_u2031_ = -3864639126226059218L;

   public String spr_u203C__u250C_/* $VF was: spr‼┌ */() {
      return this.spr_u2026_;
   }

   @Override
   public String getMessage() {
      StringBuffer stringbuffer;
      (stringbuffer = new StringBuffer()).append(this.spr_u201D_);
      if (this.spr_u203C_ >= 0) {
         stringbuffer.append(spruna.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u0001c\u000etOo\u0001b\n~O"));
         stringbuffer.append(this.spr_u203C_);
      }

      stringbuffer.append("\r\n");
      stringbuffer.append(this.spr_u2026_);
      if (this.spr_u203C_ >= 0) {
         stringbuffer.append("\r\n");
         int i = 0;

         for (int j = i; j < this.spr_u203C_; j = i) {
            i++;
            stringbuffer.append(' ');
         }

         stringbuffer.append('^');
      }

      return stringbuffer.toString();
   }

   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u203C_;
   }

   public sprreha(String s, String s1, int i) {
      this.spr_u201D_ = s;
      this.spr_u2026_ = s1;
      this.spr_u203C_ = i;
   }

   public String spr_u2517__u00A9_/* $VF was: spr┗© */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 4 << 1;
      int k1 = 5 << 4 ^ 2 << 2 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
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
}
