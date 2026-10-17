package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Paint;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;

public final class spreaga implements Cloneable {
   public static final int spr_u244A_ = 2;
   public sprtcga spr_u222F_;
   public Shape spr_u2242_;
   public static final int spr_u21C7_ = 256;
   public Shape spr_u21AE_;
   public static final int spr_u2247_ = 6;
   public Rectangle spr_u222D_;
   public static final int spr_u21A1_ = 1;
   public static final int spr_u2328_ = 2;
   public static final int spr_u232E_ = 5;
   public Color spr_u222B_;
   public static final int spr_u21C6_ = 1;
   public static final int spr_u06E9_ = 24;
   public static final int spr_u233A_ = 0;
   public int spr_u222C_;
   public Paint spr_u2326_;
   public static final int spr_u2243_ = 1;
   public sprxyfa spr_u2327_;
   public AffineTransform spr_u232B_;
   public int spr_u2339_;
   public Shape spr_u21A0_;
   public static final int spr_u233B_ = 0;
   public static final int spr_u224C_ = 4;
   public int spr_u232D_;
   public static final int spr_u222E_ = 1;
   public float spr_u232C_;
   public sprubga spr_u224B_;
   public static final int spr_uFE34_ = 2;
   public static final int spr_u2042_ = 24;
   public static final int spr_u2030_ = 6;
   public static final int spr_uFE3C_ = 2;
   public int spr_u2023_;
   public static final int spr_u2013_ = 3;
   public static final int spr_uFEFF__u2014_ = 0;
   public static final int spr_u00AC_ = 1;
   public static final int spr_uFE3B_ = 7;
   public static final int spr_u203B_ = 1;
   public Rectangle spr_u00A7_;
   public static final int spr_u2046_ = 8;
   public int spr_u2122_;
   public static final int spr_u2021_ = 2;
   public int spr_u2022_;
   public int spr_u00AE_;
   public AffineTransform spr_u00A9_;
   public int spr_u2019_;
   public static final int spr_u00B6_ = 6;
   public AffineTransform spr_u201C_;
   public GeneralPath spr_u2018_ = null;
   public Color spr_u2020_;
   public static final int spr_u2026_ = 8;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 2;
   public boolean spr_u2031_;

   public int spr_u257F__u2021__uFEFF__u2014_/* $VF was: spr╿‡﻿— */() {
      return this.spr_u2022_ == 2 ? 1 : 0;
   }

   @Override
   public Object clone() {
      spreaga spreaga = null;

      try {
         (spreaga = (spreaga)super.clone()).spr_u21AE__u2020__uFEFF__u2014_/* $VF was: spr↮†﻿— */();
         return spreaga;
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         return spreaga;
      }
   }

   public spreaga() {
      this.spr_u2339_ = 1;
      this.spr_u2022_ = 1;
      this.spr_u232D_ = 1;
      this.spr_u2019_ = 0;
      this.spr_u00AE_ = 0;
      this.spr_u2122_ = 13;
      this.spr_u2023_ = 0;
      this.spr_u222C_ = 0;
      this.spr_u2020_ = Color.WHITE;
      this.spr_u222B_ = Color.BLACK;
      this.spr_u2031_ = true;
      this.spr_u232C_ = 10.0F;
   }


    private  void spr_u21AE__u2020__uFEFF__u2014_() {
        if (this.spr_u2018_ != null) {
            this.spr_u2018_ = (GeneralPath)this.spr_u2018_.clone();
        }
        if (this.spr_u00A9_ != null) {
            this.spr_u00A9_ = (AffineTransform)this.spr_u00A9_.clone();
        }
        if (this.spr_u232B_ != null) {
            this.spr_u232B_ = (AffineTransform)this.spr_u232B_.clone();
        }
        if (this.spr_u00A7_ != null) {
            this.spr_u00A7_ = (Rectangle)this.spr_u00A7_.clone();
        }
        if (this.spr_u222D_ != null) {
            this.spr_u222D_ = (Rectangle)this.spr_u222D_.clone();
        }
    }
}
