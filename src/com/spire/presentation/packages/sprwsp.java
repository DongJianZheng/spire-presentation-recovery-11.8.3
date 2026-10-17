package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

public final class sprwsp implements sprgaa {
   private final Method spr_u201D_;
   private final X509TrustManager spr_u2031_;

   public static sprgaa spr_u25A1__u2536_/* $VF was: spr□┶ */(X509TrustManager x509trustmanager) {
      try {
         Class oclass = x509trustmanager.getClass();
         String s = sprtcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("q?y2C$b%c\u0017y5\u007f9e\u0014n\u001fd%b3e\u0017y2D?p8v\"b$r");
         Class[] aclass = new Class[1];
         boolean flag = true;
         aclass[0] = X509Certificate.class;
         Method method;
         (method = oclass.getDeclaredMethod(s, aclass)).setAccessible(true);
         return new sprwsp(x509trustmanager, method);
      } catch (NoSuchMethodException nosuchmethodexception) {
         return null;
      }
   }

   public sprwsp(X509TrustManager x509trustmanager, Method method) {
      this.spr_u201D_ = method;
      this.spr_u2031_ = x509trustmanager;
   }

   @Override
   public X509Certificate spr_u25A5__u00AE_/* $VF was: spr▥® */(X509Certificate x509certificate) {
      try {
         Method method = this.spr_u201D_;
         X509TrustManager x509trustmanager = this.spr_u2031_;
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = x509certificate;
         TrustAnchor trustanchor;
         return (trustanchor = (TrustAnchor)method.invoke(x509trustmanager, aobject)) != null ? trustanchor.getTrustedCert() : null;
      } catch (IllegalAccessException illegalaccessexception) {
         throw new AssertionError();
      } catch (InvocationTargetException invocationtargetexception) {
         return null;
      }
   }
}
