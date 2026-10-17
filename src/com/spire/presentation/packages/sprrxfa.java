package com.spire.presentation.packages;

import java.nio.CharBuffer;
import java.nio.charset.CoderResult;

public class sprrxfa {
   public static final boolean spr_u2031_ = !sprhhga.class.desiredAssertionStatus();

   private CoderResult spr_u201D_ = CoderResult.OVERFLOW;

   public int spr_u2013__u203B__uFEFF__u2014_/* $VF was: spr–※﻿— */(int i, int j, CharBuffer charbuffer) {
      if (i <= 65535) {
         if (sprhhga.spr_u2515__u203B__uFEFF__u2014_/* $VF was: spr┕※﻿— */(i)) {
            this.spr_u201D_ = CoderResult.malformedForLength(j);
            return -1;
         } else if (charbuffer.remaining() < 1) {
            this.spr_u201D_ = CoderResult.OVERFLOW;
            return -1;
         } else {
            charbuffer.put((char)i);
            this.spr_u201D_ = null;
            return 1;
         }
      } else {
         if (i < 65536) {
            this.spr_u201D_ = CoderResult.malformedForLength(j);
            return -1;
         }

         if (i <= 1114111) {
            if (charbuffer.remaining() < 2) {
               this.spr_u201D_ = CoderResult.OVERFLOW;
               return -1;
            } else {
               charbuffer.put(sprhhga.spr_u2519__u203B__uFEFF__u2014_/* $VF was: spr┙※﻿— */(i));
               charbuffer.put(sprhhga.spr_u250D__u2042__uFEFF__u2014_/* $VF was: spr┍⁂﻿— */(i));
               this.spr_u201D_ = null;
               return 2;
            }
         } else {
            this.spr_u201D_ = CoderResult.unmappableForLength(j);
            return -1;
         }
      }
   }

   public CoderResult spr_u232D__u203B__uFEFF__u2014_/* $VF was: spr⌭※﻿— */() {
      if (!spr_u2031_ && this.spr_u201D_ == null) {
         throw new AssertionError();
      } else {
         return this.spr_u201D_;
      }
   }

   public int spr_u2504__u203B__uFEFF__u2014_/* $VF was: spr┄※﻿— */(int i, int j, char[] achar, int k, int l) {
      if (i <= 65535) {
         if (sprhhga.spr_u2515__u203B__uFEFF__u2014_/* $VF was: spr┕※﻿— */(i)) {
            this.spr_u201D_ = CoderResult.malformedForLength(j);
            return -1;
         } else if (l - k < 1) {
            this.spr_u201D_ = CoderResult.OVERFLOW;
            return -1;
         } else {
            achar[k] = (char)i;
            this.spr_u201D_ = null;
            return 1;
         }
      } else {
         if (i < 65536) {
            this.spr_u201D_ = CoderResult.malformedForLength(j);
            return -1;
         }

         if (i <= 1114111) {
            if (l - k < 2) {
               this.spr_u201D_ = CoderResult.OVERFLOW;
               return -1;
            } else {
               achar[k] = sprhhga.spr_u2519__u203B__uFEFF__u2014_/* $VF was: spr┙※﻿— */(i);
               achar[k + 1] = sprhhga.spr_u250D__u2042__uFEFF__u2014_/* $VF was: spr┍⁂﻿— */(i);
               this.spr_u201D_ = null;
               return 2;
            }
         } else {
            this.spr_u201D_ = CoderResult.unmappableForLength(j);
            return -1;
         }
      }
   }
}
