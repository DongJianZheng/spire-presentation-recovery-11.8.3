package com.spire.presentation.packages;


import com.spire.presentation.packages.sprjrp;
import com.spire.presentation.packages.sprkpl;
import com.spire.presentation.packages.sprxfca;
import java.security.cert.CertificateParsingException;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import javax.security.auth.x500.X500Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

public final class spriqp implements HostnameVerifier {
   private static final int spr_u2026_ = 2;
   private static final int spr_u203C_ = 7;
   public static final spriqp spr_u201D_ = new spriqp();
   private static final Pattern spr_u2031_ = Pattern.compile(
      sprxfca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cy[\u000fRCFD*\u000f-\u007fA\u00180\u0012F\u001b\n\u000f\rcFdQ\f6\bB^Cy7FE\u007f@\u000b")
   );

   public static boolean spr_u2159__u252B_/* $VF was: spr⅙┫ */(String s) {
      return spr_u2031_.matcher(s).matches();
   }

   public boolean spr_u2501__u2446_(java.lang.String arg0, java.security.cert.X509Certificate arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.spriqp.spr_u2159__u252B_((java.lang.String)(arg0));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = this.spr_u2155__u2536_((java.lang.String)(arg0), (java.security.cert.X509Certificate)(arg1));
         return recoveredValue1;
      } else {
         boolean recoveredValue2 = this.spr_u250E__u2536_((java.lang.String)(arg0), (java.security.cert.X509Certificate)(arg1));
         return recoveredValue2;
      }
   }

   @Override
   public boolean verify(String s, SSLSession sslsession) {
      try {
         Certificate[] acertificate = sslsession.getPeerCertificates();
         return this.spr_u2501__u2446_/* $VF was: spr━⑆ */(s, (X509Certificate)acertificate[0]);
      } catch (SSLException sslexception) {
         return false;
      }
   }

   public static List<String> spr_u215B__u252B_/* $VF was: spr⅛┫ */(X509Certificate x509certificate) {
      List list = spr_u215D__u252B_/* $VF was: spr⅝┫ */(x509certificate, 7);
      List list1 = spr_u215D__u252B_/* $VF was: spr⅝┫ */(x509certificate, 2);
      ArrayList arraylist;
      (arraylist = new ArrayList(list.size() + list1.size())).addAll(list);
      arraylist.addAll(list1);
      return arraylist;
   }

