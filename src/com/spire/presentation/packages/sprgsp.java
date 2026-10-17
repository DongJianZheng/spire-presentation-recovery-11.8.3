package com.spire.presentation.packages;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;

public class sprgsp implements InvocationHandler {
   private String spr_u203C_;
   private final List<String> spr_u201D_;
   private boolean spr_u2031_;

   public sprgsp(List<String> list) {
      this.spr_u201D_ = list;
   }

   @Override
   public Object invoke(Object object, Method method, Object[] aobject) throws Throwable {
      String s = method.getName();
      Class oclass = method.getReturnType();
      if (aobject == null) {
         aobject = sprtpp.spr_u201D_;
      }

      if (s.equals(sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(H+M4O/N")) && boolean.class == oclass) {
         return true;
      }

      if (s.equals(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b1\u001d*\u001e/\u0001-\u001a:\n")) && void.class == oclass) {
         this.spr_u2031_ = true;
         return null;
      }

      if (s.equals(sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("M)R/R8R7N")) && aobject.length == 0) {
         return this.spr_u201D_;
      }

      if ((
            s.equals(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u000b3\u000b<\u001a\u000f\u001c0\u001a0\r0\u0002"))
               || s.equals(sprlhz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(X7X8I"))
         )
         && String.class == oclass
         && aobject.length == 1
         && aobject[0] instanceof List) {
         List list = (List)aobject[0];
         int i = 0;
         int j = list.size();

         for (int k = i; k < j; k = ++i) {
            if (this.spr_u201D_.contains(list.get(i))) {
               return this.spr_u203C_ = (String)list.get(i);
            }
         }

         return this.spr_u203C_ = this.spr_u201D_.get(0);
      } else if ((s.equals(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u001c0\u001a0\r0\u0002\f\u000b3\u000b<\u001a:\n")) || s.equals("selected"))
         && aobject.length == 1) {
         this.spr_u203C_ = (String)aobject[0];
         return null;
      } else {
         return method.invoke(this, aobject);
      }
   }

   public static boolean spr_u250C__u2535_(com.spire.presentation.packages.sprgsp arg0) {
      boolean recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static java.lang.String spr_u322C__u20DD__u2535_(com.spire.presentation.packages.sprgsp arg0) {
      java.lang.String recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }
}
