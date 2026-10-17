package com.spire.presentation.packages;

public class sprzrs extends sprtwr {
   private long spr_u2020_;
   private long spr_u2026_;
   private int spr_u203C_;
   public static final int spr_u201D_ = 61747;
   private long spr_u2031_;

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u203C_);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 4, this.spr_u2020_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 8, this.spr_u2031_ & 4294967295L);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 12, this.spr_u2026_ & 4294967295L);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 16;
   }

   public long spr_u25A6__u2556_/* $VF was: spr▦╖ */() {
      return this.spr_u2026_;
   }

   public sprzrs(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public long spr_u2501__u2556_/* $VF was: spr━╖ */() {
      return this.spr_u2031_;
   }

   public void spr_u2553__u2556_/* $VF was: spr╓╖ */(long i) {
      this.spr_u2031_ = i;
   }

   public sprzrs() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61747);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61747;
   }

   public void spr_u21A0__u2556_/* $VF was: spr↠╖ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 4;
      } else {
         this.spr_u203C_ &= -5;
      }
   }

   public boolean spr_u2521__u2556_/* $VF was: spr┡╖ */() {
      return (this.spr_u203C_ & 1) == 1;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u2020_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4);
      this.spr_u2031_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 8);
      this.spr_u2026_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 12);
   }

   public boolean spr_u2154__u2557_/* $VF was: spr⅔╗ */() {
      return (this.spr_u203C_ & 4) == 4;
   }

   public void spr_u224C__u2556_/* $VF was: spr≌╖ */(long i) {
      this.spr_u2026_ = i;
   }

   public long spr_uFEFF__u2014__u2556_/* $VF was: spr﻿—╖ */() {
      return this.spr_u2020_;
   }

   public void spr_u2545__u2556_/* $VF was: spr╅╖ */(boolean i) {
      if (i) {
         this.spr_u203C_ |= 1;
      } else {
         this.spr_u203C_ &= -2;
      }
   }

   public void spr_u251D__u2556_/* $VF was: spr┝╖ */(long i) {
      this.spr_u2020_ = i;
   }
}
