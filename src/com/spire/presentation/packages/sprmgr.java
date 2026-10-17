package com.spire.presentation.packages;

public class sprmgr extends sprfmq {
   private long spr_u203C_;
   private spruyq spr_u201D_;
   private Object spr_u2031_ = new Object();

   @Override
   public double spr_u2247__u00AE_/* $VF was: spr≇® */() {
      return this.spr_u2476__u00AE_/* $VF was: spr⑶® */().spr_u2031_;
   }

   @Override
   public int spr_u2506__u252E_/* $VF was: spr┆┮ */(sprver sprver) {
      sprdfr a;
      return (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprver, sprdfr.class)) != null ? a.spr_u2540_/* $VF was: spr╀ */() : sprver.hashCode();
   }

   @Override
   public sprtar spr_u2476__u00AE_/* $VF was: spr⑶® */() {
      return this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u2327_;
   }

   @Override
   public long spr_u2158__u00AE_/* $VF was: spr⅘® */() {
      sprmgr sprmgr;
      if (this.spr_u203C_ == 0L) {
         synchronized (this.spr_u2031_) {
            if (this.spr_u203C_ == 0L) {
               this.spr_u203C_ = (long)(1.0 / this.spr_u222E__u00AE_/* $VF was: spr∮® */().spr_u2026__u00A9_/* $VF was: spr…© */());
            }
         }

         sprmgr = this;
      } else {
         sprmgr = this;
      }

      return sprmgr.spr_u203C_;
   }

   @Override
   public double spr_u2446__u00AE_/* $VF was: spr⑆® */(sprver sprver) {
      double a;
      sprqxq ax;
      return (a = super.spr_u2446__u00AE_/* $VF was: spr⑆® */(sprver)) == 0.0 && (ax = this.spr_u201D_.spr_u21A0__u00AE_/* $VF was: spr↠® */(sprver)) != null
         ? ax.spr_u2557__u2538_/* $VF was: spr╗┸ */()
         : a;
   }

   public sprovq spr_uFE3B__u2538_/* $VF was: spr︻┸ */(sprver sprver) {
      int i;
      sprmgr sprmgr;
      if (sprver instanceof sprdfr) {
         i = ((sprdfr)sprver).spr_u2540_/* $VF was: spr╀ */();
         sprmgr = this;
      } else {
         i = this.spr_u201D_.spr_u257C__u2538_/* $VF was: spr╼┸ */(((sprzzq)sprver).spr_u2540_/* $VF was: spr╀ */());
         sprmgr = this;
      }

      spracr spracr = sprmgr.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */();
      byte a;
      if (this.spr_u201D_.spr_u00AE__u2538_/* $VF was: spr®┸ */() != null
         && this.spr_u201D_.spr_u00AE__u2538_/* $VF was: spr®┸ */().length != 0
         && ((a = this.spr_u201D_.spr_u215A__u252C_/* $VF was: spr⅚┬ */().spr_u233C__u2539_/* $VF was: spr⌼┹ */().spr_u2042__u2538_/* $VF was: spr⁂┸ */(i)) & 255)
            < this.spr_u201D_.spr_u00AE__u2538_/* $VF was: spr®┸ */().length) {
         spracr = this.spr_u201D_.spr_u00AE__u2538_/* $VF was: spr®┸ */()[a & 0xFF];
      }

      if (spracr != this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */() && spracr.spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u232C_ != null) {
         return this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u232C_ != null
            ? spracr.spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u232C_.spr_u25D1__u252C_/* $VF was: spr◑┬ */(this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u232C_)
            : spracr.spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u232C_;
      } else {
         return this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u232C_ != null
            ? this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u232C_
            : sprjer.spr_u2326_;
      }
   }

   @Override
   public double spr_u2526__u00AE_/* $VF was: spr┦® */() {
      return this.spr_u2476__u00AE_/* $VF was: spr⑶® */().spr_u203C_;
   }

   @Override
   public sprovq spr_u222E__u00AE_/* $VF was: spr∮® */() {
      sprovq sprovq = sprjer.spr_u2326_;
      if (this.spr_u201D_.spr_u00AE__u2538_/* $VF was: spr®┸ */() != null && this.spr_u201D_.spr_u00AE__u2538_/* $VF was: spr®┸ */().length > 0) {
         if (this.spr_u201D_.spr_u00AE__u2538_/* $VF was: spr®┸ */()[0].spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u232C_ != null) {
            return this.spr_u201D_.spr_u00AE__u2538_/* $VF was: spr®┸ */()[0].spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u232C_;
         }
      } else if (this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u232C_ != null) {
         sprovq = this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u232C_;
      }

      return sprovq;
   }

   public sprmgr(spruyq spruyq) {
      this.spr_u201D_ = spruyq;
   }
}
