package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprocb implements spry {
   private int spr_u00B6_;
   private SecureRandom spr_u201C_;
   private boolean spr_u2018_ = false;
   public static final String spr_u2020_ = "1.3.6.1.4.1.8301.3.1.3.4.2";
   private spreza spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public sprwnd spr_u2503_/* $VF was: spr┃ */() {
      if (!this.spr_u2018_) {
         this.spr_u252F__u2046_/* $VF was: spr┯⁆ */();
      }

      sprmpa sprmpa = new sprmpa(this.spr_u201D_, this.spr_u00B6_);
      sprxta sprxta = new sprxta(sprmpa, this.spr_u203C_, 'I', this.spr_u201C_);
      sprxta[] asprxta = new sprspa(sprmpa, sprxta).spr_u251E__u2020_/* $VF was: spr┞† */();
      sprjta sprjtaxx;
      sprroa sprroa = sprqra.spr_u2554__u2021_/* $VF was: spr╔‡ */(sprjtaxx = sprqra.spr_u2521__u2020_/* $VF was: spr┡† */(sprmpa, sprxta), this.spr_u201C_);
      sprjta sprjtax = sprroa.spr_u258B__u2020_/* $VF was: spr▋† */();
      sprkqa sprkqa = sprroa.spr_u2159__u2021_/* $VF was: spr⅙‡ */();
      sprjta sprjtaxx__local28_14;
      int i = (sprjtaxx__local28_14 = (sprjta)sprjtax.spr_u2557__u2046_/* $VF was: spr╗⁆ */()).spr_u2546__u2046_/* $VF was: spr╆⁆ */();
      sprzcb sprzcb = new sprzcb("1.3.6.1.4.1.8301.3.1.3.4.2", this.spr_u2031_, this.spr_u203C_, sprjtaxx__local28_14, this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */());
      sprlhb sprlhb = new sprlhb("1.3.6.1.4.1.8301.3.1.3.4.2", this.spr_u2031_, i, sprmpa, sprxta, sprkqa, sprjtaxx__local28_14, asprxta, this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */());
      return new sprwnd(sprzcb, sprlhb);
   }

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      this.spr_u2026_ = (spreza)sprccb;
      this.spr_u201C_ = new SecureRandom();
      this.spr_u201D_ = this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */().spr_u21AE__u2042_/* $VF was: spr↮⁂ */();
      this.spr_u2031_ = this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */().spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      this.spr_u203C_ = this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */().spr_u2449__u2046_/* $VF was: spr⑉⁆ */();
      this.spr_u00B6_ = this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */().spr_u2103__u2020_/* $VF was: spr℃† */();
      this.spr_u2018_ = true;
   }

   private void spr_u252F__u2046_() {
      com.spire.presentation.packages.spreza recoveredValue5 = new com.spire.presentation.packages.spreza((java.security.SecureRandom)((new java.security.SecureRandom())), (com.spire.presentation.packages.sprfcb)((new com.spire.presentation.packages.sprfcb())));
      com.spire.presentation.packages.spreza recoveredValue6 = recoveredValue5;
      ((com.spire.presentation.packages.sprocb)(this)).spr_u250D_((com.spire.presentation.packages.sprccb)(recoveredValue6));
      return;
   }
}
