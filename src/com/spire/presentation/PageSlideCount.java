package com.spire.presentation;

import com.spire.presentation.packages.sprtkc;
import com.spire.presentation.packages.sprvsq;
import recovery.build.EnumBase;

/** Explicit original enum-name calls and ordinals; EnumBase is compile-only. */
public final class PageSlideCount extends EnumBase<PageSlideCount> {
   private static final PageSlideCount[] spr_u201D_;
   public static final PageSlideCount One;
   public static final PageSlideCount Two;
   public static final PageSlideCount Six;
   private int spr_u2031_;
   public static final PageSlideCount Four;
   public static final PageSlideCount Three;
   public static final PageSlideCount Nine;

   static {
      One = new PageSlideCount(sprtkc.spr_u2156__u201C_("t5^"), 0, 1);
      Two = new PageSlideCount(sprvsq.spr_u2156__u201C_("w\u0014L"), 1, 2);
      Three = new PageSlideCount(sprtkc.spr_u2156__u201C_("o3I>^"), 2, 3);
      Four = new PageSlideCount(sprvsq.spr_u2156__u201C_("%L\u0016Q"), 3, 4);
      Six = new PageSlideCount(sprtkc.spr_u2156__u201C_("h2C"), 4, 6);
      Nine = new PageSlideCount(sprvsq.spr_u2156__u201C_("-J\rF"), 5, 9);
      spr_u201D_ = new PageSlideCount[]{One, Two, Three, Four, Six, Nine};
   }

   private PageSlideCount(String name, int ordinal, int value) {
      super(name, ordinal);
      this.spr_u2031_ = value;
   }

   public static PageSlideCount valueOf(String name) {
      return EnumBase.valueOf(PageSlideCount.class, name);
   }

   public static PageSlideCount[] values() {
      return spr_u201D_.clone();
   }

   public int getValue() {
      return this.spr_u2031_;
   }
}
