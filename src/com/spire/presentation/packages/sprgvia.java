package com.spire.presentation.packages;

public class sprgvia {
   private int spr_u2020_;
   private sprspga spr_u2026_;
   private int spr_u203C_;
   private String spr_u201D_;
   private String spr_u2031_;

   public String spr_u258A__u2327__uFEFF__u2014_/* $VF was: spr▊⌧﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      sprgvia sprgvia;
      return (sprgvia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprgvia.class)) != null && this.spr_u2020_ == sprgvia.spr_u2020_;
   }

   public sprspga spr_u2580__u2327__uFEFF__u2014_/* $VF was: spr▀⌧﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public int hashCode() {
      return this.spr_u2020_;
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u203C_;
   }

   public String spr_u244A__u2327__uFEFF__u2014_/* $VF was: spr⑊⌧﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public String toString() {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = this.spr_u2031_;
      astring[1] = sprudda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fg\u000f");
      astring[2] = this.spr_u201D_;
      astring[3] = sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e9\u000eoKm\u0013");
      astring[4] = sprmija.spr_u2243_/* $VF was: spr≃ */(this.spr_u203C_);
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   public sprgvia(sprspga sprspga, String s) {
      this.spr_u2026_ = sprspga;
      this.spr_u201D_ = s;
      this.spr_u2031_ = sprspga.spr_u203B__u2512_/* $VF was: spr※┒ */();
      this.spr_u2031_ = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(this.spr_u2031_, 0, sprraia.spr_u2533__u21C6__uFEFF__u2014_/* $VF was: spr┳⇆﻿— */(this.spr_u2031_, '/'));
      this.spr_u203C_ = sprspga.spr_u25A5__u2022__uFEFF__u2014_/* $VF was: spr▥•﻿— */().length();
      this.spr_u2020_ = sprspga.hashCode() + s.hashCode();
   }
}
