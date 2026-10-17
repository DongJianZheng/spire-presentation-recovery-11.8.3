package com.spire.presentation.packages;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public final class sprwgga {
   private static final HashMap<Class, Class> spr_u203C_ = new HashMap<>();
   private static boolean[][] spr_u201D_;
   private static final HashMap<Class, Class> spr_u2031_ = new HashMap<>();

   public static boolean spr_u222E__u203B__uFEFF__u2014_/* $VF was: spr∮※﻿— */(Class<?> oclass, Class<?> oclass1) {
      return sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(oclass, oclass1);
   }

   public static boolean spr_u2516__u203B__uFEFF__u2014_/* $VF was: spr┖※﻿— */(sprjjia sprjjia, sprvfia... asprvfia) {
      sprdiia[] asprdiia = sprjjia.spr_u25D1_/* $VF was: spr◑ */();
      if (asprvfia.length != asprdiia.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < asprvfia.length; j = ++i) {
         if (!spr_u222E__u203B__uFEFF__u2014_/* $VF was: spr∮※﻿— */(asprvfia[i].spr_u21C7__u2503_/* $VF was: spr⇇┃ */(), asprdiia[i].spr_u00A9__u2242__uFEFF__u2014_/* $VF was: spr©≂﻿— */().spr_u21C7__u2503_/* $VF was: spr⇇┃ */())) {
            return false;
         }
      }

      return true;
   }

   static {
      boolean[][] aboolean6 = new boolean[7][];
      boolean flag = true;
      aboolean6[0] = new boolean[]{true, false, false, true, true, true, true};
      boolean[] aboolean = new boolean[7];
      boolean flag1 = true;
      aboolean[0] = false;
      aboolean[1] = true;
      aboolean[2] = true;
      aboolean[3] = true;
      aboolean[4] = true;
      aboolean[5] = true;
      aboolean[6] = true;
      aboolean6[1] = aboolean;
      boolean[] aboolean1 = new boolean[7];
      flag1 = true;
      aboolean1[0] = false;
      aboolean1[1] = false;
      aboolean1[2] = true;
      aboolean1[3] = true;
      aboolean1[4] = true;
      aboolean1[5] = true;
      aboolean1[6] = true;
      aboolean6[2] = aboolean1;
      boolean[] aboolean2 = new boolean[7];
      flag1 = true;
      aboolean2[0] = false;
      aboolean2[1] = false;
      aboolean2[2] = false;
      aboolean2[3] = true;
      aboolean2[4] = true;
      aboolean2[5] = true;
      aboolean2[6] = true;
      aboolean6[3] = aboolean2;
      boolean[] aboolean3 = new boolean[7];
      flag1 = true;
      aboolean3[0] = false;
      aboolean3[1] = false;
      aboolean3[2] = false;
      aboolean3[3] = false;
      aboolean3[4] = true;
      aboolean3[5] = true;
      aboolean3[6] = true;
      aboolean6[4] = aboolean3;
      boolean[] aboolean4 = new boolean[7];
      flag1 = true;
      aboolean4[0] = false;
      aboolean4[1] = false;
      aboolean4[2] = false;
      aboolean4[3] = false;
      aboolean4[4] = false;
      aboolean4[5] = true;
      aboolean4[6] = false;
      aboolean6[5] = aboolean4;
      boolean[] aboolean5 = new boolean[7];
      flag1 = true;
      aboolean5[0] = false;
      aboolean5[1] = false;
      aboolean5[2] = false;
      aboolean5[3] = false;
      aboolean5[4] = false;
      aboolean5[5] = true;
      aboolean5[6] = true;
      aboolean6[6] = aboolean5;
      spr_u201D_ = aboolean6;
      spr_u203C_.put(byte.class, Byte.class);
      spr_u203C_.put(short.class, Short.class);
      spr_u203C_.put(int.class, Integer.class);
      spr_u203C_.put(long.class, Long.class);
      spr_u203C_.put(float.class, Float.class);
      spr_u203C_.put(double.class, Double.class);
      spr_u203C_.put(boolean.class, Boolean.class);
      spr_u203C_.put(char.class, Character.class);
      spr_u203C_.put(void.class, Void.class);
      Iterator iterator = spr_u203C_.entrySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spr_u2031_.put((Class)entry.getValue(), (Class)entry.getKey());
      }
   }

   public static boolean spr_u254B__u2042__uFEFF__u2014_/* $VF was: spr╋⁂﻿— */(Method method, Class<?>... aclass) {
      Class[] aclass1 = method.getParameterTypes();
      if (aclass.length != aclass1.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < aclass.length; j = ++i) {
         if (!spr_u2155__u2042__uFEFF__u2014_/* $VF was: spr⅕⁂﻿— */(aclass[i], aclass1[i])) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u253C__u2042__uFEFF__u2014_/* $VF was: spr┼⁂﻿— */(Method method, Object... aobject) {
      Class[] aclass = method.getParameterTypes();
      if (aobject.length != aclass.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < aobject.length; j = ++i) {
         if (aobject[i] == null) {
            if (!aclass[i].isPrimitive()) {
               return true;
            }

            return false;
         }

         if (!spr_u2155__u2042__uFEFF__u2014_/* $VF was: spr⅕⁂﻿— */(aobject[i].getClass(), aclass[i])) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u2243__u2042__uFEFF__u2014_/* $VF was: spr≃⁂﻿— */(Class<?> oclass, Class<?> oclass1) {
      if (!oclass1.isPrimitive()) {
         return oclass1.equals(oclass);
      }

      if (!oclass.isPrimitive()) {
         oclass = spr_u2157__u2042__uFEFF__u2014_/* $VF was: spr⅗⁂﻿— */(oclass);
      }

      if (oclass == null) {
         return false;
      }

      byte b0 = spr_u2582__u2042__uFEFF__u2014_/* $VF was: spr▂⁂﻿— */(oclass1);
      byte b1 = spr_u2582__u2042__uFEFF__u2014_/* $VF was: spr▂⁂﻿— */(oclass);
      return b0 != -1 && b1 != -1 ? spr_u201D_[b1][b0] : false;
   }

   private static byte spr_u2582__u2042__uFEFF__u2014_(Class<?> type) {
      if (type.equals(Character.TYPE)) return 0;
      if (type.equals(Byte.TYPE)) return 1;
      if (type.equals(Short.TYPE)) return 2;
      if (type.equals(Integer.TYPE)) return 3;
      if (type.equals(Long.TYPE)) return 4;
      if (type.equals(Double.TYPE)) return 5;
      if (type.equals(Float.TYPE)) return 6;
      return -1;
   }

   public static boolean spr_u2155__u2042__uFEFF__u2014_/* $VF was: spr⅕⁂﻿— */(Class<?> oclass, Class<?> oclass1) {
      return oclass1.isAssignableFrom(oclass)
         || oclass.isPrimitive() && oclass1.isAssignableFrom(spr_u252E__u2042__uFEFF__u2014_/* $VF was: spr┮⁂﻿— */(oclass))
         || oclass1.isPrimitive() && spr_u2511__u2042__uFEFF__u2014_/* $VF was: spr┑⁂﻿— */(oclass, oclass1)
         || oclass1.isArray() && sprvvja.class.isAssignableFrom(oclass)
         || oclass.isArray() && sprvvja.class.isAssignableFrom(oclass1)
         || spr_u2243__u2042__uFEFF__u2014_/* $VF was: spr≃⁂﻿— */(oclass, oclass1);
   }

   public static boolean spr_uFE3B__u203B__uFEFF__u2014_/* $VF was: spr︻※﻿— */(Class<?> oclass, Class<?> oclass1) {
      return sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(oclass, spr_u2157__u2042__uFEFF__u2014_/* $VF was: spr⅗⁂﻿— */(oclass1));
   }

   public static boolean spr_u2511__u2042__uFEFF__u2014_/* $VF was: spr┑⁂﻿— */(Class<?> oclass, Class<?> oclass1) {
      return sprriia.spr_u2533__u2019_/* $VF was: spr┳’ */(oclass, spr_u252E__u2042__uFEFF__u2014_/* $VF was: spr┮⁂﻿— */(oclass1));
   }

   public static Class spr_u252E__u2042__uFEFF__u2014_/* $VF was: spr┮⁂﻿— */(Class<?> oclass) {
      return spr_u203C_.get(oclass);
   }

   public static Class spr_u2157__u2042__uFEFF__u2014_/* $VF was: spr⅗⁂﻿— */(Class<?> oclass) {
      return spr_u2031_.get(oclass);
   }

   public static boolean spr_u2503__u203B__uFEFF__u2014_/* $VF was: spr┃※﻿— */(Constructor constructor, Object... aobject) {
      Class[] aclass = constructor.getParameterTypes();
      if (aobject.length != aclass.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < aobject.length; j = ++i) {
         if (aobject[i] == null) {
            if (!aclass[i].isPrimitive()) {
               return true;
            }

            return false;
         }

         if (!spr_u2155__u2042__uFEFF__u2014_/* $VF was: spr⅕⁂﻿— */(aobject[i].getClass(), aclass[i])) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u21A1__u203B__uFEFF__u2014_/* $VF was: spr↡※﻿— */(Method method, Class<?>... aclass) {
      Class[] aclass1 = method.getParameterTypes();
      if (aclass.length != aclass1.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < aclass.length; j = ++i) {
         if (!spr_u222E__u203B__uFEFF__u2014_/* $VF was: spr∮※﻿— */(aclass[i], aclass1[i])) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u224C__u2042__uFEFF__u2014_/* $VF was: spr≌⁂﻿— */(Constructor constructor, Class<?>... aclass) {
      Class[] aclass1 = constructor.getParameterTypes();
      if (aclass.length != aclass1.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < aclass.length; j = ++i) {
         if (!spr_u2155__u2042__uFEFF__u2014_/* $VF was: spr⅕⁂﻿— */(aclass[i], aclass1[i])) {
            return false;
         }
      }

      return true;
   }
}
