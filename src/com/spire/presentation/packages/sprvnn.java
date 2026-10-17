package com.spire.presentation.packages;

@sprtea
public class sprvnn implements spryx {
   private sprwbp spr_u2031_;

   public sprvnn(sprwbp sprwbp) {
      this.spr_u2031_ = new sprwbp(
         sprwbp.spr_u2026__u00A9_/* $VF was: spr…© */(), sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */(), sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */(), sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */()
      );
   }

   public void spr_u2026__u2506_/* $VF was: spr…┆ */(Object object) {
      sprmqja sprmqja = (sprmqja)object;
      this.spr_u2031_ = new sprwbp(
         sprmqja.spr_u2026__u00A9_/* $VF was: spr…© */() & 255,
         sprmqja.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() & 255,
         sprmqja.spr_u2584__u2020_/* $VF was: spr▄† */() & 255,
         sprmqja.spr_u2512__u00AC_/* $VF was: spr┒¬ */() & 255
      );
   }

   @Override
   public Object spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      return this.spr_u2031_.spr_u2031__u2520_/* $VF was: spr‱┠ */();
   }

   @Override
   public byte spr_u252E__u00AC_/* $VF was: spr┮¬ */() {
      return (byte)this.spr_u2031_.spr_u2026__u00A9_/* $VF was: spr…© */();
   }

   public sprvnn() {
      this.spr_u2031_ = sprwbp.spr_u2508_;
   }

   public sprvnn(byte i, byte j, byte k) {
      this.spr_u2031_ = sprwbp.spr_u2581__u2528_/* $VF was: spr▁┨ */(i & 0xFF, j & 0xFF, k & 0xFF);
   }

   @Override
   public void spr_u252E__u00A9_/* $VF was: spr┮© */(byte i) {
      this.spr_u2031_ = new sprwbp(i & 0xFF, this.spr_u2031_);
   }

   public byte spr_u2512__u00AC_/* $VF was: spr┒¬ */() {
      return (byte)this.spr_u2031_.spr_u2512__u00AC_/* $VF was: spr┒¬ */();
   }

   public byte spr_u2584__u2020_/* $VF was: spr▄† */() {
      return (byte)this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */();
   }

   @Override
   public spryx spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprvnn sprvnn = new sprvnn(this.spr_u2557__uFE3C_/* $VF was: spr╗︼ */(), this.spr_u2584__u2020_/* $VF was: spr▄† */(), this.spr_u2512__u00AC_/* $VF was: spr┒¬ */());
      sprvnn.spr_u252E__u00A9_/* $VF was: spr┮© */(this.spr_u252E__u00AC_/* $VF was: spr┮¬ */());
      return sprvnn;
   }

   public byte spr_u2557__uFE3C_/* $VF was: spr╗︼ */() {
      return (byte)this.spr_u2031_.spr_u2557__uFE3C_/* $VF was: spr╗︼ */();
   }

   public sprvnn(byte i, byte j, byte k, byte l) {
      this.spr_u2031_ = sprwbp.spr_u2579__u2527_/* $VF was: spr╹┧ */(i & 0xFF, j & 0xFF, k & 0xFF, l & 0xFF);
   }
}
