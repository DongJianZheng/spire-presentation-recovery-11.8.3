package com.spire.presentation.packages;

public class sprvus extends sprtwr {
   private float spr_u00B6_;
   private long spr_u201C_;
   private float spr_u2018_;
   private int spr_u2020_;
   private float spr_u203C_;
   public static final int spr_u201D_ = 61752;

   public sprvus(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public float spr_u215E__u2557_/* $VF was: spr⅞╗ */() {
      return this.spr_u203C_;
   }

   public float spr_u3004__u2556_/* $VF was: spr〄╖ */() {
      return this.spr_u00B6_;
   }

   public void spr_u257C__u2556_/* $VF was: spr╼╖ */(float f) {
      this.spr_u2018_ = f;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61752;
   }

   public void spr_u201D__u2556_/* $VF was: spr”╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 2;
      } else {
         this.spr_u2020_ &= -3;
      }
   }

   public boolean spr_u2541__u2556_/* $VF was: spr╁╖ */() {
      return (this.spr_u2020_ & 2) == 2;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2020_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u203C_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4)), 0);
      this.spr_u2018_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 8)), 0);
      this.spr_u00B6_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 12)), 0);
      this.spr_u201C_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 16);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 20;
   }

   public long spr_u258F__u2557_/* $VF was: spr▏╗ */() {
      return this.spr_u201C_;
   }

   public void spr_u2586__u2556_/* $VF was: spr▆╖ */(float f) {
      this.spr_u00B6_ = f;
   }

   public void spr_u25A8__u2557_/* $VF was: spr▨╗ */(long i) {
      this.spr_u201C_ = i;
   }

   public sprvus() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61752);
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u2020_);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, i + 4, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u203C_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, i + 8, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u2018_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, i + 12, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u00B6_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i + 16, this.spr_u201C_ & 4294967295L);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u2247__u2556_/* $VF was: spr≇╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 8;
      } else {
         this.spr_u2020_ &= -9;
      }
   }

   public float spr_u2535__u2556_/* $VF was: spr┵╖ */() {
      return this.spr_u2018_;
   }

   public void spr_u2525__u2556_/* $VF was: spr┥╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 1;
      } else {
         this.spr_u2020_ &= -2;
      }
   }

   public void spr_u2579__u2556_/* $VF was: spr╹╖ */(float f) {
      this.spr_u203C_ = f;
   }

   public boolean spr_u00A7__u2556_/* $VF was: spr§╖ */() {
      return (this.spr_u2020_ & 1) == 1;
   }

   public boolean spr_u2504__u2556_/* $VF was: spr┄╖ */() {
      return (this.spr_u2020_ & 8) == 8;
   }

   public boolean spr_u215C__u2557_/* $VF was: spr⅜╗ */() {
      return (this.spr_u2020_ & 4) == 4;
   }

   public void spr_u06E9__u2556_/* $VF was: spr۩╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 4;
      } else {
         this.spr_u2020_ &= -5;
      }
   }
}
