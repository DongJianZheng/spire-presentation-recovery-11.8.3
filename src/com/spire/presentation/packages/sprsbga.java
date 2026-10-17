package com.spire.presentation.packages;

public class sprsbga extends sprddga {
   private static final String spr_u2020_ = "!\"#$%&*;<=>@[]^_`{|}";
   public final String spr_u2026_;
   private static final String spr_u203C_ = " \t\r\n";
   private static final String spr_u201D_ = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789'(),-./:?";
   private static final String spr_u2031_ = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";

   @Override
   public boolean spr_u257F__u2042__uFEFF__u2014_/* $VF was: spr╿⁂﻿— */(char i) {
      return this.spr_u2026_.indexOf(i) >= 0;
   }

   @Override
   public byte spr_u2447__u2042__uFEFF__u2014_/* $VF was: spr⑇⁂﻿— */() {
      return 45;
   }

   @Override
   public byte spr_u2539__u2042__uFEFF__u2014_/* $VF was: spr┹⁂﻿— */() {
      return 43;
   }

   public sprsbga(String s, String[] astring, boolean i) {
      super(s, astring, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", false);
      if (i) {
         this.spr_u2026_ = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789'(),-./:?!\"#$%&*;<=>@[]^_`{|} \t\r\n";
      } else {
         this.spr_u2026_ = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789'(),-./:? \t\r\n";
      }
   }
}
