package com.spire.presentation.packages;

import com.spire.presentation.pdf.security.PdfSecurity;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.List;

public abstract class sprddga extends Charset {
   public final boolean spr_u203C_;
   public sprgbga spr_u201D_;
   private static final List spr_u2031_;

   public sprddga(String s, String[] astring, String s1, boolean i) {
      super(s, astring);
      this.spr_u201D_ = new sprgbga(s1);
      this.spr_u203C_ = (boolean)i;
   }

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("Pt(fVdLn");
      astring[1] = "ISO-8859-1";
      astring[2] = "UTF-8";
      astring[3] = PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("2#!ZVA");
      astring[4] = sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("PsC\n4\u0011Ib");
      astring[5] = PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("2#!ZVA%2");
      spr_u2031_ = Arrays.asList(astring);
   }

   public abstract byte spr_u2447__u2042__uFEFF__u2014_/* $VF was: spr⑇⁂﻿— */();

   @Override
   public boolean contains(Charset charset) {
      return spr_u2031_.contains(charset.name());
   }

   public abstract boolean spr_u257F__u2042__uFEFF__u2014_/* $VF was: spr╿⁂﻿— */(char c0);

   @Override
   public CharsetEncoder newEncoder() {
      return new sprrdga(this, this.spr_u201D_, this.spr_u203C_);
   }

   @Override
   public CharsetDecoder newDecoder() {
      return new sprkxfa(this, this.spr_u201D_, this.spr_u203C_);
   }

   public abstract byte spr_u2539__u2042__uFEFF__u2014_/* $VF was: spr┹⁂﻿— */();
}