   private static java.util.List<java.lang.String> spr_u215D__u252B_(java.security.cert.X509Certificate arg0, int arg1) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      try {
         java.util.Collection recoveredValue3 = ((java.security.cert.X509Certificate)(arg0)).getSubjectAlternativeNames();
         java.util.Collection recoveredValue4 = recoveredValue3;
         if (!(recoveredValue3 != null)) {
            java.util.List recoveredValue5 = java.util.Collections.emptyList();
            return (java.util.List<java.lang.String>)((java.util.List)(recoveredValue5));
         }
         java.util.Iterator recoveredValue6 = ((java.util.Collection)(recoveredValue4)).iterator();
         java.util.Iterator recoveredValue7 = recoveredValue6;
         looprecoveredValue8: while (true) {
            java.util.Iterator recoveredValue9 = (java.util.Iterator)(recoveredValue7);
            looprecoveredValue10: while (true) {
               boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue9)).hasNext();
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  return (java.util.List<java.lang.String>)((java.util.List)(recoveredValue2));
               } else {
                  java.lang.Object recoveredValue12 = ((java.util.Iterator)(recoveredValue7)).next();
                  java.util.List recoveredValue13 = (java.util.List)((java.lang.Object)(recoveredValue12));
                  java.util.List recoveredValue14 = recoveredValue13;
                  if (recoveredValue13 == null) {
                     continue looprecoveredValue8;
                  } else {
                     int recoveredValue15 = ((java.util.List)(recoveredValue14)).size();
                     if (recoveredValue15 >= 2) {
                        java.lang.Object recoveredValue16 = ((java.util.List)(recoveredValue14)).get((int)(0));
                        java.lang.Integer recoveredValue17 = (java.lang.Integer)((java.lang.Object)(recoveredValue16));
                        java.lang.Integer recoveredValue18 = recoveredValue17;
                        if (recoveredValue17 != null) {
                           int recoveredValue19 = ((java.lang.Integer)(recoveredValue18)).intValue();
                           if (recoveredValue19 != arg1) {
                              continue looprecoveredValue8;
                           } else {
                              java.lang.Object recoveredValue20 = ((java.util.List)(recoveredValue14)).get((int)(1));
                              java.lang.String recoveredValue21 = (java.lang.String)((java.lang.Object)(recoveredValue20));
                              java.lang.String recoveredValue22 = recoveredValue21;
                              if (recoveredValue21 == null) {
                                 continue looprecoveredValue8;
                              } else {
                                 boolean recoveredValue23 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue22));
                                 continue looprecoveredValue8;
                              }
                           }
                        } else {
                           java.util.Iterator recoveredValue24 = (java.util.Iterator)(recoveredValue7);
                           recoveredValue9 = recoveredValue24;
                           continue looprecoveredValue10;
                        }
                     } else {
                        java.util.Iterator recoveredValue25 = (java.util.Iterator)(recoveredValue7);
                        recoveredValue9 = recoveredValue25;
                        continue looprecoveredValue10;
                     }
                  }
               }
            }
         }
      } catch (java.security.cert.CertificateParsingException recoveredValue26) {
         java.util.List recoveredValue27 = java.util.Collections.emptyList();
         return (java.util.List<java.lang.String>)((java.util.List)(recoveredValue27));
      }
   }

   private boolean spr_u2155__u2536_(java.lang.String arg0, java.security.cert.X509Certificate arg1) {
      java.util.Locale recoveredValue0 = java.util.Locale.US;
      java.lang.String recoveredValue1 = ((java.lang.String)(arg0)).toLowerCase((java.util.Locale)(recoveredValue0));
      java.lang.String recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      java.util.List recoveredValue4 = com.spire.presentation.packages.spriqp.spr_u215D__u252B_((java.security.cert.X509Certificate)(arg1), (int)(2));
      java.util.List recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = ((java.util.List)(recoveredValue5)).size();
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = (int)(recoveredValue3);
      int recoveredValue10 = (int)(recoveredValue6);
      int recoveredValue11 = (int)(recoveredValue6);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 >= recoveredValue8) {
            if (recoveredValue9 != 0) {
               return ((0 & 1) != 0);
            } else {
               javax.security.auth.x500.X500Principal recoveredValue13 = ((java.security.cert.X509Certificate)(arg1)).getSubjectX500Principal();
               javax.security.auth.x500.X500Principal recoveredValue14 = recoveredValue13;
               com.spire.presentation.packages.sprjrp recoveredValue16 = new com.spire.presentation.packages.sprjrp((javax.security.auth.x500.X500Principal)(recoveredValue14));
               java.lang.String recoveredValue17 = "cn";
               java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprjrp)(recoveredValue16)).spr_uFE3B__u2536_((java.lang.String)(recoveredValue17));
               java.lang.String recoveredValue19 = recoveredValue18;
               if (!(recoveredValue18 == null)) {
                  boolean recoveredValue20 = this.spr_u00B6__u2536_((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue19));
                  return recoveredValue20;
               }
               return ((0 & 1) != 0);
            }
         } else {
            int recoveredValue21 = 1;
            java.lang.Object recoveredValue22 = ((java.util.List)(recoveredValue5)).get((int)(recoveredValue10));
            java.lang.String recoveredValue23 = (java.lang.String)((java.lang.Object)(recoveredValue22));
            boolean recoveredValue24 = this.spr_u00B6__u2536_((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue23));
            if (!((recoveredValue24 ? 1 : 0) == 0)) {
               return ((1 & 1) != 0);
            }
            int recoveredValue25 = recoveredValue10 + (1);
            int recoveredValue26 = (int)(recoveredValue21);
            int recoveredValue27 = (int)(recoveredValue25);
            int recoveredValue28 = (int)(recoveredValue25);
            recoveredValue9 = recoveredValue26;
            recoveredValue10 = recoveredValue27;
            recoveredValue11 = recoveredValue28;
            continue looprecoveredValue12;
         }
      }
   }

   private boolean spr_u250E__u2536_(java.lang.String arg0, java.security.cert.X509Certificate arg1) {
      java.util.List recoveredValue0 = com.spire.presentation.packages.spriqp.spr_u215D__u252B_((java.security.cert.X509Certificate)(arg1), (int)(7));
      java.util.List recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = ((java.util.List)(recoveredValue1)).size();
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(recoveredValue2);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue4) {
            return ((0 & 1) != 0);
         } else {
            java.lang.Object recoveredValue8 = ((java.util.List)(recoveredValue1)).get((int)(recoveredValue5));
            java.lang.String recoveredValue9 = (java.lang.String)(recoveredValue8);
            boolean recoveredValue10 = ((java.lang.String)(arg0)).equalsIgnoreCase((java.lang.String)(recoveredValue9));
            if ((recoveredValue10 ? 1 : 0) == 0) {
               int recoveredValue11 = recoveredValue5 + (1);
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue5 = recoveredValue12;
               recoveredValue6 = recoveredValue13;
               continue looprecoveredValue7;
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }

   private boolean spr_u00B6__u2536_(java.lang.String arg0, java.lang.String arg1) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue0 = ((java.lang.String)(arg0)).length();
         if (recoveredValue0 == 0) {
            return ((0 & 1) != 0);
         } else {
            java.lang.String recoveredValue1 = ".";
            boolean recoveredValue2 = ((java.lang.String)(arg0)).startsWith((java.lang.String)(recoveredValue1));
            if ((recoveredValue2 ? 1 : 0) != 0) {
               return ((0 & 1) != 0);
            } else {
               java.lang.String recoveredValue3 = "nd";
               java.lang.String recoveredValue4 = com.spire.presentation.packages.sprkpl.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
               boolean recoveredValue5 = ((java.lang.String)(arg0)).endsWith((java.lang.String)(recoveredValue4));
               if (!((recoveredValue5 ? 1 : 0) == 0)) {
                  return ((0 & 1) != 0);
               }
               if (arg1 == null) {
                  return ((0 & 1) != 0);
               } else {
                  int recoveredValue6 = ((java.lang.String)(arg1)).length();
                  if (recoveredValue6 == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     java.lang.String recoveredValue7 = ".";
                     boolean recoveredValue8 = ((java.lang.String)(arg1)).startsWith((java.lang.String)(recoveredValue7));
                     if ((recoveredValue8 ? 1 : 0) != 0) {
                        return ((0 & 1) != 0);
                     } else {
                        java.lang.String recoveredValue9 = "E\f";
                        java.lang.String recoveredValue10 = com.spire.presentation.packages.sprxfca.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
                        boolean recoveredValue11 = ((java.lang.String)(arg1)).endsWith((java.lang.String)(recoveredValue10));
                        if (!((recoveredValue11 ? 1 : 0) == 0)) {
                           return ((0 & 1) != 0);
                        }
                        java.lang.String recoveredValue12 = ".";
                        boolean recoveredValue13 = ((java.lang.String)(arg0)).endsWith((java.lang.String)(recoveredValue12));
                        java.lang.String recoveredValue23;
                        joinrecoveredValue14: {
                  if ((recoveredValue13 ? 1 : 0) != 0) {
                           recoveredValue23 = (java.lang.String)(arg0);
                           break joinrecoveredValue14;
                        } else {
                           java.lang.StringBuilder recoveredValue17 = new java.lang.StringBuilder();
                           java.lang.StringBuilder recoveredValue18 = ((java.lang.StringBuilder)(recoveredValue17)).insert((int)(0), (java.lang.String)(arg0));
                           java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue18)).append((char)((char)(46)));
                           java.lang.String recoveredValue20 = ((java.lang.StringBuilder)(recoveredValue19)).toString();
                           java.lang.String recoveredValue21 = recoveredValue20;
                           recoveredValue23 = (java.lang.String)(recoveredValue21);
                           break joinrecoveredValue14;
                        }
                        }
                        java.lang.String recoveredValue24 = ".";
                        boolean recoveredValue25 = ((java.lang.String)(arg1)).endsWith((java.lang.String)(recoveredValue24));
                        java.lang.String recoveredValue35;
                        joinrecoveredValue26: {
                  if ((recoveredValue25 ? 1 : 0) != 0) {
                           recoveredValue35 = (java.lang.String)(arg1);
                           break joinrecoveredValue26;
                        } else {
                           java.lang.StringBuilder recoveredValue29 = new java.lang.StringBuilder();
                           java.lang.StringBuilder recoveredValue30 = ((java.lang.StringBuilder)(recoveredValue29)).insert((int)(0), (java.lang.String)(arg1));
                           java.lang.StringBuilder recoveredValue31 = ((java.lang.StringBuilder)(recoveredValue30)).append((char)((char)(46)));
                           java.lang.String recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue31)).toString();
                           java.lang.String recoveredValue33 = recoveredValue32;
                           recoveredValue35 = (java.lang.String)(recoveredValue33);
                           break joinrecoveredValue26;
                        }
                        }
                        java.util.Locale recoveredValue36 = java.util.Locale.US;
                        java.lang.String recoveredValue37 = ((java.lang.String)(recoveredValue35)).toLowerCase((java.util.Locale)(recoveredValue36));
                        java.lang.String recoveredValue38 = recoveredValue37;
                        java.lang.String recoveredValue39 = "*";
                        boolean recoveredValue40 = ((java.lang.String)(recoveredValue37)).contains((java.lang.CharSequence)(recoveredValue39));
                        if (!((recoveredValue40 ? 1 : 0) != 0)) {
                           boolean recoveredValue41 = ((java.lang.String)(recoveredValue23)).equals((java.lang.Object)(recoveredValue38));
                           return recoveredValue41;
                        }
                        java.lang.String recoveredValue42 = "jd";
                        java.lang.String recoveredValue43 = com.spire.presentation.packages.sprkpl.spr_u2156__u201C_((java.lang.String)(recoveredValue42));
                        boolean recoveredValue44 = ((java.lang.String)(recoveredValue38)).startsWith((java.lang.String)(recoveredValue43));
                        if ((recoveredValue44 ? 1 : 0) == 0) {
                           return ((0 & 1) != 0);
                        } else {
                           int recoveredValue45 = ((java.lang.String)(recoveredValue38)).indexOf((int)(42), (int)(1));
                           if (!(recoveredValue45 == -1)) {
                              return ((0 & 1) != 0);
                           }
                           int recoveredValue46 = ((java.lang.String)(recoveredValue23)).length();
                           int recoveredValue47 = ((java.lang.String)(recoveredValue38)).length();
                           if (!(recoveredValue46 >= recoveredValue47)) {
                              return ((0 & 1) != 0);
                           }
                           java.lang.String recoveredValue48 = "A\f";
                           java.lang.String recoveredValue49 = com.spire.presentation.packages.sprxfca.spr_u2156__u201C_((java.lang.String)(recoveredValue48));
                           boolean recoveredValue50 = ((java.lang.String)(recoveredValue49)).equals((java.lang.Object)(recoveredValue38));
                           if (!((recoveredValue50 ? 1 : 0) == 0)) {
                              return ((0 & 1) != 0);
                           }
                           java.lang.String recoveredValue51 = ((java.lang.String)(recoveredValue38)).substring((int)(1));
                           java.lang.String recoveredValue52 = recoveredValue51;
                           boolean recoveredValue53 = ((java.lang.String)(recoveredValue23)).endsWith((java.lang.String)(recoveredValue52));
                           if (!((recoveredValue53 ? 1 : 0) != 0)) {
                              return ((0 & 1) != 0);
                           }
                           int recoveredValue54 = ((java.lang.String)(recoveredValue23)).length();
                           int recoveredValue55 = ((java.lang.String)(recoveredValue52)).length();
                           int recoveredValue56 = (recoveredValue54 - recoveredValue55);
                           int recoveredValue57 = recoveredValue56;
                           if (recoveredValue56 <= 0) {
                              return ((1 & 1) != 0);
                           } else {
                              int recoveredValue58 = (recoveredValue57 - 1);
                              int recoveredValue59 = ((java.lang.String)(recoveredValue23)).lastIndexOf((int)(46), (int)(recoveredValue58));
                              if (!(recoveredValue59 == -1)) {
                                 return ((0 & 1) != 0);
                              }
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
