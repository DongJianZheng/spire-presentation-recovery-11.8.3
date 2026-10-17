package com.spire.presentation.packages;

public final class sprdks extends sprcls {
   private sprwds spr_u2018_;
   private sprxks spr_u2020_;
   private sprvqs spr_u2026_;
   private long spr_u203C_;
   private sprbes spr_u201D_;
   private boolean spr_u2031_ ;

   

   public void spr_u250C__u2557_/* $VF was: spr┌╗ */(sprwds sprwds) {
      if (this.spr_u2018_ != sprwds) {
         this.spr_u2018_ = null != sprwds ? sprwds.spr_u233E__u2544_/* $VF was: spr⌾╄ */() : null;
      }
   }

   public sprxks spr_u215A__u2547_/* $VF was: spr⅚╇ */() {
      return this.spr_u2020_;
   }

   public sprbes spr_u2585__u2539_/* $VF was: spr▅┹ */() {
      return this.spr_u201D_;
   }

   public sprvqs spr_u2529__u2545_/* $VF was: spr┩╅ */() {
      return this.spr_u2026_;
   }

   public long spr_u2327__u253A_/* $VF was: spr⌧┺ */() {
      return this.spr_u203C_;
   }

   public boolean spr_uFE3C__u253A_/* $VF was: spr︼┺ */() {
      return this.spr_u2031_;
   }

   public sprwds spr_u2516__u2557_/* $VF was: spr┖╗ */() {
      return this.spr_u2018_;
   }

   public void spr_u2517__u2557_/* $VF was: spr┗╗ */(long i) {
      this.spr_u203C_ = i;
   }

   public void spr_u2538__u2557_/* $VF was: spr┸╗ */(sprbes sprbes) {
      this.spr_u201D_ = sprbes;
   }

   @Override
   public com.spire.presentation.packages.sprcls spr_u233E__u2544_() {
      com.spire.presentation.packages.sprdks recoveredValue1 = new com.spire.presentation.packages.sprdks((com.spire.presentation.packages.sprdks)(this));
      return (com.spire.presentation.packages.sprcls)(recoveredValue1);
   }

   public void spr_u2520__u2547_/* $VF was: spr┠╇ */(sprxks sprxks) {
      if (this.spr_u2020_ != sprxks) {
         this.spr_u2020_ = null != sprxks ? sprxks.spr_u233E__u2544_/* $VF was: spr⌾╄ */() : null;
      }
   }

   public void spr_u2595__u2547_/* $VF was: spr▕╇ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }


   public sprdks(java.lang.String arg0) {
      super();
      this.spr_u2031_ = ((1 & 1) != 0);
      com.spire.presentation.packages.sprvqs recoveredValue1 = new com.spire.presentation.packages.sprvqs((java.lang.String)(arg0));
      this.spr_u2026_ = recoveredValue1;
      return;
   }

   private sprdks(com.spire.presentation.packages.sprdks arg0) {
      super();
      this.spr_u2031_ = ((1 & 1) != 0);
      long recoveredValue0 = ((com.spire.presentation.packages.sprdks)(arg0)).spr_u2327__u253A_();
      ((com.spire.presentation.packages.sprdks)(this)).spr_u2517__u2557_((long)(recoveredValue0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprdks)(arg0)).spr_uFE3C__u253A_();
      ((com.spire.presentation.packages.sprdks)(this)).spr_u2595__u2547_((boolean)(recoveredValue1));
      com.spire.presentation.packages.sprvqs recoveredValue2 = ((com.spire.presentation.packages.sprdks)(arg0)).spr_u2026_;
      com.spire.presentation.packages.sprvqs recoveredValue3 = ((com.spire.presentation.packages.sprvqs)(recoveredValue2)).spr_u233E__u2544_();
      this.spr_u2026_ = recoveredValue3;
      com.spire.presentation.packages.sprbes recoveredValue4 = ((com.spire.presentation.packages.sprdks)(arg0)).spr_u2585__u2539_();
      ((com.spire.presentation.packages.sprdks)(this)).spr_u2538__u2557_((com.spire.presentation.packages.sprbes)(recoveredValue4));
      com.spire.presentation.packages.sprxks recoveredValue5 = ((com.spire.presentation.packages.sprdks)(arg0)).spr_u215A__u2547_();
      ((com.spire.presentation.packages.sprdks)(this)).spr_u2520__u2547_((com.spire.presentation.packages.sprxks)(recoveredValue5));
      com.spire.presentation.packages.sprwds recoveredValue6 = ((com.spire.presentation.packages.sprdks)(arg0)).spr_u2516__u2557_();
      ((com.spire.presentation.packages.sprdks)(this)).spr_u250C__u2557_((com.spire.presentation.packages.sprwds)(recoveredValue6));
      return;
   }
}
