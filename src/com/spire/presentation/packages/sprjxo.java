package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.prefs.Preferences;
import java.util.HashMap;

public class sprjxo {
   private static final int spr_u2013_ = 5;
   private static Method spr_uFEFF__u2014_ = null;
   public static final int spr_u00AC_ = Integer.MIN_VALUE;
   private static final int spr_uFE3B_ = 0;
   private static Method spr_u203B_ = null;
   private static final String spr_u00A7_ = "HKEY_CLASSES_ROOT";
   public static final int spr_u2046_ = -2147483646;
   private static Method spr_u2122_ = null;
   private static final int spr_u2021_ = 2;
   public static final String spr_u2022_ = "SOFTWARE\\Microsoft\\Windows NT\\CurrentVersion\\Fonts";
   private static final String spr_u00AE_ = "HKEY_LOCAL_MACHINE";
   private static Method spr_u00A9_ = null;
   private static Method spr_u2019_ = null;
   private static Preferences spr_u00B6_ = Preferences.userRoot();
   private static final String spr_u201C_ = "HKEY_CURRENT_USER";
   private static final int spr_u2018_ = 983103;
   private static Method spr_u2020_ = null;
   public static final int spr_u2026_ = -2147483647;
   private static final int spr_u203C_ = 131097;
   private static Class<? extends Preferences> spr_u201D_ = (Class<? extends Preferences>)spr_u00B6_.getClass();
   private static Preferences spr_u2031_ = Preferences.systemRoot();

   public static Map<String, String> spr_u00A9__u2525_/* $VF was: spr©┥ */(int i, String s) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException, IOException {
      if (i != -2147483646 || !s.equals("SOFTWARE\\Microsoft\\Windows NT\\CurrentVersion\\Fonts")) {
         throw new IllegalArgumentException(sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("m?R0H8@qO4]qK#\u0004'E=Q4"));
      } else if (i == -2147483646) {
         return spr_u201D__u2525_/* $VF was: spr”┥ */(spr_u2031_, i, s);
      } else {
         return i == -2147483647 ? spr_u201D__u2525_/* $VF was: spr”┥ */(spr_u00B6_, i, s) : spr_u201D__u2525_/* $VF was: spr”┥ */(null, i, s);
      }
   }

