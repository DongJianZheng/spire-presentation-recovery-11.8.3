package com.spire.presentation.packages;

import java.util.ArrayList;

public final class sprisr implements sprkq {
   private spriyr spr_u203C_;
   private ArrayList spr_u201D_ ;
   private sprour spr_u2031_;

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public void spr_u2019__u2544_/* $VF was: spr’╄ */(sprour sprour) {
      if (sprour != this.spr_u2031_) {
         try {
            this.spr_u2031_ = null != sprour ? sprour.spr_u233E__u2544_/* $VF was: spr⌾╄ */() : null;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public void spr_u257F__u2543_/* $VF was: spr╿╃ */(spriyr spriyr) {
      if (spriyr != this.spr_u203C_) {
         this.spr_u203C_ = null != spriyr ? spriyr.spr_u233E__u2544_/* $VF was: spr⌾╄ */() : null;
      }
   }

   public com.spire.presentation.packages.sprisr spr_u233E__u2544_() {
      com.spire.presentation.packages.sprisr recoveredValue1 = new com.spire.presentation.packages.sprisr((com.spire.presentation.packages.sprisr)(this));
      return (com.spire.presentation.packages.sprisr)(recoveredValue1);
   }

   public sprmur[] spr_u21A1__u2544_/* $VF was: spr↡╄ */() {
      ArrayList arraylist = this.spr_u201D_;
      sprmur[] asprmur = new sprmur[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprmur[])arraylist.toArray(asprmur);
   }

   

   public sprour spr_u25A5__u251F_/* $VF was: spr▥┟ */() {
      return this.spr_u2031_;
   }

   public spriyr spr_u2023__u2544_/* $VF was: spr‣╄ */() {
      return this.spr_u203C_;
   }

   public void spr_u203C__u2543_/* $VF was: spr‼╃ */(sprmur sprmur) {
      if (null == sprmur) {
         throw new NullPointerException(sprwfq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[2W#}\"A"));
      }

      this.spr_u201D_.add(sprmur.spr_u233E__u2544_/* $VF was: spr⌾╄ */());
   }


   private sprisr(com.spire.presentation.packages.sprisr arg0) {
      super();
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprour recoveredValue2 = ((com.spire.presentation.packages.sprisr)(arg0)).spr_u2031_;
      ((com.spire.presentation.packages.sprisr)(this)).spr_u2019__u2544_((com.spire.presentation.packages.sprour)(recoveredValue2));
      com.spire.presentation.packages.spriyr recoveredValue3 = ((com.spire.presentation.packages.sprisr)(arg0)).spr_u203C_;
      ((com.spire.presentation.packages.sprisr)(this)).spr_u257F__u2543_((com.spire.presentation.packages.spriyr)(recoveredValue3));
      java.util.ArrayList recoveredValue4 = ((com.spire.presentation.packages.sprisr)(arg0)).spr_u201D_;
      java.util.Iterator recoveredValue5 = ((java.lang.Iterable)(recoveredValue4)).iterator();
      java.util.Iterator recoveredValue6 = recoveredValue5;
      java.util.Iterator recoveredValue7 = (java.util.Iterator)(recoveredValue5);
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Iterator)(recoveredValue7)).hasNext();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue6)).next();
            com.spire.presentation.packages.sprmur recoveredValue11 = (com.spire.presentation.packages.sprmur)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.sprmur recoveredValue12 = recoveredValue11;
            java.util.ArrayList recoveredValue13 = ((com.spire.presentation.packages.sprisr)(this)).spr_u201D_;
            com.spire.presentation.packages.sprmur recoveredValue14 = ((com.spire.presentation.packages.sprmur)(recoveredValue12)).spr_u233E__u2544_();
            boolean recoveredValue15 = ((java.util.ArrayList)(recoveredValue13)).add((java.lang.Object)(recoveredValue14));
            java.util.Iterator recoveredValue16 = (java.util.Iterator)(recoveredValue6);
            recoveredValue7 = recoveredValue16;
            continue looprecoveredValue8;
         }
      }
   }

   public sprisr() {
      super();
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprour recoveredValue3 = new com.spire.presentation.packages.sprour();
      this.spr_u2031_ = recoveredValue3;
      return;
   }
}
