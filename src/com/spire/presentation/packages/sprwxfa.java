package com.spire.presentation.packages;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;

public class sprwxfa extends Charset {
   @Override
   public boolean contains(Charset charset) {
      return charset.name().equals(sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("~u\u0006gxebo")) || charset instanceof sprwxfa;
   }

   public short[] spr_u2543__u2042__uFEFF__u2014_/* $VF was: spr╃⁂﻿— */() {
      return sprfyfa.spr_u2587__uFE3B_/* $VF was: spr▇︻ */();
   }

   public String[] spr_u2528__u2042__uFEFF__u2014_/* $VF was: spr┨⁂﻿— */() {
      return sprywfa.spr_u201D_;
   }

   @Override
   public CharsetDecoder newDecoder() {
      return new sprywfa(this);
   }

   public sprwxfa() {
      String s = sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("[#N}TgM#\u001a=\u0015");
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("KX\u001f\u0018\u0010");
      astring[1] = sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("cPQ\u001a=\u0015");
      super(s, astring);
   }

   public short[] spr_u2109__u2042__uFEFF__u2014_/* $VF was: spr℉⁂﻿— */() {
      return sprywfa.spr_u2584__u2022_/* $VF was: spr▄• */();
   }

   public String[] spr_u00A9__u203B__uFEFF__u2014_/* $VF was: spr©※﻿— */() {
      return sprfyfa.spr_u203C_;
   }

   @Override
   public CharsetEncoder newEncoder() {
      return new sprfyfa(this);
   }
}
