package com.spire.presentation.packages;

public class sprqkga extends sprkkga {
   private String spr_u2019_;
   private spriiga spr_u00B6_;
   private String spr_u201C_;
   private boolean spr_u2018_;
   private String spr_u2020_;
   private spriiga spr_u2026_;
   private sprjkga spr_u203C_;
   private spralq spr_u201D_;
   private sprdtga[] spr_u2031_;

   @Override
   public void spr_u250D__u203C__uFEFF__u2014_/* $VF was: spr┍‼﻿— */(sprrkha sprrkha) {
      if (sprrkha.spr_u2529__u203C__uFEFF__u2014_/* $VF was: spr┩‼﻿— */() != null) {
         sprrkha.spr_u2529__u203C__uFEFF__u2014_/* $VF was: spr┩‼﻿— */().spr_u2539__u203B__uFEFF__u2014_/* $VF was: spr┹※﻿— */(sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */());
      }

      String[] astring = new String[3];
      boolean flag2 = true;
      astring[0] = "name";
      astring[1] = sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("|s\u007fwabsqw");
      astring[2] = sprgjd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0000I^M\u0007X\u0001E\u0011Y\u0007I^_\u0016X\u0000");
      sprrkha.spr_u2155__u21A0__uFEFF__u2014_/* $VF was: spr⅕↠﻿— */("element", astring);
      this.spr_u2026_ = sprrkha.spr_u2532__u21AE__uFEFF__u2014_/* $VF was: spr┲↮﻿— */("name");
      this.spr_u00B6_ = sprrkha.spr_u2532__u21AE__uFEFF__u2014_/* $VF was: spr┲↮﻿— */(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("|s\u007fwabsqw"));
      this.spr_u201D_ = sprrkha.spr_u233C__u21AE__uFEFF__u2014_/* $VF was: spr⌼↮﻿— */();
      spriiga[] aspriiga2 = new spriiga[1];
      boolean flag = true;
      aspriiga2[0] = this.spr_u2026_;
      spriiga[] aspriiga = aspriiga2;
      this.spr_u2020_ = spriiga.spr_u222E__u203C__uFEFF__u2014_/* $VF was: spr∮‼﻿— */(aspriiga);
      this.spr_u2026_ = aspriiga2[0];
      if (this.spr_u2020_ != null) {
         int i;
         if ((i = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(this.spr_u2020_, ':')) == 0) {
            throw new sprilga(
               sprgjd.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u001dZ\u0012@\u001aHSB\u0012A\u0016\f\u0012X\u0007^\u001aN\u0006X\u0016"),
               null,
               sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */()
            );
         }

         this.spr_u201C_ = i < 0 ? sprraia.spr_u201D_ : sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(this.spr_u2020_, 0, i);
         if (i > 0) {
            this.spr_u2020_ = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(this.spr_u2020_, i + 1);
         }

         try {
            spruwga.spr_u2102__u06E9__uFEFF__u2014_/* $VF was: sprℂ۩﻿— */(this.spr_u2020_);
            if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201C_, sprraia.spr_u201D_)) {
               spruwga.spr_u2102__u06E9__uFEFF__u2014_/* $VF was: sprℂ۩﻿— */(this.spr_u201C_);
            }
         } catch (spryyga spryyga) {
            throw new sprilga(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("[|ds~{v2|s\u007fw2sff`{pgfw"), spryyga, sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */());
         }

