package com.spire.presentation.packages;

public class sprtsm {
   private sprdye spr_u00A9_;
   private sprdye spr_u2019_;
   private sprvhm spr_u00B6_;
   private sprnbm spr_u201C_;
   private sprutm spr_u2018_;
   private sprddm spr_u2020_;
   private sprnbm spr_u2026_;
   private sprktm spr_u203C_;
   private sprhgm spr_u201D_;
   private sprktm spr_u2031_;

   public sprtsm spr_u2554__u21C7_/* $VF was: spr╔⇇ */(int i) {
      this.spr_u203C_ = new sprktm(i);
      return this;
   }

   public sprtsm spr_u2556__u2500_/* $VF was: spr╖─ */(sprutm sprutm) {
      this.spr_u2018_ = sprutm;
      return this;
   }

   public sprikm spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local27_14 = sprrvmx = new sprrvm(10);
      this.spr_u258A__u2500_/* $VF was: spr▊─ */(sprrvmx__local27_14, 0, false, this.spr_u203C_);
      this.spr_u258A__u2500_/* $VF was: spr▊─ */(sprrvmx__local27_14, 1, false, this.spr_u2031_);
      this.spr_u258A__u2500_/* $VF was: spr▊─ */(sprrvmx__local27_14, 2, false, this.spr_u2020_);
      this.spr_u258A__u2500_/* $VF was: spr▊─ */(sprrvmx__local27_14, 3, true, this.spr_u201C_);
      this.spr_u258A__u2500_/* $VF was: spr▊─ */(sprrvmx__local27_14, 4, false, this.spr_u2018_);
      this.spr_u258A__u2500_/* $VF was: spr▊─ */(sprrvmx__local27_14, 5, true, this.spr_u2026_);
      this.spr_u258A__u2500_/* $VF was: spr▊─ */(sprrvmx__local27_14, 6, false, this.spr_u00B6_);
      this.spr_u258A__u2500_/* $VF was: spr▊─ */(sprrvmx__local27_14, 7, false, this.spr_u00A9_);
      this.spr_u258A__u2500_/* $VF was: spr▊─ */(sprrvmx__local27_14, 8, false, this.spr_u2019_);
      this.spr_u258A__u2500_/* $VF was: spr▊─ */(sprrvmx__local27_14, 9, false, this.spr_u201D_);
      return sprikm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(sprrvmx__local27_14));
   }

   /** @deprecated */
   public sprtsm spr_u2541__u2501_/* $VF was: spr╁━ */(sprmbm sprmbm) {
      return this.spr_u253D__u2501_/* $VF was: spr┽━ */(sprhgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmbm));
   }

   public sprtsm spr_u2578__u2476_/* $VF was: spr╸⑶ */(sprnbm sprnbm) {
      this.spr_u2026_ = sprnbm;
      return this;
   }

   public sprtsm spr_u2546__u2501_/* $VF was: spr╆━ */(sprktm sprktm) {
      this.spr_u2031_ = sprktm;
      return this;
   }

   public sprtsm spr_u2533__u2501_/* $VF was: spr┳━ */(sprdye sprdye) {
      this.spr_u2019_ = sprdye;
      return this;
   }

   public sprtsm spr_u2525__u2476_/* $VF was: spr┥⑶ */(sprvhm sprvhm) {
      this.spr_u00B6_ = sprvhm;
      return this;
   }

   public sprtsm spr_u2120__u2476_/* $VF was: spr℠⑶ */(sprnbm sprnbm) {
      this.spr_u201C_ = sprnbm;
      return this;
   }

   public sprtsm spr_u2046__u2501_/* $VF was: spr⁆━ */(sprddm sprddm) {
      this.spr_u2020_ = sprddm;
      return this;
   }

   public sprtsm spr_u253D__u2501_/* $VF was: spr┽━ */(sprhgm sprhgm) {
      this.spr_u201D_ = sprhgm;
      return this;
   }

   public sprtsm spr_u244A__u2501_/* $VF was: spr⑊━ */(sprdye sprdye) {
      this.spr_u00A9_ = sprdye;
      return this;
   }

   private void spr_u258A__u2500_(sprrvm arg0, int arg1, boolean arg2, sprco arg3) {
      if (arg3 != null) {
         arg0.spr_u2153__u2502_(new sprycn((boolean)arg2, arg1, arg3));
      }

   }
}
