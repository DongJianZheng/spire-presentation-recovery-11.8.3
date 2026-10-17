package com.spire.presentation.packages;

import java.lang.reflect.Method;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class sprcmh<T> implements PrivilegedAction<List<T>> {
   public final java.lang.Class spr_u201D_;
   public final sprszm spr_u2031_;

   public sprcmh(sprszm sprszm, Class oclass) {
      this.spr_u2031_ = sprszm;
      this.spr_u201D_ = oclass;
   }

   public List<T> spr_u2515__u201C_/* $VF was: spr┕“ */() {
      try {
         ArrayList arraylist = new ArrayList();

         Iterator iterator;
         for (Iterator iterator1 = iterator = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
            Class oclass = this.spr_u201D_;
            String s = sprtsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0017\u001c;\u0006\u0001\u001c\u0013\u0006\u0011\r");
            Class[] aclass = new Class[1];
            boolean flag = true;
            aclass[0] = Object.class;
            Method method = oclass.getMethod(s, aclass);
            Class oclass1 = this.spr_u201D_;
            Object[] aobject = new Object[1];
            boolean flag1 = true;
            aobject[0] = iterator.next();
            arraylist.add(oclass1.cast(method.invoke(null, aobject)));
         }

         return arraylist;
      } catch (Exception exception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, spraws.spr_u2156__u201C_/* $VF was: spr⅖“ */("B&T%EiO&UiH'W&J,\u0001.D=h'R=@'B,\u0001&OiU0Q,\u0001"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   @Override
   public List<T> run() { return this.spr_u2515__u201C_(); }
}
