package com.spire.presentation.packages;

import java.awt.Color;

public class sprzwfa {
   public int spr_u2013_;
   public static final int spr_uFEFF__u2014_ = 5;
   public static final int spr_u00AC_ = 3;
   public static final int spr_uFE3B_ = 0;
   public static final int spr_u203B_ = 1;
   public static final int spr_u00A7_ = 3;
   public static final int spr_u2046_ = 9;
   public static final int spr_u2122_ = 5;
   public static final int spr_u2021_ = 4;
   public static final int spr_u2022_ = 7;
   public Color spr_u00AE_;
   public static final int spr_u00A9_ = 0;
   public static final int spr_u2019_ = 1;
   public static final int spr_u00B6_ = 2;
   public static final int spr_u201C_ = 6;
   public static final sprzwfa spr_u2018_ = new sprzwfa();
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 8;
   public static final int spr_u203C_ = 2;
   public int spr_u201D_;
   public static final int spr_u2031_ = 1;

   static {
      spr_u2018_.spr_u201D_ = 1;
      spr_u2018_.spr_u00AE_ = Color.black;
      spr_u2018_.spr_u2013_ = 0;
   }

   public sprzwfa(sprzwfa sprzwfa) {
      this.spr_u201D_ = sprzwfa.spr_u201D_;
      this.spr_u00AE_ = sprzwfa.spr_u00AE_;
      this.spr_u2013_ = sprzwfa.spr_u2013_;
   }

   public int spr_u2505__u2021__uFEFF__u2014_/* $VF was: spr┅‡﻿— */(byte[] abyte, int i) {
      int j = i + 4;
      this.spr_u201D_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = j + 4;
      this.spr_u00AE_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, j);
      int k = i + 4;
      this.spr_u2013_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      return 12;
   }

   public int spr_u2509__u2020__uFEFF__u2014_/* $VF was: spr┉†﻿— */(byte[] abyte, int i) {
      int j = i + 2;
      this.spr_u201D_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i = j + 4;
      this.spr_u00AE_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, j);
      int k = i + 2;
      this.spr_u2013_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      return 8;
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprzwfa) {
         sprzwfa sprzwfa = (sprzwfa)object;
         if (this.spr_u201D_ != sprzwfa.spr_u201D_) {
            return false;
         } else if (this.spr_u00AE_ != sprzwfa.spr_u00AE_) {
            return false;
         } else {
            return this.spr_u00AE_ == null || !this.spr_u00AE_.equals(sprzwfa.spr_u00AE_) ? false : this.spr_u2013_ == sprzwfa.spr_u2013_;
         }
      } else {
         return false;
      }
   }

   public sprzwfa() {
   }

   @Override
   public int hashCode() {
      int i = this.spr_u201D_;
      return (this.spr_u201D_ * 31 + (this.spr_u00AE_ != null ? this.spr_u00AE_.hashCode() : 0)) * 13 + this.spr_u2013_;
   }

   public int spr_u2523__u2021__uFEFF__u2014_/* $VF was: spr┣‡﻿— */() {
      return 12;
   }

   public sprubga spr_u2503__u2046__uFEFF__u2014_/* $VF was: spr┃⁆﻿— */() {
      if (this.spr_u201D_ == 0) {
         return new sprkega(this.spr_u00AE_);
      } else {
         return this.spr_u201D_ == 1 ? new sprkega(null) : new sprtbga(this.spr_u2013_, this.spr_u00AE_);
      }
   }

   public int spr_u2526__u2021__uFEFF__u2014_/* $VF was: spr┦‡﻿— */(byte[] abyte, int i) {
      int j = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u201D_);
      i = j + 4;
      sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, j, this.spr_u00AE_);
      int k = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2013_);
      return k;
   }

   public sprzwfa(int i, Color color, int j) {
      this.spr_u2013_ = i;
      this.spr_u00AE_ = color;
      this.spr_u201D_ = j;
   }

   public sprzwfa(Color color) {
      this.spr_u00AE_ = color;
      this.spr_u201D_ = 0;
      this.spr_u2013_ = 0;
   }

   public int spr_u2502__u2020__uFEFF__u2014_/* $VF was: spr│†﻿— */() {
      return 8;
   }

   public int spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (byte)this.spr_u201D_);
      i = j + 4;
      sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, j, this.spr_u00AE_);
      int k = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (byte)this.spr_u2013_);
      return k;
   }
}
