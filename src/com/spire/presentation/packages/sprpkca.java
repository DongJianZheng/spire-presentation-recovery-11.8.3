package com.spire.presentation.packages;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.TreeSet;

public class sprpkca {
   public static Set<String> spr_u251F__u2159_/* $VF was: spr┟⅙ */(Class oclass, sprcha sprcha) {
      Field[] afield = oclass.getDeclaredFields();
      TreeSet treeset = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
      Field[] afield1 = afield;
      int i = afield.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         Field field;
         if (spr_u252F__u2159_/* $VF was: spr┯⅙ */((field = afield1[j]).getModifiers())) {
            treeset.add(sprcha.spr_u2019__u2026_/* $VF was: spr’… */(field));
         }
      }

      return treeset;
   }

   public static Set<String> spr_u2544__u2159_/* $VF was: spr╄⅙ */(Class oclass, sprcha sprcha) {
      Method[] amethod = oclass.getDeclaredMethods();
      TreeSet treeset = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
      Method[] amethod1 = amethod;
      int i = amethod.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         Method method;
         if (spr_u252F__u2159_/* $VF was: spr┯⅙ */((method = amethod1[j]).getModifiers())) {
            treeset.add(sprcha.spr_u25CD__u2026_/* $VF was: spr◍… */(method));
         }
      }

      return treeset;
   }

   public static Set<String> spr_u2155__u2158_/* $VF was: spr⅕⅘ */(Class oclass, sprcha sprcha) {
      TreeSet treeset;
      (treeset = new TreeSet<>(String.CASE_INSENSITIVE_ORDER)).addAll(spr_u251F__u2159_/* $VF was: spr┟⅙ */(oclass, sprcha));
      treeset.addAll(spr_u21A1__u2159_/* $VF was: spr↡⅙ */(oclass, sprcha));
      treeset.addAll(spr_u2544__u2159_/* $VF was: spr╄⅙ */(oclass, sprcha));
      return treeset;
   }

   public static Set<String> spr_u21A1__u2159_/* $VF was: spr↡⅙ */(Class oclass, sprcha sprcha) {
      Constructor[] aconstructor = oclass.getDeclaredConstructors();
      TreeSet treeset = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
      Constructor[] aconstructor1 = aconstructor;
      int i = aconstructor.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         Constructor constructor;
         if ((constructor = aconstructor1[j]).getParameterTypes().length != 0 && spr_u252F__u2159_/* $VF was: spr┯⅙ */(constructor.getModifiers())) {
            treeset.add(sprcha.spr_u2544__u2026_/* $VF was: spr╄… */(constructor));
         }
      }

      return treeset;
   }

   private static boolean spr_u252F__u2159_(int arg0) {
      boolean recoveredValue0 = java.lang.reflect.Modifier.isPublic((int)(arg0));
      return recoveredValue0;
   }
}
