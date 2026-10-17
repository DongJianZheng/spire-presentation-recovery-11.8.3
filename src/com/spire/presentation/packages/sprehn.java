package com.spire.presentation.packages;

@sprtea
public final class sprehn extends sprenn {
   private String spr_u2026_;
   private boolean spr_u203C_;
   private String spr_u201D_;
   private String spr_u2031_;

   public String spr_u250A__u2509_/* $VF was: spr┊┉ */() {
      return this.spr_u2026_;
   }

   public String spr_u201D__u2509_/* $VF was: spr”┉ */() {
      return this.spr_u2031_;
   }

   

   public boolean spr_u2527__u2019_/* $VF was: spr┧’ */() {
      return this.spr_u203C_;
   }

   @Override
   public com.spire.presentation.packages.sprenn spr_u322E__u20DE__u2013_() {
      com.spire.presentation.packages.sprehn recoveredValue6 = new com.spire.presentation.packages.sprehn((com.spire.presentation.packages.sprgeja)((super.spr_u2339__u2509_())), (boolean)((((com.spire.presentation.packages.sprehn)(this)).spr_u2527__u2019_())), (java.lang.String)((((com.spire.presentation.packages.sprehn)(this)).spr_u2504__u21C7_())), (java.lang.String)((((com.spire.presentation.packages.sprehn)(this)).spr_u201D__u2509_())), (java.lang.String)((((com.spire.presentation.packages.sprehn)(this)).spr_u250A__u2509_())));
      int recoveredValue7 = super.spr_u2103__u2509_();
      ((com.spire.presentation.packages.sprehn)(recoveredValue6)).spr_u2022__u250A_((int)(recoveredValue7));
      return (com.spire.presentation.packages.sprenn)(recoveredValue6);
   }

   

   @Override
   public int spr_u201C__u250A_/* $VF was: spr“┊ */() {
      return 0;
   }

   public String spr_u2504__u21C7_/* $VF was: spr┄⇇ */() {
      return this.spr_u201D_;
   }

   


   public sprehn(com.spire.presentation.packages.sprgeja arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3) {
      super((com.spire.presentation.packages.sprgeja)(arg0));
      boolean recoveredValue0 = com.spire.presentation.packages.sprrup.spr_u2122__u2522_((java.lang.String)(arg1));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         this.spr_u203C_ = ((0 & 1) != 0);
         this.spr_u201D_ = arg1;
         this.spr_u2031_ = arg2;
         this.spr_u2026_ = arg3;
         return;
      } else {
         this.spr_u203C_ = ((1 & 1) != 0);
         java.lang.String recoveredValue1 = ((java.lang.String)(arg1)).substring((int)(1));
         java.lang.String recoveredValue2 = com.spire.presentation.packages.sprwln.spr_u2531__u250B_((java.lang.String)(recoveredValue1));
         this.spr_u201D_ = recoveredValue2;
         this.spr_u2031_ = arg2;
         this.spr_u2026_ = arg3;
         return;
      }
   }

   private sprehn(com.spire.presentation.packages.sprgeja arg0, boolean arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4) {
      super((com.spire.presentation.packages.sprgeja)(arg0));
      this.spr_u203C_ = arg1;
      this.spr_u201D_ = arg2;
      this.spr_u2031_ = arg3;
      this.spr_u2026_ = arg4;
      return;
   }

   public sprehn(com.spire.presentation.packages.sprgeja arg0, java.lang.String arg1, java.lang.String arg2) {
      this((com.spire.presentation.packages.sprgeja)(arg0), (java.lang.String)(arg1), (java.lang.String)(arg2), (java.lang.String)(null));
      return;
   }

   public sprehn(com.spire.presentation.packages.sprgeja arg0, java.lang.String arg1) {
      java.lang.String recoveredValue0 = "";
      this((com.spire.presentation.packages.sprgeja)(arg0), (java.lang.String)(arg1), (java.lang.String)(recoveredValue0), (java.lang.String)(null));
      return;
   }
}
