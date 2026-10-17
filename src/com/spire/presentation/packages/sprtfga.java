package com.spire.presentation.packages;

public enum sprtfga {
   spr_u00AE_(Object.class),
   spr_u00AC_(boolean.class),
   spr_u2018_(Boolean.class),
   spr_u2019_(byte.class),
   spr_u2122_(Byte.class),
   spr_u2020_(short.class),
   spr_u2031_(Short.class),
   spr_u00A7_(char.class),
   spr_u00A9_(Character.class),
   spr_u00B6_(int.class),
   spr_u2026_(Integer.class),
   spr_u203B_(float.class),
   spr_uFE3B_(Float.class),
   spr_u203C_(long.class),
   spr_u201C_(Long.class),
   spr_u201D_(double.class),
   spr_u2046_(Double.class);

   private Class<?> spr_u2021_;

   public static sprtfga spr_u2554__u2042__uFEFF__u2014_/* $VF was: spr╔⁂﻿— */(Class<?> oclass) {
      if (oclass.equals(boolean.class)) {
         return spr_u00AC_;
      } else if (oclass.equals(Boolean.class)) {
         return spr_u2018_;
      } else if (oclass.equals(byte.class)) {
         return spr_u2019_;
      } else if (oclass.equals(Byte.class)) {
         return spr_u2122_;
      } else if (oclass.equals(short.class)) {
         return spr_u2020_;
      } else if (oclass.equals(Short.class)) {
         return spr_u2031_;
      } else if (oclass.equals(char.class)) {
         return spr_u00A7_;
      } else if (oclass.equals(Character.class)) {
         return spr_u00A9_;
      } else if (oclass.equals(int.class)) {
         return spr_u00B6_;
      } else if (oclass.equals(Integer.class)) {
         return spr_u2026_;
      } else if (oclass.equals(float.class)) {
         return spr_u203B_;
      } else if (oclass.equals(Float.class)) {
         return spr_uFE3B_;
      } else if (oclass.equals(long.class)) {
         return spr_u203C_;
      } else if (oclass.equals(Long.class)) {
         return spr_u201C_;
      } else if (oclass.equals(double.class)) {
         return spr_u201D_;
      } else {
         return oclass.equals(Double.class) ? spr_u2046_ : spr_u00AE_;
      }
   }

   static {
      sprtfga[] asprtfga = new sprtfga[17];
      boolean flag = true;
      asprtfga[0] = spr_u00AE_;
      asprtfga[1] = spr_u00AC_;
      asprtfga[2] = spr_u2018_;
      asprtfga[3] = spr_u2019_;
      asprtfga[4] = spr_u2122_;
      asprtfga[5] = spr_u2020_;
      asprtfga[6] = spr_u2031_;
      asprtfga[7] = spr_u00A7_;
      asprtfga[8] = spr_u00A9_;
      asprtfga[9] = spr_u00B6_;
      asprtfga[10] = spr_u2026_;
      asprtfga[11] = spr_u203B_;
      asprtfga[12] = spr_uFE3B_;
      asprtfga[13] = spr_u203C_;
      asprtfga[14] = spr_u201C_;
      asprtfga[15] = spr_u201D_;
      asprtfga[16] = spr_u2046_;
   }

   private sprtfga(Class<?> arg2) {
      this.spr_u2021_ = arg2;
   }
}
