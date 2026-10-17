package com.spire.presentation.packages;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class sprnzja {
   public static String spr_u203C__u2449__uFEFF__u2014_/* $VF was: spr‼⑉﻿— */(String s) {
      Object object = null;

      try {
         return InetAddress.getByName(s).getHostAddress();
      } catch (UnknownHostException unknownhostexception) {
         unknownhostexception.printStackTrace();
         return null;
      }
   }

   public static java.util.Map<java.lang.String, java.lang.Object> spr_u2449__u2449__uFEFF__u2014_() {
      java.lang.Object recoveredValue0 = null;
      try {
         java.util.Enumeration recoveredValue1 = java.net.NetworkInterface.getNetworkInterfaces();
         java.util.Enumeration recoveredValue2 = recoveredValue1;
         java.util.Map recoveredValue3 = (java.util.Map)((java.util.Map)(recoveredValue0));
         looprecoveredValue4: while (true) {
            boolean recoveredValue5 = ((java.util.Enumeration)(recoveredValue2)).hasMoreElements();
            if ((recoveredValue5 ? 1 : 0) == 0) {
               return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(null));
            } else {
               java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue2)).nextElement();
               java.net.NetworkInterface recoveredValue7 = (java.net.NetworkInterface)((java.lang.Object)(recoveredValue6));
               java.net.NetworkInterface recoveredValue8 = recoveredValue7;
               java.util.Enumeration recoveredValue9 = ((java.net.NetworkInterface)(recoveredValue7)).getInetAddresses();
               java.util.Enumeration recoveredValue10 = recoveredValue9;
               java.util.Map recoveredValue11 = (java.util.Map)(recoveredValue3);
               looprecoveredValue12: while (true) {
                  boolean recoveredValue13 = ((java.util.Enumeration)(recoveredValue10)).hasMoreElements();
                  if ((recoveredValue13 ? 1 : 0) == 0) {
                     java.util.Map recoveredValue14 = (java.util.Map)(recoveredValue11);
                     recoveredValue3 = recoveredValue14;
                     continue looprecoveredValue4;
                  } else {
                     java.lang.Object recoveredValue15 = ((java.util.Enumeration)(recoveredValue10)).nextElement();
                     java.net.InetAddress recoveredValue16 = (java.net.InetAddress)((java.lang.Object)(recoveredValue15));
                     java.util.Map recoveredValue17 = com.spire.presentation.packages.sprnzja.spr_u2589__u2449__uFEFF__u2014_((java.net.InetAddress)(recoveredValue16), (java.net.NetworkInterface)(recoveredValue8));
                     java.util.Map recoveredValue18 = recoveredValue17;
                     if (recoveredValue17 == null) {
                        java.util.Map recoveredValue19 = (java.util.Map)(recoveredValue18);
                        recoveredValue11 = recoveredValue19;
                        continue looprecoveredValue12;
                     } else {
                        return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(recoveredValue18));
                     }
                  }
               }
            }
         }
      } catch (java.net.SocketException recoveredValue20) {
         ((java.net.SocketException)(recoveredValue20)).printStackTrace();
         return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(null));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 2;
      int k1 = (2 ^ 5) << 3 ^ 1;
      int l1 = 2 << 3 ^ 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Map<String, String> spr_u233C__u244A__uFEFF__u2014_/* $VF was: spr⌼⑊﻿— */() {
      InputStream inputstream = null;
      BufferedReader bufferedreader = null;

      HashMap hashmap1;
      label214: {
         label207: {
            try {
               try {
                  URLConnection urlconnection = new URL(
                        sprftaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014T\bPF\u000fS\u0011M\u0011M\u000e\u0015PM\u0013D\u000e\u001fO\u0011\u000f\u0015CRA\u000fP")
                     )
                     .openConnection();
                  urlconnection.setDoInput(true);
                  urlconnection.connect();
                  inputstream = (InputStream)urlconnection.getContent();
                  bufferedreader = new BufferedReader(new InputStreamReader(inputstream, Charset.forName(sprinq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t^\u0005"))));
                  StringBuilder stringbuilder = new StringBuilder();
                  String s = null;
                  BufferedReader bufferedreader1 = bufferedreader;

                  while ((s = bufferedreader1.readLine()) != null) {
                     bufferedreader1 = bufferedreader;
                     stringbuilder.append(s);
                  }

                  String s1 = stringbuilder.toString().toLowerCase(Locale.getDefault());
                  String s2 = sprftaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@C\u0019N\bE\u000e\u001e");
                  String s3 = sprinq.spr_u2156__u201C_/* $VF was: spr⅖“ */("r3-y h+np");
                  String s6;
                  String s7 = s6 = s1.substring(s1.indexOf(s2) + s2.length(), s1.lastIndexOf(s3));
                  String s4 = s7.substring(s7.indexOf("[") + 1, s6.lastIndexOf("]"));
                  String s5 = s7.substring(s6.lastIndexOf(sprftaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ｚ")) + 1);
                  HashMap hashmap;
                  (hashmap = new HashMap()).put(sprinq.spr_u2156__u201C_/* $VF was: spr⅖“ */("s>y U>"), s4);
                  hashmap.put("provider", s5);
                  bufferedreader.close();
                  hashmap1 = hashmap;
                  break label214;
               } catch (MalformedURLException malformedurlexception) {
                  malformedurlexception.printStackTrace();
                  break label207;
               } catch (IOException ioexception8) {
                  ioexception8.printStackTrace();
               }
            } catch (Throwable throwable) {
               InputStream inputstream4;
               label153: {
                  label152:
                  if (bufferedreader != null) {
                     try {
                        bufferedreader.close();
                     } catch (IOException ioexception3) {
                        ioexception3.printStackTrace();
                        break label152;
                     }

                     inputstream4 = inputstream;
                     break label153;
                  }

                  inputstream4 = inputstream;
               }

               if (inputstream4 != null) {
                  try {
                     inputstream.close();
                  } catch (IOException ioexception2) {
                     ioexception2.printStackTrace();
                     throw throwable;
                  }

                  throw throwable;
               }

               throw throwable;
            }

            InputStream inputstream1;
            label167: {
               label166:
               if (bufferedreader != null) {
                  try {
                     bufferedreader.close();
                  } catch (IOException ioexception5) {
                     ioexception5.printStackTrace();
                     break label166;
                  }

                  inputstream1 = inputstream;
                  break label167;
               }

               inputstream1 = inputstream;
            }

            if (inputstream1 != null) {
               try {
                  inputstream.close();
               } catch (IOException ioexception) {
                  ioexception.printStackTrace();
               }

               return null;
            }

            return null;
         }

         InputStream inputstream2;
         label160: {
            label159:
            if (bufferedreader != null) {
               try {
                  bufferedreader.close();
               } catch (IOException ioexception4) {
                  ioexception4.printStackTrace();
                  break label159;
               }

               inputstream2 = inputstream;
               break label160;
            }

            inputstream2 = inputstream;
         }

         if (inputstream2 != null) {
            try {
               inputstream.close();
            } catch (IOException ioexception1) {
               ioexception1.printStackTrace();
            }
         }

         return null;
      }

      InputStream inputstream3;
      label179: {
         label178:
         if (bufferedreader != null) {
            try {
               bufferedreader.close();
            } catch (IOException ioexception7) {
               ioexception7.printStackTrace();
               break label178;
            }

            inputstream3 = inputstream;
            break label179;
         }

         inputstream3 = inputstream;
      }

      if (inputstream3 != null) {
         try {
            inputstream.close();
            return hashmap1;
         } catch (IOException ioexception6) {
            ioexception6.printStackTrace();
         }
      }

      return hashmap1;
   }

   private static java.util.Map<java.lang.String, java.lang.Object> spr_u2589__u2449__uFEFF__u2014_(java.net.InetAddress arg0, java.net.NetworkInterface arg1) {
      try {
         java.lang.String recoveredValue0 = ((java.net.NetworkInterface)(arg1)).getDisplayName();
         java.lang.String recoveredValue1 = recoveredValue0;
         java.lang.String recoveredValue2 = "\u000fx/l:y<";
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprinq.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         boolean recoveredValue4 = ((java.lang.String)(recoveredValue0)).contains((java.lang.CharSequence)(recoveredValue3));
         if ((recoveredValue4 ? 1 : 0) != 0) {
            return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(null));
         } else {
            java.lang.String recoveredValue5 = "v\u0015R\bU\u001dL";
            java.lang.String recoveredValue6 = com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
            boolean recoveredValue7 = ((java.lang.String)(recoveredValue1)).contains((java.lang.CharSequence)(recoveredValue6));
            if ((recoveredValue7 ? 1 : 0) != 0) {
               return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(null));
            } else {
               java.lang.String recoveredValue8 = "\u0018Q y:";
               java.lang.String recoveredValue9 = com.spire.presentation.packages.sprinq.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
               boolean recoveredValue10 = ((java.lang.String)(recoveredValue1)).contains((java.lang.CharSequence)(recoveredValue9));
               if ((recoveredValue10 ? 1 : 0) != 0) {
                  return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(null));
               } else {
                  java.lang.String recoveredValue11 = "#";
                  boolean recoveredValue12 = ((java.lang.String)(recoveredValue1)).contains((java.lang.CharSequence)(recoveredValue11));
                  if (!((recoveredValue12 ? 1 : 0) == 0)) {
                     return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(null));
                  }
                  boolean recoveredValue13 = ((java.net.NetworkInterface)(arg1)).isVirtual();
                  if ((recoveredValue13 ? 1 : 0) != 0) {
                     return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(null));
                  } else {
                     boolean recoveredValue14 = ((java.net.NetworkInterface)(arg1)).isUp();
                     if ((recoveredValue14 ? 1 : 0) == 0) {
                        return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(null));
                     } else {
                        boolean recoveredValue15 = ((java.net.NetworkInterface)(arg1)).supportsMulticast();
                        if (!((recoveredValue15 ? 1 : 0) != 0)) {
                           return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(null));
                        }
                        boolean recoveredValue16 = ((java.net.InetAddress)(arg0)).isSiteLocalAddress();
                        if ((recoveredValue16 ? 1 : 0) == 0) {
                           return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(null));
                        } else {
                           java.util.Formatter recoveredValue18 = new java.util.Formatter();
                           java.util.Formatter recoveredValue19 = recoveredValue18;
                           java.lang.Object recoveredValue20 = null;
                           byte[] recoveredValue21 = ((java.net.NetworkInterface)(arg1)).getHardwareAddress();
                           byte[] recoveredValue22 = recoveredValue21;
                           int recoveredValue23 = 0;
                           int recoveredValue24 = (int)(recoveredValue23);
                           int recoveredValue25 = (int)(0);
                           looprecoveredValue26: while (true) {
                              int recoveredValue27 = recoveredValue22.length;
                              if (recoveredValue25 >= recoveredValue27) {
                                 java.lang.String recoveredValue28 = ((java.util.Formatter)(recoveredValue19)).toString();
                                 java.lang.String recoveredValue29 = recoveredValue28;
                                 ((java.util.Formatter)(recoveredValue19)).close();
                                 java.util.HashMap recoveredValue31 = new java.util.HashMap();
                                 java.util.HashMap recoveredValue32 = recoveredValue31;
                                 java.lang.String recoveredValue33 = "t!o:r/q+";
                                 java.lang.String recoveredValue34 = com.spire.presentation.packages.sprinq.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
                                 java.lang.String recoveredValue35 = ((java.net.InetAddress)(arg0)).getHostName();
                                 java.lang.Object recoveredValue36 = ((java.util.Map)(recoveredValue31)).put((java.lang.Object)(recoveredValue34), (java.lang.Object)(recoveredValue35));
                                 java.lang.String recoveredValue37 = "\u0015P";
                                 java.lang.String recoveredValue38 = com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)(recoveredValue37));
                                 java.lang.String recoveredValue39 = ((java.net.InetAddress)(arg0)).getHostAddress();
                                 java.lang.Object recoveredValue40 = ((java.util.Map)(recoveredValue32)).put((java.lang.Object)(recoveredValue38), (java.lang.Object)(recoveredValue39));
                                 java.lang.String recoveredValue41 = "'l y:";
                                 java.lang.String recoveredValue42 = com.spire.presentation.packages.sprinq.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
                                 java.lang.String recoveredValue43 = com.spire.presentation.packages.sprnzja.spr_u21C6__u244A__uFEFF__u2014_((java.net.InetAddress)(arg0));
                                 java.lang.Object recoveredValue44 = ((java.util.Map)(recoveredValue32)).put((java.lang.Object)(recoveredValue42), (java.lang.Object)(recoveredValue43));
                                 java.lang.String recoveredValue45 = "\u0013S";
                                 java.lang.String recoveredValue46 = com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
                                 java.lang.String recoveredValue47 = "!o`r/q+";
                                 java.lang.String recoveredValue48 = com.spire.presentation.packages.sprinq.spr_u2156__u201C_((java.lang.String)(recoveredValue47));
                                 java.lang.String recoveredValue49 = java.lang.System.getProperty((java.lang.String)(recoveredValue48));
                                 java.lang.Object recoveredValue50 = ((java.util.Map)(recoveredValue32)).put((java.lang.Object)(recoveredValue46), (java.lang.Object)(recoveredValue49));
                                 java.lang.String recoveredValue51 = "M\u001dC";
                                 java.lang.String recoveredValue52 = com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)(recoveredValue51));
                                 java.lang.Object recoveredValue53 = ((java.util.Map)(recoveredValue32)).put((java.lang.Object)(recoveredValue52), (java.lang.Object)(recoveredValue29));
                                 java.lang.String recoveredValue54 = "\u007f>ic}<\u007f&";
                                 java.lang.String recoveredValue55 = com.spire.presentation.packages.sprinq.spr_u2156__u201C_((java.lang.String)(recoveredValue54));
                                 java.lang.String recoveredValue56 = "O\u000f\u000e\u001dR\u001fH";
                                 java.lang.String recoveredValue57 = com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)(recoveredValue56));
                                 java.lang.String recoveredValue58 = java.lang.System.getProperty((java.lang.String)(recoveredValue57));
                                 java.lang.Object recoveredValue59 = ((java.util.Map)(recoveredValue32)).put((java.lang.Object)(recoveredValue55), (java.lang.Object)(recoveredValue58));
                                 java.lang.String recoveredValue60 = "r+h9s<wc}<\u007f&";
                                 java.lang.String recoveredValue61 = com.spire.presentation.packages.sprinq.spr_u2156__u201C_((java.lang.String)(recoveredValue60));
                                 java.lang.String recoveredValue62 = ((java.net.NetworkInterface)(arg1)).getDisplayName();
                                 java.lang.Object recoveredValue63 = ((java.util.Map)(recoveredValue32)).put((java.lang.Object)(recoveredValue61), (java.lang.Object)(recoveredValue62));
                                 return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(recoveredValue32));
                              } else {
                                 java.util.Formatter recoveredValue64 = recoveredValue19;
                                 java.util.Locale recoveredValue65 = java.util.Locale.getDefault();
                                 java.lang.String recoveredValue66 = "Y\u0010NxYS";
                                 java.lang.String recoveredValue67 = com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)(recoveredValue66));
                                 java.lang.Object[] recoveredValue68 = new java.lang.Object[2];
                                 byte recoveredValue69 = recoveredValue22[recoveredValue24];
                                 java.lang.Byte recoveredValue70 = java.lang.Byte.valueOf((byte)(recoveredValue69));
                                 ((java.lang.Object[])(recoveredValue68))[0] = recoveredValue70;
                                 int recoveredValue71 = recoveredValue22.length;
                                 int recoveredValue72 = (recoveredValue71 - 1);
                                 java.lang.String recoveredValue78;
                                 joinrecoveredValue73: {
                           if (recoveredValue24 >= recoveredValue72) {
                                    java.lang.String recoveredValue74 = "";
                                    recoveredValue78 = (java.lang.String)(recoveredValue74);
                                    break joinrecoveredValue73;
                                 } else {
                                    java.lang.String recoveredValue76 = ":";
                                    recoveredValue78 = (java.lang.String)(recoveredValue76);
                                    break joinrecoveredValue73;
                                 }
                                 }
                                 ((java.lang.Object[])(recoveredValue68))[1] = recoveredValue78;
                                 int recoveredValue79 = recoveredValue24 + (1);
                                 java.util.Formatter recoveredValue80 = ((java.util.Formatter)(recoveredValue19)).format((java.util.Locale)(recoveredValue65), (java.lang.String)(recoveredValue67), (java.lang.Object[])(recoveredValue68));
                                 java.lang.String recoveredValue81 = ((java.util.Formatter)(recoveredValue64)).toString();
                                 int recoveredValue82 = (int)(recoveredValue79);
                                 int recoveredValue83 = (int)(recoveredValue79);
                                 recoveredValue24 = recoveredValue82;
                                 recoveredValue25 = recoveredValue83;
                                 continue looprecoveredValue26;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } catch (java.net.SocketException recoveredValue84) {
         ((java.net.SocketException)(recoveredValue84)).printStackTrace();
         return (java.util.Map<java.lang.String, java.lang.Object>)((java.util.Map)(null));
      }
   }

   private static java.lang.String spr_u21C6__u244A__uFEFF__u2014_(java.net.InetAddress arg0) {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof java.net.Inet4Address);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue1 = "u>jz";
         java.lang.String recoveredValue2 = com.spire.presentation.packages.sprinq.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
         return (java.lang.String)(recoveredValue2);
      }
      java.lang.String recoveredValue3 = "\u0015P\n\u0016";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      return (java.lang.String)(recoveredValue4);
   }
}
