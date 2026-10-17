package com.spire.presentation.packages;

public class sprzvs extends sprtwr {
   private float spr_u00AE_;
   private float spr_u00A9_;
   private float spr_u2019_;
   private float spr_u00B6_;
   public static final int spr_u201C_ = 61751;
   private int spr_u2020_;
   private long spr_u203C_;
   private float spr_u201D_;
   private float spr_u2031_;

   public void spr_u246B__u2556_/* $VF was: spr⑫╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 16;
      } else {
         this.spr_u2020_ &= -17;
      }
   }

   public void spr_u2547__u2557_/* $VF was: spr╇╗ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 64;
      } else {
         this.spr_u2020_ &= -65;
      }
   }

   public float spr_u252F__u2556_/* $VF was: spr┯╖ */() {
      return this.spr_u2031_;
   }

   public void spr_u2506__u2556_/* $VF was: spr┆╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 128;
      } else {
         this.spr_u2020_ &= -129;
      }
   }

   public float spr_u258D__u2557_/* $VF was: spr▍╗ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2525__u2556_/* $VF was: spr┥╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 1;
      } else {
         this.spr_u2020_ &= -2;
      }
   }

   public void spr_u2019__u2556_/* $VF was: spr’╖ */(float f) {
      this.spr_u201D_ = f;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2020_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u2031_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4)), 0);
      this.spr_u201D_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 8)), 0);
      this.spr_u2019_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 12)), 0);
      this.spr_u00A9_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 16)), 0);
      this.spr_u00AE_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 20)), 0);
      this.spr_u00B6_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 24)), 0);
      this.spr_u203C_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 28);
   }

   public boolean spr_u25A1__u2557_/* $VF was: spr□╗ */() {
      return (this.spr_u2020_ & 16) == 16;
   }

   public float spr_u2243__u2556_/* $VF was: spr≃╖ */() {
      return this.spr_u00A9_;
   }

   public void spr_u06E9__u2556_/* $VF was: spr۩╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 4;
      } else {
         this.spr_u2020_ &= -5;
      }
   }

   public boolean spr_u251C__u2556_/* $VF was: spr├╖ */() {
      return (this.spr_u2020_ & 8) == 8;
   }

   public void spr_u2528__u2556_/* $VF was: spr┨╖ */(long i) {
      this.spr_u203C_ = i;
   }

   public float spr_u2589__u2557_/* $VF was: spr▉╗ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u215C__u2557_/* $VF was: spr⅜╗ */() {
      return (this.spr_u2020_ & 4) == 4;
   }

   public float spr_u25A2__u2556_/* $VF was: spr▢╖ */() {
      return this.spr_u2019_;
   }

   public sprzvs() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61751);
   }

   public float spr_u322B__u20E1__u2556_/* $VF was: spr㈫⃡╖ */() {
      return this.spr_u00AE_;
   }

   public void spr_u201D__u2556_/* $VF was: spr”╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 2;
      } else {
         this.spr_u2020_ &= -3;
      }
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61751;
   }

   public void spr_u2583__u2557_/* $VF was: spr▃╗ */(float f) {
      this.spr_u2019_ = f;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 0 + i, this.spr_u2020_);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, 4 + i, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u2031_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, 8 + i, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u201D_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, 12 + i, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u2019_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, 16 + i, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u00A9_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, 20 + i, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u00AE_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, 24 + i, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u00B6_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, 28 + i, this.spr_u203C_ & 4294967295L);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 32;
   }

   public void spr_u3181__u2557_/* $VF was: sprㆁ╗ */(float f) {
      this.spr_u00A9_ = f;
   }

   public void spr_u232C__u2556_/* $VF was: spr⌬╖ */(float f) {
      this.spr_u00B6_ = f;
   }

   public boolean spr_u00A7__u2556_/* $VF was: spr§╖ */() {
      return (this.spr_u2020_ & 1) == 1;
   }

   public void spr_u2556__u2556_/* $VF was: spr╖╖ */(float f) {
      this.spr_u2031_ = f;
   }

   public void spr_u3027__u2556_/* $VF was: spr〧╖ */(float f) {
      this.spr_u00AE_ = f;
   }

   public boolean spr_u215A__u2557_/* $VF was: spr⅚╗ */() {
      return (this.spr_u2020_ & 128) == 128;
   }

   public sprzvs(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u2553__u2557_/* $VF was: spr╓╗ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 8;
      } else {
         this.spr_u2020_ &= -9;
      }
   }

   public boolean spr_u2541__u2556_/* $VF was: spr╁╖ */() {
      return (this.spr_u2020_ & 2) == 2;
   }

   public boolean spr_u3180__u2556_/* $VF was: sprㆀ╖ */() {
      return (this.spr_u2020_ & 64) == 64;
   }

   public long spr_u2539__u2556_/* $VF was: spr┹╖ */() {
      return this.spr_u203C_;
   }
}
