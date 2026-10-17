package com.spire.presentation.packages;

public class sprasb {
   private int spr_u201D_;
   public static final sprasb spr_u2031_ = new sprasb(33023);

   public com.spire.presentation.packages.sprasb spr_u250A__u2031_(com.spire.presentation.packages.sprasb arg0) {
      com.spire.presentation.packages.sprasb recoveredValue1 = new com.spire.presentation.packages.sprasb();
      com.spire.presentation.packages.sprasb recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprasb recoveredValue7 = new com.spire.presentation.packages.sprasb((int)((((this.spr_u201D_) & (((com.spire.presentation.packages.sprasb)(arg0)).spr_u2526__u2030_())))));
      ((com.spire.presentation.packages.sprasb)(recoveredValue2)).spr_u252E__u2030_((com.spire.presentation.packages.sprasb)(recoveredValue7));
      return (com.spire.presentation.packages.sprasb)(recoveredValue2);
   }

   

   

   public boolean spr_u2553__u2030_/* $VF was: spr╓‰ */() {
      return this.spr_u201D_ == spr_u2031_.spr_u201D_;
   }

   public int spr_u2526__u2030_/* $VF was: spr┦‰ */() {
      return this.spr_u201D_;
   }

   public void spr_u252E__u2030_/* $VF was: spr┮‰ */(sprasb sprasb) {
      this.spr_u201D_ = this.spr_u201D_ | sprasb.spr_u2526__u2030_/* $VF was: spr┦‰ */();
   }

   public boolean spr_u3028__u2030_/* $VF was: spr〨‰ */(sprasb sprasb) {
      return (this.spr_u201D_ | sprasb.spr_u2526__u2030_/* $VF was: spr┦‰ */() ^ this.spr_u201D_) != 0;
   }


   public sprasb() {
      this((int)(0));
      return;
   }

   public sprasb(com.spire.presentation.packages.sprbae arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbae)(arg0)).spr_u25A1__u201C_();
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private sprasb(int arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }
}
