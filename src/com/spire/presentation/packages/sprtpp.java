package com.spire.presentation.packages;

import com.spire.presentation.collections.CommentList;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

public final class sprtpp {
   public static final byte[] spr_u203C_;
   public static final String[] spr_u201D_;
   public static final Charset spr_u2031_ = Charset.forName("UTF-8");

   public static String[] spr_u00AC__u2534_/* $VF was: spr¬┴ */(String[] astring, String s) {
      String[] astring2 = new String[astring.length + 1];
      boolean flag = true;
      String[] astring1 = astring2;
      System.arraycopy(astring, 0, astring1, 0, astring.length);
      astring1[astring1.length - 1] = s;
      return astring1;
   }

   public static String spr_u2511__u2535_/* $VF was: spr┑┵ */(sprehq sprehq) {
      return sprehq.spr_u2541__u2534_/* $VF was: spr╁┴ */() != sprehq.spr_u25A1__u2534_/* $VF was: spr□┴ */(sprehq.spr_u25A9__u2534_/* $VF was: spr▩┴ */())
         ? new StringBuilder().insert(0, sprehq.spr_u00A7__u2533_/* $VF was: spr§┳ */()).append(":").append(sprehq.spr_u2541__u2534_/* $VF was: spr╁┴ */()).toString()
         : sprehq.spr_u00A7__u2533_/* $VF was: spr§┳ */();
   }

   public static boolean spr_u21A1__u2534_/* $VF was: spr↡┴ */(AssertionError assertionerror) {
      return assertionerror.getCause() != null
         && assertionerror.getMessage() != null
         && assertionerror.getMessage().contains(CommentList.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005+\u0016=\r-\t \u0003#\u0007n\u0004/\u000b\"\u0007*"));
   }

   public static void spr_u251E__u2535_/* $VF was: spr┞┵ */(ServerSocket serversocket) {
      if (serversocket != null) {
         try {
            serversocket.close();
            return;
         } catch (RuntimeException runtimeexception) {
            throw runtimeexception;
         } catch (Exception exception) {
         }
      }
   }

   public static boolean spr_u2514__u252B_/* $VF was: spr└┫ */(String[] astring, String s) {
      return Arrays.asList(astring).contains(s);
   }

   public static ThreadFactory spr_u2501__u2534_/* $VF was: spr━┴ */(String s, boolean i) {
      return new sprvpp(s, (boolean)i);
   }

   public static String spr_u201D__u2534_/* $VF was: spr”┴ */(String s) {
      int i = 0;
      int j = s.length();
      int j1 = i;

      while (j1 < j) {
         int k;
         if ((k = s.codePointAt(i)) <= 31 || k >= 127) {
            sprhrp sprhrp;
            (sprhrp = new sprhrp()).spr_u2546__u00AE_/* $VF was: spr╆® */(s, 0, i);
            int l = i;

            for (int i1 = l; i1 < j; i1 = l) {
               sprhrp.spr_u251A__u00AE_/* $VF was: spr┚® */((k = s.codePointAt(l)) > 31 && k < 127 ? k : 63);
               l += Character.charCount(k);
            }

            return sprhrp.spr_u252D__u00A9_/* $VF was: spr┭© */();
         }

         j1 = i += Character.charCount(k);
      }

      return s;
   }

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u203C_ = abyte;
      String[] astring = new String[0];
      flag = true;
      spr_u201D_ = astring;
   }

   public static boolean spr_u2524__u2534_/* $VF was: spr┤┴ */(Object object, Object object1) {
      return object == object1 || object != null && object.equals(object1);
   }

   public static boolean spr_u2444__u2535_/* $VF was: spr⑄┵ */(sprrca sprrca, int i, TimeUnit timeunit) {
      try {
         return spr_u2509__u2534_/* $VF was: spr┉┴ */(sprrca, i, timeunit);
      } catch (IOException ioexception) {
         return false;
      }
   }

