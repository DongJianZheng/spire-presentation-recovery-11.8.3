package com.spire.presentation.converter.equation.word.dls.collections.entityCollection;

import com.spire.presentation.packages.sprdzz;
import com.spire.presentation.packages.sprvrx;
import java.lang.reflect.Method;
import java.util.Iterator;

public class ChangeItemsReflect {
   private sprvrx<ObjectMethod> methodList = new sprvrx<>();

   public void dynamicInvoke(Integer integer, sprdzz sprdzz) {
      if (!this.methodList.isEmpty()) {
         Iterator iterator = this.methodList.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

         while (iterator.hasNext()) {
            ObjectMethod a;
            Class oclass = (a = (ObjectMethod)iterator.next()).getObject().getClass();

            try {
               String s = a.getMethodName();
               Class[] aclass = new Class[2];
               boolean flag = true;
               aclass[0] = Integer.class;
               aclass[1] = sprdzz.class;
               Method method = oclass.getMethod(s, aclass);
               Object object = a.getObject();
               Object[] aobject = new Object[2];
               flag = true;
               aobject[0] = integer;
               aobject[1] = sprdzz;
               method.invoke(object, aobject);
            } catch (Exception exception) {
               exception.printStackTrace();
            }
         }
      }
   }

   public sprvrx<ObjectMethod> getMethodList() {
      return this.methodList;
   }
}
