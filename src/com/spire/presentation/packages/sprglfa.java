package com.spire.presentation.packages;

import java.util.Comparator;

public class sprglfa implements Comparator<sprovfa> {
      public int spr_u258A__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprovfa arg0, com.spire.presentation.packages.sprovfa arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprovfa)(arg1)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprovfa)(arg0)).spr_u2031_;
      int recoveredValue2 = (recoveredValue0 - recoveredValue1);
      return (int)(recoveredValue2);
   }

   @Override
   public int compare(sprovfa left, sprovfa right) { return this.spr_u258A__u201C__uFEFF__u2014_(left, right); }

   private sprglfa() {
      super();
   }

   public sprglfa(com.spire.presentation.packages.sprtnfa arg0) {
      this();
   }
}
