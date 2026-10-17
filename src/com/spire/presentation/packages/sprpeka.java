package com.spire.presentation.packages;

public class sprpeka {
   public String spr_u203C_;
   public String spr_u201D_;
   public String spr_u2031_ = "";

   public void spr_u246B__u244A__uFEFF__u2014_/* $VF was: spr⑫⑊﻿— */(String s) {
      this.spr_u201D_ = s;
   }

   public String spr_u2242__u2449__uFEFF__u2014_/* $VF was: spr≂⑉﻿— */() {
      return this.spr_u2031_;
   }

   public String spr_u250E__u2449__uFEFF__u2014_/* $VF was: spr┎⑉﻿— */() {
      return new StringBuilder().insert(0, "{").append(this.toString()).append("}").toString();
   }

   public void spr_u2533__u2449__uFEFF__u2014_/* $VF was: spr┳⑉﻿— */(String s) {
      this.spr_u203C_ = s;
   }

   public String spr_u258A__u2449__uFEFF__u2014_/* $VF was: spr▊⑉﻿— */() {
      return this.spr_u203C_;
   }

   public sprpeka(String s) {
      this.spr_u201D_ = "";
      this.spr_u203C_ = "";
      char[] achar = new char[4];
      boolean flag = true;
      achar[0] = '{';
      achar[1] = '}';
      achar[2] = ',';
      achar[3] = '"';
      String[] astring = sprraia.spr_u215C__u21C6__uFEFF__u2014_/* $VF was: spr⅜⇆﻿— */(s, achar, (short)1);
      int j = 0;
      int i = astring.length;

      for (int k = j; k < i; k = ++j) {
         String s1 = astring[j];
         String s2 = astring[j + 2];
         if (s1.equals(sprywea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\b%'.\u001d<\u00069\u0002"))) {
            this.spr_u2031_ = s2;
         } else if (s1.equals(sprldha.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0002f\u000bl\r`*A"))) {
            this.spr_u201D_ = s2;
         } else if (s1.equals(sprywea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e<\u0002-"))) {
            this.spr_u203C_ = s2;
         }

         j += 2;
      }
   }

   @Override
   public String toString() {
      String s = sprldha.spr_u2156__u201C_/* $VF was: spr⅖“ */("'/d\rK\u0006q\u0014j\u0011nA?A~SxA)AH\u0002f\u000bl\r`*AA?A~RxA)AP6L''Y'\u00187\u001e'");
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = this.spr_u2242__u2449__uFEFF__u2014_/* $VF was: spr≂⑉﻿— */();
      aobject[1] = this.spr_u2046__u2449__uFEFF__u2014_/* $VF was: spr⁆⑉﻿— */();
      aobject[2] = this.spr_u258A__u2449__uFEFF__u2014_/* $VF was: spr▊⑉﻿— */();
      return String.format(s, aobject);
   }

   public void spr_u2513__u2449__uFEFF__u2014_/* $VF was: spr┓⑉﻿— */(String s) {
      this.spr_u2031_ = s;
   }

   public String spr_u2046__u2449__uFEFF__u2014_/* $VF was: spr⁆⑉﻿— */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 5 << 4 ^ 2 << 2 ^ 3;
      int i1 = 5 << 3 ^ 5;
      int j1 = s.length();
      char[] achar1 = new char[j1];
      boolean flag = true;
      int j;
      j1 = j = j1 - 1;
      char[] achar = achar1;
      byte b0 = 1;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }
}
