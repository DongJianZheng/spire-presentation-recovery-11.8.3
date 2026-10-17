package com.spire.presentation.packages;

@sprtea
public class sprxrp implements Comparable {
   private String spr_u2018_;
   private String spr_u2020_;
   private int spr_u2026_;
   private spreen spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public int compareTo(Object object) {
      if (object instanceof sprxrp) {
         sprxrp sprxrp = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprxrp.class);
         byte b0 = 0;
         if (this.spr_u2026_ > sprxrp.spr_u2026_) {
            boolean flag = true;
            return 1;
         }

         if (this.spr_u2026_ < sprxrp.spr_u2026_) {
            b0 = -1;
         }

         return b0;
      } else {
         throw new IllegalArgumentException(sprfyha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004j\u0001m\b|Ka\u0018(\u0005g\u001f(\n((`\nz\u0018m\u001fE\n|\b`"));
      }
   }

   @sprtea
   public sprxrp(spronp spronp, sprhop sprhop, int i, String s, String s1) {
      this.spr_u2026_ = i;
      if (spronp.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() == null) {
         this.spr_u2031_ = spronp.spr_u2046__u2523_/* $VF was: spr⁆┣ */();
         this.spr_u201D_ = spronp.spr_u2535__u252A_/* $VF was: spr┵┪ */();
      }

      this.spr_u203C_ = spronp.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */();
      this.spr_u2020_ = s;
      this.spr_u2018_ = s1;
   }

   public String spr_u2589__u2509_/* $VF was: spr▉┉ */() {
      return this.spr_u2018_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   public int spr_u2021__u2523_/* $VF was: spr‡┣ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public sprxrp(spronp spronp, sprhop sprhop, int i) {
      this.spr_u2026_ = i;
      if (spronp.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() == null) {
         this.spr_u2031_ = spronp.spr_u2046__u2523_/* $VF was: spr⁆┣ */();
         this.spr_u201D_ = spronp.spr_u2535__u252A_/* $VF was: spr┵┪ */();
      }

      this.spr_u203C_ = spronp.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */();
      this.spr_u2020_ = sprhop.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
      this.spr_u2018_ = sprhop.spr_u2589__u2509_/* $VF was: spr▉┉ */();
   }
}