   public static String spr_u322F__u20E0__u2535_/* $VF was: spr㈯⃠┵ */(String s) {
      try {
         return sprvrp.spr_u2022__u2536_/* $VF was: spr•┶ */(MessageDigest.getInstance("SHA-1").digest(s.getBytes("UTF-8"))).spr_u257F__u2536_/* $VF was: spr╿┶ */();
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new AssertionError(nosuchalgorithmexception);
      } catch (UnsupportedEncodingException unsupportedencodingexception) {
         throw new AssertionError(unsupportedencodingexception);
      }
   }

   public static void spr_u25A1__u2535_/* $VF was: spr□┵ */(Closeable closeable) {
      if (closeable != null) {
         try {
            closeable.close();
            return;
         } catch (RuntimeException runtimeexception) {
            throw runtimeexception;
         } catch (Exception exception) {
         }
      }
   }

   public static sprvrp spr_u2525__u2535_/* $VF was: spr┥┵ */(sprvrp sprvrp) {
      try {
         return sprvrp.spr_u2022__u2536_/* $VF was: spr•┶ */(MessageDigest.getInstance("SHA-1").digest(sprvrp.spr_u21C7_/* $VF was: spr⇇ */()));
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new AssertionError(nosuchalgorithmexception);
      }
   }

   public static <T> T[] spr_u2154__u2535_(java.lang.Class<T> arg0, T[] arg1, T[] arg2) {
      java.util.List recoveredValue0 = com.spire.presentation.packages.sprtpp.spr_u3020__u2535_((java.lang.Object[])(arg1), (java.lang.Object[])(arg2));
      java.util.List recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.util.List)(recoveredValue1)).size();
      java.lang.Object recoveredValue3 = java.lang.reflect.Array.newInstance((java.lang.Class)(arg0), (int)(recoveredValue2));
      java.lang.Object[] recoveredValue4 = (java.lang.Object[])(recoveredValue3);
      java.lang.Object[] recoveredValue5 = (java.lang.Object[])(recoveredValue4);
      java.lang.Object[] recoveredValue6 = ((java.util.List)(recoveredValue1)).toArray((java.lang.Object[])(recoveredValue5));
      return (T[])((java.lang.Object[])(recoveredValue6));
   }

   public static void spr_u232D__u252B_/* $VF was: spr⌭┫ */(long i, long j, long k) {
      if ((j | k) < 0L || j > i || i - j < k) {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   public static void spr_u253B__u2535_/* $VF was: spr┻┵ */(Socket socket) {
      if (socket != null) {
         try {
            socket.close();
            return;
         } catch (AssertionError assertionerror) {
            if (!spr_u21A1__u2534_/* $VF was: spr↡┴ */(assertionerror)) {
               throw assertionerror;
            }
         } catch (RuntimeException runtimeexception) {
            throw runtimeexception;
         } catch (Exception exception) {
         }
      }
   }

   public static String spr_u2440__u2534_/* $VF was: spr⑀┴ */(String s) {
      try {
         return sprvrp.spr_u2022__u2536_/* $VF was: spr•┶ */(MessageDigest.getInstance("MD5").digest(s.getBytes("UTF-8"))).spr_u215C__u2536_/* $VF was: spr⅜┶ */();
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new AssertionError(nosuchalgorithmexception);
      } catch (UnsupportedEncodingException unsupportedencodingexception) {
         throw new AssertionError(unsupportedencodingexception);
      }
   }

   public static <T> List<T> spr_u2449__u2534_/* $VF was: spr⑉┴ */(List<T> list) {
      return Collections.unmodifiableList(new ArrayList<>(list));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean spr_u2509__u2534_(com.spire.presentation.packages.sprrca arg0, int arg1, java.util.concurrent.TimeUnit arg2) throws java.io.IOException {
      long recoveredValue0 = java.lang.System.nanoTime();
      long recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.spratp recoveredValue2 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
      boolean recoveredValue3 = ((com.spire.presentation.packages.spratp)(recoveredValue2)).spr_u2592__u252B_();
      if ((recoveredValue3 ? 1 : 0) == 0) {
         long recoveredValue4 = 9223372036854775807L;
         com.spire.presentation.packages.spratp recoveredValue5 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
         long recoveredValue6 = (long)(arg1);
         long recoveredValue7 = ((java.util.concurrent.TimeUnit)(arg2)).toNanos((long)(recoveredValue6));
         long recoveredValue8 = java.lang.Math.min((long)(recoveredValue4), (long)(recoveredValue7));
         long recoveredValue9 = (recoveredValue1 + recoveredValue8);
         com.spire.presentation.packages.spratp recoveredValue10 = ((com.spire.presentation.packages.spratp)(recoveredValue5)).spr_u2530__u2536_((long)(recoveredValue9));
         com.spire.presentation.packages.sprhrp recoveredValue47;
         int recoveredValue48;
         tryExitrecoveredValue11: {
   try {
            com.spire.presentation.packages.sprhrp recoveredValue13 = new com.spire.presentation.packages.sprhrp();
            com.spire.presentation.packages.sprhrp recoveredValue14 = recoveredValue13;
            com.spire.presentation.packages.sprrca recoveredValue15 = (com.spire.presentation.packages.sprrca)(arg0);
            looprecoveredValue16: while (true) {
               long recoveredValue17 = ((com.spire.presentation.packages.sprrca)(recoveredValue15)).spr_u251F__u00A9_((com.spire.presentation.packages.sprhrp)(recoveredValue14), (long)(2048L));
               int recoveredValue18 = (recoveredValue17 > -1L ? 1 : recoveredValue17 == -1L ? 0 : -1);
               if (recoveredValue18 == 0) {
                  int recoveredValue19 = 1;
                  recoveredValue47 = (com.spire.presentation.packages.sprhrp)(recoveredValue14);
   recoveredValue48 = (int)(recoveredValue19);
                  break tryExitrecoveredValue11;
               } else {
                  ((com.spire.presentation.packages.sprhrp)(recoveredValue14)).spr_u222D_();
                  com.spire.presentation.packages.sprrca recoveredValue21 = (com.spire.presentation.packages.sprrca)(arg0);
                  recoveredValue15 = recoveredValue21;
                  continue looprecoveredValue16;
               }
            }
         } catch (java.io.InterruptedIOException recoveredValue22) {
            int recoveredValue33;
            tryExitrecoveredValue23: {
      try {
               int recoveredValue24 = 0;
               recoveredValue33 = (int)(recoveredValue24);
               break tryExitrecoveredValue23;
            } catch (java.lang.Throwable recoveredValue26) {
               int recoveredValue27 = (recoveredValue4 > 9223372036854775807L ? 1 : recoveredValue4 == 9223372036854775807L ? 0 : -1);
               if (recoveredValue27 != 0) {
                  com.spire.presentation.packages.spratp recoveredValue28 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
                  long recoveredValue29 = (recoveredValue1 + recoveredValue4);
                  com.spire.presentation.packages.spratp recoveredValue30 = ((com.spire.presentation.packages.spratp)(recoveredValue28)).spr_u2530__u2536_((long)(recoveredValue29));
                  throw recoveredValue26;
               } else {
                  com.spire.presentation.packages.spratp recoveredValue31 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
                  com.spire.presentation.packages.spratp recoveredValue32 = ((com.spire.presentation.packages.spratp)(recoveredValue31)).spr_u250B__u2536_();
                  throw recoveredValue26;
               }
            }
            }
            int recoveredValue34 = (recoveredValue4 > 9223372036854775807L ? 1 : recoveredValue4 == 9223372036854775807L ? 0 : -1);
            if (!(recoveredValue34 != 0)) {
               com.spire.presentation.packages.spratp recoveredValue35 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
               com.spire.presentation.packages.spratp recoveredValue36 = ((com.spire.presentation.packages.spratp)(recoveredValue35)).spr_u250B__u2536_();
               return ((recoveredValue33 & 1) != 0);
            }
            com.spire.presentation.packages.spratp recoveredValue37 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
            long recoveredValue38 = (recoveredValue1 + recoveredValue4);
            com.spire.presentation.packages.spratp recoveredValue39 = ((com.spire.presentation.packages.spratp)(recoveredValue37)).spr_u2530__u2536_((long)(recoveredValue38));
            return ((recoveredValue33 & 1) != 0);
         } catch (java.lang.Throwable recoveredValue40) {
            int recoveredValue41 = (recoveredValue4 > 9223372036854775807L ? 1 : recoveredValue4 == 9223372036854775807L ? 0 : -1);
            if (recoveredValue41 != 0) {
               com.spire.presentation.packages.spratp recoveredValue42 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
               long recoveredValue43 = (recoveredValue1 + recoveredValue4);
               com.spire.presentation.packages.spratp recoveredValue44 = ((com.spire.presentation.packages.spratp)(recoveredValue42)).spr_u2530__u2536_((long)(recoveredValue43));
               throw recoveredValue40;
            } else {
               com.spire.presentation.packages.spratp recoveredValue45 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
               com.spire.presentation.packages.spratp recoveredValue46 = ((com.spire.presentation.packages.spratp)(recoveredValue45)).spr_u250B__u2536_();
               throw recoveredValue40;
            }
         }
         }
         int recoveredValue49 = (recoveredValue4 > 9223372036854775807L ? 1 : recoveredValue4 == 9223372036854775807L ? 0 : -1);
         if (!(recoveredValue49 != 0)) {
            com.spire.presentation.packages.spratp recoveredValue50 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
            com.spire.presentation.packages.spratp recoveredValue51 = ((com.spire.presentation.packages.spratp)(recoveredValue50)).spr_u250B__u2536_();
            return ((recoveredValue48 & 1) != 0);
         }
         com.spire.presentation.packages.spratp recoveredValue52 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
         long recoveredValue53 = (recoveredValue1 + recoveredValue4);
         com.spire.presentation.packages.spratp recoveredValue54 = ((com.spire.presentation.packages.spratp)(recoveredValue52)).spr_u2530__u2536_((long)(recoveredValue53));
         return ((recoveredValue48 & 1) != 0);
      } else {
         com.spire.presentation.packages.spratp recoveredValue55 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
         long recoveredValue56 = ((com.spire.presentation.packages.spratp)(recoveredValue55)).spr_u25A2__u252B_();
         long recoveredValue57 = (recoveredValue56 - recoveredValue1);
         long recoveredValue58 = recoveredValue57;
         com.spire.presentation.packages.spratp recoveredValue59 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
         long recoveredValue60 = (long)(arg1);
         long recoveredValue61 = ((java.util.concurrent.TimeUnit)(arg2)).toNanos((long)(recoveredValue60));
         long recoveredValue62 = java.lang.Math.min((long)(recoveredValue58), (long)(recoveredValue61));
         long recoveredValue63 = (recoveredValue1 + recoveredValue62);
         com.spire.presentation.packages.spratp recoveredValue64 = ((com.spire.presentation.packages.spratp)(recoveredValue59)).spr_u2530__u2536_((long)(recoveredValue63));
         com.spire.presentation.packages.sprhrp recoveredValue101;
         int recoveredValue102;
         tryExitrecoveredValue65: {
   try {
            com.spire.presentation.packages.sprhrp recoveredValue67 = new com.spire.presentation.packages.sprhrp();
            com.spire.presentation.packages.sprhrp recoveredValue68 = recoveredValue67;
            com.spire.presentation.packages.sprrca recoveredValue69 = (com.spire.presentation.packages.sprrca)(arg0);
            looprecoveredValue70: while (true) {
               long recoveredValue71 = ((com.spire.presentation.packages.sprrca)(recoveredValue69)).spr_u251F__u00A9_((com.spire.presentation.packages.sprhrp)(recoveredValue68), (long)(2048L));
               int recoveredValue72 = (recoveredValue71 > -1L ? 1 : recoveredValue71 == -1L ? 0 : -1);
               if (recoveredValue72 == 0) {
                  int recoveredValue73 = 1;
                  recoveredValue101 = (com.spire.presentation.packages.sprhrp)(recoveredValue68);
   recoveredValue102 = (int)(recoveredValue73);
                  break tryExitrecoveredValue65;
               } else {
                  ((com.spire.presentation.packages.sprhrp)(recoveredValue68)).spr_u222D_();
                  com.spire.presentation.packages.sprrca recoveredValue75 = (com.spire.presentation.packages.sprrca)(arg0);
                  recoveredValue69 = recoveredValue75;
                  continue looprecoveredValue70;
               }
            }
         } catch (java.io.InterruptedIOException recoveredValue76) {
            int recoveredValue87;
            tryExitrecoveredValue77: {
      try {
               int recoveredValue78 = 0;
               recoveredValue87 = (int)(recoveredValue78);
               break tryExitrecoveredValue77;
            } catch (java.lang.Throwable recoveredValue80) {
               int recoveredValue81 = (recoveredValue58 > 9223372036854775807L ? 1 : recoveredValue58 == 9223372036854775807L ? 0 : -1);
               if (recoveredValue81 != 0) {
                  com.spire.presentation.packages.spratp recoveredValue82 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
                  long recoveredValue83 = (recoveredValue1 + recoveredValue58);
                  com.spire.presentation.packages.spratp recoveredValue84 = ((com.spire.presentation.packages.spratp)(recoveredValue82)).spr_u2530__u2536_((long)(recoveredValue83));
                  throw recoveredValue80;
               } else {
                  com.spire.presentation.packages.spratp recoveredValue85 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
                  com.spire.presentation.packages.spratp recoveredValue86 = ((com.spire.presentation.packages.spratp)(recoveredValue85)).spr_u250B__u2536_();
                  throw recoveredValue80;
               }
            }
            }
            int recoveredValue88 = (recoveredValue58 > 9223372036854775807L ? 1 : recoveredValue58 == 9223372036854775807L ? 0 : -1);
            if (!(recoveredValue88 != 0)) {
               com.spire.presentation.packages.spratp recoveredValue89 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
               com.spire.presentation.packages.spratp recoveredValue90 = ((com.spire.presentation.packages.spratp)(recoveredValue89)).spr_u250B__u2536_();
               return ((recoveredValue87 & 1) != 0);
            }
            com.spire.presentation.packages.spratp recoveredValue91 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
            long recoveredValue92 = (recoveredValue1 + recoveredValue58);
            com.spire.presentation.packages.spratp recoveredValue93 = ((com.spire.presentation.packages.spratp)(recoveredValue91)).spr_u2530__u2536_((long)(recoveredValue92));
            return ((recoveredValue87 & 1) != 0);
         } catch (java.lang.Throwable recoveredValue94) {
            int recoveredValue95 = (recoveredValue58 > 9223372036854775807L ? 1 : recoveredValue58 == 9223372036854775807L ? 0 : -1);
            if (recoveredValue95 != 0) {
               com.spire.presentation.packages.spratp recoveredValue96 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
               long recoveredValue97 = (recoveredValue1 + recoveredValue58);
               com.spire.presentation.packages.spratp recoveredValue98 = ((com.spire.presentation.packages.spratp)(recoveredValue96)).spr_u2530__u2536_((long)(recoveredValue97));
               throw recoveredValue94;
            } else {
               com.spire.presentation.packages.spratp recoveredValue99 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
               com.spire.presentation.packages.spratp recoveredValue100 = ((com.spire.presentation.packages.spratp)(recoveredValue99)).spr_u250B__u2536_();
               throw recoveredValue94;
            }
         }
         }
         int recoveredValue103 = (recoveredValue58 > 9223372036854775807L ? 1 : recoveredValue58 == 9223372036854775807L ? 0 : -1);
         if (!(recoveredValue103 != 0)) {
            com.spire.presentation.packages.spratp recoveredValue104 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
            com.spire.presentation.packages.spratp recoveredValue105 = ((com.spire.presentation.packages.spratp)(recoveredValue104)).spr_u250B__u2536_();
            return ((recoveredValue102 & 1) != 0);
         }
         com.spire.presentation.packages.spratp recoveredValue106 = ((com.spire.presentation.packages.sprrca)(arg0)).spr_u2527__u00A9_();
         long recoveredValue107 = (recoveredValue1 + recoveredValue58);
         com.spire.presentation.packages.spratp recoveredValue108 = ((com.spire.presentation.packages.spratp)(recoveredValue106)).spr_u2530__u2536_((long)(recoveredValue107));
         return ((recoveredValue102 & 1) != 0);
      }
   }

   public static <K, V> Map<K, V> spr_u06E9__u2535_/* $VF was: spr۩┵ */(Map<K, V> map) {
      return Collections.unmodifiableMap(new LinkedHashMap<>(map));
   }

   public static <T> List<T> spr_u250A__u2535_/* $VF was: spr┊┵ */(T... aobject) {
      return Collections.unmodifiableList(Arrays.asList((T[])((Object[])aobject.clone())));
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void spr_u2544__u2535_(java.io.Closeable arg0, java.io.Closeable arg1) throws java.io.IOException {
      java.lang.Object recoveredValue0 = null;
      tryExitrecoveredValue1: {
try {
         ((java.io.Closeable)(arg0)).close();
         
         break tryExitrecoveredValue1;
      } catch (java.lang.Throwable recoveredValue3) {
         tryExitrecoveredValue4: {
   try {
            ((java.io.Closeable)(arg1)).close();
            
            break tryExitrecoveredValue4;
         } catch (java.lang.Throwable recoveredValue6) {
            if (recoveredValue3 != null) {
               if (!(recoveredValue3 != null)) {
                  return;
               }
               boolean recoveredValue7 = ((java.lang.Object)(recoveredValue3) instanceof java.io.IOException);
               if (!((recoveredValue7 ? 1 : 0) == 0)) {
                  java.io.IOException recoveredValue8 = (java.io.IOException)((java.lang.Object)(recoveredValue3));
                  throw recoveredValue8;
               }
               boolean recoveredValue9 = ((java.lang.Object)(recoveredValue3) instanceof java.lang.RuntimeException);
               if (!((recoveredValue9 ? 1 : 0) == 0)) {
                  java.lang.RuntimeException recoveredValue10 = (java.lang.RuntimeException)((java.lang.Object)(recoveredValue3));
                  throw recoveredValue10;
               }
               boolean recoveredValue11 = ((java.lang.Object)(recoveredValue3) instanceof java.lang.Error);
               if (!((recoveredValue11 ? 1 : 0) == 0)) {
                  java.lang.Error recoveredValue12 = (java.lang.Error)((java.lang.Object)(recoveredValue3));
                  throw recoveredValue12;
               }
               java.lang.AssertionError recoveredValue14 = new java.lang.AssertionError((java.lang.Object)(recoveredValue3));
               throw recoveredValue14;
            } else {
               if (!(recoveredValue6 != null)) {
                  return;
               }
               boolean recoveredValue15 = ((java.lang.Object)(recoveredValue6) instanceof java.io.IOException);
               if (!((recoveredValue15 ? 1 : 0) == 0)) {
                  java.io.IOException recoveredValue16 = (java.io.IOException)((java.lang.Object)(recoveredValue6));
                  throw recoveredValue16;
               }
               boolean recoveredValue17 = ((java.lang.Object)(recoveredValue6) instanceof java.lang.RuntimeException);
               if (!((recoveredValue17 ? 1 : 0) == 0)) {
                  java.lang.RuntimeException recoveredValue18 = (java.lang.RuntimeException)((java.lang.Object)(recoveredValue6));
                  throw recoveredValue18;
               }
               boolean recoveredValue19 = ((java.lang.Object)(recoveredValue6) instanceof java.lang.Error);
               if (!((recoveredValue19 ? 1 : 0) == 0)) {
                  java.lang.Error recoveredValue20 = (java.lang.Error)((java.lang.Object)(recoveredValue6));
                  throw recoveredValue20;
               }
               java.lang.AssertionError recoveredValue22 = new java.lang.AssertionError((java.lang.Object)(recoveredValue6));
               throw recoveredValue22;
            }
         }
         }
         if (!(recoveredValue3 != null)) {
            return;
         }
         boolean recoveredValue23 = ((java.lang.Object)(recoveredValue3) instanceof java.io.IOException);
         if (!((recoveredValue23 ? 1 : 0) == 0)) {
            java.io.IOException recoveredValue24 = (java.io.IOException)((java.lang.Object)(recoveredValue3));
            throw recoveredValue24;
         }
         boolean recoveredValue25 = ((java.lang.Object)(recoveredValue3) instanceof java.lang.RuntimeException);
         if (!((recoveredValue25 ? 1 : 0) == 0)) {
            java.lang.RuntimeException recoveredValue26 = (java.lang.RuntimeException)((java.lang.Object)(recoveredValue3));
            throw recoveredValue26;
         }
         boolean recoveredValue27 = ((java.lang.Object)(recoveredValue3) instanceof java.lang.Error);
         if (!((recoveredValue27 ? 1 : 0) == 0)) {
            java.lang.Error recoveredValue28 = (java.lang.Error)((java.lang.Object)(recoveredValue3));
            throw recoveredValue28;
         }
         java.lang.AssertionError recoveredValue30 = new java.lang.AssertionError((java.lang.Object)(recoveredValue3));
         throw recoveredValue30;
      }
      }
      tryExitrecoveredValue31: {
try {
         ((java.io.Closeable)(arg1)).close();
         
         break tryExitrecoveredValue31;
      } catch (java.lang.Throwable recoveredValue33) {
         if (recoveredValue0 != null) {
            if (!(recoveredValue0 != null)) {
               return;
            }
            boolean recoveredValue34 = ((java.lang.Object)(recoveredValue0) instanceof java.io.IOException);
            if (!((recoveredValue34 ? 1 : 0) == 0)) {
               java.io.IOException recoveredValue35 = (java.io.IOException)((java.lang.Object)(recoveredValue0));
               throw recoveredValue35;
            }
            boolean recoveredValue36 = ((java.lang.Object)(recoveredValue0) instanceof java.lang.RuntimeException);
            if (!((recoveredValue36 ? 1 : 0) == 0)) {
               java.lang.RuntimeException recoveredValue37 = (java.lang.RuntimeException)((java.lang.Object)(recoveredValue0));
               throw recoveredValue37;
            }
            boolean recoveredValue38 = ((java.lang.Object)(recoveredValue0) instanceof java.lang.Error);
            if (!((recoveredValue38 ? 1 : 0) == 0)) {
               java.lang.Error recoveredValue39 = (java.lang.Error)((java.lang.Object)(recoveredValue0));
               throw recoveredValue39;
            }
            java.lang.AssertionError recoveredValue41 = new java.lang.AssertionError((java.lang.Object)((java.lang.Object)(recoveredValue0)));
            throw recoveredValue41;
         } else {
            if (!(recoveredValue33 != null)) {
               return;
            }
            boolean recoveredValue42 = ((java.lang.Object)(recoveredValue33) instanceof java.io.IOException);
            if (!((recoveredValue42 ? 1 : 0) == 0)) {
               java.io.IOException recoveredValue43 = (java.io.IOException)((java.lang.Object)(recoveredValue33));
               throw recoveredValue43;
            }
            boolean recoveredValue44 = ((java.lang.Object)(recoveredValue33) instanceof java.lang.RuntimeException);
            if (!((recoveredValue44 ? 1 : 0) == 0)) {
               java.lang.RuntimeException recoveredValue45 = (java.lang.RuntimeException)((java.lang.Object)(recoveredValue33));
               throw recoveredValue45;
            }
            boolean recoveredValue46 = ((java.lang.Object)(recoveredValue33) instanceof java.lang.Error);
            if (!((recoveredValue46 ? 1 : 0) == 0)) {
               java.lang.Error recoveredValue47 = (java.lang.Error)((java.lang.Object)(recoveredValue33));
               throw recoveredValue47;
            }
            java.lang.AssertionError recoveredValue49 = new java.lang.AssertionError((java.lang.Object)(recoveredValue33));
            throw recoveredValue49;
         }
      }
      }
      if (!(recoveredValue0 != null)) {
         return;
      }
      boolean recoveredValue50 = ((java.lang.Object)(recoveredValue0) instanceof java.io.IOException);
      if (!((recoveredValue50 ? 1 : 0) == 0)) {
         java.io.IOException recoveredValue51 = (java.io.IOException)((java.lang.Object)(recoveredValue0));
         throw recoveredValue51;
      }
      boolean recoveredValue52 = ((java.lang.Object)(recoveredValue0) instanceof java.lang.RuntimeException);
      if (!((recoveredValue52 ? 1 : 0) == 0)) {
         java.lang.RuntimeException recoveredValue53 = (java.lang.RuntimeException)((java.lang.Object)(recoveredValue0));
         throw recoveredValue53;
      }
      boolean recoveredValue54 = ((java.lang.Object)(recoveredValue0) instanceof java.lang.Error);
      if (!((recoveredValue54 ? 1 : 0) == 0)) {
         java.lang.Error recoveredValue55 = (java.lang.Error)((java.lang.Object)(recoveredValue0));
         throw recoveredValue55;
      }
      java.lang.AssertionError recoveredValue57 = new java.lang.AssertionError((java.lang.Object)((java.lang.Object)(recoveredValue0)));
      throw recoveredValue57;
   }

   private static <T> java.util.List<T> spr_u3020__u2535_(T[] arg0, T[] arg1) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      java.lang.Object[] recoveredValue3 = arg0;
      int recoveredValue4 = arg0.length;
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= recoveredValue5) {
            return (java.util.List<T>)((java.util.List)(recoveredValue2));
         } else {
            java.lang.Object recoveredValue10 = recoveredValue3[recoveredValue7];
            java.lang.Object recoveredValue11 = recoveredValue10;
            java.lang.Object[] recoveredValue12 = arg1;
            int recoveredValue13 = arg1.length;
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = 0;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(0);
            looprecoveredValue18: while (true) {
               if (recoveredValue17 >= recoveredValue14) {
                  int recoveredValue19 = recoveredValue7 + (1);
                  int recoveredValue20 = (int)(recoveredValue19);
                  int recoveredValue21 = (int)(recoveredValue19);
                  recoveredValue7 = recoveredValue20;
                  recoveredValue8 = recoveredValue21;
                  continue looprecoveredValue9;
               } else {
                  java.lang.Object recoveredValue22 = recoveredValue12[recoveredValue16];
                  java.lang.Object recoveredValue23 = recoveredValue22;
                  boolean recoveredValue24 = ((java.lang.Object)(recoveredValue11)).equals((java.lang.Object)(recoveredValue23));
                  if ((recoveredValue24 ? 1 : 0) == 0) {
                     int recoveredValue25 = recoveredValue16 + (1);
                     int recoveredValue26 = (int)(recoveredValue25);
                     int recoveredValue27 = (int)(recoveredValue25);
                     recoveredValue16 = recoveredValue26;
                     recoveredValue17 = recoveredValue27;
                     continue looprecoveredValue18;
                  } else {
                     boolean recoveredValue28 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue23));
                     int recoveredValue29 = recoveredValue7 + (1);
                     int recoveredValue30 = (int)(recoveredValue29);
                     int recoveredValue31 = (int)(recoveredValue29);
                     recoveredValue7 = recoveredValue30;
                     recoveredValue8 = recoveredValue31;
                     continue looprecoveredValue9;
                  }
               }
            }
         }
      }
   }
}
