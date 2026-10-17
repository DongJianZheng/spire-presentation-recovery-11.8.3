package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class sprtul<T> implements sprug<T>, sprse<T> {
   private Collection<T> spr_u2031_;

   @Override
   public Iterator<T> iterator() {
      return this.spr_u2159_/* $VF was: spr⅙ */(null).iterator();
   }

   public sprtul(Collection<T> collection) {
      this.spr_u2031_ = new ArrayList<>(collection);
   }

   @Override
   public java.util.Collection<T> spr_u2159_(com.spire.presentation.packages.sprhd<T> arg0) {
      if (arg0 != null) {
         java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
         java.util.ArrayList recoveredValue2 = recoveredValue1;
         java.util.Collection recoveredValue3 = ((com.spire.presentation.packages.sprtul)(this)).spr_u2031_;
         java.util.Iterator recoveredValue4 = ((java.util.Collection)(recoveredValue3)).iterator();
         java.util.Iterator recoveredValue5 = recoveredValue4;
         looprecoveredValue6: while (true) {
            boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
            if ((recoveredValue7 ? 1 : 0) == 0) {
               return (java.util.Collection<T>)((java.util.Collection)(recoveredValue2));
            } else {
               java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue5)).next();
               java.lang.Object recoveredValue9 = recoveredValue8;
               boolean recoveredValue10 = ((com.spire.presentation.packages.sprhd)(arg0)).spr_u2021_((java.lang.Object)(recoveredValue9));
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  continue looprecoveredValue6;
               } else {
                  boolean recoveredValue11 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue9));
                  continue looprecoveredValue6;
               }
            }
         }
      } else {
         java.util.ArrayList recoveredValue14 = new java.util.ArrayList((java.util.Collection)((((com.spire.presentation.packages.sprtul)(this)).spr_u2031_)));
         return (java.util.Collection<T>)((java.util.Collection)(recoveredValue14));
      }
   }
}
