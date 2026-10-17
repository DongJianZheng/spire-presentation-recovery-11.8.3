package com.spire.presentation.packages;

public class sprktfa {
   public static final boolean spr_u201D_ = !sprktfa.class.desiredAssertionStatus();

   private final long spr_u2022_;
   public final long spr_u00AE_;
   private final long spr_u00A9_;
   public final byte[] spr_u2019_;
   public final long spr_u00B6_;
   private final long spr_u201C_;
   public final long spr_u2018_;
   private final long spr_u2020_;
   public final int spr_u2026_;
   public final long spr_u203C_;
   private static final int spr_u2031_ = 34;

   public boolean spr_u2046__u2026_/* $VF was: spr⁆… */() {
      if (this.spr_u00A9_ != 1128680791L) {
         return false;
      } else if (this.spr_u201C_ != 1L) {
         return false;
      } else if (this.spr_u2020_ != 65536L) {
         return false;
      } else if (this.spr_u2022_ != 0L) {
         return false;
      } else {
         return this.spr_u203C_ > 8192L ? false : this.spr_u203C_ == this.spr_u2019_.length;
      }
   }

   public sprktfa(byte[] abyte) {
      if (abyte.length < 34) {
         throw new sprrofa(sprylaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fw_sTwXqJbNmN|CsEqNvT\u007fNfJtB~N\u0012yWh]yV+[x\u0012\u007f]d\u0012xZd@\u007f\u001c"));
      }

      int i = 0;
      int k = i + 4;
      this.spr_u00A9_ = sprjsfa.spr_u06E9__u2020__uFEFF__u2014_/* $VF was: spr۩†﻿— */(abyte, i);
      i = k + 4;
      this.spr_u201C_ = sprjsfa.spr_u06E9__u2020__uFEFF__u2014_/* $VF was: spr۩†﻿— */(abyte, k);
      int l = i + 4;
      this.spr_u2020_ = sprjsfa.spr_u06E9__u2020__uFEFF__u2014_/* $VF was: spr۩†﻿— */(abyte, i);
      i = l + 2;
      this.spr_u2026_ = sprjsfa.spr_u2516__u2020__uFEFF__u2014_/* $VF was: spr┖†﻿— */(abyte, l);
      int i1 = i + 4;
      this.spr_u2022_ = sprjsfa.spr_u06E9__u2020__uFEFF__u2014_/* $VF was: spr۩†﻿— */(abyte, i);
      i = i1 + 4;
      this.spr_u2018_ = sprjsfa.spr_u06E9__u2020__uFEFF__u2014_/* $VF was: spr۩†﻿— */(abyte, i1);
      int j1 = i + 4;
      this.spr_u203C_ = sprjsfa.spr_u06E9__u2020__uFEFF__u2014_/* $VF was: spr۩†﻿— */(abyte, i);
      i = j1 + 4;
      this.spr_u00AE_ = sprjsfa.spr_u06E9__u2020__uFEFF__u2014_/* $VF was: spr۩†﻿— */(abyte, j1);
      int k1 = i + 4;
      this.spr_u00B6_ = sprjsfa.spr_u06E9__u2020__uFEFF__u2014_/* $VF was: spr۩†﻿— */(abyte, i);
      if (!spr_u201D_ && k1 != 34) {
         throw new AssertionError();
      }

      int j = abyte.length - k1;
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      this.spr_u2019_ = abyte1;
      System.arraycopy(abyte, k1, this.spr_u2019_, 0, j);
   }

   public static boolean spr_u2327__u2020__uFEFF__u2014_/* $VF was: spr⌧†﻿— */(byte[] abyte) {
      return abyte.length > 4 ? sprjsfa.spr_u06E9__u2020__uFEFF__u2014_/* $VF was: spr۩†﻿— */(abyte, 0) == 1128680791L : false;
   }
}
