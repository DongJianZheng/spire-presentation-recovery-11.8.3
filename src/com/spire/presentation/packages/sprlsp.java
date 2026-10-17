package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

public class sprlsp {
   private static final sprlsp spr_u2031_ = spr_u25CD__u2535_/* $VF was: spr◍┵ */();

   public sprgaa spr_u2247__u2535_/* $VF was: spr≇┵ */(X509TrustManager x509trustmanager) {
      return new sprqmp(x509trustmanager.getAcceptedIssuers());
   }

   public void spr_u2578__u2535_/* $VF was: spr╸┵ */(Socket socket, InetSocketAddress inetsocketaddress, int i) throws IOException {
      socket.connect(inetsocketaddress, i);
   }

   public static <T> T spr_u2592__u2535_/* $VF was: spr▒┵ */(Object object, Class<T> oclass, String s) {
      Class oclass1;
      Class oclass2 = oclass1 = object.getClass();

      while (oclass2 != Object.class) {
         try {
            Field field = oclass1.getDeclaredField(s);
            field.setAccessible(true);
            Object object1;
            if ((object1 = field.get(object)) != null && oclass.isInstance(object1)) {
               return (T)oclass.cast(object1);
            }

            return null;
         } catch (NoSuchFieldException nosuchfieldexception) {
            oclass2 = oclass1 = oclass1.getSuperclass();
         } catch (IllegalAccessException illegalaccessexception) {
            throw new AssertionError();
         }
      }

      Object object2;
      return !s.equals(sprrsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e)\u0006)\r-\u001e)"))
            && (object2 = spr_u2592__u2535_/* $VF was: spr▒┵ */(object, Object.class, sprrzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B'J'A#R'"))) != null
         ? spr_u2592__u2535_/* $VF was: spr▒┵ */(object2, oclass, s)
         : null;
   }

   public static byte[] spr_u222E__u2534_/* $VF was: spr∮┴ */(List<sprdaq> list) {
      sprhrp sprhrp = new sprhrp();
      int i = 0;
      int j = list.size();

      for (int k = i; k < j; k = ++i) {
         sprdaq sprdaq;
         if ((sprdaq = (sprdaq)list.get(i)) != sprdaq.spr_u2018_) {
            sprhrp.spr_u2592__u00A9_/* $VF was: spr▒© */(sprdaq.toString().length());
            sprhrp.spr_u250D__u00AE_/* $VF was: spr┍® */(sprdaq.toString());
         }
      }

      return sprhrp.spr_u2021__u00AE_/* $VF was: spr‡® */();
   }

   public void spr_u2247__u2534_/* $VF was: spr≇┴ */(String s) {
      System.out.println(s);
   }

   public void spr_u2527__u2506_/* $VF was: spr┧┆ */(String s) {
      System.out.println(s);
   }

   public void spr_u2102__u2535_/* $VF was: sprℂ┵ */(SSLSocket sslsocket) {
   }

   public void spr_u2158__u2535_/* $VF was: spr⅘┵ */(Socket socket) throws SocketException {
   }

   public static sprlsp spr_u2500_/* $VF was: spr─ */() {
      return spr_u2031_;
   }

   public X509TrustManager spr_u222F__u2534_/* $VF was: spr∯┴ */(SSLSocketFactory sslsocketfactory) {
      return null;
   }

   public void spr_u2506__u2535_/* $VF was: spr┆┵ */(SSLSocket sslsocket, String s, List<sprdaq> list) {
   }

   public void spr_u2515__u2534_/* $VF was: spr┕┴ */(Socket socket) throws SocketException {
   }

   public String spr_uFE3C__u2534_/* $VF was: spr︼┴ */(SSLSocket sslsocket) {
      return null;
   }

   public String spr_u258D__u250F_/* $VF was: spr▍┏ */() {
      return sprrzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("i)n6R2");
   }


   public sprlsp() {
      super();
      return;
   }

   private static com.spire.presentation.packages.sprlsp spr_u25CD__u2535_() {
      try {
         java.lang.Class recoveredValue12;
         tryExitrecoveredValue0: {
   try {
            java.lang.String recoveredValue1 = "/\u0005!D-\u0004(\u0018#\u0003(D#\u0018+D/\u0005\"\u0019/\u00185\u001a8D\u001f9\u0000:-\u0018-\u0007)\u001e)\u0018?#!\u001a ";
            java.lang.String recoveredValue2 = com.spire.presentation.packages.sprrsd.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
            java.lang.Class recoveredValue3 = java.lang.Class.forName((java.lang.String)(recoveredValue2));
            java.lang.Class recoveredValue4 = recoveredValue3;
            recoveredValue12 = (java.lang.Class)(recoveredValue4);
            break tryExitrecoveredValue0;
         } catch (java.lang.ClassNotFoundException recoveredValue6) {
            java.lang.String recoveredValue7 = "-T%\b#V#E*ClN#T/I,_l^,C6\b2T-P+B'TlL1U'\b\u0011u\u000ev#T#K'R'T1o/V.";
            java.lang.String recoveredValue8 = com.spire.presentation.packages.sprrzz.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
            java.lang.Class recoveredValue9 = java.lang.Class.forName((java.lang.String)(recoveredValue8));
            java.lang.Class recoveredValue10 = recoveredValue9;
            recoveredValue12 = (java.lang.Class)(recoveredValue10);
            break tryExitrecoveredValue0;
         }
         }
         java.lang.String recoveredValue14;
         java.lang.String recoveredValue15;
         java.lang.Class[] recoveredValue16;
         java.lang.Class recoveredValue17;
         com.spire.presentation.packages.sprkdq recoveredValue18 = new com.spire.presentation.packages.sprkdq((switch (0) { default -> {
            recoveredValue14 = "\u0019)\u001e\u0019\u0019)9)\u0019?\u0003#\u0004\u0018\u0003/\u0001)\u001e?";
            recoveredValue15 = com.spire.presentation.packages.sprrsd.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
            recoveredValue16 = new java.lang.Class[1];
            recoveredValue17 = java.lang.Boolean.TYPE;
            ((java.lang.Object[])(recoveredValue16))[0] = recoveredValue17;
            yield (java.lang.Class)(null);
         } }), (java.lang.String)(recoveredValue15), (java.lang.Class[])(recoveredValue16));
         com.spire.presentation.packages.sprkdq recoveredValue19 = recoveredValue18;
         java.lang.String recoveredValue21;
         java.lang.String recoveredValue22;
         java.lang.Class[] recoveredValue23;
         java.lang.Class recoveredValue24;
         com.spire.presentation.packages.sprkdq recoveredValue25 = new com.spire.presentation.packages.sprkdq((switch (0) { default -> {
            recoveredValue21 = "1C6n-U6H#K'";
            recoveredValue22 = com.spire.presentation.packages.sprrzz.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
            recoveredValue23 = new java.lang.Class[1];
            recoveredValue24 = java.lang.String.class;
            ((java.lang.Object[])(recoveredValue23))[0] = recoveredValue24;
            yield (java.lang.Class)(null);
         } }), (java.lang.String)(recoveredValue22), (java.lang.Class[])(recoveredValue23));
         com.spire.presentation.packages.sprkdq recoveredValue26 = recoveredValue25;
         java.lang.Object recoveredValue27 = null;
         java.lang.Object recoveredValue28 = null;
         java.lang.Object recoveredValue29 = null;
         java.lang.Object recoveredValue30 = null;
         java.lang.reflect.Method recoveredValue31 = (java.lang.reflect.Method)((java.lang.reflect.Method)(recoveredValue27));
         java.lang.reflect.Method recoveredValue32 = (java.lang.reflect.Method)((java.lang.reflect.Method)(recoveredValue28));
         com.spire.presentation.packages.sprkdq recoveredValue33 = (com.spire.presentation.packages.sprkdq)((com.spire.presentation.packages.sprkdq)(recoveredValue29));
         com.spire.presentation.packages.sprkdq recoveredValue34 = (com.spire.presentation.packages.sprkdq)((com.spire.presentation.packages.sprkdq)(recoveredValue30));
         java.lang.reflect.Method recoveredValue93;
         java.lang.reflect.Method recoveredValue94;
         com.spire.presentation.packages.sprkdq recoveredValue95;
         java.lang.Object recoveredValue96;
         java.lang.Class recoveredValue97;
         java.lang.ClassNotFoundException recoveredValue98;
         java.lang.reflect.Method recoveredValue99;
         java.lang.reflect.Method recoveredValue100;
         com.spire.presentation.packages.sprkdq recoveredValue101;
         com.spire.presentation.packages.sprkdq recoveredValue102;
         java.lang.Object recoveredValue103;
         tryExitrecoveredValue35: {
   tryExitrecoveredValue36: {
   try {
            java.lang.String recoveredValue37 = "\u000b\"\u000e>\u0005%\u000eb\u0004)\u001eb>>\u000b*\f%\t\u001f\u001e-\u001e?";
            java.lang.String recoveredValue38 = com.spire.presentation.packages.sprrsd.spr_u2156__u201C_((java.lang.String)(recoveredValue37));
            java.lang.Class recoveredValue39 = java.lang.Class.forName((java.lang.String)(recoveredValue38));
            java.lang.Class recoveredValue40 = recoveredValue39;
            java.lang.String recoveredValue41 = "6G%u-E)C6";
            java.lang.String recoveredValue42 = com.spire.presentation.packages.sprrzz.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
            java.lang.Class[] recoveredValue43 = new java.lang.Class[1];
            java.lang.Class recoveredValue44 = java.net.Socket.class;
            ((java.lang.Object[])(recoveredValue43))[0] = recoveredValue44;
            java.lang.reflect.Method recoveredValue45 = ((java.lang.Class)(recoveredValue39)).getMethod((java.lang.String)(recoveredValue42), (java.lang.Class[])(recoveredValue43));
            java.lang.reflect.Method recoveredValue46 = recoveredValue45;
            recoveredValue31 = (java.lang.reflect.Method)(recoveredValue46);
            java.lang.String recoveredValue47 = "9\u00048\u000b+9#\t'\u000f8";
            java.lang.String recoveredValue48 = com.spire.presentation.packages.sprrsd.spr_u2156__u201C_((java.lang.String)(recoveredValue47));
            java.lang.Class[] recoveredValue49 = new java.lang.Class[1];
            java.lang.Class recoveredValue50 = java.net.Socket.class;
            ((java.lang.Object[])(recoveredValue49))[0] = recoveredValue50;
            java.lang.reflect.Method recoveredValue51 = ((java.lang.Class)(recoveredValue40)).getMethod((java.lang.String)(recoveredValue48), (java.lang.Class[])(recoveredValue49));
            java.lang.reflect.Method recoveredValue52 = recoveredValue51;
            recoveredValue32 = (java.lang.reflect.Method)(recoveredValue52);
            com.spire.presentation.packages.sprkdq recoveredValue53 = (com.spire.presentation.packages.sprkdq)((com.spire.presentation.packages.sprkdq)(recoveredValue29));
            java.lang.Object recoveredValue54 = (java.lang.Object)((java.lang.Object)(recoveredValue30));
            com.spire.presentation.packages.sprkdq recoveredValue78;
            com.spire.presentation.packages.sprkdq recoveredValue79;
            tryExitrecoveredValue55: {
      try {
               java.lang.String recoveredValue56 = "#H&T-O&\b,C6\b\fC6Q-T)";
               java.lang.String recoveredValue57 = com.spire.presentation.packages.sprrzz.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
               java.lang.Class recoveredValue58 = java.lang.Class.forName((java.lang.String)(recoveredValue57));
               com.spire.presentation.packages.sprkdq recoveredValue64 = new com.spire.presentation.packages.sprkdq((java.lang.Class)((byte[].class)), (java.lang.String)((com.spire.presentation.packages.sprrsd.spr_u2156__u201C_((java.lang.String)(("+\u000f8+ \u001a\"9)\u0006)\t8\u000f(:>\u00058\u0005/\u0005 "))))), (java.lang.Class[])((new java.lang.Class[0])));
               com.spire.presentation.packages.sprkdq recoveredValue65 = recoveredValue64;
               recoveredValue33 = (com.spire.presentation.packages.sprkdq)(recoveredValue65);
               recoveredValue53 = (com.spire.presentation.packages.sprkdq)(recoveredValue65);
               java.lang.String recoveredValue67;
               java.lang.String recoveredValue68;
               java.lang.Class[] recoveredValue69;
               java.lang.Class recoveredValue70;
               com.spire.presentation.packages.sprkdq recoveredValue71 = new com.spire.presentation.packages.sprkdq((switch (0) { default -> {
                  recoveredValue67 = "U'R\u0003J2H\u0012T-R-E-J1";
                  recoveredValue68 = com.spire.presentation.packages.sprrzz.spr_u2156__u201C_((java.lang.String)(recoveredValue67));
                  recoveredValue69 = new java.lang.Class[1];
                  recoveredValue70 = byte[].class;
                  ((java.lang.Object[])(recoveredValue69))[0] = recoveredValue70;
                  yield (java.lang.Class)(null);
               } }), (java.lang.String)(recoveredValue68), (java.lang.Class[])(recoveredValue69));
               com.spire.presentation.packages.sprkdq recoveredValue72 = recoveredValue71;
               recoveredValue34 = (com.spire.presentation.packages.sprkdq)(recoveredValue72);
               recoveredValue54 = (java.lang.Object)(recoveredValue72);
               recoveredValue78 = (com.spire.presentation.packages.sprkdq)(recoveredValue65);
      recoveredValue79 = (com.spire.presentation.packages.sprkdq)(recoveredValue72);
               break tryExitrecoveredValue55;
            } catch (java.lang.ClassNotFoundException recoveredValue74) {
               com.spire.presentation.packages.sprkdq recoveredValue75 = recoveredValue53;
               java.lang.Object recoveredValue76 = recoveredValue54;
               recoveredValue93 = (java.lang.reflect.Method)(recoveredValue46);
   recoveredValue94 = (java.lang.reflect.Method)(recoveredValue52);
   recoveredValue95 = (com.spire.presentation.packages.sprkdq)(recoveredValue75);
   recoveredValue96 = (java.lang.Object)((java.lang.Object)(recoveredValue76));
   recoveredValue97 = (java.lang.Class)(recoveredValue40);
   recoveredValue98 = (java.lang.ClassNotFoundException)(recoveredValue74);
               break tryExitrecoveredValue35;
            }
            }
            recoveredValue99 = (java.lang.reflect.Method)(recoveredValue46);
   recoveredValue100 = (java.lang.reflect.Method)(recoveredValue52);
   recoveredValue101 = (com.spire.presentation.packages.sprkdq)(recoveredValue78);
   recoveredValue102 = (com.spire.presentation.packages.sprkdq)(recoveredValue79);
   recoveredValue103 = (java.lang.Object)(recoveredValue40);
            break tryExitrecoveredValue36;
         } catch (java.lang.ClassNotFoundException recoveredValue81) {
            java.lang.reflect.Method recoveredValue82 = recoveredValue31;
            java.lang.reflect.Method recoveredValue83 = recoveredValue32;
            com.spire.presentation.packages.sprkdq recoveredValue84 = recoveredValue33;
            com.spire.presentation.packages.sprkdq recoveredValue85 = recoveredValue34;
            recoveredValue99 = (java.lang.reflect.Method)(recoveredValue82);
   recoveredValue100 = (java.lang.reflect.Method)(recoveredValue83);
   recoveredValue101 = (com.spire.presentation.packages.sprkdq)(recoveredValue84);
   recoveredValue102 = (com.spire.presentation.packages.sprkdq)(recoveredValue85);
   recoveredValue103 = (java.lang.Object)(recoveredValue81);
            break tryExitrecoveredValue36;
         } catch (java.lang.NoSuchMethodException recoveredValue87) {
            java.lang.reflect.Method recoveredValue88 = recoveredValue31;
            java.lang.reflect.Method recoveredValue89 = recoveredValue32;
            com.spire.presentation.packages.sprkdq recoveredValue90 = recoveredValue33;
            com.spire.presentation.packages.sprkdq recoveredValue91 = recoveredValue34;
            recoveredValue99 = (java.lang.reflect.Method)(recoveredValue88);
   recoveredValue100 = (java.lang.reflect.Method)(recoveredValue89);
   recoveredValue101 = (com.spire.presentation.packages.sprkdq)(recoveredValue90);
   recoveredValue102 = (com.spire.presentation.packages.sprkdq)(recoveredValue91);
   recoveredValue103 = (java.lang.Object)(recoveredValue87);
            break tryExitrecoveredValue36;
         }
         }
         com.spire.presentation.packages.sprqcq recoveredValue105 = new com.spire.presentation.packages.sprqcq((java.lang.Class)(recoveredValue12), (com.spire.presentation.packages.sprkdq)(recoveredValue19), (com.spire.presentation.packages.sprkdq)(recoveredValue26), (java.lang.reflect.Method)(recoveredValue99), (java.lang.reflect.Method)(recoveredValue100), (com.spire.presentation.packages.sprkdq)(recoveredValue101), (com.spire.presentation.packages.sprkdq)(recoveredValue102));
         return (com.spire.presentation.packages.sprlsp)(recoveredValue105);
   
         }
         com.spire.presentation.packages.sprqcq recoveredValue107 = new com.spire.presentation.packages.sprqcq((java.lang.Class)(recoveredValue12), (com.spire.presentation.packages.sprkdq)(recoveredValue19), (com.spire.presentation.packages.sprkdq)(recoveredValue26), (java.lang.reflect.Method)(recoveredValue93), (java.lang.reflect.Method)(recoveredValue94), (com.spire.presentation.packages.sprkdq)(recoveredValue95), (com.spire.presentation.packages.sprkdq)((com.spire.presentation.packages.sprkdq)(recoveredValue96)));
         return (com.spire.presentation.packages.sprlsp)(recoveredValue107);
      } catch (java.lang.ClassNotFoundException recoveredValue108) {
         try {
            java.lang.String recoveredValue109 = "?\u001f\"D?\u000f/\u001f>\u00038\u0013b\u0019?\u0006b9\u001f&\u000f\u0005\"\u001e)\u00128#!\u001a ";
            java.lang.String recoveredValue110 = com.spire.presentation.packages.sprrsd.spr_u2156__u201C_((java.lang.String)(recoveredValue109));
            java.lang.Class recoveredValue111 = java.lang.Class.forName((java.lang.String)(recoveredValue110));
            java.lang.Class recoveredValue112 = recoveredValue111;
            try {
               java.lang.String recoveredValue113 = "-T%\b'E.O2U'\b(C6R;\b#J2Hlg\u000ev\f";
               java.lang.String recoveredValue114 = com.spire.presentation.packages.sprrzz.spr_u2156__u201C_((java.lang.String)(recoveredValue113));
               java.lang.String recoveredValue115 = recoveredValue114;
               java.lang.Class recoveredValue116 = java.lang.Class.forName((java.lang.String)(recoveredValue114));
               java.lang.Class recoveredValue117 = recoveredValue116;
               java.lang.StringBuilder recoveredValue119 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue120 = ((java.lang.StringBuilder)(recoveredValue119)).insert((int)(0), (java.lang.String)(recoveredValue115));
               java.lang.String recoveredValue121 = "h:>\u0005:\u0003(\u000f>";
               java.lang.String recoveredValue122 = com.spire.presentation.packages.sprrsd.spr_u2156__u201C_((java.lang.String)(recoveredValue121));
               java.lang.StringBuilder recoveredValue123 = ((java.lang.StringBuilder)(recoveredValue120)).append((java.lang.String)(recoveredValue122));
               java.lang.String recoveredValue124 = ((java.lang.StringBuilder)(recoveredValue123)).toString();
               java.lang.Class recoveredValue125 = java.lang.Class.forName((java.lang.String)(recoveredValue124));
               java.lang.Class recoveredValue126 = recoveredValue125;
               java.lang.StringBuilder recoveredValue128 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue129 = ((java.lang.StringBuilder)(recoveredValue128)).insert((int)(0), (java.lang.String)(recoveredValue115));
               java.lang.String recoveredValue130 = "fe.O'H6v0I4O&C0";
               java.lang.String recoveredValue131 = com.spire.presentation.packages.sprrzz.spr_u2156__u201C_((java.lang.String)(recoveredValue130));
               java.lang.StringBuilder recoveredValue132 = ((java.lang.StringBuilder)(recoveredValue129)).append((java.lang.String)(recoveredValue131));
               java.lang.String recoveredValue133 = ((java.lang.StringBuilder)(recoveredValue132)).toString();
               java.lang.Class recoveredValue134 = java.lang.Class.forName((java.lang.String)(recoveredValue133));
               java.lang.Class recoveredValue135 = recoveredValue134;
               java.lang.StringBuilder recoveredValue137 = new java.lang.StringBuilder();
               java.lang.StringBuilder recoveredValue138 = ((java.lang.StringBuilder)(recoveredValue137)).insert((int)(0), (java.lang.String)(recoveredValue115));
               java.lang.String recoveredValue139 = "h9)\u0018:\u000f>:>\u0005:\u0003(\u000f>";
               java.lang.String recoveredValue140 = com.spire.presentation.packages.sprrsd.spr_u2156__u201C_((java.lang.String)(recoveredValue139));
               java.lang.StringBuilder recoveredValue141 = ((java.lang.StringBuilder)(recoveredValue138)).append((java.lang.String)(recoveredValue140));
               java.lang.String recoveredValue142 = ((java.lang.StringBuilder)(recoveredValue141)).toString();
               java.lang.Class recoveredValue143 = java.lang.Class.forName((java.lang.String)(recoveredValue142));
               java.lang.Class recoveredValue144 = recoveredValue143;
               java.lang.String recoveredValue145 = "2S6";
               java.lang.String recoveredValue146 = com.spire.presentation.packages.sprrzz.spr_u2156__u201C_((java.lang.String)(recoveredValue145));
               java.lang.Class[] recoveredValue147 = new java.lang.Class[2];
               java.lang.Class recoveredValue148 = javax.net.ssl.SSLSocket.class;
               ((java.lang.Object[])(recoveredValue147))[0] = recoveredValue148;
               ((java.lang.Object[])(recoveredValue147))[1] = recoveredValue126;
               java.lang.reflect.Method recoveredValue149 = ((java.lang.Class)(recoveredValue117)).getMethod((java.lang.String)(recoveredValue146), (java.lang.Class[])(recoveredValue147));
               java.lang.reflect.Method recoveredValue150 = recoveredValue149;
               java.lang.String recoveredValue151 = "+\u000f8";
               java.lang.String recoveredValue152 = com.spire.presentation.packages.sprrsd.spr_u2156__u201C_((java.lang.String)(recoveredValue151));
               java.lang.Class[] recoveredValue153 = new java.lang.Class[1];
               java.lang.Class recoveredValue154 = javax.net.ssl.SSLSocket.class;
               ((java.lang.Object[])(recoveredValue153))[0] = recoveredValue154;
               java.lang.reflect.Method recoveredValue155 = ((java.lang.Class)(recoveredValue117)).getMethod((java.lang.String)(recoveredValue152), (java.lang.Class[])(recoveredValue153));
               java.lang.reflect.Method recoveredValue156 = recoveredValue155;
               java.lang.String recoveredValue157 = "remove";
               java.lang.Class[] recoveredValue158 = new java.lang.Class[1];
               java.lang.Class recoveredValue159 = javax.net.ssl.SSLSocket.class;
               ((java.lang.Object[])(recoveredValue158))[0] = recoveredValue159;
               java.lang.reflect.Method recoveredValue160 = ((java.lang.Class)(recoveredValue117)).getMethod((java.lang.String)(recoveredValue157), (java.lang.Class[])(recoveredValue158));
               java.lang.reflect.Method recoveredValue161 = recoveredValue160;
               com.spire.presentation.packages.sprscq recoveredValue163 = new com.spire.presentation.packages.sprscq((java.lang.Class)(recoveredValue112), (java.lang.reflect.Method)(recoveredValue150), (java.lang.reflect.Method)(recoveredValue156), (java.lang.reflect.Method)(recoveredValue161), (java.lang.Class)(recoveredValue135), (java.lang.Class)(recoveredValue144));
               return (com.spire.presentation.packages.sprlsp)(recoveredValue163);
            } catch (java.lang.ClassNotFoundException recoveredValue164) {
               com.spire.presentation.packages.spridq recoveredValue166 = new com.spire.presentation.packages.spridq((java.lang.Class)(recoveredValue112));
               return (com.spire.presentation.packages.sprlsp)(recoveredValue166);
            } catch (java.lang.NoSuchMethodException recoveredValue167) {
               com.spire.presentation.packages.spridq recoveredValue169 = new com.spire.presentation.packages.spridq((java.lang.Class)(recoveredValue112));
               return (com.spire.presentation.packages.sprlsp)(recoveredValue169);
            }
         } catch (java.lang.ClassNotFoundException recoveredValue170) {
            com.spire.presentation.packages.sprlsp recoveredValue172 = new com.spire.presentation.packages.sprlsp();
            return (com.spire.presentation.packages.sprlsp)(recoveredValue172);
         }
      }
   }
}
