package com.spire.presentation.converter.equation.word.dls.collections.entityCollection;

import com.spire.presentation.packages.sprraia;

public class ObjectMethod {
   private String methodName;
   private Object object;

   @Override
   public int hashCode() {
      return this.getObject().hashCode() ^ this.getMethodName().hashCode();
   }

   public String getMethodName() {
      return this.methodName;
   }

   public Object getObject() {
      return this.object;
   }

   @Override
   public boolean equals(Object object) {
      ObjectMethod objectmethod1 = (ObjectMethod)object;
      return this.getObject() == objectmethod1.getObject() && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.getMethodName(), objectmethod1.getMethodName());
   }

   public ObjectMethod(Object object, String s) {
      this.object = object;
      this.methodName = s;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int i2 = 4 << 4 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
