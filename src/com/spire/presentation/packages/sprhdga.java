package com.spire.presentation.packages;

import java.lang.reflect.Array;

public class sprhdga {
   public static <T> T[] spr_u215A__u2042__uFEFF__u2014_/* $VF was: spr⅚⁂﻿— */(Class<T> oclass, int i) {
      boolean flag = spryhea.class.isAssignableFrom(oclass);
      Object[] aobject = (Object[])Array.newInstance(oclass, i);
      if (flag) {
         try {
            int j = 0;

            while (j < aobject.length) {
               int k = j;
               Object object = oclass.newInstance();
               j++;
               aobject[k] = object;
            }
         } catch (Exception exception) {
            throw new RuntimeException(exception);
         }
      }

      return (T[])aobject;
   }
}