         if (this.spr_u00B6_ == null) {
            this.spr_u2019_ = sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */().spr_u251F__uFE3C__uFEFF__u2014_/* $VF was: spr┟︼﻿— */(this.spr_u201C_);
            if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201C_, sprraia.spr_u201D_) && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2019_, sprraia.spr_u201D_)) {
               throw new sprilga(
                  sprgjd.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u001dZ\u0012@\u001aHSB\u0012A\u0016\f\u0012X\u0007^\u001aN\u0006X\u0016"),
                  null,
                  sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */()
               );
            }
         }
      } else if (this.spr_u00B6_ != null) {
         aspriiga2 = new spriiga[1];
         boolean flag1 = true;
         aspriiga2[0] = this.spr_u00B6_;
         spriiga[] aspriiga1 = aspriiga2;
         this.spr_u2019_ = spriiga.spr_u222E__u203C__uFEFF__u2014_/* $VF was: spr∮‼﻿— */(aspriiga1);
         this.spr_u00B6_ = aspriiga2[0];
      }

      this.spr_u2031_ = sprrkha.spr_u257B__u21AE__uFEFF__u2014_/* $VF was: spr╻↮﻿— */(sprrvy.spr_u2156__u201C_/* $VF was: spr⅖“ */("gaw?sff`{pgfw?awfa"));
      this.spr_u2018_ = sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */().spr_u2589__u2542_/* $VF was: spr▉╂ */();
      if (sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */().spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */()) {
         this.spr_u203C_ = sprrkha.spr_u25CD__u21A0__uFEFF__u2014_/* $VF was: spr◍↠﻿— */(1);
         sprrkha.spr_u253D__u2031_/* $VF was: spr┽‱ */().spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */();
      }
   }

   @Override
   public void spr_u252E__u203B__uFEFF__u2014_/* $VF was: spr┮※﻿— */(sprhnga sprhnga) {
      if (sprhnga.spr_u2529__u203C__uFEFF__u2014_/* $VF was: spr┩‼﻿— */() != null) {
         sprhnga.spr_u2529__u203C__uFEFF__u2014_/* $VF was: spr┩‼﻿— */().spr_u25D1__u203C__uFEFF__u2014_/* $VF was: spr◑‼﻿— */(sprhnga, this.spr_u2534__u203B__uFEFF__u2014_/* $VF was: spr┴※﻿— */());
      }

      String s = this.spr_u2020_ != null ? this.spr_u2020_ : this.spr_u2026_.spr_u252E__u203B__uFEFF__u2014_/* $VF was: spr┮※﻿— */(sprhnga);
      String s1 = this.spr_u2019_ != null ? this.spr_u2019_ : (this.spr_u00B6_ != null ? this.spr_u00B6_.spr_u252E__u203B__uFEFF__u2014_/* $VF was: spr┮※﻿— */(sprhnga) : null);
      sprdtga sprdtgax;
      String s2 = (sprdtgax = spramga.spr_u2529__u203B__uFEFF__u2014_/* $VF was: spr┩※﻿— */(s, this.spr_u201D_)).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
      if (s1 == null) {
         s1 = sprdtgax.spr_u257B__u2513_/* $VF was: spr╻┓ */();
      }

      int i;
      sprqkga sprqkga;
      if ((i = sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, ':')) > 0) {
         sprqkga = this;
         this.spr_u201C_ = sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i);
      } else {
         if (i == 0) {
            spruwga.spr_u2102__u06E9__uFEFF__u2014_/* $VF was: sprℂ۩﻿— */(sprraia.spr_u201D_);
         }

         sprqkga = this;
      }

      String s3 = sprqkga.spr_u201C_ != null ? this.spr_u201C_ : sprraia.spr_u201D_;
      if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s3, sprraia.spr_u201D_)) {
         spruwga.spr_u2102__u06E9__uFEFF__u2014_/* $VF was: sprℂ۩﻿— */(s3);
      }

      spruwga.spr_u2102__u06E9__uFEFF__u2014_/* $VF was: sprℂ۩﻿— */(s2);
      boolean flag = sprhnga.spr_u253C__u203B__uFEFF__u2014_/* $VF was: spr┼※﻿— */();
      sprhnga.spr_u2581__u203B__uFEFF__u2014_/* $VF was: spr▁※﻿— */(s3, s2, s1, false);
      sprhnga.spr_u25CD__u203B__uFEFF__u2014_/* $VF was: spr◍※﻿— */().spr_u2529__u25A7_/* $VF was: spr┩▧ */(s3, s2, s1);
      if (this.spr_u2031_ != null) {
         sprdtga[] asprdtga = this.spr_u2031_;
         int j = this.spr_u2031_.length;

         int k;
         for (int l = k = 0; l < j; l = k) {
            sprdtga sprdtgax__local128_21 = asprdtga[k];
            k++;
            sprhnga.spr_u258D__u203B__uFEFF__u2014_/* $VF was: spr▍※﻿— */(sprdtgax__local128_21).spr_u252E__u203B__uFEFF__u2014_/* $VF was: spr┮※﻿— */(sprhnga);
         }
      }

      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u252E__u203B__uFEFF__u2014_/* $VF was: spr┮※﻿— */(sprhnga);
      }

      sprhnga sprhngax;
      if (this.spr_u2018_ && this.spr_u2031_ == null) {
         sprhngax = sprhnga;
         sprhnga.spr_u25CD__u203B__uFEFF__u2014_/* $VF was: spr◍※﻿— */().spr_u2546__u25A8_/* $VF was: spr╆▨ */();
      } else {
         sprhngax = sprhnga;
         sprhnga.spr_u25CD__u203B__uFEFF__u2014_/* $VF was: spr◍※﻿— */().spr_u2551__u25A8_/* $VF was: spr║▨ */();
      }

      sprhngax.spr_u2595__u203B__uFEFF__u2014_/* $VF was: spr▕※﻿— */(flag);
   }

   public sprqkga(sprrkha sprrkha) {
      super(sprrkha);
   }

   @Override
   public void spr_u2523__u2013_/* $VF was: spr┣– */() {
   }
}
