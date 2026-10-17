package com.spire.presentation.packages;

import java.util.Comparator;

public class sprovfa implements Comparator<sprovfa> {
   public int spr_u201D_;
   public int spr_u2031_;

      public int spr_u258A__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprovfa arg0, com.spire.presentation.packages.sprovfa arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprovfa)(arg0)).spr_u201D_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprovfa)(arg1)).spr_u201D_;
      int recoveredValue2 = (recoveredValue0 - recoveredValue1);
      return (int)(recoveredValue2);
   }

   @Override
   public int compare(sprovfa left, sprovfa right) { return this.spr_u258A__u201C__uFEFF__u2014_(left, right); }

   private sprovfa() {
      super();
   }

   public sprovfa(com.spire.presentation.packages.sprtnfa arg0) {
      this();
   }
}
