package com.spire.presentation.packages;

@sprtea
public class sprqyx extends sprppx {
   private int spr_u2020_;
   private sprtzx spr_u2026_;
   private sprtzx spr_u203C_;
   @sprtea
   public static final int spr_u201D_ = 61749;
   private sprtzx spr_u2031_;

   public void spr_u06E9__u2556_/* $VF was: spr۩╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 4;
      } else {
         this.spr_u2020_ &= -5;
      }
   }

   public void spr_u201D__u2556_/* $VF was: spr”╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 2;
      } else {
         this.spr_u2020_ &= -3;
      }
   }

   public sprtzx spr_u2535__u2557_/* $VF was: spr┵╗ */() {
      return this.spr_u2031_;
   }

   public void spr_u252F__u2585_/* $VF was: spr┯▅ */(sprtzx sprtzx) {
      this.spr_u2031_ = sprtzx;
   }

   public boolean spr_u2504__u2556_/* $VF was: spr┄╖ */() {
      return (this.spr_u2020_ & 16) == 16;
   }

   public boolean spr_u215C__u2557_/* $VF was: spr⅜╗ */() {
      return (this.spr_u2020_ & 4) == 4;
   }

   public void spr_u2247__u2556_/* $VF was: spr≇╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 16;
      } else {
         this.spr_u2020_ &= -17;
      }
   }

   public sprqyx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61749);
      this.spr_u2527__u2584_/* $VF was: spr┧▄ */(new sprtzx());
      this.spr_u252F__u2585_/* $VF was: spr┯▅ */(new sprtzx());
      this.spr_u224C__u2584_/* $VF was: spr≌▄ */(new sprtzx());
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2020_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2524__u2556_/* $VF was: spr┤╖ */().spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
      this.spr_u2535__u2557_/* $VF was: spr┵╗ */().spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
      this.spr_u258A__u2547_/* $VF was: spr▊╇ */().spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
   }

   public sprtzx spr_u2524__u2556_/* $VF was: spr┤╖ */() {
      return this.spr_u203C_;
   }

   public void spr_u2527__u2584_/* $VF was: spr┧▄ */(sprtzx sprtzx) {
      this.spr_u203C_ = sprtzx;
   }

   public void spr_u224C__u2584_/* $VF was: spr≌▄ */(sprtzx sprtzx) {
      this.spr_u2026_ = sprtzx;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 52;
   }

   public boolean spr_uFEFF__u2014__u2555_/* $VF was: spr﻿—╕ */() {
      return (this.spr_u2020_ & 8) == 8;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2020_);
      this.spr_u2524__u2556_/* $VF was: spr┤╖ */().spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      this.spr_u2535__u2557_/* $VF was: spr┵╗ */().spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      this.spr_u258A__u2547_/* $VF was: spr▊╇ */().spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
   }

   public void spr_u222D__u2556_/* $VF was: spr∭╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 8;
      } else {
         this.spr_u2020_ &= -9;
      }
   }

   public boolean spr_u2541__u2556_/* $VF was: spr╁╖ */() {
      return (this.spr_u2020_ & 2) == 2;
   }

   public void spr_u2525__u2556_/* $VF was: spr┥╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 1;
      } else {
         this.spr_u2020_ &= -2;
      }
   }

   public boolean spr_u00A7__u2556_/* $VF was: spr§╖ */() {
      return (this.spr_u2020_ & 1) == 1;
   }

   public sprtzx spr_u258A__u2547_/* $VF was: spr▊╇ */() {
      return this.spr_u2026_;
   }
}
