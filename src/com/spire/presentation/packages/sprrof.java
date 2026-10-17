package com.spire.presentation.packages;

import java.io.Serializable;
import java.util.Stack;

public class sprrof implements Serializable, Cloneable {
   private int spr_u201C_;
   private sprknf spr_u2018_;
   private final int spr_u2020_;
   private int spr_u2026_;
   private boolean spr_u203C_;
   private static final long spr_u201D_ = 1L;
   private boolean spr_u2031_;

   public void spr_u25CD__u222F_/* $VF was: spr◍∯ */(Stack<sprknf> stack, spraof spraof, byte[] abyte, byte[] abyte1, sprrqf sprrqf) {
      if (sprrqf == null) {
         throw new NullPointerException(sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u000eD2V\t_;S\u001eE\u001fD\t\u0017G\nZY\u000f[\u0016"));
      }

      if (!this.spr_u203C_ && this.spr_u2031_) {
         sprrqf = (sprrqf)new sprtsf()
            .spr_u2103__u222E_/* $VF was: spr℃∮ */(sprrqf.spr_u2592__u222F_/* $VF was: spr▒∯ */())
            .spr_u251C__u222F_/* $VF was: spr├∯ */(sprrqf.spr_u25D0__u222E_/* $VF was: spr◐∮ */())
            .spr_u2449__u222F_/* $VF was: spr⑉∯ */(this.spr_u201C_)
            .spr_u215B__u222F_/* $VF was: spr⅛∯ */(sprrqf.spr_u253C__u222F_/* $VF was: spr┼∯ */())
            .spr_u2156__u222E_/* $VF was: spr⅖∮ */(sprrqf.spr_u2242__u222F_/* $VF was: spr≂∯ */())
            .spr_u2582__u222F_/* $VF was: spr▂∯ */(sprrqf.spr_u258C__u222F_/* $VF was: spr▌∯ */())
            .spr_u2535__u2013_/* $VF was: spr┵– */();
         sprdjf sprdjf = (sprdjf)new sprhnf()
            .spr_u2103__u222E_/* $VF was: spr℃∮ */(sprrqf.spr_u2592__u222F_/* $VF was: spr▒∯ */())
            .spr_u251C__u222F_/* $VF was: spr├∯ */(sprrqf.spr_u25D0__u222E_/* $VF was: spr◐∮ */())
            .spr_u2026__u2242_/* $VF was: spr…≂ */(this.spr_u201C_)
            .spr_u2535__u2013_/* $VF was: spr┵– */();
         sprjqf sprjqf = (sprjqf)new sprxjf()
            .spr_u2103__u222E_/* $VF was: spr℃∮ */(sprrqf.spr_u2592__u222F_/* $VF was: spr▒∯ */())
            .spr_u251C__u222F_/* $VF was: spr├∯ */(sprrqf.spr_u25D0__u222E_/* $VF was: spr◐∮ */())
            .spr_u3180__u222F_/* $VF was: sprㆀ∯ */(this.spr_u201C_)
            .spr_u2535__u2013_/* $VF was: spr┵– */();
         spraof.spr_u2158__u222E_/* $VF was: spr⅘∮ */(spraof.spr_u2102__u222F_/* $VF was: sprℂ∯ */(abyte1, sprrqf), abyte);
         sprknf sprknfx = sprvkf.spr_u257C__u222F_/* $VF was: spr╼∯ */(spraof, spraof.spr_u250A__u222F_/* $VF was: spr┊∯ */(sprrqf), sprdjf);

         for (Stack stack1 = stack;
            !stack1.isEmpty()
               && ((sprknf)stack.peek()).spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() == sprknfx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               && ((sprknf)stack.peek()).spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() != this.spr_u2020_;
            stack1 = stack
         ) {
            sprjqf = (sprjqf)new sprxjf()
               .spr_u2103__u222E_/* $VF was: spr℃∮ */(sprjqf.spr_u2592__u222F_/* $VF was: spr▒∯ */())
               .spr_u251C__u222F_/* $VF was: spr├∯ */(sprjqf.spr_u25D0__u222E_/* $VF was: spr◐∮ */())
               .spr_u2109__u222F_/* $VF was: spr℉∯ */(sprjqf.spr_u258F__u222F_/* $VF was: spr▏∯ */())
               .spr_u3180__u222F_/* $VF was: sprㆀ∯ */((sprjqf.spr_u2327__u222F_/* $VF was: spr⌧∯ */() - 1) / 2)
               .spr_u2582__u222F_/* $VF was: spr▂∯ */(sprjqf.spr_u258C__u222F_/* $VF was: spr▌∯ */())
               .spr_u2535__u2013_/* $VF was: spr┵– */();
            sprknfx = sprvkf.spr_u25A5__u222F_/* $VF was: spr▥∯ */(spraof, (sprknf)stack.pop(), sprknfx, sprjqf);
            sprknfx = new sprknf(sprknfx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 1, sprknfx.spr_u2540_/* $VF was: spr╀ */());
            sprjqf = (sprjqf)new sprxjf()
               .spr_u2103__u222E_/* $VF was: spr℃∮ */(sprjqf.spr_u2592__u222F_/* $VF was: spr▒∯ */())
               .spr_u251C__u222F_/* $VF was: spr├∯ */(sprjqf.spr_u25D0__u222E_/* $VF was: spr◐∮ */())
               .spr_u2109__u222F_/* $VF was: spr℉∯ */(sprjqf.spr_u258F__u222F_/* $VF was: spr▏∯ */() + 1)
               .spr_u3180__u222F_/* $VF was: sprㆀ∯ */(sprjqf.spr_u2327__u222F_/* $VF was: spr⌧∯ */())
               .spr_u2582__u222F_/* $VF was: spr▂∯ */(sprjqf.spr_u258C__u222F_/* $VF was: spr▌∯ */())
               .spr_u2535__u2013_/* $VF was: spr┵– */();
         }

         sprrof sprrof;
         if (this.spr_u2018_ == null) {
            sprrof = this;
            this.spr_u2018_ = sprknfx;
         } else if (this.spr_u2018_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() == sprknfx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
            sprjqf = (sprjqf)new sprxjf()
               .spr_u2103__u222E_/* $VF was: spr℃∮ */(sprjqf.spr_u2592__u222F_/* $VF was: spr▒∯ */())
               .spr_u251C__u222F_/* $VF was: spr├∯ */(sprjqf.spr_u25D0__u222E_/* $VF was: spr◐∮ */())
               .spr_u2109__u222F_/* $VF was: spr℉∯ */(sprjqf.spr_u258F__u222F_/* $VF was: spr▏∯ */())
               .spr_u3180__u222F_/* $VF was: sprㆀ∯ */((sprjqf.spr_u2327__u222F_/* $VF was: spr⌧∯ */() - 1) / 2)
               .spr_u2582__u222F_/* $VF was: spr▂∯ */(sprjqf.spr_u258C__u222F_/* $VF was: spr▌∯ */())
               .spr_u2535__u2013_/* $VF was: spr┵– */();
            sprknf sprknfx__local78_20 = sprvkf.spr_u25A5__u222F_/* $VF was: spr▥∯ */(spraof, this.spr_u2018_, sprknfx, sprjqf);
            sprknfx__local78_20 = new sprknf(this.spr_u2018_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 1, sprknfx__local78_20.spr_u2540_/* $VF was: spr╀ */());
            this.spr_u2018_ = sprknfx__local78_20;
            sprjqf = (sprjqf)new sprxjf()
               .spr_u2103__u222E_/* $VF was: spr℃∮ */(sprjqf.spr_u2592__u222F_/* $VF was: spr▒∯ */())
               .spr_u251C__u222F_/* $VF was: spr├∯ */(sprjqf.spr_u25D0__u222E_/* $VF was: spr◐∮ */())
               .spr_u2109__u222F_/* $VF was: spr℉∯ */(sprjqf.spr_u258F__u222F_/* $VF was: spr▏∯ */() + 1)
               .spr_u3180__u222F_/* $VF was: sprㆀ∯ */(sprjqf.spr_u2327__u222F_/* $VF was: spr⌧∯ */())
               .spr_u2582__u222F_/* $VF was: spr▂∯ */(sprjqf.spr_u258C__u222F_/* $VF was: spr▌∯ */())
               .spr_u2535__u2013_/* $VF was: spr┵– */();
            sprrof = this;
         } else {
            stack.push(sprknfx);
            sprrof = this;
         }

         if (sprrof.spr_u2018_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() == this.spr_u2020_) {
            this.spr_u203C_ = true;
         } else {
            this.spr_u2026_ = sprknfx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            this.spr_u201C_++;
         }
      } else {
         throw new IllegalStateException(
            sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000\u0005\b\u0005\u0015\u0004\u0003\bF\u0003\u0014L\b\u0003\u0012L\u000f\u0002\u000f\u0018\u000f\r\n\u0005\u001c\t\u0002"
            )
         );
      }
   }

   public void spr_u25A5__u222E_/* $VF was: spr▥∮ */(int i) {
      this.spr_u2018_ = null;
      this.spr_u2026_ = this.spr_u2020_;
      this.spr_u201C_ = i;
      this.spr_u2031_ = true;
      this.spr_u203C_ = false;
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_ && !this.spr_u203C_ ? this.spr_u2026_ : Integer.MAX_VALUE;
   }

   public int spr_u25A8__u222E_/* $VF was: spr▨∮ */() {
      return this.spr_u201C_;
   }

   public sprrof spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      sprrof sprrof = new sprrof(this.spr_u2020_);
      sprrof.spr_u2018_ = this.spr_u2018_;
      sprrof.spr_u2026_ = this.spr_u2026_;
      sprrof.spr_u201C_ = this.spr_u201C_;
      sprrof.spr_u2031_ = this.spr_u2031_;
      sprrof.spr_u203C_ = this.spr_u203C_;
      return sprrof;
   }

   public boolean spr_u257A__u222F_/* $VF was: spr╺∯ */() {
      return this.spr_u203C_;
   }

   public sprrof(int i) {
      this.spr_u2020_ = i;
      this.spr_u2031_ = false;
      this.spr_u203C_ = false;
   }

   public sprknf spr_u252D__u222F_/* $VF was: spr┭∯ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u222B__u2242_/* $VF was: spr∫≂ */() {
      return this.spr_u2031_;
   }

   public void spr_u2326__u2242_/* $VF was: spr⌦≂ */(sprknf sprknf) {
      this.spr_u2018_ = sprknf;
      this.spr_u2026_ = sprknf.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (this.spr_u2026_ == this.spr_u2020_) {
         this.spr_u203C_ = true;
      }
   }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprrof recoveredValue0 = ((com.spire.presentation.packages.sprrof)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
