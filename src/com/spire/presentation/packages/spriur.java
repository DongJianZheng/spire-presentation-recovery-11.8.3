package com.spire.presentation.packages;

public final class spriur extends sprswr implements sprcba {
   private spruss spr_u203C_ = new spruss();
   private spryxr spr_u201D_ = new spryxr(0.0, 0.0);
   private sprdxr spr_u2031_ = new sprdxr(0.0, 0.0);

   public void spr_u2592__u2544_/* $VF was: spr▒╄ */(spryxr spryxr) {
      if (null == spryxr) {
         throw new NullPointerException("value");
      }

      this.spr_u201D_ = spryxr.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public void spr_u253E__u2544_/* $VF was: spr┾╄ */(sprdxr sprdxr) {
      if (sprdxr == null) {
         throw new NullPointerException("value");
      }

      this.spr_u2031_ = sprdxr.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   @Override
   public int spr_u250C__u00AE_/* $VF was: spr┌® */() {
      return this.spr_u203C_.spr_u250C__u00AE_/* $VF was: spr┌® */();
   }

   @Override
   public sprswr[] spr_u00AC__u00AE_/* $VF was: spr¬® */() {
      return this.spr_u203C_.spr_u00AC__u00AE_/* $VF was: spr¬® */();
   }

   @Override
   public boolean spr_u25D0__u00AE_/* $VF was: spr◐® */(sprswr sprswr) {
      return this.spr_u203C_.spr_u25D0__u00AE_/* $VF was: spr◐® */(sprswr);
   }

   public spryxr spr_u2588__u2544_/* $VF was: spr█╄ */() {
      return this.spr_u201D_;
   }

   public void spr_u222B__u2545_/* $VF was: spr∫╅ */(sprswr sprswr) {
      this.spr_u203C_.spr_u2541__u2547_/* $VF was: spr╁╇ */(sprswr);
      this.spr_u2592__u2545_/* $VF was: spr▒╅ */();
   }

   public sprdxr spr_u2527__u2544_/* $VF was: spr┧╄ */() {
      return this.spr_u2031_;
   }

   public sprhfa spr_u21C7__u2018_/* $VF was: spr⇇‘ */() {
      return this.spr_u203C_;
   }

   public spriur(sprlqs sprlqs, spriur spriur) {
      super(sprlqs, spriur);
   }

   @Override
   public void spr_u251C__u2545_/* $VF was: spr├╅ */(sprqns sprqns, sprsrs sprsrs) throws Exception {
      sprsrs sprsrsx = this.spr_u2042_/* $VF was: spr⁂ */();
      if (null != sprsrs) {
         (sprsrsx = this.spr_u2042_/* $VF was: spr⁂ */().spr_u233E__u2544_/* $VF was: spr⌾╄ */()).spr_uFE3C__u2545_/* $VF was: spr︼╅ */(sprsrs);
      }

      sprswr[] a;
      int i = (a = this.spr_u203C_.spr_u00AC__u00AE_/* $VF was: spr¬® */()).length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprswr sprswr = a[ax];
         ax++;
         sprswr.spr_u251C__u2545_/* $VF was: spr├╅ */(sprqns, sprsrsx);
      }
   }

   private void spr_u2592__u2545_() {
      java.lang.UnsupportedOperationException recoveredValue1 = new java.lang.UnsupportedOperationException();
      throw recoveredValue1;
   }
}
