package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;

public class sprscq extends spridq {
   private final Class<?> spr_u2020_;
   private final Method spr_u2026_;
   private final Class<?> spr_u203C_;
   private final Method spr_u201D_;
   private final Method spr_u2031_;

   @Override
   public void spr_u2102__u2535_/* $VF was: sprℂ┵ */(SSLSocket sslsocket) {
      try {
         Method method = this.spr_u2031_;
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = sslsocket;
         method.invoke(null, aobject);
      } catch (IllegalAccessException illegalaccessexception) {
         throw new AssertionError();
      } catch (InvocationTargetException invocationtargetexception) {
         throw new AssertionError();
      }
   }

   @Override
   public java.lang.String spr_uFE3C__u2534_(javax.net.ssl.SSLSocket arg0) {
      try {
         java.lang.reflect.Method recoveredValue0 = ((com.spire.presentation.packages.sprscq)(this)).spr_u201D_;
         java.lang.Object[] recoveredValue1 = new java.lang.Object[1];
         ((java.lang.Object[])(recoveredValue1))[0] = arg0;
         java.lang.Object recoveredValue2 = ((java.lang.reflect.Method)(recoveredValue0)).invoke((java.lang.Object)(null), (java.lang.Object[])(recoveredValue1));
         java.lang.reflect.InvocationHandler recoveredValue3 = java.lang.reflect.Proxy.getInvocationHandler((java.lang.Object)(recoveredValue2));
         com.spire.presentation.packages.sprgsp recoveredValue4 = (com.spire.presentation.packages.sprgsp)((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprgsp recoveredValue5 = recoveredValue4;
         boolean recoveredValue6 = com.spire.presentation.packages.sprgsp.spr_u250C__u2535_((com.spire.presentation.packages.sprgsp)(recoveredValue4));
         if ((recoveredValue6 ? 1 : 0) != 0) {
            boolean recoveredValue7 = com.spire.presentation.packages.sprgsp.spr_u250C__u2535_((com.spire.presentation.packages.sprgsp)(recoveredValue5));
            if (!((recoveredValue7 ? 1 : 0) == 0)) {
               return (java.lang.String)(null);
            }
            java.lang.String recoveredValue8 = com.spire.presentation.packages.sprgsp.spr_u322C__u20DD__u2535_((com.spire.presentation.packages.sprgsp)(recoveredValue5));
            return (java.lang.String)(recoveredValue8);
         } else {
            java.lang.String recoveredValue9 = com.spire.presentation.packages.sprgsp.spr_u322C__u20DD__u2535_((com.spire.presentation.packages.sprgsp)(recoveredValue5));
            if (!(recoveredValue9 != null)) {
               java.util.logging.Logger recoveredValue10 = com.spire.presentation.packages.sprlyp.spr_u2031_;
               java.util.logging.Level recoveredValue11 = java.util.logging.Level.INFO;
               java.lang.String recoveredValue12 = " Y1[Av\u0000y\rw\u0000v\n5\u0005g\u000ee\u0011p\u0005/AF1Q85\u0000{\u00055)A5EN'At\u0013pAq\bf\u0000w\rp\u0005;A\\\u00125\u0000y\u0011{Lw\u000ez\u00155\u000e{Aa\tpAw\u000ez\u00155\u0002y\u0000f\u00125\u0011t\u0015}^";
               java.lang.String recoveredValue13 = com.spire.presentation.packages.sprovy.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
               ((java.util.logging.Logger)(recoveredValue10)).log((java.util.logging.Level)(recoveredValue11), (java.lang.String)(recoveredValue13));
               return (java.lang.String)(null);
            }
            boolean recoveredValue14 = com.spire.presentation.packages.sprgsp.spr_u250C__u2535_((com.spire.presentation.packages.sprgsp)(recoveredValue5));
            if (!((recoveredValue14 ? 1 : 0) == 0)) {
               return (java.lang.String)(null);
            }
            java.lang.String recoveredValue15 = com.spire.presentation.packages.sprgsp.spr_u322C__u20DD__u2535_((com.spire.presentation.packages.sprgsp)(recoveredValue5));
            return (java.lang.String)(recoveredValue15);
         }
      } catch (java.lang.reflect.InvocationTargetException recoveredValue16) {
         java.lang.AssertionError recoveredValue18 = new java.lang.AssertionError();
         throw recoveredValue18;
      } catch (java.lang.IllegalAccessException recoveredValue19) {
         java.lang.AssertionError recoveredValue21 = new java.lang.AssertionError();
         throw recoveredValue21;
      }
   }

   public sprscq(Class<?> oclass, Method method, Method method1, Method method2, Class<?> oclass1, Class<?> oclass2) {
      super(oclass);
      this.spr_u2026_ = method;
      this.spr_u201D_ = method1;
      this.spr_u2031_ = method2;
      this.spr_u203C_ = oclass1;
      this.spr_u2020_ = oclass2;
   }

   @Override
   public void spr_u2506__u2535_/* $VF was: spr┆┵ */(SSLSocket sslsocket, String s, List<sprdaq> list) {
      ArrayList arraylist = new ArrayList(list.size());
      int i = 0;
      int j = list.size();

      for (int k = i; k < j; k = ++i) {
         sprdaq sprdaq;
         if ((sprdaq = (sprdaq)list.get(i)) != sprdaq.spr_u2018_) {
            arraylist.add(sprdaq.toString());
         }
      }

      try {
         ClassLoader classloader = sprlsp.class.getClassLoader();
         Class[] aclass = new Class[2];
         boolean flag = true;
         aclass[0] = this.spr_u203C_;
         aclass[1] = this.spr_u2020_;
         Object object = Proxy.newProxyInstance(classloader, aclass, new sprgsp(arraylist));
         Method method = this.spr_u2026_;
         Object[] aobject = new Object[2];
         boolean flag1 = true;
         aobject[0] = sslsocket;
         aobject[1] = object;
         method.invoke(null, aobject);
      } catch (InvocationTargetException invocationtargetexception) {
         throw new AssertionError(invocationtargetexception);
      } catch (IllegalAccessException illegalaccessexception) {
         throw new AssertionError(illegalaccessexception);
      }
   }
}
