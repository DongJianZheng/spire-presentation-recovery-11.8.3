package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprtjn extends sprsmn {
   private sprww spr_u2031_;

      public void spr_u2512__u2507_(com.spire.presentation.packages.sprson arg0) {
      try {
         com.spire.presentation.packages.sprhhn recoveredValue2 = new com.spire.presentation.packages.sprhhn((byte[])((((com.spire.presentation.packages.sprson)(arg0)).spr_u2013__u2508_())));
         com.spire.presentation.packages.sprhhn recoveredValue3 = recoveredValue2;
         java.util.Iterator recoveredValue17;
         tryExitrecoveredValue4: {
   try {
            com.spire.presentation.packages.sprww recoveredValue5 = ((com.spire.presentation.packages.sprtjn)(this)).spr_u2031_;
            java.util.Iterator recoveredValue6 = ((java.lang.Iterable)(recoveredValue5)).iterator();
            java.util.Iterator recoveredValue7 = recoveredValue6;
            java.util.Iterator recoveredValue8 = (java.util.Iterator)(recoveredValue6);
            looprecoveredValue9: while (true) {
               boolean recoveredValue10 = ((java.util.Iterator)(recoveredValue8)).hasNext();
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  ((com.spire.presentation.packages.sprhhn)(recoveredValue3)).spr_u2109__u2509_();
                  byte[] recoveredValue11 = ((com.spire.presentation.packages.sprhhn)(recoveredValue3)).spr_u2013__u2508_();
                  ((com.spire.presentation.packages.sprson)(arg0)).spr_uFE3B__u2509_((byte[])(recoveredValue11));
                  recoveredValue17 = (java.util.Iterator)(recoveredValue7);
                  break tryExitrecoveredValue4;
               } else {
                  java.lang.Object recoveredValue13 = ((java.util.Iterator)(recoveredValue7)).next();
                  com.spire.presentation.packages.spruon recoveredValue14 = (com.spire.presentation.packages.spruon)((java.lang.Object)(recoveredValue13));
                  ((com.spire.presentation.packages.spruon)(recoveredValue14)).spr_u215F__u2509_((com.spire.presentation.packages.sprhhn)(recoveredValue3));
                  java.util.Iterator recoveredValue15 = (java.util.Iterator)(recoveredValue7);
                  recoveredValue8 = recoveredValue15;
                  continue looprecoveredValue9;
               }
            }
         } catch (java.lang.Throwable recoveredValue16) {
            if (recoveredValue3 == null) {
               throw recoveredValue16;
            } else {
               ((com.spire.presentation.packages.sprhhn)(recoveredValue3)).spr_u215D__u2122_();
               throw recoveredValue16;
            }
         }
         }
         if (!(recoveredValue3 == null)) {
            ((com.spire.presentation.packages.sprhhn)(recoveredValue3)).spr_u215D__u2122_();
            return;
         }
         return;
      } catch (java.lang.Exception recoveredValue18) {
         byte[] recoveredValue19 = com.spire.presentation.packages.sprsto.spr_u2509__u251B_();
         ((com.spire.presentation.packages.sprson)(arg0)).spr_uFE3B__u2509_((byte[])(recoveredValue19));
         ((com.spire.presentation.packages.sprson)(arg0)).spr_u203C__u250A_((com.spire.presentation.packages.sprtqo)(null));
         return;
      }
   }


   public static void spr_u224B__u2509_(com.spire.presentation.packages.sprvjn arg0, com.spire.presentation.packages.sprww arg1) {
      if (arg1 == null) {
         return;
      } else {
         int recoveredValue0 = ((com.spire.presentation.packages.sprww)(arg1)).size();
         if (recoveredValue0 != 0) {
            com.spire.presentation.packages.sprtjn recoveredValue2 = new com.spire.presentation.packages.sprtjn((com.spire.presentation.packages.sprww)(arg1));
            com.spire.presentation.packages.sprtjn recoveredValue3 = recoveredValue2;
            ((com.spire.presentation.packages.sprvjn)(arg0)).spr_u2591__u2509_((com.spire.presentation.packages.sprsmn)(recoveredValue3));
            return;
         } else {
            return;
         }
      }
   }

   @Override
   public void spr_u2449__u2508_/* $VF was: spr⑉┈ */(sprxln sprxln) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((spruon)iterator.next()).spr_u2020__u2509_/* $VF was: spr†┉ */(sprxln);
      }
   }

   @Override
   public void spr_u224C__u2508_/* $VF was: spr≌┈ */(sprthn sprthn) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((spruon)iterator.next()).spr_uFE34__u250A_/* $VF was: spr︴┊ */(sprthn);
      }
   }

   public static void spr_u2533__u2509_(com.spire.presentation.packages.sprvjn arg0, com.spire.presentation.packages.spruon arg1) {
      if (arg1 != null) {
         com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn((int)(1));
         com.spire.presentation.packages.sprwvn recoveredValue2 = recoveredValue1;
         int recoveredValue3 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue1), (java.lang.Object)(arg1));
         com.spire.presentation.packages.sprtjn recoveredValue5 = new com.spire.presentation.packages.sprtjn((com.spire.presentation.packages.sprww)(recoveredValue2));
         com.spire.presentation.packages.sprtjn recoveredValue6 = recoveredValue5;
         ((com.spire.presentation.packages.sprvjn)(arg0)).spr_u2591__u2509_((com.spire.presentation.packages.sprsmn)(recoveredValue6));
         return;
      } else {
         return;
      }
   }


   private sprtjn(com.spire.presentation.packages.sprww arg0) {
      super();
      if (arg0 != null) {
         this.spr_u2031_ = arg0;
         return;
      } else {
         java.lang.NullPointerException recoveredValue1 = new java.lang.NullPointerException();
         throw recoveredValue1;
      }
   }
}
