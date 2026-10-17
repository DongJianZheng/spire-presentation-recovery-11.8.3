package com.spire.presentation.packages;

public class sprdtea implements sprfja {
   private long spr_u00A9_;
   private final boolean spr_u2019_;
   private final long spr_u00B6_;
   private final long spr_u201C_;
   private long spr_u2018_;
   private final long[] spr_u2020_;
   private final sprbsea spr_u2026_;
   private long spr_u203C_;
   private final long[] spr_u201D_;
   private long spr_u2031_;

   public long spr_u258B__u00A7__uFEFF__u2014_/* $VF was: spr▋§﻿— */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2518__u2018_/* $VF was: spr┘‘ */(int i) {
      this.spr_u2031_ = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_, 10) + spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 9), 10), 10
      );
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_, 10) % spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u201C_, 10), 10) == 0L
         || spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_, 10) == spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u00B6_, 10)) {
         this.spr_u2020_[(int)(this.spr_u2018_++)] = this.spr_u00A9_;
         if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2018_, 10) < this.spr_u201D_.length) {
            this.spr_u201D_[(int)this.spr_u2018_] = this.spr_u203C_;
         }

         this.spr_u00A9_ = 0L;
      }
   }

   public long spr_u252F__u00AE__uFEFF__u2014_/* $VF was: spr┯®﻿— */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u215E__u2018_/* $VF was: spr⅞‘ */() {
      this.spr_u2031_++;
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_, 10) % spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u201C_, 10), 10) == 0L
         || spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_, 10) == spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u00B6_, 10)) {
         this.spr_u2020_[(int)(this.spr_u2018_++)] = this.spr_u00A9_;
         if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2018_, 10) < this.spr_u201D_.length) {
            this.spr_u201D_[(int)this.spr_u2018_] = this.spr_u203C_;
         }

         this.spr_u00A9_ = 0L;
      }
   }

   public long[] spr_u250B__u00A7__uFEFF__u2014_/* $VF was: spr┋§﻿— */() {
      return this.spr_u201D_;
   }

   public long[] spr_u3028__u00A7__uFEFF__u2014_/* $VF was: spr〨§﻿— */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u251B__u2019_/* $VF was: spr┛’ */(byte[] abyte, int i) {
      if (this.spr_u2019_) {
         sprrtea.spr_u2120__u2122__uFEFF__u2014_/* $VF was: spr℠™﻿— */(abyte, 0, i);
      }

      this.spr_u2026_.spr_u2509__u2502_/* $VF was: spr┉│ */(spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(this.spr_u203C_, 10), 0);
      this.spr_u2026_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, i);
      this.spr_u203C_ = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u203C_, 10) + spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 9), 10), 10
      );
      this.spr_u00A9_ = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u00A9_, 10) + spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 9), 10), 10
      );
   }

   public sprdtea(sprbsea sprbsea, long i, long j, long k, boolean l) {
      this.spr_u2019_ = (boolean)l;
      this.spr_u2026_ = sprbsea;
      this.spr_u203C_ = i;
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(k, 10) == 0L) {
         k = j;
      }

      this.spr_u201C_ = k;
      long i1 = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(j, 10) / spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(k, 10), 10);
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(j, 10) % spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(k, 10), 10) != 0L) {
         i1++;
      }

      long[] along1 = new long[(int)spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i1, 10)];
      boolean flag1 = true;
      this.spr_u201D_ = along1;
      long[] along = new long[(int)spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i1, 10)];
      boolean flag = true;
      this.spr_u2020_ = along;
      this.spr_u201D_[0] = i;
      this.spr_u00B6_ = j;
   }
}
