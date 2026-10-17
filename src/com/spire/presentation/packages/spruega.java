package com.spire.presentation.packages;

public class spruega extends sprddga {
   private static final String spr_u2031_ = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+,";

   @Override
   public boolean spr_u257F__u2042__uFEFF__u2014_/* $VF was: spr╿⁂﻿— */(char i) {
      return i == this.spr_u2539__u2042__uFEFF__u2014_/* $VF was: spr┹⁂﻿— */() ? false : i >= 32 && i <= 126;
   }

   @Override
   public byte spr_u2447__u2042__uFEFF__u2014_/* $VF was: spr⑇⁂﻿— */() {
      return 45;
   }

   public spruega(String s, String[] astring) {
      super(s, astring, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+,", true);
   }

   @Override
   public byte spr_u2539__u2042__uFEFF__u2014_/* $VF was: spr┹⁂﻿— */() {
      return 38;
   }
}
