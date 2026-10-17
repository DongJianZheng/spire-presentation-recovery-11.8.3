package com.spire.presentation.packages;

public final class sprssha extends sprvzha {
   public static final String spr_u2020_ = "1.2.840.113549.1.9.4";
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   public static final String spr_u2031_ = "Message Digest";

   public sprssha(byte[] abyte, boolean i) {
      if (abyte == null) {
         throw new sprkyja(spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("A__IM]I~E]IIX"));
      }

      if (i) {
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.2.840.113549.1.9.4", "Message Digest"));
         this.spr_u2535__u2584_/* $VF was: spr┵▄ */(abyte);
         this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte);
      } else {
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.2.840.113549.1.9.4", "Message Digest"));
         this.spr_u203C_ = (byte[])this.spr_u203C_.clone();
         this.spr_u2535__u2584_/* $VF was: spr┵▄ */(this.spr_u25D0__u2510_/* $VF was: spr◐┐ */());
      }
   }

   public void spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      if (abyte != null && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[0], 6) == 4) {
         sprosda sprosda = new sprosda(abyte);
         this.spr_u203C_ = sprosda.spr_u2540_/* $VF was: spr╀ */();
         this.spr_u2026_ = null;
      } else {
         throw new sprlcia(sprbfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("GAr\\aMg]\"Xl\u0019MzV|VjVkKwE\u0017"));
      }
   }

   public byte[] spr_u25D0__u2510_/* $VF was: spr◐┐ */() {
      return new sprosda((byte)4, this.spr_u203C_).spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   @Override
   public void spr_u2516__u222C__uFEFF__u2014_/* $VF was: spr┖∬﻿— */(sprxaia sprxaia) {
      super.spr_u2516__u222C__uFEFF__u2014_/* $VF was: spr┖∬﻿— */(sprxaia);
      this.spr_u2026_ = sprxaia.spr_u2556__u00A9_/* $VF was: spr╖© */();
   }

   public sprssha() {
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.2.840.113549.1.9.4", "Message Digest"));
      this.spr_u2026_ = null;
   }

   public byte[] spr_u2103__u222D__uFEFF__u2014_/* $VF was: spr℃∭﻿— */() {
      if (this.spr_u2026_ != null) {
         this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(this.spr_u2026_);
      }

      return this.spr_u203C_;
   }
}
