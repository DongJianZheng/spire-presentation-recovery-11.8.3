package com.spire.presentation.packages;

public class sprbbaa {
   private sprbaaa[][] spr_u201D_;
   private boolean[] spr_u2031_;

      public boolean spr_u2512__u25A1_(com.spire.presentation.packages.sprwvn arg0, com.spire.presentation.packages.sprwvn arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
      com.spire.presentation.packages.sprbaaa[][] recoveredValue1 = ((com.spire.presentation.packages.sprbbaa)(this)).spr_u201D_;
      int recoveredValue2 = recoveredValue1.length;
      if (!(recoveredValue0 >= recoveredValue2)) {
         return ((0 & 1) != 0);
      }
      com.spire.presentation.packages.sprbaaa[][] recoveredValue3 = ((com.spire.presentation.packages.sprbbaa)(this)).spr_u201D_;
      com.spire.presentation.packages.sprbaaa[][] recoveredValue4 = ((com.spire.presentation.packages.sprbbaa)(this)).spr_u201D_;
      int recoveredValue5 = recoveredValue4.length;
      int recoveredValue6 = (recoveredValue5 - 1);
      com.spire.presentation.packages.sprbaaa[] recoveredValue7 = recoveredValue3[recoveredValue6];
      int recoveredValue8 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
      int recoveredValue9 = (recoveredValue8 - 1);
      java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue9));
      com.spire.presentation.packages.sprwwz recoveredValue11 = (com.spire.presentation.packages.sprwwz)((java.lang.Object)(recoveredValue10));
      int recoveredValue12 = ((com.spire.presentation.packages.sprwvn)(arg1)).size();
      int recoveredValue13 = (recoveredValue12 - 1);
      java.lang.Object recoveredValue14 = ((com.spire.presentation.packages.sprwvn)(arg1)).get((int)(recoveredValue13));
      com.spire.presentation.packages.sprwvn recoveredValue15 = (com.spire.presentation.packages.sprwvn)((java.lang.Object)(recoveredValue14));
      boolean recoveredValue16 = com.spire.presentation.packages.sprbbaa.spr_u2531__u25A0_((com.spire.presentation.packages.sprbaaa[])(recoveredValue7), (com.spire.presentation.packages.sprwwz)(recoveredValue11), (com.spire.presentation.packages.sprwvn)(recoveredValue15));
      if (!((recoveredValue16 ? 1 : 0) != 0)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue17 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
      int recoveredValue18 = (recoveredValue17 - 2);
      int recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprbaaa[][] recoveredValue20 = ((com.spire.presentation.packages.sprbbaa)(this)).spr_u201D_;
      int recoveredValue21 = recoveredValue20.length;
      int recoveredValue22 = (recoveredValue21 - 2);
      int recoveredValue23 = recoveredValue22;
      int recoveredValue24 = (int)(recoveredValue19);
      int recoveredValue25 = (int)(recoveredValue23);
      int recoveredValue26 = (int)(recoveredValue22);
      looprecoveredValue27: while (true) {
         if (recoveredValue26 < 0) {
            if (!(recoveredValue25 <= 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         } else {
            if (recoveredValue25 > recoveredValue24) {
               if (!(recoveredValue25 <= 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprbaaa[][] recoveredValue28 = ((com.spire.presentation.packages.sprbbaa)(this)).spr_u201D_;
               com.spire.presentation.packages.sprbaaa[] recoveredValue29 = recoveredValue28[recoveredValue25];
               java.lang.Object recoveredValue30 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue24));
               com.spire.presentation.packages.sprwwz recoveredValue31 = (com.spire.presentation.packages.sprwwz)((java.lang.Object)(recoveredValue30));
               java.lang.Object recoveredValue32 = ((com.spire.presentation.packages.sprwvn)(arg1)).get((int)(recoveredValue24));
               com.spire.presentation.packages.sprwvn recoveredValue33 = (com.spire.presentation.packages.sprwvn)((java.lang.Object)(recoveredValue32));
               boolean recoveredValue34 = com.spire.presentation.packages.sprbbaa.spr_u2531__u25A0_((com.spire.presentation.packages.sprbaaa[])(recoveredValue29), (com.spire.presentation.packages.sprwwz)(recoveredValue31), (com.spire.presentation.packages.sprwvn)(recoveredValue33));
               if ((recoveredValue34 ? 1 : 0) == 0) {
                  boolean[] recoveredValue35 = ((com.spire.presentation.packages.sprbbaa)(this)).spr_u2031_;
                  boolean recoveredValue36 = recoveredValue35[recoveredValue25];
                  if (!((recoveredValue36 ? 1 : 0) == 0)) {
                     return ((0 & 1) != 0);
                  }
                  int recoveredValue37 = recoveredValue24 + (-1);
                  int recoveredValue38 = (int)(recoveredValue37);
                  int recoveredValue39 = (int)(recoveredValue25);
                  int recoveredValue40 = (int)(recoveredValue25);
                  recoveredValue24 = recoveredValue38;
                  recoveredValue25 = recoveredValue39;
                  recoveredValue26 = recoveredValue40;
                  continue looprecoveredValue27;
               } else {
                  int recoveredValue41 = recoveredValue24 + (-1);
                  int recoveredValue42 = recoveredValue25 + (-1);
                  int recoveredValue43 = (int)(recoveredValue41);
                  int recoveredValue44 = (int)(recoveredValue42);
                  int recoveredValue45 = (int)(recoveredValue42);
                  recoveredValue24 = recoveredValue43;
                  recoveredValue25 = recoveredValue44;
                  recoveredValue26 = recoveredValue45;
                  continue looprecoveredValue27;
               }
            }
         }
      }
   }


   public sprbbaa(sprbaaa[][] asprbaaa, boolean[] aboolean) {
      this.spr_u201D_ = asprbaaa;
      this.spr_u2031_ = aboolean;
   }


    private static  boolean spr_u2531__u25A0_(sprbaaa[] selectorSequence, sprwwz element, sprwvn previousSiblings) {
        int a;
        if (!selectorSequence[selectorSequence.length - 1].spr_u251F__u25A1_(element)) {
            return false;
        }
        if (selectorSequence.length == 1) {
            return true;
        }
        if (previousSiblings == null || previousSiblings.size() - 1 < selectorSequence.length) {
            return false;
        }
        int n = a = 0;
        while (n < selectorSequence.length - 1) {
            sprwvn sprwvn2 = previousSiblings;
            if (!selectorSequence[selectorSequence.length - 1 - a].spr_u251F__u25A1_((sprwwz)sprwvn2.get(sprwvn2.size() - 1))) {
                return false;
            }
            n = ++a;
        }
        return true;
    }
}
