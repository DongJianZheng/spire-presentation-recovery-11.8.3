package com.spire.presentation.packages;

public final class sprgms implements sprkq {
   private spryxr spr_u2020_ = new spryxr(0.0, 0.0);
   private boolean spr_u2026_;
   private boolean spr_u203C_;
   private sprdxr spr_u201D_ = new sprdxr(0.0, 0.0);
   private double spr_u2031_;

   public sprdxr spr_u215A__u2543_/* $VF was: spr⅚╃ */() {
      return this.spr_u201D_;
   }

   public void spr_u222F__u2557_/* $VF was: spr∯╗ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public spryxr spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u2020_;
   }

   public boolean spr_u233E__u2557_/* $VF was: spr⌾╗ */() {
      return this.spr_u203C_;
   }

   public double spr_u250C__u00B6_/* $VF was: spr┌¶ */() {
      return this.spr_u2031_;
   }

   public sprgms spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return (sprgms)this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }

   public sprgms(spryxr spryxr, sprdxr sprdxr) {
      this(spryxr, sprdxr, 0.0, false, false);
   }

   public sprgms(spryxr spryxr, sprdxr sprdxr, double d0, boolean i, boolean j) {
      this.spr_u203C_ = (boolean)i;
      this.spr_u2026_ = (boolean)j;
      this.spr_u2031_ = d0;
      this.spr_u2513__u2547_/* $VF was: spr┓╇ */(spryxr);
      this.spr_u253B__u2557_/* $VF was: spr┻╗ */(sprdxr);
   }

   public void spr_u21C7__u253F_/* $VF was: spr⇇┿ */(double d0) {
      this.spr_u2031_ = d0 % 2.16E7;
   }

   public sprgms() {
      this(new spryxr(0.0, 0.0), new sprdxr(0.0, 0.0));
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprgms(this.spr_u2020_, this.spr_u201D_, this.spr_u2031_, this.spr_u203C_, this.spr_u2026_);
   }

   public void spr_u2513__u2547_/* $VF was: spr┓╇ */(spryxr spryxr) {
      if (null == spryxr) {
         throw new NullPointerException("value");
      }

      this.spr_u2020_ = spryxr.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public boolean spr_u2545__u2547_/* $VF was: spr╅╇ */() {
      return this.spr_u2026_;
   }

   public sprfqja spr_u2547__u2547_/* $VF was: spr╇╇ */() {
      sprfqja sprfqja = new sprfqja(this.spr_u203C_ ? -1.0F : 1.0F, 0.0F, 0.0F, this.spr_u2026_ ? -1.0F : 1.0F, 0.0F, 0.0F);
      if (0.0 != this.spr_u2031_) {
         sprfqja.spr_uFE34__u2520_/* $VF was: spr︴┠ */((float)(this.spr_u2031_ / 60000.0));
      }

      return sprfqja;
   }

   public void spr_u2519__u2557_/* $VF was: spr┙╗ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public void spr_u253B__u2557_/* $VF was: spr┻╗ */(sprdxr sprdxr) {
      if (null == sprdxr) {
         throw new NullPointerException("value");
      }

      this.spr_u201D_ = sprdxr.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }
}
