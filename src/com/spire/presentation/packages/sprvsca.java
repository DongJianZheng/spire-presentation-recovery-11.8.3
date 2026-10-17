package com.spire.presentation.packages;

import java.lang.reflect.Method;

public final class sprvsca {
   private static Object spr_u2020_;
   private static Method spr_u2026_;
   private static Method spr_u203C_;
   private static Method spr_u201D_;
   private static boolean spr_u2031_;

   public static boolean spr_u2555__u2158_/* $VF was: spr╕⅘ */() {
      return spr_u2031_;
   }

   static {
      try {
         String s = System.getProperty(sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("#S9Q5\r4F2V7"));
         spr_u2031_ = "enabled".equalsIgnoreCase(s);
      } catch (Exception exception1) {
      }

      if (spr_u2031_) {
         try {
            Class oclass;
            Class oclass1 = oclass = Class.forName(sprose.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"{*',y,j%lce\"nyccE\"n*l?"));
            String s1 = sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("7F$o?D7F\"");
            Class[] aclass = new Class[1];
            boolean flag = true;
            aclass[0] = String.class;
            spr_u203C_ = oclass1.getMethod(s1, aclass);
            s1 = sprose.spr_u2156__u201C_/* $VF was: spr⅖“ */(")l/|*");
            aclass = new Class[1];
            flag = true;
            aclass[0] = Object.class;
            spr_u2026_ = oclass.getMethod(s1, aclass);
            s1 = sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("4F2V7");
            aclass = new Class[2];
            flag = true;
            aclass[0] = Object.class;
            aclass[1] = Throwable.class;
            spr_u201D_ = oclass.getMethod(s1, aclass);
            Method method = spr_u203C_;
            Object[] aobject = new Object[1];
            flag = true;
            aobject[0] = sprose.spr_u2156__u201C_/* $VF was: spr⅖“ */(">y${(");
            spr_u2020_ = method.invoke(null, aobject);
         } catch (Exception exception) {
         }
      }

      spr_u2031_ = spr_u2031_ & spr_u2020_ != null;
   }

   public static void spr_u2524__u00AE_/* $VF was: spr┤® */(String s) {
      if (spr_u2555__u2158_/* $VF was: spr╕⅘ */()) {
         try {
            Method method = spr_u2026_;
            Object object = spr_u2020_;
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = s;
            method.invoke(object, aobject);
            return;
         } catch (Exception exception) {
         }
      }
   }

   public static void spr_u2120__u2158_/* $VF was: spr℠⅘ */(String s, Throwable throwable) {
      if (spr_u2555__u2158_/* $VF was: spr╕⅘ */()) {
         try {
            Method method = spr_u201D_;
            Object object = spr_u2020_;
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = s;
            aobject[1] = throwable;
            method.invoke(object, aobject);
            return;
         } catch (Exception exception) {
         }
      }
   }

   public static void spr_u253D__u2159_/* $VF was: spr┽⅙ */(sprhpja sprhpja, String s, Object... aobject) {
      if (spr_u2555__u2158_/* $VF was: spr╕⅘ */()) {
         try {
            Method method = spr_u2026_;
            Object object = spr_u2020_;
            Object[] aobject1 = new Object[1];
            boolean flag = true;
            aobject1[0] = sprhpja.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
            method.invoke(object, aobject1);
            return;
         } catch (Exception exception) {
         }
      }
   }
}
