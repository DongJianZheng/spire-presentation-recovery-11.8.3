package com.spire.presentation.packages;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;

public class sprvcga extends Charset {
   @Override
   public java.nio.charset.CharsetEncoder newEncoder() {
      com.spire.presentation.packages.sprsgga recoveredValue1 = new com.spire.presentation.packages.sprsgga((java.nio.charset.Charset)(this), (com.spire.presentation.packages.sprnbga)(null));
      return (java.nio.charset.CharsetEncoder)(recoveredValue1);
   }

   @Override
   public boolean contains(Charset charset) {
      return charset instanceof sprjdga || charset instanceof sprvcga;
   }

   public sprvcga() {
      String[] astring = new String[14];
      boolean flag = true;
      astring[0] = sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014|\u0012\"\u0014}P>M?");
      astring[1] = sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fg\nk}\fp\rh\u0005");
      astring[2] = sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011n\tf\u0013>");
      astring[3] = sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0005");
      astring[4] = sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4M07L6");
      astring[5] = sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("W5\ft\r");
      astring[6] = sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u000eF.@1n\tf\u0013>");
      astring[7] = sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ft\r");
      astring[8] = sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F?BP7L6");
      astring[9] = sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0016{}\fp\r\u001a\u0005");
      astring[10] = sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F.@\"7E:D\"L5L6E8");
      astring[11] = sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fg\nk}\fp\r\u001a\u0005");
      astring[12] = sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("E7H6\">");
      astring[13] = sprhfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0016{}\fp\rh\u0005");
      super("ISO-8859-1", astring);
   }

   @Override
   public CharsetDecoder newDecoder() {
      return new sprpwfa(this, null);
   }

   public String spr_u2500__u203B__uFEFF__u2014_/* $VF was: spr─※﻿— */() {
      return sprtcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F.@E7H6\">");
   }
}
