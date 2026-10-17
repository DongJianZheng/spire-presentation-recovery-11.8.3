package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public class sprqcq extends sprlsp {
   private final sprkdq<Socket> spr_u00B6_;
   private final sprkdq<Socket> spr_u201C_;
   private final sprkdq<Socket> spr_u2018_;
   private final Method spr_u2020_;
   private final Method spr_u2026_;
   private final Class<?> spr_u203C_;
   private static final int spr_u201D_ = 4000;
   private final sprkdq<Socket> spr_u2031_;

   @Override
   public void spr_u2506__u2535_/* $VF was: spr┆┵ */(SSLSocket sslsocket, String s, List<sprdaq> list) {
      if (s != null) {
         sprkdq sprkdq = this.spr_u201C_;
         Object[] aobject2 = new Object[1];
         boolean flag1 = true;
         aobject2[0] = true;
         sprkdq.spr_u232C__u2534_/* $VF was: spr⌬┴ */(sslsocket, aobject2);
         sprkdq = this.spr_u2031_;
         aobject2 = new Object[1];
         flag1 = true;
         aobject2[0] = s;
         sprkdq.spr_u232C__u2534_/* $VF was: spr⌬┴ */(sslsocket, aobject2);
      }

      if (this.spr_u00B6_ != null && this.spr_u00B6_.spr_u2509__u2535_/* $VF was: spr┉┵ */(sslsocket)) {
         Object[] aobject1 = new Object[1];
         boolean flag = true;
         aobject1[0] = spr_u222E__u2534_/* $VF was: spr∮┴ */(list);
         Object[] aobject = aobject1;
         this.spr_u00B6_.spr_u2520__u2535_/* $VF was: spr┠┵ */(sslsocket, aobject);
      }
   }

   @Override
   public void spr_u2158__u2535_/* $VF was: spr⅘┵ */(Socket socket) throws SocketException {
      if (this.spr_u2020_ != null) {
         try {
            Method method = this.spr_u2020_;
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = socket;
            method.invoke(null, aobject);
         } catch (IllegalAccessException illegalaccessexception) {
            throw new RuntimeException(illegalaccessexception);
         } catch (InvocationTargetException invocationtargetexception) {
            throw new RuntimeException(invocationtargetexception.getCause());
         }
      }
   }

      public sprqcq(java.lang.Class<?> arg0, com.spire.presentation.packages.sprkdq<java.net.Socket> arg1, com.spire.presentation.packages.sprkdq<java.net.Socket> arg2, java.lang.reflect.Method arg3, java.lang.reflect.Method arg4, com.spire.presentation.packages.sprkdq<java.net.Socket> arg5, com.spire.presentation.packages.sprkdq<java.net.Socket> arg6) {
      super();
      this.spr_u203C_ = (java.lang.Class<?>)(arg0);
      this.spr_u201C_ = (com.spire.presentation.packages.sprkdq<java.net.Socket>)(arg1);
      this.spr_u2031_ = (com.spire.presentation.packages.sprkdq<java.net.Socket>)(arg2);
      this.spr_u2020_ = arg3;
      this.spr_u2026_ = arg4;
      this.spr_u2018_ = (com.spire.presentation.packages.sprkdq<java.net.Socket>)(arg5);
      this.spr_u00B6_ = (com.spire.presentation.packages.sprkdq<java.net.Socket>)(arg6);
      return;
   }


   @Override
   public void spr_u2578__u2535_/* $VF was: spr╸┵ */(Socket socket, InetSocketAddress inetsocketaddress, int i) throws IOException {
      try {
         socket.connect(inetsocketaddress, i);
      } catch (AssertionError assertionerror) {
         if (sprtpp.spr_u21A1__u2534_/* $VF was: spr↡┴ */(assertionerror)) {
            throw new IOException(assertionerror);
         } else {
            throw assertionerror;
         }
      } catch (SecurityException securityexception) {
         IOException ioexception = new IOException(sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("#5\u0005(\u00169\u000f\"\bm\u000f#F.\t#\b(\u00059"));
         ioexception.initCause(securityexception);
         throw ioexception;
      }
   }

   @Override
   public String spr_uFE3C__u2534_/* $VF was: spr︼┴ */(SSLSocket sslsocket) {
      if (this.spr_u2018_ == null) {
         return null;
      }

      if (!this.spr_u2018_.spr_u2509__u2535_/* $VF was: spr┉┵ */(sslsocket)) {
         return null;
      }

      sprkdq sprkdq = this.spr_u2018_;
      Object[] aobject = new Object[0];
      boolean flag = true;
      byte[] abyte;
      return (abyte = (byte[])sprkdq.spr_u2520__u2535_/* $VF was: spr┠┵ */(sslsocket, aobject)) != null ? new String(abyte, sprtpp.spr_u2031_) : null;
   }

   @Override
   public void spr_u2515__u2534_/* $VF was: spr┕┴ */(Socket socket) throws SocketException {
      if (this.spr_u2026_ != null) {
         try {
            Method method = this.spr_u2026_;
            Object[] aobject = new Object[1];
            boolean flag = true;
            aobject[0] = socket;
            method.invoke(null, aobject);
         } catch (IllegalAccessException illegalaccessexception) {
            throw new RuntimeException(illegalaccessexception);
         } catch (InvocationTargetException invocationtargetexception) {
            throw new RuntimeException(invocationtargetexception.getCause());
         }
      }
   }

   @Override
   public void spr_u2527__u2506_/* $VF was: spr┧┆ */(String s) {
      int i = 0;
      int j = s.length();

      for (int l = i; l < j; l = ++i) {
         int k;
         k = (k = s.indexOf(10, i)) != -1 ? k : j;

         while ((i = Math.min(k, i + 4000)) < k) {
         }
      }
   }

   @Override
   public sprgaa spr_u2247__u2535_/* $VF was: spr≇┵ */(X509TrustManager x509trustmanager) {
      sprgaa sprgaa;
      return (sprgaa = sprwsp.spr_u25A1__u2536_/* $VF was: spr□┶ */(x509trustmanager)) != null ? sprgaa : super.spr_u2247__u2535_/* $VF was: spr≇┵ */(x509trustmanager);
   }

   @Override
   public X509TrustManager spr_u222F__u2534_/* $VF was: spr∯┴ */(SSLSocketFactory sslsocketfactory) {
      Object object;
      Object object1;
      if ((object = spr_u2592__u2535_/* $VF was: spr▒┵ */(sslsocketfactory, this.spr_u203C_, sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0011825\u00105\u000f1\u00161\u0010'"))) == null
         )
       {
         try {
            Class oclass = Class.forName(
               sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0005\"\u000bc\u0001\"\t*\n(H,\b)\u0014\"\u000f)H*\u000b>H\"\u0014*H.\t#\u0015.\u00144\u00169H\u001e5\u00016,\u0014,\u000b(\u0012(\u0014>/ \u0016!"
               ),
               false,
               sslsocketfactory.getClass().getClassLoader()
            );
            object = spr_u2592__u2535_/* $VF was: spr▒┵ */(sslsocketfactory, oclass, sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0011825\u00105\u000f1\u00161\u0010'"));
         } catch (ClassNotFoundException classnotfoundexception) {
            return null;
         }

         object1 = object;
      } else {
         object1 = object;
      }

      X509TrustManager x509trustmanager;
      return (
               x509trustmanager = spr_u2592__u2535_/* $VF was: spr▒┵ */(
                  object1, X509TrustManager.class, sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001exVt2?\u0013>\u0012\u0000\u0007#\u0007*\u0003?")
               )
            )
            != null
         ? x509trustmanager
         : spr_u2592__u2535_/* $VF was: spr▒┵ */(object, X509TrustManager.class, sprqpp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016&\u0017'\u0016\u0019\u0003:\u00033\u0007&"));
   }
}
