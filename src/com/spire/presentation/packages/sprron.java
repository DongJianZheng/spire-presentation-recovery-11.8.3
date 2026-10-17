package com.spire.presentation.packages;

@sprtea
public abstract class sprron extends sprnin implements sprps, spryv {
   private sprcno spr_u00A9_;
   private spriy spr_u2019_;
   private String spr_u00B6_;
   private String spr_u201C_;
   private boolean spr_u2018_ = true;
   private spruo spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_ = 95;
   private String spr_u201D_;
   private boolean spr_u2031_ = true;

   @Override
   public String spr_u2543__u00AC_/* $VF was: spr╃¬ */() {
      return this.spr_u201D_;
   }

   public void spr_u2525__u2508_/* $VF was: spr┥┈ */(String s) {
      this.spr_u00B6_ = s;
   }

   public boolean spr_u215C__u2507_/* $VF was: spr⅜┇ */() {
      return this.spr_u2026_;
   }

   public void spr_u222E__u2508_/* $VF was: spr∮┈ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   @Override
   public void spr_u2511__u00AC_/* $VF was: spr┑¬ */(String s) {
      this.spr_u201D_ = s;
   }

   public void spr_u203B__u2508_/* $VF was: spr※┈ */(sprcno sprcno) {
      this.spr_u00A9_ = sprcno;
   }

   public sprron(spriy spriy) {
      this.spr_u2020_ = sprbym.spr_u2031_;
      this.spr_u2019_ = spriy;
      this.spr_u00A9_ = new sprcno(spriy);
   }

   public spriy spr_u244A__u00A9_/* $VF was: spr⑊© */() {
      return this.spr_u2019_;
   }

   public boolean spr_u2511__u2508_/* $VF was: spr┑┈ */() {
      return this.spr_u2018_;
   }

   public void spr_u2512__u2508_/* $VF was: spr┒┈ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public sprcno spr_u2588__u2507_/* $VF was: spr█┇ */() {
      return this.spr_u00A9_;
   }

   public void spr_u2530__u2508_/* $VF was: spr┰┈ */(spruo spruo) {
      this.spr_u2020_ = spruo;
   }

   public String spr_u2542__u2507_/* $VF was: spr╂┇ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2328__u2508_/* $VF was: spr⌨┈ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public spruo spr_u2520__u00AC_/* $VF was: spr┠¬ */() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = sprbym.spr_u2031_;
      }

      return this.spr_u2020_;
   }

   public int spr_u2022__u2508_/* $VF was: spr•┈ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2154__u2507_/* $VF was: spr⅔┇ */() {
      return this.spr_u2031_;
   }

   @Override
   public String spr_u2522__u00A9_/* $VF was: spr┢© */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u250E__u00AC_/* $VF was: spr┎¬ */(String s) {
      this.spr_u201C_ = s;
   }

   public void spr_u3004__u2507_/* $VF was: spr〄┇ */(int i) {
      if (i >= 0 && i <= 100) {
         this.spr_u203C_ = i;
      } else {
         throw new IllegalArgumentException("value");
      }
   }
}
