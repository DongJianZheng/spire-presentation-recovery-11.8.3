package com.spire.presentation.packages;

public final class sprtis extends sprlfs {
   private boolean spr_u203C_;
   private sprfat spr_u201D_;
   private sprfat spr_u2031_ ;

      public sprtis(com.spire.presentation.packages.sprfat arg0, com.spire.presentation.packages.sprfat arg1, boolean arg2) {
      super();
      com.spire.presentation.packages.sprfat recoveredValue1 = new com.spire.presentation.packages.sprfat((float)(0.0F), (float)(0.0F), (float)(0.0F), (float)(0.0F));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprfat recoveredValue3 = new com.spire.presentation.packages.sprfat((float)(0.0F), (float)(0.0F), (float)(0.0F), (float)(0.0F));
      this.spr_u201D_ = recoveredValue3;
      ((com.spire.presentation.packages.sprtis)(this)).spr_u250A__u2547_((com.spire.presentation.packages.sprfat)(arg0));
      ((com.spire.presentation.packages.sprtis)(this)).spr_u2509__u2547_((com.spire.presentation.packages.sprfat)(arg1));
      ((com.spire.presentation.packages.sprtis)(this)).spr_u2476__u2547_((boolean)(arg2));
      return;
   }


   public boolean spr_u2533__u2557_/* $VF was: spr┳╗ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprlfs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprtis(this.spr_u2031_, this.spr_u201D_, this.spr_u203C_);
   }

   public sprfat spr_u258A__u2547_/* $VF was: spr▊╇ */() {
      return this.spr_u201D_;
   }

   public void spr_u2476__u2547_/* $VF was: spr⑶╇ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public void spr_u250A__u2547_/* $VF was: spr┊╇ */(sprfat sprfat) {
      if (this.spr_u2031_ != sprfat) {
         if (sprfat == null) {
            throw new NullPointerException("value");
         }

         this.spr_u2031_ = sprfat.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      }
   }

   public void spr_u2509__u2547_/* $VF was: spr┉╇ */(sprfat sprfat) {
      if (this.spr_u201D_ != sprfat) {
         if (sprfat == null) {
            throw new NullPointerException("value");
         }

         this.spr_u201D_ = sprfat.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      }
   }

   public sprfat spr_u2535__u2557_/* $VF was: spr┵╗ */() {
      return this.spr_u2031_;
   }
}
