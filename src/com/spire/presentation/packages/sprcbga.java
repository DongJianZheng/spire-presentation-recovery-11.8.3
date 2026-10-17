package com.spire.presentation.packages;

import java.nio.CharBuffer;
import java.nio.charset.CoderResult;

public class sprcbga {
   public static final boolean spr_u2026_ = !sprhhga.class.desiredAssertionStatus();

   private CoderResult spr_u203C_ = CoderResult.UNDERFLOW;
   private int spr_u201D_;
   private boolean spr_u2031_;

   public int spr_u322F__u20E0__u2042__uFEFF__u2014_/* $VF was: spr㈯⃠⁂﻿— */(char i, CharBuffer charbuffer) {
      if (sprhhga.spr_u2021__u203B__uFEFF__u2014_/* $VF was: spr‡※﻿— */(i)) {
         if (!charbuffer.hasRemaining()) {
            this.spr_u203C_ = CoderResult.UNDERFLOW;
            return -1;
         } else {
            char c0;
            if (sprhhga.spr_u257A__u2042__uFEFF__u2014_/* $VF was: spr╺⁂﻿— */(c0 = charbuffer.get())) {
               this.spr_u201D_ = sprhhga.spr_u25CF__u2042__uFEFF__u2014_/* $VF was: spr●⁂﻿— */((char)i, c0);
               this.spr_u2031_ = true;
               this.spr_u203C_ = null;
               return this.spr_u201D_;
            } else {
               this.spr_u203C_ = CoderResult.malformedForLength(1);
               return -1;
            }
         }
      } else if (sprhhga.spr_u257A__u2042__uFEFF__u2014_/* $VF was: spr╺⁂﻿— */(i)) {
         this.spr_u203C_ = CoderResult.malformedForLength(1);
         return -1;
      } else {
         this.spr_u201D_ = i;
         this.spr_u2031_ = false;
         this.spr_u203C_ = null;
         return this.spr_u201D_;
      }
   }

   public CoderResult spr_u232D__u203B__uFEFF__u2014_/* $VF was: spr⌭※﻿— */() {
      if (!spr_u2026_ && this.spr_u203C_ == null) {
         throw new AssertionError();
      } else {
         return this.spr_u203C_;
      }
   }

   public boolean spr_u258E__u2042__uFEFF__u2014_/* $VF was: spr▎⁂﻿— */() {
      if (!spr_u2026_ && this.spr_u203C_ != null) {
         throw new AssertionError();
      } else {
         return this.spr_u2031_;
      }
   }

   public CoderResult spr_u2541__u2042__uFEFF__u2014_/* $VF was: spr╁⁂﻿— */() {
      if (!spr_u2026_ && this.spr_u203C_ != null) {
         throw new AssertionError();
      } else {
         return CoderResult.unmappableForLength(this.spr_u2031_ ? 2 : 1);
      }
   }

   public int spr_u2518__u203B__uFEFF__u2014_/* $VF was: spr┘※﻿— */() {
      if (!spr_u2026_ && this.spr_u203C_ != null) {
         throw new AssertionError();
      } else {
         return this.spr_u201D_;
      }
   }

   public int spr_u244A__u21A1_/* $VF was: spr⑊↡ */() {
      if (!spr_u2026_ && this.spr_u203C_ != null) {
         throw new AssertionError();
      } else {
         return this.spr_u2031_ ? 2 : 1;
      }
   }

   public int spr_u2510__u2042__uFEFF__u2014_/* $VF was: spr┐⁂﻿— */(char i, char[] achar, int j, int k) {
      if (!spr_u2026_ && achar[j] != i) {
         throw new AssertionError();
      }

      if (sprhhga.spr_u2021__u203B__uFEFF__u2014_/* $VF was: spr‡※﻿— */(i)) {
         if (k - j < 2) {
            this.spr_u203C_ = CoderResult.UNDERFLOW;
            return -1;
         } else {
            char c0;
            if (sprhhga.spr_u257A__u2042__uFEFF__u2014_/* $VF was: spr╺⁂﻿— */(c0 = achar[j + 1])) {
               this.spr_u201D_ = sprhhga.spr_u25CF__u2042__uFEFF__u2014_/* $VF was: spr●⁂﻿— */((char)i, c0);
               this.spr_u2031_ = true;
               this.spr_u203C_ = null;
               return this.spr_u201D_;
            } else {
               this.spr_u203C_ = CoderResult.malformedForLength(1);
               return -1;
            }
         }
      } else if (sprhhga.spr_u257A__u2042__uFEFF__u2014_/* $VF was: spr╺⁂﻿— */(i)) {
         this.spr_u203C_ = CoderResult.malformedForLength(1);
         return -1;
      } else {
         this.spr_u201D_ = i;
         this.spr_u2031_ = false;
         this.spr_u203C_ = null;
         return this.spr_u201D_;
      }
   }
}
