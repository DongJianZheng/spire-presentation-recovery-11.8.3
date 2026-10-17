package com.spire.presentation.packages;

@sprrsa
public class sprgiga extends sprmpca {
   private String spr_u2020_;
   private int spr_u2026_;
   private String spr_u203C_;
   private int spr_u201D_;

   @Override
   public String getMessage() {
      if (this.spr_u203C_ != null) {
         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = super.getMessage();
         astring[1] = this.spr_u203C_;
         return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
      } else {
         return super.getMessage();
      }
   }

   public int spr_u253D__u2019_/* $VF was: spr┽’ */() {
      return this.spr_u201D_;
   }

   public sprgiga(String s) {
      this(s, (sprcqq)null);
   }

   public sprgiga(String s, sprcqq sprcqq) {
      this("{0}", s, sprcqq, 0, 0, (String)null);
   }

   public void spr_u2524__u203C__uFEFF__u2014_/* $VF was: spr┤‼﻿— */(String s) {
      this.spr_u203C_ = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(this.spr_u203C_, s);
   }

   public static String spr_u252A__u203B__uFEFF__u2014_/* $VF was: spr┪※﻿— */(String s, String s1, int i, int j, String s2) {
      sprvfja sprvfja = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */();
      Object[] aobject = new Object[4];
      boolean flag = true;
      aobject[0] = s1;
      aobject[1] = s2;
      aobject[2] = sprmija.spr_u2525__u21C7__uFEFF__u2014_/* $VF was: spr┥⇇﻿— */(i, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      aobject[3] = sprmija.spr_u2525__u21C7__uFEFF__u2014_/* $VF was: spr┥⇇﻿— */(j, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      return sprraia.spr_u252E__u21C6__uFEFF__u2014_/* $VF was: spr┮⇆﻿— */(sprvfja, s, aobject);
   }

   public sprgiga(String s, String s1, sprcqq sprcqq, int i, int j, String s2) {
      super(spr_u252A__u203B__uFEFF__u2014_/* $VF was: spr┪※﻿— */(s, s1, i, j, s2), sprcqq);
      this.spr_u2026_ = i;
      this.spr_u201D_ = j;
      this.spr_u2020_ = s2;
   }

   public sprgiga(String s, sprcqq sprcqq, sprzzga sprzzga) {
      super(spr_u2440__u203C__uFEFF__u2014_/* $VF was: spr⑀‼﻿— */(s, sprzzga), sprcqq);
      sprepa sprepa = sprzzga instanceof sprepa ? (sprepa)sprzzga : null;
      this.spr_u2026_ = sprepa != null ? sprepa.spr_u2579__u2018_/* $VF was: spr╹‘ */() : 0;
      this.spr_u201D_ = sprepa != null ? sprepa.spr_u253D__u2019_/* $VF was: spr┽’ */() : 0;
      this.spr_u2020_ = sprzzga != null ? sprzzga.spr_u222E__u253B_/* $VF was: spr∮┻ */() : sprraia.spr_u201D_;
   }

   public sprgiga() {
      this(sprraia.spr_u201D_, (sprcqq)null);
   }

   public String spr_u222D__u203C__uFEFF__u2014_/* $VF was: spr∭‼﻿— */() {
      return this.spr_u2020_;
   }

   public static String spr_u2440__u203C__uFEFF__u2014_/* $VF was: spr⑀‼﻿— */(String s, sprzzga sprzzga) {
      sprepa sprepa = sprzzga instanceof sprepa ? (sprepa)sprzzga : null;
      int i = sprepa != null ? sprepa.spr_u2579__u2018_/* $VF was: spr╹‘ */() : 0;
      int j = sprepa != null ? sprepa.spr_u253D__u2019_/* $VF was: spr┽’ */() : 0;
      String s1 = sprzzga != null ? sprzzga.spr_u222E__u253B_/* $VF was: spr∮┻ */() : sprraia.spr_u201D_;
      return i != 0
         ? spr_u252A__u203B__uFEFF__u2014_/* $VF was: spr┪※﻿— */(spreip.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0011i\u0001uU4Z%\\<Z&\\8Z'\\=\u000f"), s, i, j, s1)
         : spr_u252A__u203B__uFEFF__u2014_/* $VF was: spr┪※﻿— */(sprjvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u0019N\u0007"), s, i, j, s1);
   }

   public int spr_u2579__u2018_/* $VF was: spr╹‘ */() {
      return this.spr_u2026_;
   }
}
