package com.spire.presentation.packages;

public class sprhwy extends sprtwr {
   private long spr_u2020_ ;
   private sprgvja spr_u2026_;
   private sprgtja spr_u203C_;
   public static final int spr_u201D_ = 12001;

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u2020_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      int a = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, 4 + i);
      int ax = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, 6 + i);
      int axx = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, 8 + i);
      int axxx = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, 10 + i);
      int axxxx = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, 12 + i);
      int axxxxx = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, 14 + i);
      int axxxxxx = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, 16 + i);
      int axxxxxxx = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, 18 + i);
      this.spr_u203C_ = new sprgtja(a, ax, axxx, axxxx, axxxxx, axxxxxx, axxxxxxx);
      int axxxxxxxx = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, 20 + i);
      int axxxxxxxxx = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, 24 + i);
      this.spr_u2026_ = new sprgvja(axxxxxxxx, axxxxxxxxx);
   }

   public sprgtja spr_u2557__u2031_/* $VF was: spr╗‱ */() {
      return this.spr_u203C_;
   }

   public sprgvja spr_u2556__u00AC_/* $VF was: spr╖¬ */() {
      return this.spr_u2026_;
   }

   public void spr_u250F__u2589_/* $VF was: spr┏▉ */(long i) {
      this.spr_u2020_ = i;
   }

   public long spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u2020_;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 12001;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, i, this.spr_u2020_ & 4294967295L);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 4 + i, (short)this.spr_u203C_.spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */());
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 6 + i, (short)this.spr_u203C_.spr_u2122__u233E__uFEFF__u2014_/* $VF was: spr™⌾﻿— */());
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 8 + i, (short)this.spr_u203C_.spr_u2516__u2440__uFEFF__u2014_/* $VF was: spr┖⑀﻿— */());
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 10 + i, (short)this.spr_u203C_.spr_u2541__u2013__uFEFF__u2014_/* $VF was: spr╁–﻿— */());
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 12 + i, (short)this.spr_u203C_.spr_u2155__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅕﻿—﻿— */());
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 14 + i, (short)this.spr_u203C_.spr_u215A__u2440__uFEFF__u2014_/* $VF was: spr⅚⑀﻿— */());
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 16 + i, (short)this.spr_u203C_.spr_u233E__u2440__uFEFF__u2014_/* $VF was: spr⌾⑀﻿— */());
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, 18 + i, (short)this.spr_u203C_.spr_u2553__u2440__uFEFF__u2014_/* $VF was: spr╓⑀﻿— */());
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 20 + i, this.spr_u2026_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 24 + i, this.spr_u2026_.spr_u3181_());
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 28;
   }

   

   public void spr_u2503__u250F_/* $VF was: spr┃┏ */(sprgtja sprgtja) {
      this.spr_u203C_ = sprgtja;
   }

   

   public void spr_u2555__u2589_/* $VF was: spr╕▉ */(sprgvja sprgvja) {
      this.spr_u2026_ = sprgvja;
   }


   public sprhwy(java.lang.Object arg0, int arg1, int arg2, int arg3, byte[] arg4) throws java.lang.Exception {
      super((java.lang.Object)(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (byte[])(arg4));
      this.spr_u2020_ = 0L;
      return;
   }

   public sprhwy() {
      com.spire.presentation.packages.sprcyaa recoveredValue0 = com.spire.presentation.packages.sprcyaa.spr_uFE34_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue0)).spr_u2540_();
      super((int)(recoveredValue1), (int)(0));
      this.spr_u2020_ = 0L;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 12001;
      return;
   }
}
