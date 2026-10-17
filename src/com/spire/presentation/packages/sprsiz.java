package com.spire.presentation.packages;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class sprsiz {
   private String spr_u203C_;
   private spragp spr_u201D_ = new spragp();
   private static Class[] spr_u2031_;

   public sprsiz(String s) {
      this.spr_u203C_ = "";
      this.spr_u203C_ = s;
   }

   static {
      Class[] aclass = new Class[4];
      boolean flag = true;
      aclass[0] = String.class;
      aclass[1] = String.class;
      aclass[2] = String.class;
      aclass[3] = sprywq.class;
      spr_u2031_ = aclass;
   }

   public void spr_u2529__u2590_/* $VF was: spr┩▐ */(String s, String s1, Class oclass) throws NoSuchMethodException, sprpjz {
      Constructor a;
      if ((a = oclass.getConstructor(spr_u2031_)) == null) {
         String s3 = sprpnia.spr_u2156__u201C_/* $VF was: spr⅖“ */("C'~,x'k%*,x;e;0ii%k:yiqywib(|,dn~ix,{<c;o-**e'y=x<i=e;$");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = oclass.getName();
         throw new sprpjz(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject));
      }

      String s2 = s;
      if (s1 != null && s1.length() != 0) {
         s2 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s2, '#' + s1);
      }

      this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s2, a);
   }

   public void spr_u2018__u2590_/* $VF was: spr‘▐ */(String s, Class oclass) throws NoSuchMethodException, sprpjz {
      this.spr_u2529__u2590_/* $VF was: spr┩▐ */(this.spr_u203C_, s, oclass);
   }

   public void spr_u252D__u2590_/* $VF was: spr┭▐ */(String s, String[] astring, Class oclass) throws NoSuchMethodException, sprpjz {
      String[] a = astring;
      int i = astring.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         String s1 = a[ax];
         ax++;
         this.spr_u2529__u2590_/* $VF was: spr┩▐ */(s, s1, oclass);
      }
   }

   public sprqwq spr_u25D0__u258F_/* $VF was: spr◐▏ */(String s, String s1, String s2, sprywq sprywq) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String s3 = new StringBuilder().insert(0, s2).append('#').append(s1).toString();
      int a;
      if ((a = this.spr_u201D_.spr_u2591__u251F_/* $VF was: spr░┟ */(s3)) < 0) {
         a = this.spr_u201D_.spr_u2591__u251F_/* $VF was: spr░┟ */(s2);
      }

      if (a < 0) {
         a = this.spr_u201D_.spr_u2591__u251F_/* $VF was: spr░┟ */("");
      }

      if (a >= 0) {
         Constructor constructor = (Constructor)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(a);
         Object[] aobject = new Object[4];
         boolean flag = true;
         aobject[0] = s;
         aobject[1] = s1;
         aobject[2] = s2;
         aobject[3] = sprywq;
         return (sprqwq)constructor.newInstance(aobject);
      } else {
         return new sprzmz(s, s1, s2, sprywq);
      }
   }
}
