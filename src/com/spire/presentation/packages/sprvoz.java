package com.spire.presentation.packages;

public class sprvoz extends sprzmz {
   private String spr_u00AE_;
   public static String spr_u00A9_ = "stroke-dash";
   public double spr_u2019_;
   public boolean spr_u00B6_;
   public static sprgnz spr_u201C_;
   public boolean spr_u2018_;
   private String spr_u2020_;
   public double spr_u2026_;
   public double spr_u203C_;
   public boolean spr_u201D_;
   private String spr_u2031_;

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "rect";
      astring[1] = "round";
      spr_u201C_ = new sprgnz(astring);
   }

   public byte spr_u2515__u2519_/* $VF was: spr┕┙ */() {
      return (byte)this.spr_u252C__u2591_/* $VF was: spr┬░ */(spr_u201C_, "style", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), spreqz.spr_u2020_.spr_u2540_/* $VF was: spr╀ */());
   }

   public String spr_u2022__u2506_/* $VF was: spr•┆ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("display-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
   }

   public void spr_u2547__u2589_/* $VF was: spr╇▉ */(byte i) {
      this.spr_u2505__u2591_/* $VF was: spr┅░ */(spr_u201C_, "style", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), i);
   }

   public void spr_u253C__u2557_/* $VF was: spr┼╗ */(double d0) {
      this.spr_u203C_ = d0;
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("distance", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), d0);
   }

   public int spr_u258E__u2592_/* $VF was: spr▎▒ */() {
      return this.spr_u251F__u253B_/* $VF was: spr┟┻ */("dots1", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 1);
   }

   public int spr_u25A5__u2592_/* $VF was: spr▥▒ */() {
      return this.spr_u251F__u253B_/* $VF was: spr┟┻ */("dots2", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0);
   }

   @Override
   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
      super.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u2031_ = this.spr_u258B__u253B_/* $VF was: spr▋┻ */("dots1-length", this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprvoz sprvoz;
      if (this.spr_u2031_.indexOf("%") > -1) {
         sprvoz = this;
         this.spr_u2026_ = this.spr_u2109__u2591_/* $VF was: spr℉░ */("dots1-length", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 100);
         this.spr_u2018_ = true;
      } else {
         sprvoz = this;
         this.spr_u2026_ = this.spr_u2023__u253B_/* $VF was: spr‣┻ */("dots1-length", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 1.0);
      }

      label24: {
         if (sprvoz.spr_u25A5__u2592_/* $VF was: spr▥▒ */() > 0) {
            this.spr_u2020_ = this.spr_u258B__u253B_/* $VF was: spr▋┻ */("dots2-length", this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
            if (this.spr_u2020_.indexOf("%") > -1) {
               sprvoz = this;
               this.spr_u2019_ = this.spr_u2109__u2591_/* $VF was: spr℉░ */("dots2-length", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 100);
               this.spr_u201D_ = true;
               break label24;
            }

            this.spr_u2019_ = this.spr_u2023__u253B_/* $VF was: spr‣┻ */("dots2-length", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 1.0);
         }

         sprvoz = this;
      }

      sprvoz.spr_u00AE_ = this.spr_u258B__u253B_/* $VF was: spr▋┻ */("distance", this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u00AE_.indexOf("%") > -1) {
         this.spr_u203C_ = this.spr_u2109__u2591_/* $VF was: spr℉░ */("distance", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 100);
         this.spr_u00B6_ = true;
      } else {
         this.spr_u203C_ = this.spr_u2023__u253B_/* $VF was: spr‣┻ */("distance", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0.0);
      }
   }

   public double spr_u2583__u2592_/* $VF was: spr▃▒ */() {
      return this.spr_u2026_;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */());
   }

   public void spr_u253F__u2592_/* $VF was: spr┿▒ */(int i) {
      this.spr_u3027__u253B_/* $VF was: spr〧┻ */("dots1", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), i);
   }

   public double spr_u215A__u2525_/* $VF was: spr⅚┥ */() {
      return this.spr_u203C_;
   }

   public sprvoz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public void spr_u232C__u2592_/* $VF was: spr⌬▒ */(double d0) {
      this.spr_u2019_ = d0;
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("dots2-length", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), d0);
   }

   public void spr_u2544__u2592_/* $VF was: spr╄▒ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("display-name", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), s);
   }

   public double spr_u254B__u2592_/* $VF was: spr╋▒ */() {
      return this.spr_u2019_;
   }

   public void spr_u2527__u2592_/* $VF was: spr┧▒ */(double d0) {
      this.spr_u2026_ = d0;
      this.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("dots1-length", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), d0);
   }

   public void spr_u2503__u2593_/* $VF was: spr┃▓ */(int i) {
      this.spr_u3027__u253B_/* $VF was: spr〧┻ */("dots2", this.spr_u25A0__u250E_/* $VF was: spr■┎ */(), i);
   }
}
