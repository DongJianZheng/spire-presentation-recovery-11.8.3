package com.spire.presentation.packages;

public class sprhdz extends sprtwr {
   public static final int spr_u2020_ = 4087;
   private short spr_u2026_;
   public sprqjy spr_u203C_;
   private int spr_u201D_;

   public int spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4087;
   }

   

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      this.spr_u2026_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + 4);
   }

   public byte spr_u233B__u2590_/* $VF was: spr⌻▐ */() {
      return (byte)this.spr_u2026_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u201D_);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 4, this.spr_u2026_);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 6, (short)0);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public void spr_u2589__u2590_/* $VF was: spr▉▐ */(byte i) {
      this.spr_u2026_ = (short)(i & 0xFF);
   }

   public void spr_u252A__u2508_/* $VF was: spr┪┈ */(int i) {
      this.spr_u201D_ = i;
   }

   

   

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }


   public sprhdz() {
      super();
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 4087;
      return;
   }

   public sprhdz(java.lang.Object arg0, int arg1, int arg2, int arg3, byte[] arg4, com.spire.presentation.packages.sprqjy arg5) {
      super();
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = arg1;
      this.spr_u203C_ = arg5;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2019_ = arg0;
      ((com.spire.presentation.packages.sprhdz)(this)).spr_u00AC__u2544_((byte[])(arg4), (int)(arg2), (int)(arg3));
      return;
   }

   public sprhdz(com.spire.presentation.packages.sprqjy arg0) {
      super();
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 4087;
      this.spr_u203C_ = arg0;
      com.spire.presentation.packages.sprnty recoveredValue0 = ((com.spire.presentation.packages.sprqjy)(arg0)).spr_u222F__u2026_();
      java.lang.Object recoveredValue1 = ((com.spire.presentation.packages.sprtwr)(recoveredValue0)).spr_u2019_;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2019_ = recoveredValue1;
      return;
   }
}
