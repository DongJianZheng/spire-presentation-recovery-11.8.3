package com.spire.presentation.packages;

public class sprxrs extends sprtwr {
   private byte spr_u2019_;
   private float spr_u00B6_;
   private float spr_u201C_;
   private float spr_u2018_;
   private float spr_u2020_;
   private float spr_u2026_;
   public static final int spr_u203C_ = 61753;
   private int spr_u201D_;
   private float spr_u2031_;

   public byte spr_u233A__u2556_/* $VF was: spr⌺╖ */() {
      return this.spr_u2019_;
   }

   public void spr_u2587__u2557_/* $VF was: spr▇╗ */(byte i) {
      this.spr_u2019_ = (byte)i;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 61753;
   }

   public float spr_u252F__u2556_/* $VF was: spr┯╖ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u2541__u2556_/* $VF was: spr╁╖ */() {
      return (this.spr_u201D_ & 2) == 2;
   }

   public float spr_u25A2__u2556_/* $VF was: spr▢╖ */() {
      return this.spr_u2020_;
   }

   public sprxrs() {
      super(sprcyaa.spr_uFE34_.spr_u2540_/* $VF was: spr╀ */(), 0);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61753);
   }

   public float spr_u2243__u2556_/* $VF was: spr≃╖ */() {
      return this.spr_u2026_;
   }

   public sprxrs(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public void spr_u3027__u2556_/* $VF was: spr〧╖ */(float f) {
      this.spr_u2031_ = f;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 32;
   }

   public void spr_u2019__u2556_/* $VF was: spr’╖ */(float f) {
      this.spr_u201C_ = f;
   }

   public float spr_u322B__u20E1__u2556_/* $VF was: spr㈫⃡╖ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u215C__u2557_/* $VF was: spr⅜╗ */() {
      return (this.spr_u201D_ & 4) == 4;
   }

   public boolean spr_u2547__u2556_/* $VF was: spr╇╖ */() {
      return (this.spr_u201D_ & 8) == 8;
   }

   public float spr_u258D__u2557_/* $VF was: spr▍╗ */() {
      return this.spr_u00B6_;
   }

   public void spr_u232C__u2556_/* $VF was: spr⌬╖ */(float f) {
      this.spr_u00B6_ = f;
   }

   public void spr_u2584__u2557_/* $VF was: spr▄╗ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 8;
      } else {
         this.spr_u201D_ &= -9;
      }
   }

   public void spr_u2525__u2556_/* $VF was: spr┥╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 1;
      } else {
         this.spr_u201D_ &= -2;
      }
   }

   public void spr_u201D__u2556_/* $VF was: spr”╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 2;
      } else {
         this.spr_u201D_ &= -3;
      }
   }

   public void spr_u06E9__u2556_/* $VF was: spr۩╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 4;
      } else {
         this.spr_u201D_ &= -5;
      }
   }

   public boolean spr_u00A7__u2556_/* $VF was: spr§╖ */() {
      return (this.spr_u201D_ & 1) == 1;
   }

   public void spr_u3181__u2557_/* $VF was: sprㆁ╗ */(float f) {
      this.spr_u2026_ = f;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u2018_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 4)), 0);
      this.spr_u201C_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 8)), 0);
      this.spr_u2020_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 12)), 0);
      this.spr_u2026_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 16)), 0);
      this.spr_u2031_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 20)), 0);
      this.spr_u00B6_ = sprtzja.spr_u25A5__u2446__uFEFF__u2014_/* $VF was: spr▥⑆﻿— */(sprtzja.spr_u3181__u2447__uFEFF__u2014_/* $VF was: sprㆁ⑇﻿— */(sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i + 24)), 0);
      this.spr_u2019_ = sprtxaa.spr_u21A0__u25A4_/* $VF was: spr↠▤ */(abyte, i + 28);
   }

   public void spr_u2583__u2557_/* $VF was: spr▃╗ */(float f) {
      this.spr_u2020_ = f;
   }

   public float spr_u2589__u2557_/* $VF was: spr▉╗ */() {
      return this.spr_u201C_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u201D_);
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, i + 4, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u2018_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, i + 8, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u201C_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, i + 12, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u2020_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, i + 16, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u2026_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, i + 20, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u2031_), 0) & 4294967295L
      );
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(
         abyte, i + 24, sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */((int)this.spr_u00B6_), 0) & 4294967295L
      );
      sprtxaa.spr_u2533__u25A4_/* $VF was: spr┳▤ */(abyte, i + 28, this.spr_u2019_);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u2556__u2556_/* $VF was: spr╖╖ */(float f) {
      this.spr_u2018_ = f;
   }
}
