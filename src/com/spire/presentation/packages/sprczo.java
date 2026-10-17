package com.spire.presentation.packages;

@sprtea
public class sprczo implements sprkq, Cloneable {
   private double spr_u201C_;
   private boolean spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private double spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public int spr_u3020__u251B_/* $VF was: spr〠┛ */() {
      return sprnmp.spr_u258E__u2523_/* $VF was: spr▎┣ */(this.spr_u2158__u251B_/* $VF was: spr⅘┛ */());
   }

   public double spr_u2030__u251C_/* $VF was: spr‰├ */() {
      return sprnmp.spr_u2522__u2523_/* $VF was: spr┢┣ */(this.spr_u2031_, this.spr_u201C_);
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public static sprczo spr_u222D__u251C_/* $VF was: spr∭├ */(int i, int j, int k, int l, int i1, int j1) {
      int k1 = k - i;
      int l1 = l - j;
      double d0 = i1 != 0 ? k1 / sprnmp.spr_u2517__u2523_/* $VF was: spr┗┣ */(i1) : 0.0;
      double d1 = j1 != 0 ? l1 / sprnmp.spr_u2517__u2523_/* $VF was: spr┗┣ */(j1) : 0.0;
      return new sprczo(i, j, k1, l1, d0, d1);
   }

   public int spr_u2109__u2513_/* $VF was: spr℉┓ */() {
      return this.spr_u2580__u2509_/* $VF was: spr▀┉ */() + this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   public int spr_u250E__u250A_/* $VF was: spr┎┊ */() {
      return this.spr_u201D_;
   }

   public int spr_u2580__u2509_/* $VF was: spr▀┉ */() {
      return this.spr_u2020_;
   }

   public double spr_u2026__u2513_/* $VF was: spr…┓ */() {
      return this.spr_u203C_;
   }

   public int spr_u2518__u250A_/* $VF was: spr┘┊ */() {
      return this.spr_u250E__u250A_/* $VF was: spr┎┊ */() + this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2026_;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return (sprczo)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public int spr_u25D0__u251B_/* $VF was: spr◐┛ */() {
      return sprnmp.spr_u2508__u2523_/* $VF was: spr┈┣ */(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2026__u2513_/* $VF was: spr…┓ */());
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_;
   }

   public double spr_u2544__u250F_/* $VF was: spr╄┏ */() {
      return this.spr_u201C_;
   }

   public double spr_u2158__u251B_/* $VF was: spr⅘┛ */() {
      return sprnmp.spr_u2522__u2523_/* $VF was: spr┢┣ */(this.spr_u2026_, this.spr_u203C_);
   }

   public boolean spr_u2544__u251B_/* $VF was: spr╄┛ */() {
      return this.spr_u2018_;
   }

   public static sprczo spr_u250F__u250B_/* $VF was: spr┏┋ */() {
      return new sprczo(0, 0, 0, 0, 0.0, 0.0);
   }

   public static sprczo spr_u2449__u251C_/* $VF was: spr⑉├ */(int i, int j, int k, int l, double d0, double d1) {
      int i1 = k - i;
      int j1 = l - j;
      return new sprczo(i, j, i1, j1, d0, d1);
   }

   public void spr_u322C__u20DD__u251B_/* $VF was: spr㈬⃝┛ */(double d0, double d1) {
      this.spr_u203C_ = d0;
      this.spr_u201C_ = d1;
      if (d0 == 0.0 || d1 == 0.0) {
         this.spr_u2018_ = true;
         this.spr_u203C_ = 96.0;
         this.spr_u201C_ = 96.0;
      }
   }

   public sprlfja spr_u252F__u2013_/* $VF was: spr┯– */() {
      return new sprlfja(this.spr_u2026_, this.spr_u2031_);
   }

   public int spr_u2521__u251B_/* $VF was: spr┡┛ */() {
      return sprnmp.spr_u2508__u2523_/* $VF was: spr┈┣ */(this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), this.spr_u2544__u250F_/* $VF was: spr╄┏ */());
   }

   public int spr_u201C__u251B_/* $VF was: spr“┛ */() {
      return sprnmp.spr_u258E__u2523_/* $VF was: spr▎┣ */(this.spr_u2030__u251C_/* $VF was: spr‰├ */());
   }

   public static sprczo spr_u2528__u251B_/* $VF was: spr┨┛ */(int i, int j, double d0, double d1) {
      return new sprczo(0, 0, i, j, d0, d1);
   }

   private sprczo(int a, int b, int c, int d, double x, double y) {
      this.spr_u2020_ = a;
      this.spr_u201D_ = b;
      this.spr_u2026_ = c;
      this.spr_u2031_ = d;
      this.spr_u203C_ = x;
      this.spr_u201C_ = y;
      if (x == 0.0 || y == 0.0) {
         this.spr_u2018_ = true;
         this.spr_u203C_ = 96.0;
         this.spr_u201C_ = 96.0;
      }
   }
}
