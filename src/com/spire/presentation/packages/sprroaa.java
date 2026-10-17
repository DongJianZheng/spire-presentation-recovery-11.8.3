package com.spire.presentation.packages;

public enum sprroaa {
   spr_u2019_("Default", -1),
   spr_u201D_("Left", 0),
   spr_u2020_(sprxaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0013C\u0002H\u0004"), 1),
   spr_u00B6_("Right", 2),
   spr_u2026_(sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0019@\u0018Z\nJ"), 3),
   spr_u203C_(sprrkf.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0005@\u0018A\u0005Q\u0019G\tW"), 4);

   private int spr_u201C_;
   private String spr_u2018_;

   sprroaa(String name, int value) { this.spr_u2018_ = name; this.spr_u201C_ = value; }

   public static sprroaa spr_u224C__u3181_/* $VF was: spr≌ㆁ */(long i) {
      sprroaa[] asprroaa = values();

      int a;
      for (int k = a = 0; k < asprroaa.length; k = ++a) {
         if (i == asprroaa[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprroaa[a];
         }
      }

      throw new sprdmia(sprxaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0019\r\u001eL\u0000HVY\u001eD\u0005\r\u0005Y\u0004D\u0018J7A\u001fJ\u0018@\u0013C\u0002"));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2018_;
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201C_;
   }

   static {
      sprroaa[] asprroaa = new sprroaa[6];
      boolean flag = true;
      asprroaa[0] = spr_u2019_;
      asprroaa[1] = spr_u201D_;
      asprroaa[2] = spr_u2020_;
      asprroaa[3] = spr_u00B6_;
      asprroaa[4] = spr_u2026_;
      asprroaa[5] = spr_u203C_;
   }
}
