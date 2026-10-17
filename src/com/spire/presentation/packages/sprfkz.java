package com.spire.presentation.packages;

public class sprfkz extends sprzmz {
   public static sprgnz spr_u00B6_;
   public static sprgnz spr_u201C_;
   public static sprgnz spr_u2018_;
   public static String spr_u2020_ = "urn:oasis:names:tc:opendocument:xmlns:xsl-fo-compatible:1.0";
   public static String spr_u2026_ = "urn:oasis:names:tc:opendocument:xmlns:table:1.0";
   public static String spr_u203C_ = "table-properties";
   public static sprgnz spr_u201D_;
   public static sprgnz spr_u2031_;

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "collapsing";
      astring[1] = "separating";
      spr_u2031_ = new sprgnz(astring);
      astring = new String[4];
      flag = true;
      astring[0] = "center";
      astring[1] = "left";
      astring[2] = "margins";
      astring[3] = "right";
      spr_u00B6_ = new sprgnz(astring);
      astring = new String[8];
      flag = true;
      astring[0] = "lr-tb";
      astring[1] = "rl-tb";
      astring[2] = "tb-rl";
      astring[3] = "tb-lr";
      astring[4] = "lr";
      astring[5] = "rl";
      astring[6] = "tb";
      astring[7] = "page";
      spr_u201C_ = new sprgnz(astring);
      astring = new String[2];
      flag = true;
      astring[0] = "auto";
      astring[1] = "always";
      spr_u2018_ = new sprgnz(astring);
      astring = new String[3];
      flag = true;
      astring[0] = "auto";
      astring[1] = "column";
      astring[2] = "page";
      spr_u201D_ = new sprgnz(astring);
   }

   public sprfkz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public sprmqja spr_u253B__u2026_/* $VF was: spr┻… */() {
      return this.spr_u2339__u2591_/* $VF was: spr⌹░ */("background-color", spr_u2020_, sprarja.spr_u2446__u233E__uFEFF__u2014_/* $VF was: spr⑆⌾﻿— */(0));
   }

   public void spr_u2509__u2593_/* $VF was: spr┉▓ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u00B6_, "align", spr_u2026_, i);
   }

   public byte spr_u2595__u2591_/* $VF was: spr▕░ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u201D_, "break-after", spr_u2020_, sprtlz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_u2103__u00B6_/* $VF was: spr℃¶ */(sprmqja sprmqja) {
      this.spr_u3027__u2591_/* $VF was: spr〧░ */("background-color", spr_u2020_, sprmqja);
   }

   public byte spr_u2525__u2592_/* $VF was: spr┥▒ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u00B6_, "align", spr_u2026_, sprlnz.spr_u201D_.spr_u2540_/* $VF was: spr╀ */());
   }

   public double spr_u215C__u2544_/* $VF was: spr⅜╄ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("margin-left", spr_u2020_, 0.0);
   }

   public void spr_u2247__u2593_/* $VF was: spr≇▓ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u201C_, "writing-mode", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), i);
   }

   public void spr_u252F__u2593_/* $VF was: spr┯▓ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("may-break-between-rows", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), (boolean)i);
   }

   public boolean spr_u2554__u2554_/* $VF was: spr╔╔ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("display", spr_u2026_, true);
   }

   public void spr_u2525__u2593_/* $VF was: spr┥▓ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("margin-right", spr_u2020_, d0);
   }

   public void spr_u2581__u2592_/* $VF was: spr▁▒ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("margin-bottom", spr_u2020_, d0);
   }

   public void spr_u224C__u2592_/* $VF was: spr≌▒ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2018_, "keep-with-next", spr_u2020_, i);
   }

   public void spr_u25CF__u2592_/* $VF was: spr●▒ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u2031_, "align", spr_u2026_, i);
   }

   public void spr_u252F__u2592_/* $VF was: spr┯▒ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u201D_, "break-before", spr_u2020_, i);
   }

   public double spr_u2531__u2593_/* $VF was: spr┱▓ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("margin-bottom", spr_u2020_, 0.0);
   }

   public double spr_u215D__u2592_/* $VF was: spr⅝▒ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("rel-width", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0.0);
   }

   public void spr_u2516__u00AC_/* $VF was: spr┖¬ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("width", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), d0);
   }

   public void spr_u322D__u20DF__u2592_/* $VF was: spr㈭⃟▒ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("margin-left", spr_u2020_, d0);
   }

   public void spr_u201D__u2593_/* $VF was: spr”▓ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u201D_, "break-after", spr_u2020_, i);
   }

   public double spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("width", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0.0);
   }

   public byte spr_u2515__u2592_/* $VF was: spr┕▒ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u201D_, "break-before", spr_u2020_, sprtlz.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
   }

   public byte spr_u2505__u2592_/* $VF was: spr┅▒ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2018_, "keep-with-next", spr_u2020_, sprkqz.spr_u203C_.spr_u2540_/* $VF was: spr╀ */());
   }

   public double spr_u2556__u2545_/* $VF was: spr╖╅ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("margin-right", spr_u2020_, 0.0);
   }

   public void spr_u250A__u2592_/* $VF was: spr┊▒ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("margin", spr_u2020_, d0);
   }

   public byte spr_u322E__u20DE__u2592_/* $VF was: spr㈮⃞▒ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u2031_, "align", spr_u2026_, sprshz.spr_u203C_.spr_u2540_/* $VF was: spr╀ */());
   }

   public boolean spr_u250D__u2593_/* $VF was: spr┍▓ */() {
      return this.spr_u00AE__u253C_/* $VF was: spr®┼ */("may-break-between-rows", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), false);
   }

   public void spr_u233A__u2593_/* $VF was: spr⌺▓ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("rel-width", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), d0);
   }

   public byte spr_u2243__u2592_/* $VF was: spr≃▒ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u201C_, "writing-mode", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprpnz.spr_u201D_.spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_u2243__u2593_/* $VF was: spr≃▓ */(boolean i) {
      this.spr_u215B__u253B_/* $VF was: spr⅛┻ */("display", spr_u2026_, (boolean)i);
   }

   public double spr_u250B__u2593_/* $VF was: spr┋▓ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("margin", spr_u2020_, 0.0);
   }

   public void spr_u203C__u2593_/* $VF was: spr‼▓ */(double d0) {
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("margin-top", spr_u2020_, d0);
   }

   public double spr_uFE3B__u2593_/* $VF was: spr︻▓ */() {
      return this.spr_u2023__u253B_/* $VF was: spr‣┻ */("margin-top", spr_u2020_, 0.0);
   }
}
