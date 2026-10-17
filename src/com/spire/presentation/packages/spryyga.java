package com.spire.presentation.packages;

@sprrsa
public class spryyga extends sprmpca {
   private int spr_u201C_;
   private String spr_u2018_;
   private String spr_u2020_;
   private String[] spr_u2026_;
   private int spr_u203C_;
   private static final String spr_u201D_ = "An XML error has occurred";
   private static final String spr_u2031_ = "{0}";

   public int spr_u2579__u2018_/* $VF was: spr╹‘ */() {
      return this.spr_u201C_;
   }

   public spryyga(String s, sprcqq sprcqq) {
      super(s, sprcqq);
      this.spr_u2020_ = "{0}";
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = s;
      this.spr_u2026_ = astring;
   }

   public spryyga(String s) {
      super(s);
      this.spr_u2020_ = "{0}";
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = s;
      this.spr_u2026_ = astring;
   }

   public String spr_u222D__u203C__uFEFF__u2014_/* $VF was: spr∭‼﻿— */() {
      return this.spr_u2018_;
   }

   public int spr_u253D__u2019_/* $VF was: spr┽’ */() {
      return this.spr_u203C_;
   }

   @Override
   public String getMessage() {
      if (this.spr_u201C_ == 0) {
         return super.getMessage();
      }

      sprvfja sprvfja = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */();
      String s = sprhrc.spr_u2156__u201C_/* $VF was: spr⅖“ */(".<(,.?(,\u0019e;iuwdqy,%c&e!e:buwgq{");
      Object[] aobject = new Object[4];
      boolean flag = true;
      aobject[0] = super.getMessage();
      aobject[1] = this.spr_u201C_;
      aobject[2] = this.spr_u203C_;
      aobject[3] = this.spr_u2018_;
      return sprraia.spr_u252E__u21C6__uFEFF__u2014_/* $VF was: spr┮⇆﻿— */(sprvfja, s, aobject);
   }

   public spryyga(String s, sprcqq sprcqq, int i, int j) {
      this(s, sprcqq);
      this.spr_u201C_ = i;
      this.spr_u203C_ = j;
   }

   public spryyga() {
      this.spr_u2020_ = "An XML error has occurred";
      String[] astring = new String[1];
      boolean flag = true;
      this.spr_u2026_ = astring;
   }

   public spryyga(sprepa sprepa, sprcqq sprcqq, String s, String s1) {
      this(s1, sprcqq);
      if (sprepa != null) {
         this.spr_u201C_ = sprepa.spr_u2579__u2018_/* $VF was: spr╹‘ */();
         this.spr_u203C_ = sprepa.spr_u253D__u2019_/* $VF was: spr┽’ */();
      }

      this.spr_u2018_ = s;
   }

   public spryyga(sprepa sprepa, String s, String s1) {
      this(sprepa, null, s, s1);
   }
}
