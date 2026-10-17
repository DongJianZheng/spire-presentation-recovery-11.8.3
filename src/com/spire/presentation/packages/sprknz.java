package com.spire.presentation.packages;

public class sprknz extends sprzmz {
   public static sprgnz spr_u00AE_;
   public static String spr_u00A9_ = "urn:oasis:names:tc:opendocument:xmlns:drawing:1.0";
   public static String spr_u2019_ = "urn:oasis:names:tc:opendocument:xmlns:smil-compatible:1.0";
   public static sprgnz spr_u00B6_;
   public static sprgnz spr_u201C_;
   public sprmoz spr_u2018_ = new sprmoz();
   public static sprgnz spr_u2020_;
   public static String spr_u2026_ = "drawing-page-properties";
   public static sprgnz spr_u203C_;
   public static String spr_u201D_ = "urn:oasis:names:tc:opendocument:xmlns:presentation:1.0";
   public static sprgnz spr_u2031_;

   public sprtgz spr_u2440__u2595_/* $VF was: spr⑀▕ */() {
      return sprtgz.spr_u21AE__u2591_/* $VF was: spr↮░ */(this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u00AE_, "transition-type", spr_u201D_, sprtgz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */()));
   }

   public void spr_u2546__u2593_/* $VF was: spr╆▓ */(sprmoz sprmoz) {
      this.spr_u2018_ = sprmoz;
   }

   public void spr_u2589__u2595_/* $VF was: spr▉▕ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("display-date-time", spr_u201D_, (boolean)i);
   }

   public sprmoz spr_u2556__u254B_/* $VF was: spr╖╋ */() {
      return this.spr_u2018_;
   }

   public byte spr_u3181__u2506_/* $VF was: sprㆁ┆ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u201C_, "direction", spr_u2019_, sprxiz.spr_u2020_.spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_u2447__u25A0_/* $VF was: spr⑇■ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("display-page-number", spr_u201D_, (boolean)i);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "full";
      astring[1] = "border";
      spr_u2020_ = new sprgnz(astring);
      astring = new String[2];
      flag = true;
      astring[0] = "visible";
      astring[1] = "hidden";
      spr_u00B6_ = new sprgnz(astring);
      astring = new String[2];
      flag = true;
      astring[0] = "forward";
      astring[1] = "reverse";
      spr_u201C_ = new sprgnz(astring);
      astring = new String[3];
      flag = true;
      astring[0] = "slow";
      astring[1] = "medium";
      astring[2] = "fast";
      spr_u203C_ = new sprgnz(astring);
      astring = new String[65];
      flag = true;
      astring[0] = "none";
      astring[1] = "fade-from-left";
      astring[2] = "fade-from-top";
      astring[3] = "fade-from-right";
      astring[4] = "fade-from-bottom";
      astring[5] = "fade-from-upperleft";
      astring[6] = "fade-from-upperright";
      astring[7] = "fade-from-lowerleft";
      astring[8] = "fade-from-lowerright";
      astring[9] = "move-from-left";
      astring[10] = "move-from-top";
      astring[11] = "move-from-right";
      astring[12] = "move-from-bottom";
      astring[13] = "move-from-upperleft";
      astring[14] = "move-from-upperright";
      astring[15] = "move-from-lowerleft";
      astring[16] = "move-from-lowerright";
      astring[17] = "uncover-to-left";
      astring[18] = "uncover-to-top";
      astring[19] = "uncover-to-right";
      astring[20] = "uncover-to-bottom";
      astring[21] = "uncover-to-upperleft";
      astring[22] = "uncover-to-upperright";
      astring[23] = "uncover-to-lowerleft";
      astring[24] = "uncover-to-lowerright";
      astring[25] = "fade-to-center";
      astring[26] = "fade-from-center";
      astring[27] = "vertical-stripes";
      astring[28] = "horizontal-stripes";
      astring[29] = "clockwise";
      astring[30] = "counterclockwise";
      astring[31] = "open-vertical";
      astring[32] = "open-horizontal";
      astring[33] = "close-vertical";
      astring[34] = "close-horizontal";
      astring[35] = "wavyline-from-left";
      astring[36] = "wavyline-from-top";
      astring[37] = "wavyline-from-right";
      astring[38] = "wavyline-from-bottom";
      astring[39] = "spiralin-left";
      astring[40] = "spiralin-right";
      astring[41] = "spiralout-left";
      astring[42] = "spiralout-right";
      astring[43] = "roll-from-top";
      astring[44] = "roll-from-left";
      astring[45] = "roll-from-right";
      astring[46] = "roll-from-bottom";
      astring[47] = "stretch-from-left";
      astring[48] = "stretch-from-top";
      astring[49] = "stretch-from-right";
      astring[50] = "stretch-from-bottom";
      astring[51] = "vertical-lines";
      astring[52] = "horizontal-lines";
      astring[53] = "dissolve";
      astring[54] = "random";
      astring[55] = "vertical-checkerboard";
      astring[56] = "horizontal-checkerboard";
      astring[57] = "interlocking-horizontal-left";
      astring[58] = "interlocking-horizontal-right";
      astring[59] = "interlocking-vertical-top";
      astring[60] = "interlocking-vertical-bottom";
      astring[61] = "fly-away";
      astring[62] = "open";
      astring[63] = "closec";
      astring[64] = "melt";
      spr_u2031_ = new sprgnz(astring);
      astring = new String[3];
      flag = true;
      astring[0] = "manual";
      astring[1] = "automatic";
      astring[2] = "semi-automatic";
      spr_u00AE_ = new sprgnz(astring);
   }

   public void spr_u2587__u21AE_/* $VF was: spr▇↮ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("type", spr_u2019_, s);
   }

   public void spr_uFEFF__u2014__u25A0_/* $VF was: spr﻿—■ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("subtype", spr_u2019_, s);
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u2018_ = new sprmoz(this);
   }

   public sprknz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public String spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("type", spr_u2019_);
   }

   public byte spr_u258A__u2595_/* $VF was: spr▊▕ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2020_, "background-size", spr_u00A9_, sprvkz.spr_u201D_.spr_u2540_/* $VF was: spr╀ */());
   }

   public String spr_u2102__u2588_/* $VF was: sprℂ█ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("subtype", spr_u2019_);
   }

   public byte spr_u233E__u25A0_/* $VF was: spr⌾■ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u00B6_, "visibility", spr_u201D_, sprwjz.spr_u2031_.spr_u2540_/* $VF was: spr╀ */());
   }

   public byte spr_u2328__u2595_/* $VF was: spr⌨▕ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2031_, "transition-style", spr_u201D_, sprkpz.spr_u2031_.spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_u2581__u2595_/* $VF was: spr▁▕ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("display-footer", spr_u201D_, (boolean)i);
   }

   public void spr_u2339__u2590_/* $VF was: spr⌹▐ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u201C_, "direction", spr_u2019_, i);
   }

   public void spr_u2547__u2595_/* $VF was: spr╇▕ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u00B6_, "visibility", spr_u201D_, i);
   }

   public void spr_u2509__u25A0_/* $VF was: spr┉■ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u203C_, "transition-speed", spr_u201D_, i);
   }

   public void spr_u2505__u2594_/* $VF was: spr┅▔ */(sprmqja sprmqja) {
      this.spr_u3027__u2591_/* $VF was: spr〧░ */("symbol-color", spr_u2019_, sprmqja);
   }

   public void spr_u253E__u2595_/* $VF was: spr┾▕ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2031_, "transition-style", spr_u201D_, i);
   }

   public boolean spr_uFE34__u25A0_/* $VF was: spr︴■ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("background-visible", spr_u201D_, false);
   }

   public boolean spr_u2109__u2595_/* $VF was: spr℉▕ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("display-page-number", spr_u201D_, false);
   }

   public void spr_u2514__u2595_/* $VF was: spr└▕ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("background-visible", spr_u201D_, (boolean)i);
   }

   public sprmqja spr_u232D__u2594_/* $VF was: spr⌭▔ */() {
      return this.spr_u2339__u2591_/* $VF was: spr⌹░ */("symbol-color", spr_u2019_, sprarja.spr_u2446__u233E__uFEFF__u2014_/* $VF was: spr⑆⌾﻿— */(0));
   }

   public boolean spr_u322E__u20DE__u2595_/* $VF was: spr㈮⃞▕ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("display-header", spr_u201D_, false);
   }

   public boolean spr_u215F__u2594_/* $VF was: spr⅟▔ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("display-date-time", spr_u201D_, false);
   }

   public byte spr_u201D__u25A0_/* $VF was: spr”■ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u203C_, "transition-speed", spr_u201D_, sprsjz.spr_u2020_.spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_uFE34__u2595_/* $VF was: spr︴▕ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("background-objects-visible", spr_u201D_, (boolean)i);
   }

   public void spr_u2019__u25A0_/* $VF was: spr’■ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("display-header", spr_u201D_, (boolean)i);
   }

   public boolean spr_u2046__u2595_/* $VF was: spr⁆▕ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("background-objects-visible", spr_u201D_, true);
   }

   @Override
   public void spr_u254B__u253A_/* $VF was: spr╋┺ */() {
      this.spr_u2018_.spr_u251A__u2591_/* $VF was: spr┚░ */(this);
      super.spr_u254B__u253A_/* $VF was: spr╋┺ */();
   }

   public boolean spr_u2541__u2595_/* $VF was: spr╁▕ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("display-footer", spr_u201D_, false);
   }

   public void spr_u2247__u25A0_/* $VF was: spr≇■ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2020_, "background-size", spr_u00A9_, i);
   }

   public void spr_u250A__u2595_/* $VF was: spr┊▕ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u00AE_, "transition-type", spr_u201D_, i);
   }
}
