package com.spire.presentation.packages;

public class sprvyea extends sprhrea {
   private int spr_u201C_;
   private byte spr_u2018_;
   private byte spr_u2020_;
   private long spr_u2026_;
   private byte spr_u203C_;
   private byte spr_u201D_;
   private long spr_u2031_;

   public long spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u257B__u00A9__uFEFF__u2014_/* $VF was: spr╻©﻿— */(int i) {
      this.spr_u201C_ = i;
   }

   public void spr_u2502__u00B6__uFEFF__u2014_/* $VF was: spr│¶﻿— */(byte i) {
      this.spr_u203C_ = (byte)i;
   }

   public long spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2026_;
   }

   public sprvyea() {
   }

   public sprvyea(spruyea spruyea) {
      this.spr_u2018_ = spruyea.spr_u233C__u00AE__uFEFF__u2014_/* $VF was: spr⌼®﻿— */();
      this.spr_u201C_ = spruyea.spr_u2021__u25A4_/* $VF was: spr‡▤ */();
      this.spr_u203C_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u2031_ = spruyea.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      this.spr_u2026_ = spruyea.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      this.spr_u201D_ = spruyea.spr_u222B__u00B6__uFEFF__u2014_/* $VF was: spr∫¶﻿— */();
   }

   public byte spr_u250E__u00B6__uFEFF__u2014_/* $VF was: spr┎¶﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_u2103__u2511_/* $VF was: spr℃┑ */(long i) {
      this.spr_u2026_ = i;
   }

   public void spr_u322D__u20DF__u250E_/* $VF was: spr㈭⃟┎ */(long i) {
      this.spr_u2031_ = i;
   }

   public byte spr_u250B__u2502_/* $VF was: spr┋│ */() {
      return this.spr_u203C_;
   }

   public byte spr_u2514__u00A7__uFEFF__u2014_/* $VF was: spr└§﻿— */() {
      return this.spr_u2020_;
   }

   public byte spr_u233C__u00AE__uFEFF__u2014_/* $VF was: spr⌼®﻿— */() {
      return this.spr_u2018_;
   }

   public void spr_u2159__u00A7__uFEFF__u2014_/* $VF was: spr⅙§﻿— */(byte i) {
      this.spr_u201D_ = (byte)i;
   }

   public int spr_u2021__u25A4_/* $VF was: spr‡▤ */() {
      return this.spr_u201C_;
   }

   public void spr_u2339__u00AE__uFEFF__u2014_/* $VF was: spr⌹®﻿— */(byte i) {
      this.spr_u2018_ = (byte)i;
   }

   public void spr_u250C__u00B6__uFEFF__u2014_/* $VF was: spr┌¶﻿— */(byte i) {
      this.spr_u2020_ = (byte)i;
   }

   @Override
   public byte[] spr_u2543__u00A7__uFEFF__u2014_/* $VF was: spr╃§﻿— */() {
      byte[] abyte1 = new byte[17];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprwofa.spr_u21C7__u2021__uFEFF__u2014_/* $VF was: spr⇇‡﻿— */(1229472850L, abyte, 0);
      sprwofa.spr_u21C7__u2021__uFEFF__u2014_/* $VF was: spr⇇‡﻿— */(this.spr_u2026_, abyte, 4);
      sprwofa.spr_u21C7__u2021__uFEFF__u2014_/* $VF was: spr⇇‡﻿— */(this.spr_u2031_, abyte, 8);
      abyte[12] = this.spr_u2018_;
      abyte[13] = (byte)this.spr_u201C_;
      abyte[14] = this.spr_u203C_;
      abyte[15] = this.spr_u2020_;
      abyte[16] = this.spr_u201D_;
      return abyte;
   }
}
