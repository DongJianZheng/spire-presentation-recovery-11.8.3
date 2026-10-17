package com.spire.presentation.packages;

@sprtea
public class sprfhn extends sprnin {
   private int spr_u2026_;
   private spryw spr_u203C_;
   private int spr_u201D_;
   private sprcno spr_u2031_ = new sprcno();

   public sprcno spr_u2588__u2507_/* $VF was: spr█┇ */() {
      return this.spr_u2031_;
   }

   public sprfhn() {
   }

   public void spr_u203B__u2508_/* $VF was: spr※┈ */(sprcno sprcno) {
      this.spr_u2031_ = sprcno == null ? new sprcno() : sprcno;
   }

   public void spr_u2109__u2507_/* $VF was: spr℉┇ */(int i) {
      this.spr_u201D_ = i;
   }

   public int spr_u2242__u2508_/* $VF was: spr≂┈ */() {
      return this.spr_u2026_;
   }

   public void spr_u2540__u2507_/* $VF was: spr╀┇ */(int i) {
      this.spr_u2026_ = i;
   }

   public int spr_u2553__u2508_/* $VF was: spr╓┈ */() {
      return this.spr_u201D_;
   }

   public sprfhn(spryw spryw) {
      this.spr_u203C_ = spryw;
      this.spr_u2031_ = new sprcno(spryw);
   }
}
