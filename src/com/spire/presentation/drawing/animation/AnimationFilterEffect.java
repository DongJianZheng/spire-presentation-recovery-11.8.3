package com.spire.presentation.drawing.animation;

import com.spire.presentation.AppException;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.spragr;
import com.spire.presentation.packages.sprhdr;
import com.spire.presentation.packages.sprhwr;
import com.spire.presentation.packages.sprnez;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrun;
import com.spire.presentation.packages.sprtdr;
import java.lang.reflect.InvocationTargetException;

public class AnimationFilterEffect extends CommonBehavior {
   public FilterEffectSubtype spr_u2018_;
   public String spr_u2020_;
   public FilterEffectType spr_u2026_;
   public static spragp spr_u203C_ = new spragp();
   public static spragp spr_u201D_ = new spragp();
   public FilterRevealType spr_u2031_ = FilterRevealType.NONE;

   public void setType(FilterEffectType filtereffecttype) {
      this.spr_u2026_ = filtereffecttype;
   }

   public AnimationFilterEffect() {
      super(new sprhwr());
   }

   public FilterEffectType spr_u2547__u2539_/* $VF was: spr╇┹ */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         return FilterEffectType.NONE;
      }

      String a;
      int ax;
      if ((ax = (a = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s)).indexOf(40)) == -1) {
         return (FilterEffectType)spr_u203C_.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(spr_u203C_.spr_u3020__u2526_/* $VF was: spr〠┦ */(a));
      }

      a = a.substring(0, 0 + ax);
      return (FilterEffectType)spr_u203C_.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(spr_u203C_.spr_u3020__u2526_/* $VF was: spr〠┦ */(a));
   }

   public FilterEffectSubtype spr_u251E__u2539_/* $VF was: spr┞┹ */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         return FilterEffectSubtype.NONE;
      }

      String a;
      int ax;
      if ((ax = (a = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).replace(sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\\H^Q\u001b"), "")).indexOf(40)) == -1) {
         return FilterEffectSubtype.NONE;
      }

      int axx = a.indexOf(41);
      a = a.substring(ax + 1, ax + 1 + (axx - ax - 1));
      return (FilterEffectSubtype)spr_u201D_.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(spr_u201D_.spr_u3020__u2526_/* $VF was: spr〠┦ */(a));
   }

   public void setSubtype(FilterEffectSubtype filtereffectsubtype) {
      this.spr_u2018_ = filtereffectsubtype;
   }

   public FilterEffectSubtype getSubtype() {
      return this.spr_u2018_;
   }

   public FilterRevealType getReveal() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2022__u253A_/* $VF was: spr•┺ */(spragr spragr) throws AppException {
      sprhdr a = (sprhdr)spragr;
      this.spr_u2031_ = FilterRevealType.getFilterRevealTypeFromValue(a.spr_u2020_.spr_u2540_/* $VF was: spr╀ */());
      this.spr_u2020_ = a.spr_u2026_;
      this.spr_u2026_ = this.spr_u2547__u2539_/* $VF was: spr╇┹ */(a.spr_u203C_);
      this.spr_u2018_ = this.spr_u251E__u2539_/* $VF was: spr┞┹ */(a.spr_u203C_);
      super.spr_u2022__u253A_/* $VF was: spr•┺ */(spragr);
   }

   @Override
   public void spr_u253E__u253A_/* $VF was: spr┾┺ */(spragr[] aspragr) throws IllegalAccessException, InstantiationException, InvocationTargetException, AppException {
      boolean flag = false;
      aspragr[0] = new sprhdr();
      sprhdr a = (sprhdr)aspragr[0];
      a.spr_u2020_ = sprtdr.spr_u2247__u253A_/* $VF was: spr≇┺ */(this.spr_u2031_.getValue());
      a.spr_u2026_ = this.spr_u2020_;
      String s = "";
      sprhdr sprhdrx;
      if (this.spr_u2018_ == FilterEffectSubtype.NONE) {
         s = (String)spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u2026_);
         sprhdrx = a;
      } else {
         s = (String)spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u2026_) + '(' + (String)spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(this.spr_u2018_) + ')';
         sprhdrx = a;
      }

      sprhdrx.spr_u203C_ = s;
      super.spr_u253E__u253A_/* $VF was: spr┾┺ */(aspragr);
   }

   static {
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.NONE, "");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.BARN, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u00029\r"));
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.BLINDS, "blinds");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.BOX, sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("PRJ"));
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.CHECKERBOARD, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u000b.\u0000 \u00069\u0001$\u00029\u0007"));
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.CIRCLE, "circle");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.DIAMOND, "diamond");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.DISSOLVE, "dissolve");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.FADE, "fade");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.IMAGE, "image");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.PIXELATE, sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("M[EWQSIW"));
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.PLUS, "plus");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.RANDOM_BAR, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011*\r/\f&\u0001*\u0011"));
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.SLIDE, sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("AQ[YW"));
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.STRETCH, "stretch");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.STRIPS, "strips");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.WEDGE, "wedge");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.WHEEL, "wheel");
      spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.WIPE, "wipe");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.NONE, "");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.ACROSS, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u00009\f8\u0010"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.DOWN, "down");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.DOWN_LEFT, sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y]J\\qW[F"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.DOWN_RIGHT, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007$\u0014%1\"\u0004#\u0017"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.FROM_BOTTOM, sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("[@R_\u007f]IFR_"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.FROM_LEFT, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u0011$\u000e\u0007\u0006-\u0017"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.FROM_RIGHT, sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("TO]P`TUUF"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.FROM_TOP, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00059\f&7$\u0013"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.HORIZONTAL, "horizontal");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.IN, "in");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.IN_HORIZONTAL, sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\\u]O[G]SF\\^"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.IN_VERTICAL, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\r\u001d\u00069\u0017\"\u0000*\u000f"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.LEFT, "left");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.OUT, "out");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.OUT_HORIZONTAL, sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("]HFu]O[G]SF\\^"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.OUT_VERTICAL, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f>\u0017\u001d\u00069\u0017\"\u0000*\u000f"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.RIGHT, "right");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.SPOKES_1, "1");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.SPOKES_2, sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.SPOKES_3, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("P"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.SPOKES_4, sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.SPOKES_8, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("["));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.UP, "up");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.UP_LEFT, sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("HBqW[F"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.UP_RIGHT, sprnez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016;1\"\u0004#\u0017"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.VERTICAL, "vertical");
   }

   public sprhwr spr_u252A__u253A_/* $VF was: spr┪┺ */() {
      return (sprhwr)super.spr_u252A__u253A_/* $VF was: spr┪┺ */();
   }

   public void setReveal(FilterRevealType filterrevealtype) {
      this.spr_u2031_ = filterrevealtype;
   }

   public FilterEffectType getType() {
      return this.spr_u2026_;
   }
}
