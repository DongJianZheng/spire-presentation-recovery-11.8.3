package com.spire.presentation.packages;

@sprtea
public class spruvn extends sprnin {
   private spriy spr_u201C_;
   private float spr_u2018_;
   private String spr_u2020_;
   private boolean spr_u2026_;
   private sprcip spr_u203C_;
   private sprcno spr_u201D_;
   private boolean spr_u2031_ = true;

   public void spr_u203B__u2508_/* $VF was: spr※┈ */(sprcno sprcno) {
      this.spr_u201D_ = sprcno;
   }

   public String spr_u2554__u2511_/* $VF was: spr╔┑ */() {
      return this.spr_u2020_;
   }

   public boolean spr_u2579__u250D_/* $VF was: spr╹┍ */() {
      return this.spr_u2031_;
   }

   public spriy spr_u244A__u00A9_/* $VF was: spr⑊© */() {
      return this.spr_u201C_;
   }

   public boolean spr_u2535__u2508_/* $VF was: spr┵┈ */() {
      return this.spr_u2026_;
   }

   public void spr_u2326__u2511_/* $VF was: spr⌦┑ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u2531__u2511_/* $VF was: spr┱┑ */(sprcip sprcip) {
      this.spr_u203C_ = sprcip;
   }

   public void spr_u2592__u250D_/* $VF was: spr▒┍ */(float f) {
      this.spr_u2018_ = f;
   }

   public sprcno spr_u2588__u2507_/* $VF was: spr█┇ */() {
      return this.spr_u201D_;
   }

   public void spr_u257B__u2508_/* $VF was: spr╻┈ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public sprcip spr_u257D__u250D_/* $VF was: spr╽┍ */() {
      return this.spr_u203C_;
   }

   public void spr_u2247__u2511_/* $VF was: spr≇┑ */(String s) {
      this.spr_u2020_ = s;
   }

   public float spr_u2026__u2511_/* $VF was: spr…┑ */() {
      return this.spr_u2018_;
   }

   public spruvn(spriy spriy) {
      this.spr_u2020_ = "Arial";
      this.spr_u2018_ = 4.0F;
      this.spr_u201C_ = spriy;
      this.spr_u201D_ = new sprcno(spriy);
      this.spr_u203C_ = new sprcip();
   }
}
