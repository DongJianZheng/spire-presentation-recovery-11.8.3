package com.spire.presentation.packages;

public class sprysr extends sprfsn {
   private int spr_u2026_;
   private String spr_u203C_;
   private byte[] spr_u201D_;
   private sprczo spr_u2031_;

   public sprysr(String s, byte[] abyte, sprcsr sprcsr) {
      super(sprcsr);
      this.spr_u203C_ = s;
      this.spr_u201D_ = abyte;
      this.spr_u2026_ = sprsto.spr_u253A__u251B_/* $VF was: spr┺┛ */(abyte);
      this.spr_u2031_ = sprsto.spr_u215A__u251B_/* $VF was: spr⅚┛ */(abyte);
   }

   public void spr_u2476__u2508_/* $VF was: spr⑶┈ */() {
      String s;
      sprysr sprysr;
      if (!this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u2154__u2507_/* $VF was: spr⅔┇ */()) {
         String s3 = sprujha.spr_u2156__u201C_/* $VF was: spr⅖“ */("mak\u007fm`k");
         Object[] aobject1 = new Object[2];
         boolean flag1 = true;
         aobject1[0] = this.spr_u203C_;
         aobject1[1] = spraep.spr_u257A__u2521_/* $VF was: spr╺┡ */(this.spr_u2026_);
         String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject1);
         sprcjn sprcjn = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */();
         sprysr = this;
         s = sprcjn.spr_u322C__u20DD__u2509_/* $VF was: spr㈬⃝┉ */(s1, this.spr_u201D_, false);
      } else {
         String s2 = sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */(")b9bwx}~va,p(5y/620");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = spraep.spr_u2518__u2521_/* $VF was: spr┘┡ */(this.spr_u2026_);
         aobject[1] = sprpkja.spr_u251D__u2021_/* $VF was: spr┝‡ */(this.spr_u201D_);
         s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject);
         sprysr = this;
      }

      sprysr.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u2541__u00A9_/* $VF was: spr╁© */("image");
      this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u253B__u00A9_/* $VF was: spr┻© */("id", this.spr_u203C_);
      this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u253B__u00A9_/* $VF was: spr┻© */("xlink:href", s);
      this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u253B__u00A9_/* $VF was: spr┻© */("width", sprebp.spr_u2501__u2529_/* $VF was: spr━┩ */(this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()));
      this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u253B__u00A9_/* $VF was: spr┻© */("height", sprebp.spr_u2501__u2529_/* $VF was: spr━┩ */(this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
      this.spr_u258E__u2507_/* $VF was: spr▎┇ */().spr_u2109__u00AC_/* $VF was: spr℉¬ */();
   }

   public String spr_u251B__u2507_/* $VF was: spr┛┇ */() {
      return this.spr_u203C_;
   }
}
