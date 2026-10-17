package com.spire.presentation.packages;

public class sprmhea extends sprtmea {
   private int spr_u2020_;
   private long spr_u2026_;
   public static final String spr_u201D_ = "pHYs";
   private long spr_u2031_;

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprmhea sprmheax;
      sprmhea sprmheax__local12_15 = sprmheax = (sprmhea)sprwkea;
      this.spr_u2026_ = sprmheax__local12_15.spr_u2026_;
      this.spr_u2031_ = sprmheax__local12_15.spr_u2031_;
      this.spr_u2020_ = sprmheax__local12_15.spr_u2020_;
   }

   public void spr_u21A0__u2013__uFEFF__u2014_/* $VF was: spr↠–﻿— */(int i) {
      this.spr_u2020_ = i;
   }

   public double spr_u25A6__u2013__uFEFF__u2014_/* $VF was: spr▦–﻿— */() {
      return this.spr_u2020_ == 1 && this.spr_u2026_ == this.spr_u2031_ ? this.spr_u2026_ * 0.0254 : -1.0;
   }

   public double[] spr_u201C__u2013__uFEFF__u2014_/* $VF was: spr“–﻿— */() {
      if (this.spr_u2020_ != 1) {
         double[] adouble = new double[2];
         boolean flag = true;
         adouble[0] = -1.0;
         adouble[1] = -1.0;
         return adouble;
      } else {
         double[] adouble1 = new double[2];
         boolean flag1 = true;
         adouble1[0] = this.spr_u2026_ * 0.0254;
         adouble1[1] = this.spr_u2031_ * 0.0254;
         return adouble1;
      }
   }

   public void spr_u25A9__u2013__uFEFF__u2014_/* $VF was: spr▩–﻿— */(long i) {
      this.spr_u2031_ = i;
   }

   public void spr_u232B__u2013__uFEFF__u2014_/* $VF was: spr⌫–﻿— */(double d0) {
      this.spr_u2020_ = 1;
      this.spr_u2026_ = (long)(d0 / 0.0254 + 0.5);
      this.spr_u2031_ = this.spr_u2026_;
   }

   public sprmhea(sprndea sprndea) {
      super("pHYs", sprndea);
   }

   public int spr_u2154__u2013__uFEFF__u2014_/* $VF was: spr⅔–﻿— */() {
      return this.spr_u2020_;
   }

   public long spr_u2509__u2013__uFEFF__u2014_/* $VF was: spr┉–﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      sprpfea sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(9, true);
      spriiea.spr_u257F__u2013__uFEFF__u2014_/* $VF was: spr╿–﻿— */((int)this.spr_u2026_, sprpfea.spr_u2031_, 0);
      spriiea.spr_u257F__u2013__uFEFF__u2014_/* $VF was: spr╿–﻿— */((int)this.spr_u2031_, sprpfea.spr_u2031_, 4);
      sprpfea.spr_u2031_[8] = (byte)this.spr_u2020_;
      return sprpfea;
   }

   public long spr_u2593__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▓﻿—﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2554__u2013__uFEFF__u2014_/* $VF was: spr╔–﻿— */(long i) {
      this.spr_u2026_ = i;
   }

   public void spr_u2019__u2013__uFEFF__u2014_/* $VF was: spr’–﻿— */(double d0, double d1) {
      this.spr_u2020_ = 1;
      this.spr_u2026_ = (long)(d0 / 0.0254 + 0.5);
      this.spr_u2031_ = (long)(d1 / 0.0254 + 0.5);
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      if (sprpfea.spr_u203C_ != 9) {
         throw new sprseea(new StringBuilder().insert(0, sprtaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("T&RgU/C)]gZ\"X B/\u0016")).append(sprpfea).toString());
      }

      this.spr_u2026_ = spriiea.spr_u257E__u2013__uFEFF__u2014_/* $VF was: spr╾–﻿— */(sprpfea.spr_u2031_, 0);
      if (this.spr_u2026_ < 0L) {
         this.spr_u2026_ += 4294967296L;
      }

      this.spr_u2031_ = spriiea.spr_u257E__u2013__uFEFF__u2014_/* $VF was: spr╾–﻿— */(sprpfea.spr_u2031_, 4);
      if (this.spr_u2031_ < 0L) {
         this.spr_u2031_ += 4294967296L;
      }

      this.spr_u2020_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 8);
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u2031_;
   }

   public boolean equals(java.lang.Object arg0) {
      boolean recoveredValue0 = super.equals((java.lang.Object)(arg0));
      return recoveredValue0;
   }

   public int hashCode() {
      int recoveredValue0 = super.hashCode();
      return (int)(recoveredValue0);
   }

}