   static {
      try {
         Class oclass = spr_u201D_;
         String s = sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0019s\u0014r\u0007n\"x\u0017R\u0000x\u001eV\u0015d");
         Class[] aclass = new Class[3];
         boolean flag = true;
         aclass[0] = int.class;
         aclass[1] = byte[].class;
         aclass[2] = int.class;
         spr_uFEFF__u2014_ = oclass.getDeclaredMethod(s, aclass);
         spr_uFEFF__u2014_.setAccessible(true);
         oclass = spr_u201D_;
         s = sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("s8J5K&W\u0003A6g=K\"A\u001aA(");
         aclass = new Class[1];
         flag = true;
         aclass[0] = int.class;
         spr_u00A9_ = oclass.getDeclaredMethod(s, aclass);
         spr_u00A9_.setAccessible(true);
         oclass = spr_u201D_;
         s = sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'t\u001ey\u001fj\u0003O\u0015z!h\u0015o\tK\u0011q\u0005x5e");
         aclass = new Class[2];
         flag = true;
         aclass[0] = int.class;
         aclass[1] = byte[].class;
         spr_u2019_ = oclass.getDeclaredMethod(s, aclass);
         spr_u2019_.setAccessible(true);
         oclass = spr_u201D_;
         s = sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006M?@>S\"v4C\u0014J$I\u0007E=Q4");
         aclass = new Class[3];
         flag = true;
         aclass[0] = int.class;
         aclass[1] = int.class;
         aclass[2] = int.class;
         spr_u203B_ = oclass.getDeclaredMethod(s, aclass);
         spr_u203B_.setAccessible(true);
         oclass = spr_u201D_;
         s = sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0019s\u0014r\u0007n\"x\u0017L\u0005x\u0002d9s\u0016r;x\t,");
         aclass = new Class[1];
         flag = true;
         aclass[0] = int.class;
         spr_u2122_ = oclass.getDeclaredMethod(s, aclass);
         spr_u2122_.setAccessible(true);
         oclass = spr_u201D_;
         s = sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006M?@>S\"v4C\u0014J$I\u001aA(a)");
         aclass = new Class[3];
         flag = true;
         aclass[0] = int.class;
         aclass[1] = int.class;
         aclass[2] = int.class;
         spr_u2020_ = oclass.getDeclaredMethod(s, aclass);
         spr_u2020_.setAccessible(true);
      } catch (Exception exception) {
      }
   }

   private static Map<String, String> spr_u201D__u2525_(Preferences arg0, int arg1, String arg2) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException, IOException {
      HashMap var3 = new HashMap();
      Method var10000 = spr_uFEFF__u2014_;
      Object[] var10002 = new Object[3];
      boolean var10004 = true;
      boolean var10007 = false;
      var10002[0] = new Integer(arg1);
      var10002[1] = spr_u322C__u20DD__u2524_(arg2);
      var10002[2] = new Integer(131097);
      int[] var4;
      if ((var4 = (int[])var10000.invoke(arg0, var10002))[1] != 0) {
         throw new IllegalArgumentException((new StringBuilder()).insert(0, sprjsg.spr_u2156__u201C_("\u0005L4\u0004\"]\"P4IqG0JqJ>PqB8J5\u0004%L4\u0004\"T4G8B8A5\u0004!E%Lk\u0004v")).append(spr_u2541__u251D_(arg1)).append("\\").append(arg2).append(sprhgaa.spr_u2156__u201C_(":")).toString());
      } else {
         var10000 = spr_u2122_;
         var10002 = new Object[1];
         var10004 = true;
         var10002[0] = new Integer(var4[0]);
         int[] var12 = (int[])var10000.invoke(arg0, var10002);
         int var6 = var12[2];
         int var7 = var12[4];

         int var8;
         for(int var13 = var8 = 0; var13 < var6; var13 = var8) {
            Method var14 = spr_u203B_;
            var10002 = new Object[3];
            var10004 = true;
            var10002[0] = new Integer(var4[0]);
            var10002[1] = new Integer(var8);
            var10002[2] = new Integer(var7 + 1);
            byte[] var15 = (byte[])var14.invoke(arg0, var10002);
            String var10 = spr_u2527__u251D_(var15);
            if (var15 == null || var10.isEmpty()) {
               return spr_u25A0__u251D_(arg1, arg2);
            }

            ++var8;
            var3.put(var10, spr_u2042__u251D_(arg0, arg1, arg2, var10));
         }

         Method var16 = spr_u00A9_;
         var10002 = new Object[1];
         var10004 = true;
         var10002[0] = new Integer(var4[0]);
         var16.invoke(arg0, var10002);
         return var3;
      }
   }

   private static java.lang.String spr_u2541__u251D_(int arg0) {
      if (!(arg0 != -2147483648)) {
         java.lang.String recoveredValue0 = "HKEY_CLASSES_ROOT";
         return (java.lang.String)(recoveredValue0);
      }
      if (!(arg0 != -2147483647)) {
         java.lang.String recoveredValue1 = "HKEY_CURRENT_USER";
         return (java.lang.String)(recoveredValue1);
      }
      if (!(arg0 != -2147483646)) {
         java.lang.String recoveredValue2 = "HKEY_LOCAL_MACHINE";
         return (java.lang.String)(recoveredValue2);
      }
      return (java.lang.String)(null);
   }

   private static byte[] spr_u322C__u20DD__u2524_(java.lang.String arg0) {
      if (arg0 != null) {
         java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue2 = ((java.lang.StringBuilder)(recoveredValue1)).insert((int)(0), (java.lang.String)(arg0));
         java.lang.String recoveredValue3 = "Q";
         java.lang.String recoveredValue4 = com.spire.presentation.packages.sprjsg.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
         java.lang.StringBuilder recoveredValue5 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue4));
         java.lang.String recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue5)).toString();
         java.lang.String recoveredValue7 = recoveredValue6;
         byte[] recoveredValue8 = ((java.lang.String)(recoveredValue6)).getBytes();
         return (byte[])(recoveredValue8);
      } else {
         java.lang.String recoveredValue9 = "";
         java.lang.String recoveredValue10 = recoveredValue9;
         java.lang.StringBuilder recoveredValue12 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue12)).insert((int)(0), (java.lang.String)(recoveredValue10));
         java.lang.String recoveredValue14 = "Q";
         java.lang.String recoveredValue15 = com.spire.presentation.packages.sprjsg.spr_u2156__u201C_((java.lang.String)(recoveredValue14));
         java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue13)).append((java.lang.String)(recoveredValue15));
         java.lang.String recoveredValue17 = ((java.lang.StringBuilder)(recoveredValue16)).toString();
         java.lang.String recoveredValue18 = recoveredValue17;
         byte[] recoveredValue19 = ((java.lang.String)(recoveredValue17)).getBytes();
         return (byte[])(recoveredValue19);
      }
   }

   private static java.lang.String spr_u2527__u251D_(byte[] arg0) {
      if (arg0 != null) {
         java.lang.String recoveredValue1 = new java.lang.String((byte[])(arg0));
         java.lang.String recoveredValue2 = recoveredValue1;
         int recoveredValue3 = ((java.lang.String)(recoveredValue1)).length();
         int recoveredValue4 = (recoveredValue3 - 1);
         char recoveredValue5 = ((java.lang.String)(recoveredValue1)).charAt((int)(recoveredValue4));
         if (recoveredValue5 != 0) {
            return (java.lang.String)(recoveredValue2);
         } else {
            int recoveredValue6 = ((java.lang.String)(recoveredValue2)).length();
            int recoveredValue7 = (recoveredValue6 - 1);
            java.lang.String recoveredValue8 = ((java.lang.String)(recoveredValue2)).substring((int)(0), (int)(recoveredValue7));
            return (java.lang.String)(recoveredValue8);
         }
      } else {
         return (java.lang.String)(null);
      }
   }

   private static java.lang.String spr_u2042__u251D_(java.util.prefs.Preferences arg0, int arg1, java.lang.String arg2, java.lang.String arg3) throws java.lang.IllegalArgumentException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.io.IOException {
      java.lang.reflect.Method recoveredValue0 = com.spire.presentation.packages.sprjxo.spr_uFEFF__u2014_;
      java.lang.Object[] recoveredValue1 = new java.lang.Object[3];
      java.lang.Integer recoveredValue3 = new java.lang.Integer((int)(arg1));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue3;
      byte[] recoveredValue4 = com.spire.presentation.packages.sprjxo.spr_u322C__u20DD__u2524_((java.lang.String)(arg2));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue4;
      java.lang.Integer recoveredValue6 = new java.lang.Integer((int)(131097));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue6;
      java.lang.Object recoveredValue7 = ((java.lang.reflect.Method)(recoveredValue0)).invoke((java.lang.Object)(arg0), (java.lang.Object[])(recoveredValue1));
      int[] recoveredValue8 = (int[])((java.lang.Object)(recoveredValue7));
      int[] recoveredValue9 = (int[])((java.lang.Object)(recoveredValue8));
      int[] recoveredValue10 = recoveredValue9;
      int recoveredValue11 = recoveredValue9[1];
      if (!(recoveredValue11 == 0)) {
         java.lang.IllegalArgumentException recoveredValue27 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhgaa.spr_u2156__u201C_((java.lang.String)(("I\u0018xPn\tn\u0004x\u001d=\u0013|\u001e=\u001er\u0004=\u0016t\u001eyPi\u0018xPn\u0000x\u0013t\u0016t\u0015yPm\u0011i\u0018'P:"))))))))).append((java.lang.String)((com.spire.presentation.packages.sprjxo.spr_u2541__u251D_((int)(arg1)))))))).append((java.lang.String)(("\\")))))).append((java.lang.String)(arg2))))).append((java.lang.String)((com.spire.presentation.packages.sprjsg.spr_u2156__u201C_((java.lang.String)(("v"))))))))).toString())));
         throw recoveredValue27;
      }
      java.lang.reflect.Method recoveredValue28 = com.spire.presentation.packages.sprjxo.spr_u2019_;
      java.lang.Object[] recoveredValue29 = new java.lang.Object[2];
      java.lang.Integer recoveredValue32 = new java.lang.Integer((int)((recoveredValue10[0])));
      ((java.lang.Object[])(recoveredValue29))[0] = recoveredValue32;
      byte[] recoveredValue33 = com.spire.presentation.packages.sprjxo.spr_u322C__u20DD__u2524_((java.lang.String)(arg3));
      ((java.lang.Object[])(recoveredValue29))[1] = recoveredValue33;
      java.lang.Object recoveredValue34 = ((java.lang.reflect.Method)(recoveredValue28)).invoke((java.lang.Object)(arg0), (java.lang.Object[])(recoveredValue29));
      byte[] recoveredValue35 = (byte[])((java.lang.Object)(recoveredValue34));
      byte[] recoveredValue36 = (byte[])((java.lang.Object)(recoveredValue35));
      byte[] recoveredValue37 = recoveredValue36;
      java.lang.reflect.Method recoveredValue38 = com.spire.presentation.packages.sprjxo.spr_u00A9_;
      java.lang.Object[] recoveredValue39 = new java.lang.Object[1];
      java.lang.Integer recoveredValue42 = new java.lang.Integer((int)((recoveredValue10[0])));
      ((java.lang.Object[])(recoveredValue39))[0] = recoveredValue42;
      java.lang.Object recoveredValue43 = ((java.lang.reflect.Method)(recoveredValue38)).invoke((java.lang.Object)(arg0), (java.lang.Object[])(recoveredValue39));
      if (!(recoveredValue37 == null)) {
         java.lang.String recoveredValue44 = com.spire.presentation.packages.sprjxo.spr_u2527__u251D_((byte[])(recoveredValue37));
         return (java.lang.String)(recoveredValue44);
      }
      java.lang.String recoveredValue45 = com.spire.presentation.packages.sprjxo.spr_u2533__u251D_((int)(arg1), (java.lang.String)(arg2), (java.lang.String)(arg3));
      return (java.lang.String)(recoveredValue45);
   }

   private static java.lang.String spr_u2533__u251D_(int arg0, java.lang.String arg1, java.lang.String arg2) throws java.io.IOException {
      java.util.Map recoveredValue0 = com.spire.presentation.packages.sprjxo.spr_u25A0__u251D_((int)(arg0), (java.lang.String)(arg1));
      java.lang.Object recoveredValue1 = ((java.util.Map)(recoveredValue0)).get((java.lang.Object)(arg2));
      java.lang.String recoveredValue2 = (java.lang.String)(recoveredValue1);
      return (java.lang.String)(recoveredValue2);
   }

   private static java.util.Map<java.lang.String, java.lang.String> spr_u25A0__u251D_(int arg0, java.lang.String arg1) throws java.io.IOException {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue2 = recoveredValue1;
      java.util.HashMap recoveredValue4 = new java.util.HashMap();
      java.util.HashMap recoveredValue5 = recoveredValue4;
      java.lang.Runtime recoveredValue6 = java.lang.Runtime.getRuntime();
      java.lang.StringBuilder recoveredValue8 = new java.lang.StringBuilder();
      java.lang.String recoveredValue9 = "o\u0015zPl\u0005x\u0002dP?";
      java.lang.String recoveredValue10 = com.spire.presentation.packages.sprhgaa.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
      java.lang.StringBuilder recoveredValue11 = ((java.lang.StringBuilder)(recoveredValue8)).insert((int)(0), (java.lang.String)(recoveredValue10));
      java.lang.String recoveredValue12 = com.spire.presentation.packages.sprjxo.spr_u2541__u251D_((int)(arg0));
      java.lang.StringBuilder recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue11)).append((java.lang.String)(recoveredValue12));
      java.lang.String recoveredValue14 = "\\";
      java.lang.StringBuilder recoveredValue15 = ((java.lang.StringBuilder)(recoveredValue13)).append((java.lang.String)(recoveredValue14));
      java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue15)).append((java.lang.String)(arg1));
      java.lang.String recoveredValue17 = "s";
      java.lang.String recoveredValue18 = com.spire.presentation.packages.sprjsg.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
      java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue16)).append((java.lang.String)(recoveredValue18));
      java.lang.String recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue19)).toString();
      java.lang.Process recoveredValue21 = ((java.lang.Runtime)(recoveredValue6)).exec((java.lang.String)(recoveredValue20));
      java.lang.Process recoveredValue22 = recoveredValue21;
      java.io.BufferedReader recoveredValue27 = new java.io.BufferedReader((java.io.Reader)((new java.io.InputStreamReader((java.io.InputStream)((((java.lang.Process)(recoveredValue22)).getInputStream()))))));
      java.io.BufferedReader recoveredValue28 = recoveredValue27;
      java.io.BufferedReader recoveredValue29 = (java.io.BufferedReader)(recoveredValue27);
      looprecoveredValue30: while (true) {
         java.lang.String recoveredValue31 = ((java.io.BufferedReader)(recoveredValue29)).readLine();
         java.lang.String recoveredValue32 = recoveredValue31;
         if (recoveredValue31 == null) {
            return (java.util.Map<java.lang.String, java.lang.String>)((java.util.Map)(recoveredValue5));
         } else {
            java.lang.String recoveredValue33 = "\"X7B";
            java.lang.String recoveredValue34 = com.spire.presentation.packages.sprhgaa.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
            boolean recoveredValue35 = ((java.lang.String)(recoveredValue32)).contains((java.lang.CharSequence)(recoveredValue34));
            if ((recoveredValue35 ? 1 : 0) != 0) {
               java.util.StringTokenizer recoveredValue39 = new java.util.StringTokenizer((java.lang.String)(recoveredValue32), (java.lang.String)((com.spire.presentation.packages.sprjsg.spr_u2156__u201C_((java.lang.String)(("\u0004X"))))));
               java.util.StringTokenizer recoveredValue40 = recoveredValue39;
               looprecoveredValue41: while (true) {
                  boolean recoveredValue42 = ((java.util.StringTokenizer)(recoveredValue40)).hasMoreTokens();
                  if ((recoveredValue42 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue43 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
                     java.lang.String recoveredValue44 = "\u0014";
                     java.lang.String recoveredValue45 = com.spire.presentation.packages.sprhgaa.spr_u2156__u201C_((java.lang.String)(recoveredValue44));
                     java.lang.String[] recoveredValue46 = ((java.lang.String)(recoveredValue43)).split((java.lang.String)(recoveredValue45));
                     java.lang.String[] recoveredValue47 = recoveredValue46;
                     java.lang.String recoveredValue48 = recoveredValue47[0];
                     java.lang.String recoveredValue49 = ((java.lang.String)(recoveredValue48)).trim();
                     java.lang.String recoveredValue50 = recoveredValue47[1];
                     java.lang.String recoveredValue51 = ((java.lang.String)(recoveredValue50)).trim();
                     java.lang.Object recoveredValue52 = ((java.util.Map)(recoveredValue5)).put((java.lang.Object)(recoveredValue49), (java.lang.Object)(recoveredValue51));
                     ((java.lang.StringBuilder)(recoveredValue2)).setLength((int)(0));
                     java.io.BufferedReader recoveredValue53 = (java.io.BufferedReader)(recoveredValue28);
                     recoveredValue29 = recoveredValue53;
                     continue looprecoveredValue30;
                  } else {
                     java.lang.String recoveredValue54 = ((java.util.StringTokenizer)(recoveredValue40)).nextToken();
                     java.lang.String recoveredValue55 = recoveredValue54;
                     java.lang.String recoveredValue56 = "\"X7B";
                     java.lang.String recoveredValue57 = com.spire.presentation.packages.sprhgaa.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
                     boolean recoveredValue58 = ((java.lang.String)(recoveredValue54)).startsWith((java.lang.String)(recoveredValue57));
                     if ((recoveredValue58 ? 1 : 0) == 0) {
                        java.lang.StringBuilder recoveredValue59 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue55));
                        java.lang.String recoveredValue60 = " ";
                        java.lang.StringBuilder recoveredValue61 = ((java.lang.StringBuilder)(recoveredValue59)).append((java.lang.String)(recoveredValue60));
                        continue looprecoveredValue41;
                     } else {
                        java.lang.String recoveredValue62 = "-q";
                        java.lang.String recoveredValue63 = com.spire.presentation.packages.sprjsg.spr_u2156__u201C_((java.lang.String)(recoveredValue62));
                        java.lang.StringBuilder recoveredValue64 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue63));
                        continue looprecoveredValue41;
                     }
                  }
               }
            } else {
               java.io.BufferedReader recoveredValue65 = (java.io.BufferedReader)(recoveredValue28);
               recoveredValue29 = recoveredValue65;
               continue looprecoveredValue30;
            }
         }
      }
   }
}
