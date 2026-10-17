package com.spire.presentation.packages;

public class sprdog {
   public static final sprdog spr_u201D_ = new sprdog(33023);
   private int spr_u2031_;

   public boolean spr_u2553__u2030_/* $VF was: spr╓‰ */() {
      return this.spr_u2031_ == spr_u201D_.spr_u2031_;
   }

   public int spr_u2526__u2030_/* $VF was: spr┦‰ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u00AC__u2327_/* $VF was: spr¬⌧ */(sprdog sprdog) {
      return (this.spr_u2031_ | sprdog.spr_u2526__u2030_/* $VF was: spr┦‰ */() ^ this.spr_u2031_) != 0;
   }

   

   

   public void spr_u257B__u2327_/* $VF was: spr╻⌧ */(sprdog sprdog) {
      this.spr_u2031_ = this.spr_u2031_ | sprdog.spr_u2526__u2030_/* $VF was: spr┦‰ */();
   }

   public com.spire.presentation.packages.sprdog spr_u2046__u2327_(com.spire.presentation.packages.sprdog arg0) {
      com.spire.presentation.packages.sprdog recoveredValue1 = new com.spire.presentation.packages.sprdog();
      com.spire.presentation.packages.sprdog recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprdog recoveredValue7 = new com.spire.presentation.packages.sprdog((int)((((this.spr_u2031_) & (((com.spire.presentation.packages.sprdog)(arg0)).spr_u2526__u2030_())))));
      ((com.spire.presentation.packages.sprdog)(recoveredValue2)).spr_u257B__u2327_((com.spire.presentation.packages.sprdog)(recoveredValue7));
      return (com.spire.presentation.packages.sprdog)(recoveredValue2);
   }


   public sprdog(com.spire.presentation.packages.sprxfm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprxfm)(arg0)).spr_u25A1__u201C_();
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   public sprdog() {
      this((int)(0));
      return;
   }

   private sprdog(int arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }
}
