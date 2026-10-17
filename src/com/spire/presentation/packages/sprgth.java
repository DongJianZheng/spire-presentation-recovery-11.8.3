package com.spire.presentation.packages;

public class sprgth {
   private int spr_u201D_;
   public static final sprgth spr_u2031_ = new sprgth(33023);

   

   public boolean spr_u2553__u2030_/* $VF was: spr╓‰ */() {
      return this.spr_u201D_ == spr_u2031_.spr_u201D_;
   }

   public void spr_u233C__u233C_/* $VF was: spr⌼⌼ */(sprgth sprgth) {
      this.spr_u201D_ = this.spr_u201D_ | sprgth.spr_u2526__u2030_/* $VF was: spr┦‰ */();
   }

   

   public com.spire.presentation.packages.sprgth spr_u2530__u233C_(com.spire.presentation.packages.sprgth arg0) {
      com.spire.presentation.packages.sprgth recoveredValue1 = new com.spire.presentation.packages.sprgth();
      com.spire.presentation.packages.sprgth recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprgth recoveredValue7 = new com.spire.presentation.packages.sprgth((int)((((this.spr_u201D_) & (((com.spire.presentation.packages.sprgth)(arg0)).spr_u2526__u2030_())))));
      ((com.spire.presentation.packages.sprgth)(recoveredValue2)).spr_u233C__u233C_((com.spire.presentation.packages.sprgth)(recoveredValue7));
      return (com.spire.presentation.packages.sprgth)(recoveredValue2);
   }

   public int spr_u2526__u2030_/* $VF was: spr┦‰ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u2440__u233C_/* $VF was: spr⑀⌼ */(sprgth sprgth) {
      return (this.spr_u201D_ | sprgth.spr_u2526__u2030_/* $VF was: spr┦‰ */() ^ this.spr_u201D_) != 0;
   }


   public sprgth() {
      this((int)(0));
      return;
   }

   public sprgth(com.spire.presentation.packages.sprxfm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprxfm)(arg0)).spr_u25A1__u201C_();
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private sprgth(int arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }
}
