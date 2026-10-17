package com.spire.presentation.packages;

public class sprnxf implements sprbj {
   private sprnxf(String name, int value) {
      this.spr_u201C_ = name;
      this.spr_u2019_ = value;
   }

   public static final sprnxf spr_u2122_ = new sprnxf(sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b0\u00187\u0012:H5N"), 9);
   public static final sprnxf spr_u2021_ = new sprnxf(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002,\u0011+\u001b&\u001ev\u00077"), 4);
   public static final sprnxf spr_u2022_ = new sprnxf(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002,\u0011+\u001b&\u001et\u00140\u001e)"), 10);
   public static final sprnxf spr_u00AE_ = new sprnxf(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002,\u0011+\u001b&\u001et\u00077"), 2);
   public static final sprnxf spr_u00A9_ = new sprnxf(sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0012:\u00150\u00185N?\b"), 5);
   private final int spr_u2019_;
   public static final sprnxf spr_u00B6_ = new sprnxf(sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0012:\u00150\u00185H?\b"), 3);
   private final String spr_u201C_;
   public static final sprnxf spr_u2018_ = new sprnxf(sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0012:\u00150\u00185J?\b"), 1);
   public static final sprnxf spr_u2020_ = new sprnxf(sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b0\u00187\u0012:H5J"), 7);
   public static final sprnxf spr_u2026_ = new sprnxf(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u001b&\u001c,\u0011v\u001ev"), 8);
   public static final sprnxf spr_u203C_ = new sprnxf(sprdus.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0012:\u00150\u00185H?\u000e5\u0017"), 11);
   public static final sprnxf spr_u201D_ = new sprnxf(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002,\u0011+\u001b&\u001ep\u00140\u001e)"), 12);
   public static final sprnxf spr_u2031_ = new sprnxf(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002,\u0011+\u001b&\u001ep\u00077"), 6);

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   public sprqag spr_u2541__u201C_/* $VF was: spr╁“ */() {
      switch (this.spr_u2019_) {
         case 1:
         case 2:
         case 7:
         case 10:
            return new sprqag(this.spr_u2019_, sprxbg.spr_u2031_);
         case 3:
         case 4:
         case 8:
         case 11:
            return new sprqag(this.spr_u2019_, sprvzf.spr_u2031_);
         case 5:
         case 6:
         case 9:
         case 12:
            return new sprqag(this.spr_u2019_, sprjag.spr_u2031_);
         default:
            return null;
      }
   }
}
