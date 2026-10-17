package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprspp implements sprcy {
   private spragp spr_u2031_;

   @Override
   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   @Override
   public boolean spr_u253F__u00A9_/* $VF was: spr┿© */(Object object) {
      object = sprovp.spr_u2589__u2529_/* $VF was: spr▉┩ */(object);
      if (!this.spr_u2031_.spr_u2444__u00A9_/* $VF was: spr⑄© */(object)) {
         return false;
      }

      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(object);
      return true;
   }

   

   public static com.spire.presentation.packages.sprspp spr_u215A__u2529_() {
      com.spire.presentation.packages.sprspp recoveredValue4 = new com.spire.presentation.packages.sprspp((com.spire.presentation.packages.spragp)((new com.spire.presentation.packages.spragp((java.util.Comparator)((com.spire.presentation.packages.sprztp.spr_u2031_))))));
      return (com.spire.presentation.packages.sprspp)(recoveredValue4);
   }

   public static com.spire.presentation.packages.sprspp spr_u25A0__u2522_() {
      com.spire.presentation.packages.sprspp recoveredValue4 = new com.spire.presentation.packages.sprspp((com.spire.presentation.packages.spragp)((new com.spire.presentation.packages.spragp((java.util.Comparator)((com.spire.presentation.packages.sprkrp.spr_u2031_))))));
      return (com.spire.presentation.packages.sprspp)(recoveredValue4);
   }

   @Override
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public Iterator iterator() {
      return this.spr_u2031_.spr_u2517__u251F_/* $VF was: spr┗┟ */().iterator();
   }

   @Override
   public boolean spr_u2444__u00A9_/* $VF was: spr⑄© */(Object object) {
      return this.spr_u2031_.spr_u2444__u00A9_/* $VF was: spr⑄© */(sprovp.spr_u2589__u2529_/* $VF was: spr▉┩ */(object));
   }

   @Override
   public boolean spr_u2122__u00AC_/* $VF was: spr™¬ */(Object object) {
      Object object1 = sprovp.spr_u2589__u2529_/* $VF was: spr▉┩ */(object);
      if (this.spr_u2031_.spr_u2444__u00A9_/* $VF was: spr⑄© */(object1)) {
         return false;
      }

      this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(object1, object);
      return true;
   }


   public sprspp() {
      super();
      com.spire.presentation.packages.spragp recoveredValue1 = new com.spire.presentation.packages.spragp();
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   private sprspp(com.spire.presentation.packages.spragp arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }
}
