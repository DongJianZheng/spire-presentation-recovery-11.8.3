package com.spire.presentation.packages;

public class sprafja {
   private String spr_u2020_;
   private String[] spr_u2026_;
   private String spr_u203C_;
   private boolean spr_u201D_;
   private sprhja spr_u2031_;

   public void spr_u2242__u2326__uFEFF__u2014_/* $VF was: spr≂⌦﻿— */(String[] astring) {
      this.spr_u2026_ = astring;
   }

   public String[] spr_u2534__u2326__uFEFF__u2014_/* $VF was: spr┴⌦﻿— */() {
      return this.spr_u2026_;
   }

   public sprafja(String s, boolean i) {
      this(s, (boolean)i, null);
   }

   public String spr_u2546__u2022_/* $VF was: spr╆• */() {
      return this.spr_u203C_;
   }

   public sprhja spr_u25A9__u222D__uFEFF__u2014_/* $VF was: spr▩∭﻿— */() {
      return this.spr_u2031_;
   }

   public sprafja(String s, boolean i, String s1) {
      this.spr_u203C_ = s;
      this.spr_u201D_ = (boolean)i;
      this.spr_u2020_ = s1;
   }

   public boolean spr_u2019__u2326__uFEFF__u2014_/* $VF was: spr’⌦﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_u2546__u2326__uFEFF__u2014_/* $VF was: spr╆⌦﻿— */(boolean i) {
      throw spr_u251E__u224C__uFEFF__u2014_/* $VF was: spr┞≌﻿— */();
   }

   public boolean spr_u257E__u2326__uFEFF__u2014_/* $VF was: spr╾⌦﻿— */() {
      throw spr_u251E__u224C__uFEFF__u2014_/* $VF was: spr┞≌﻿— */();
   }

   public sprafja(String s) {
      this(s, true);
   }

   public static sprcqq spr_u251E__u224C__uFEFF__u2014_/* $VF was: spr┞≌﻿— */() {
      return new sprrdia();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = 4 << 3 ^ 2;
      int i2 = (3 ^ 5) << 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u233E__u232B__uFEFF__u2014_/* $VF was: spr⌾⌫﻿— */(sprhja sprhja) {
      this.spr_u2031_ = sprhja;
   }

   public String spr_u2556__u2326__uFEFF__u2014_/* $VF was: spr╖⌦﻿— */() {
      return this.spr_u2020_;
   }
}
