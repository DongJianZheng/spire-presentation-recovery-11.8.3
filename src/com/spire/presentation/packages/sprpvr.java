package com.spire.presentation.packages;

public class sprpvr extends sprvjn {
   private String spr_u2020_;
   private int spr_u2026_;
   private String spr_u203C_;
   private sprgeja spr_u201D_ ;
   private boolean spr_u2031_;

   public boolean spr_u257E__u2542_/* $VF was: spr╾╂ */() {
      return this.spr_u2031_;
   }

   public int spr_u2103__u2509_/* $VF was: spr℃┉ */() {
      return this.spr_u2026_;
   }

   public String spr_u201D__u2509_/* $VF was: spr”┉ */() {
      return this.spr_u203C_;
   }

   

   public String spr_u2504__u21C7_/* $VF was: spr┄⇇ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2591__u2509_/* $VF was: spr░┉ */(sprsmn sprsmn) {
      throw new sprrdia();
   }

   public void spr_u2502__u2509_/* $VF was: spr│┉ */(sprgeja sprgeja) {
      this.spr_u201D_ = sprgeja;
   }

   public com.spire.presentation.packages.sprpvr spr_u2122__u2042_() {
      com.spire.presentation.packages.sprpvr recoveredValue5 = new com.spire.presentation.packages.sprpvr((com.spire.presentation.packages.sprgeja)((this.spr_u201D_)), (boolean)((this.spr_u2031_)), (java.lang.String)((this.spr_u2020_)), (java.lang.String)((this.spr_u203C_)));
      int recoveredValue6 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprpvr)(recoveredValue5)).spr_u2022__u250A_((int)(recoveredValue6));
      return (com.spire.presentation.packages.sprpvr)(recoveredValue5);
   }

   public sprgeja spr_u2339__u2509_/* $VF was: spr⌹┉ */() {
      return this.spr_u201D_;
   }

   public void spr_u2022__u250A_/* $VF was: spr•┊ */(int i) {
      this.spr_u2026_ = i;
   }

   

   public void spr_u2326__u2542_/* $VF was: spr⌦╂ */(String s) {
      this.spr_u2020_ = s;
   }


   public sprpvr(com.spire.presentation.packages.sprgeja arg0, java.lang.String arg1) {
      super();
      com.spire.presentation.packages.sprgeja recoveredValue0 = com.spire.presentation.packages.sprgeja.spr_u2031_;
      this.spr_u201D_ = recoveredValue0;
      this.spr_u201D_ = arg0;
      boolean recoveredValue1 = com.spire.presentation.packages.sprrup.spr_u2122__u2522_((java.lang.String)(arg1));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         this.spr_u2031_ = ((0 & 1) != 0);
         this.spr_u2020_ = arg1;
         return;
      } else {
         this.spr_u2031_ = ((1 & 1) != 0);
         java.lang.String recoveredValue2 = ((java.lang.String)(arg1)).substring((int)(1));
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprwln.spr_u2531__u250B_((java.lang.String)(recoveredValue2));
         this.spr_u2020_ = recoveredValue3;
         return;
      }
   }

   public sprpvr(com.spire.presentation.packages.sprgeja arg0, java.lang.String arg1, java.lang.String arg2) {
      super();
      com.spire.presentation.packages.sprgeja recoveredValue0 = com.spire.presentation.packages.sprgeja.spr_u2031_;
      this.spr_u201D_ = recoveredValue0;
      this.spr_u201D_ = arg0;
      boolean recoveredValue1 = com.spire.presentation.packages.sprrup.spr_u2122__u2522_((java.lang.String)(arg1));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         this.spr_u2031_ = ((0 & 1) != 0);
         this.spr_u2020_ = arg1;
         this.spr_u203C_ = arg2;
         return;
      } else {
         this.spr_u2031_ = ((1 & 1) != 0);
         java.lang.String recoveredValue2 = ((java.lang.String)(arg1)).substring((int)(1));
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprwln.spr_u2531__u250B_((java.lang.String)(recoveredValue2));
         this.spr_u2020_ = recoveredValue3;
         this.spr_u203C_ = arg2;
         return;
      }
   }

   private sprpvr(com.spire.presentation.packages.sprgeja arg0, boolean arg1, java.lang.String arg2, java.lang.String arg3) {
      super();
      com.spire.presentation.packages.sprgeja recoveredValue0 = com.spire.presentation.packages.sprgeja.spr_u2031_;
      this.spr_u201D_ = recoveredValue0;
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u2020_ = arg2;
      this.spr_u203C_ = arg3;
      return;
   }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprpvr recoveredValue0 = ((com.spire.presentation.packages.sprpvr)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
