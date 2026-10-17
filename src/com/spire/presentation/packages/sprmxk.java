package com.spire.presentation.packages;

public class sprmxk implements spraq {
   private sprtgl spr_u2018_;
   private long spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private static final int spr_u201D_ = 8;
   private int spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spreyl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\NlH/\b.\tU\\{");
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      if (this.spr_u2026_ == null) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u2589_/* $VF was: spr▉ */()).append(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("{*40{-5-/-:(27> ")).toString()
         );
      }

      if (abyte.length - i < this.spr_u2031_) {
         throw new sprwjl(spreyl.spr_u2156__u201C_/* $VF was: spr⅖“ */("WHlMmI8_m[~Xj\u001dlRw\u001dkUwOl"));
      }

      this.spr_u2109__u2046_/* $VF was: spr℉⁆ */();
      this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u203C_, 0, this.spr_u203C_.length);
      this.spr_u2020_ = 0L;
      int j = this.spr_u2018_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2020_ = 0L;
      this.spr_u2018_.spr_u2504_/* $VF was: spr┄ */();
      if (this.spr_u2026_ != null) {
         this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2026_, 0, this.spr_u2026_.length);
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprddl, IllegalStateException {
      if (abyte.length - i < j) {
         throw new sprddl(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012*+1/d91=\">6{04+{73+)0"));
      }

      if (this.spr_u2026_ == null) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, this.spr_u2589_/* $VF was: spr▉ */()).append(spreyl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dvRl\u001dqSqIq\\tTkX|")).toString()
         );
      }

      this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
      this.spr_u2020_ += j;
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      this.spr_u2026_ = null;
      this.spr_u2504_/* $VF was: spr┄ */();
      if (!(sprbj instanceof sprtpk)) {
         throw new IllegalArgumentException(sprmze.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019%?d+%)%6!/!)d+%(7> "));
      }

      byte[] abyte = ((sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */();
      byte[] abyte1 = new byte[abyte.length];
      boolean flag = true;
      this.spr_u203C_ = abyte1;
      int k = 0;
      this.spr_u2026_ = this.spr_u2157__u2447_/* $VF was: spr⅗⑇ */(abyte);

      for (int i = 0; k < this.spr_u203C_.length; k = i) {
         int j = i;
         byte b0 = (byte)(~abyte[i]);
         i++;
         this.spr_u203C_[j] = b0;
      }

      this.spr_u2018_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2026_, 0, this.spr_u2026_.length);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      this.spr_u2018_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
      this.spr_u2020_++;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u2031_;
   }

   public sprmxk(int i) {
      this.spr_u2018_ = new sprtgl(i);
      this.spr_u2031_ = i / 8;
      this.spr_u2026_ = null;
      this.spr_u203C_ = null;
   }

   private void spr_u2109__u2046_() {
      com.spire.presentation.packages.sprtgl recoveredValue0 = this.spr_u2018_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprtgl)(recoveredValue0)).spr_u258D__uFEFF__u2014_();
      long recoveredValue2 = this.spr_u2020_;
      com.spire.presentation.packages.sprtgl recoveredValue3 = this.spr_u2018_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprtgl)(recoveredValue3)).spr_u258D__uFEFF__u2014_();
      long recoveredValue5 = (long)(recoveredValue4);
      long recoveredValue6 = (recoveredValue2 % recoveredValue5);
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (recoveredValue1 - recoveredValue7);
      int recoveredValue9 = recoveredValue8;
      if (recoveredValue8 >= 13) {
         byte[] recoveredValue10 = new byte[recoveredValue9];
         byte[] recoveredValue11 = recoveredValue10;
         recoveredValue11[0] = (byte)-128;
         long recoveredValue12 = this.spr_u2020_;
         long recoveredValue13 = (recoveredValue12 * 8L);
         int recoveredValue14 = recoveredValue11.length;
         int recoveredValue15 = (recoveredValue14 - 12);
         com.spire.presentation.packages.sprpxe.spr_u233E__u2021_((long)(recoveredValue13), (byte[])(recoveredValue11), (int)(recoveredValue15));
         com.spire.presentation.packages.sprtgl recoveredValue16 = this.spr_u2018_;
         int recoveredValue17 = recoveredValue11.length;
         ((com.spire.presentation.packages.sprtgl)(recoveredValue16)).spr_u2449_((byte[])(recoveredValue11), (int)(0), (int)(recoveredValue17));
         return;
      } else {
         com.spire.presentation.packages.sprtgl recoveredValue18 = this.spr_u2018_;
         int recoveredValue19 = ((com.spire.presentation.packages.sprtgl)(recoveredValue18)).spr_u258D__uFEFF__u2014_();
         int recoveredValue20 = (recoveredValue9 + recoveredValue19);
         int recoveredValue21 = recoveredValue20;
         byte[] recoveredValue22 = new byte[recoveredValue21];
         byte[] recoveredValue23 = recoveredValue22;
         recoveredValue23[0] = (byte)-128;
         long recoveredValue24 = this.spr_u2020_;
         long recoveredValue25 = (recoveredValue24 * 8L);
         int recoveredValue26 = recoveredValue23.length;
         int recoveredValue27 = (recoveredValue26 - 12);
         com.spire.presentation.packages.sprpxe.spr_u233E__u2021_((long)(recoveredValue25), (byte[])(recoveredValue23), (int)(recoveredValue27));
         com.spire.presentation.packages.sprtgl recoveredValue28 = this.spr_u2018_;
         int recoveredValue29 = recoveredValue23.length;
         ((com.spire.presentation.packages.sprtgl)(recoveredValue28)).spr_u2449_((byte[])(recoveredValue23), (int)(0), (int)(recoveredValue29));
         return;
      }
   }

   private byte[] spr_u2157__u2447_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      com.spire.presentation.packages.sprtgl recoveredValue1 = this.spr_u2018_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprtgl)(recoveredValue1)).spr_u258D__uFEFF__u2014_();
      int recoveredValue3 = (recoveredValue0 + recoveredValue2);
      int recoveredValue4 = (recoveredValue3 - 1);
      com.spire.presentation.packages.sprtgl recoveredValue5 = this.spr_u2018_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprtgl)(recoveredValue5)).spr_u258D__uFEFF__u2014_();
      int recoveredValue7 = (recoveredValue4 / recoveredValue6);
      com.spire.presentation.packages.sprtgl recoveredValue8 = this.spr_u2018_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprtgl)(recoveredValue8)).spr_u258D__uFEFF__u2014_();
      int recoveredValue10 = (recoveredValue7 * recoveredValue9);
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = arg0.length;
      int recoveredValue13 = (recoveredValue10 - recoveredValue12);
      if (recoveredValue13 >= 13) {
         byte[] recoveredValue14 = new byte[recoveredValue11];
         byte[] recoveredValue15 = recoveredValue14;
         int recoveredValue16 = arg0.length;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue15), (int)(0), (int)(recoveredValue16));
         int recoveredValue17 = arg0.length;
         recoveredValue15[recoveredValue17] = (byte)-128;
         int recoveredValue18 = arg0.length;
         int recoveredValue19 = (recoveredValue18 * 8);
         int recoveredValue20 = recoveredValue15.length;
         int recoveredValue21 = (recoveredValue20 - 12);
         com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue19), (byte[])(recoveredValue15), (int)(recoveredValue21));
         return (byte[])(recoveredValue15);
      } else {
         com.spire.presentation.packages.sprtgl recoveredValue22 = this.spr_u2018_;
         int recoveredValue23 = ((com.spire.presentation.packages.sprtgl)(recoveredValue22)).spr_u258D__uFEFF__u2014_();
         int recoveredValue24 = (recoveredValue11 + recoveredValue23);
         int recoveredValue25 = recoveredValue24;
         byte[] recoveredValue26 = new byte[recoveredValue25];
         byte[] recoveredValue27 = recoveredValue26;
         int recoveredValue28 = arg0.length;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue27), (int)(0), (int)(recoveredValue28));
         int recoveredValue29 = arg0.length;
         recoveredValue27[recoveredValue29] = (byte)-128;
         int recoveredValue30 = arg0.length;
         int recoveredValue31 = (recoveredValue30 * 8);
         int recoveredValue32 = recoveredValue27.length;
         int recoveredValue33 = (recoveredValue32 - 12);
         com.spire.presentation.packages.sprpxe.spr_u2581__u201D_((int)(recoveredValue31), (byte[])(recoveredValue27), (int)(recoveredValue33));
         return (byte[])(recoveredValue27);
      }
   }
}
