package com.spire.presentation.packages;


import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprfbka;
import com.spire.presentation.packages.sprheka;
import com.spire.presentation.packages.spricka;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprqwq;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtaka;
import com.spire.presentation.packages.sprtvja;
import com.spire.presentation.packages.sprxqo;
import com.spire.presentation.packages.spryvja;
import com.spire.presentation.packages.sprywq;
import com.spire.presentation.packages.sprzxja;
import java.util.Collection;
import java.util.Date;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;

public class sprsfka {
   private static String spr_u00A9_ = "license.elic.xml";
   private static String spr_u2019_ = null;
   private static InputStream spr_u00B6_ = null;
   private static File spr_u201C_ = null;
   private static final Object spr_u2018_ = new Object();
   private static Map<String, sprtvja> spr_u2020_ = null;
   private static sprtaka spr_u2026_ = new sprtaka();
   private static boolean spr_u203C_;
   private static String spr_u201D_ = null;
   private static String spr_u2031_ = null;

   public static void spr_u250D__u2449__uFEFF__u2014_/* $VF was: spr┍⑉﻿— */() {
      synchronized (spr_u2018_) {
         if (spr_u2020_ != null) {
            spr_u2020_.clear();
         }

         spr_u2020_ = null;
      }
   }

   public static sprheka spr_u252B__u2449__uFEFF__u2014_/* $VF was: spr┫⑉﻿— */(String s) {
      return s != null && !"".equals(s) ? spr_u2247__u244A__uFEFF__u2014_/* $VF was: spr≇⑊﻿— */(s) : null;
   }

   public static boolean spr_u2021__u2449__uFEFF__u2014_/* $VF was: spr‡⑉﻿— */(sprheka sprheka) {
      String[] astring1 = new String[1];
      boolean flag = true;
      String[] astring = astring1;
      if (spr_u2020_ == null || spr_u2020_.size() == 0) {
         try {
            spr_uFEFF__u2014__u244A__uFEFF__u2014_/* $VF was: spr﻿—⑊﻿— */(sprheka);
         } catch (Exception exception) {
         }
      }

      if (spr_u2020_ != null && spr_u2020_.size() > 0) {
         Iterator iterator = spr_u2020_.values().iterator();

         label35:
         while (true) {
            for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
               sprtvja sprtvja;
               if ((sprtvja = (sprtvja)iterator.next()).spr_u2529__u2449__uFEFF__u2014_/* $VF was: spr┩⑉﻿— */()) {
                  sprtvja.spr_u253D__u2521_/* $VF was: spr┽┡ */();
                  if (sprfbka.spr_u2525__u2449__uFEFF__u2014_/* $VF was: spr┥⑉﻿— */(sprtvja, sprheka, astring)) {
                     return true;
                  }
                  continue label35;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public static void spr_u258E__u2532_/* $VF was: spr▎┲ */(String s) {
      spr_u2586__u2449__uFEFF__u2014_/* $VF was: spr▆⑉﻿— */(s, false);
   }

   public static void spr_u2504__u2449__uFEFF__u2014_/* $VF was: spr┄⑉﻿— */(String s) {
      synchronized (spr_u2018_) {
         spr_u00A9_ = s;
      }
   }

   public static String spr_u201C__u244A__uFEFF__u2014_/* $VF was: spr“⑊﻿— */() {
      return spr_u00A9_;
   }

   public static void spr_u2243__u244A__uFEFF__u2014_/* $VF was: spr≃⑊﻿— */() {
      try {
         synchronized (spr_u2018_) {
            if (spr_u2020_ == null) {
               spr_u2020_ = new Hashtable<>();
            }

            sprtvja sprtvja;
            if ((sprtvja = spr_u2502__u244A__uFEFF__u2014_/* $VF was: spr│⑊﻿— */(null)) != null) {
               if (sprtvja.spr_u2553__u2449__uFEFF__u2014_/* $VF was: spr╓⑉﻿— */() != null && sprtvja.spr_u2553__u2449__uFEFF__u2014_/* $VF was: spr╓⑉﻿— */().spr_u215D__u21C7__uFEFF__u2014_/* $VF was: spr⅝⇇﻿— */(1, 6) == 0) {
                  sprtvja.spr_u201C__u2449__uFEFF__u2014_/* $VF was: spr“⑉﻿— */(spr_u203C_);
               }

               sprtvja.spr_u2501__u2514_/* $VF was: spr━└ */();
               if (!spr_u2020_.containsKey(sprtvja.spr_u2447_/* $VF was: spr⑇ */())) {
                  spr_u2020_.put(sprtvja.spr_u2447_/* $VF was: spr⑇ */(), sprtvja);
               }
            }
         }
      } catch (Exception exception) {
      }
   }

   public static void spr_u2586__u2449__uFEFF__u2014_/* $VF was: spr▆⑉﻿— */(String s, boolean i) {
      synchronized (spr_u2018_) {
         spr_u2019_ = s;
         spr_u203C_ = (boolean)i;
      }
   }

   public static void spr_u2595__u2449__uFEFF__u2014_/* $VF was: spr▕⑉﻿— */(File file1) {
      try {
         spr_u25A6__u2449__uFEFF__u2014_/* $VF was: spr▦⑉﻿— */(new FileInputStream(file1));
      } catch (FileNotFoundException filenotfoundexception) {
         filenotfoundexception.printStackTrace();
      }
   }

   public static void spr_u257A__u2449__uFEFF__u2014_/* $VF was: spr╺⑉﻿— */(String s) {
      synchronized (spr_u2018_) {
         sprywq sprywq = new sprywq();
         sprywq.spr_u2584__u253B_/* $VF was: spr▄┻ */(s);
         spr_u2544__u2449__uFEFF__u2014_/* $VF was: spr╄⑉﻿— */(sprywq);
      }
   }

   public final sprtvja spr_u3180__u2449__uFEFF__u2014_/* $VF was: sprㆀ⑉﻿— */(sprheka sprheka, Object object) throws ClassNotFoundException, ParserConfigurationException, SAXException, IOException {
      boolean flag = false;
      Object object1 = null;
      if (spr_u2020_ == null || spr_u2020_.isEmpty()) {
         spr_uFEFF__u2014__u244A__uFEFF__u2014_/* $VF was: spr﻿—⑊﻿— */(sprheka);
         flag = true;
      }

      try {
         return this.spr_u233B__u2449__uFEFF__u2014_/* $VF was: spr⌻⑉﻿— */(sprheka, object);
      } catch (Exception exception1) {
         if (!flag) {
            try {
               spr_uFEFF__u2014__u244A__uFEFF__u2014_/* $VF was: spr﻿—⑊﻿— */(sprheka);
               flag = true;
               return this.spr_u233B__u2449__uFEFF__u2014_/* $VF was: spr⌻⑉﻿— */(sprheka, object);
            } catch (Exception exception) {
            }
         }

         return (sprtvja)object1;
      }
   }

   public static void spr_u25A6__u2449__uFEFF__u2014_/* $VF was: spr▦⑉﻿— */(InputStream inputstream) {
      synchronized (spr_u2018_) {
         sprywq sprywq = new sprywq();
         sprywq.spr_u25D1__u251F_/* $VF was: spr◑┟ */(spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream));
         spr_u2544__u2449__uFEFF__u2014_/* $VF was: spr╄⑉﻿— */(sprywq);
      }
   }

   public static boolean spr_uFEFF__u2014__u244A__uFEFF__u2014_/* $VF was: spr﻿—⑊﻿— */(sprheka sprheka) throws ClassNotFoundException, ParserConfigurationException, SAXException, IOException {
      synchronized (spr_u2018_) {
         if (spr_u2020_ == null) {
            spr_u2020_ = new Hashtable<>();
         }

         sprtvja sprtvja;
         if ((sprtvja = spr_u2502__u244A__uFEFF__u2014_/* $VF was: spr│⑊﻿— */(sprheka)) != null) {
            if (sprtvja.spr_u2553__u2449__uFEFF__u2014_/* $VF was: spr╓⑉﻿— */() != null && sprtvja.spr_u2553__u2449__uFEFF__u2014_/* $VF was: spr╓⑉﻿— */().spr_u215D__u21C7__uFEFF__u2014_/* $VF was: spr⅝⇇﻿— */(1, 6) == 0) {
               sprtvja.spr_u201C__u2449__uFEFF__u2014_/* $VF was: spr“⑉﻿— */(spr_u203C_);
            }

            sprtvja.spr_u2501__u2514_/* $VF was: spr━└ */();
            if (!spr_u2020_.containsKey(sprtvja.spr_u2447_/* $VF was: spr⑇ */())) {
               spr_u2020_.put(sprtvja.spr_u2447_/* $VF was: spr⑇ */(), sprtvja);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public static void spr_u2120__u2447__uFEFF__u2014_/* $VF was: spr℠⑇﻿— */(String s) {
      synchronized (spr_u2018_) {
         spr_u201D_ = s;
      }
   }

   public com.spire.presentation.packages.sprtvja spr_u06E9__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprheka arg0, java.lang.Object arg1, boolean arg2) throws java.lang.ClassNotFoundException, javax.xml.parsers.ParserConfigurationException, org.xml.sax.SAXException, java.io.IOException {
      boolean recoveredValue0 = this.spr_u215E__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0), (java.lang.Object)(arg1));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         int recoveredValue1 = 0;
         java.lang.Object recoveredValue2 = null;
         java.util.Map recoveredValue3 = com.spire.presentation.packages.sprsfka.spr_u2020_;
         if (recoveredValue3 == null) {
            boolean recoveredValue4 = com.spire.presentation.packages.sprsfka.spr_uFEFF__u2014__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0));
            if ((recoveredValue4 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprtvja recoveredValue5 = this.spr_u233B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0), (java.lang.Object)(arg1));
               com.spire.presentation.packages.sprtvja recoveredValue6 = recoveredValue5;
               if (recoveredValue5 != null) {
                  return (com.spire.presentation.packages.sprtvja)(recoveredValue6);
               } else {
                  if (recoveredValue1 != 0) {
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue6);
                  } else {
                     boolean recoveredValue7 = com.spire.presentation.packages.sprsfka.spr_uFEFF__u2014__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0));
                     if ((recoveredValue7 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprtvja)(recoveredValue6);
                     } else {
                        int recoveredValue8 = 1;
                        com.spire.presentation.packages.sprtvja recoveredValue9 = this.spr_u233B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0), (java.lang.Object)(arg1));
                        com.spire.presentation.packages.sprtvja recoveredValue10 = recoveredValue9;
                        return (com.spire.presentation.packages.sprtvja)(recoveredValue10);
                     }
                  }
               }
            } else {
               int recoveredValue11 = 1;
               com.spire.presentation.packages.sprtvja recoveredValue12 = this.spr_u233B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0), (java.lang.Object)(arg1));
               com.spire.presentation.packages.sprtvja recoveredValue13 = recoveredValue12;
               if (recoveredValue12 != null) {
                  return (com.spire.presentation.packages.sprtvja)(recoveredValue13);
               } else {
                  if (recoveredValue11 != 0) {
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue13);
                  } else {
                     boolean recoveredValue14 = com.spire.presentation.packages.sprsfka.spr_uFEFF__u2014__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0));
                     if ((recoveredValue14 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprtvja)(recoveredValue13);
                     } else {
                        int recoveredValue15 = 1;
                        com.spire.presentation.packages.sprtvja recoveredValue16 = this.spr_u233B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0), (java.lang.Object)(arg1));
                        com.spire.presentation.packages.sprtvja recoveredValue17 = recoveredValue16;
                        return (com.spire.presentation.packages.sprtvja)(recoveredValue17);
                     }
                  }
               }
            }
         } else {
            java.util.Map recoveredValue18 = com.spire.presentation.packages.sprsfka.spr_u2020_;
            int recoveredValue19 = ((java.util.Map)(recoveredValue18)).size();
            if (recoveredValue19 != 0) {
               com.spire.presentation.packages.sprtvja recoveredValue20 = this.spr_u233B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0), (java.lang.Object)(arg1));
               com.spire.presentation.packages.sprtvja recoveredValue21 = recoveredValue20;
               if (recoveredValue20 != null) {
                  return (com.spire.presentation.packages.sprtvja)(recoveredValue21);
               } else {
                  if (recoveredValue1 != 0) {
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue21);
                  } else {
                     boolean recoveredValue22 = com.spire.presentation.packages.sprsfka.spr_uFEFF__u2014__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0));
                     if ((recoveredValue22 ? 1 : 0) == 0) {
                        return (com.spire.presentation.packages.sprtvja)(recoveredValue21);
                     } else {
                        int recoveredValue23 = 1;
                        com.spire.presentation.packages.sprtvja recoveredValue24 = this.spr_u233B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0), (java.lang.Object)(arg1));
                        com.spire.presentation.packages.sprtvja recoveredValue25 = recoveredValue24;
                        return (com.spire.presentation.packages.sprtvja)(recoveredValue25);
                     }
                  }
               }
            } else {
               boolean recoveredValue26 = com.spire.presentation.packages.sprsfka.spr_uFEFF__u2014__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0));
               if ((recoveredValue26 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprtvja recoveredValue27 = this.spr_u233B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0), (java.lang.Object)(arg1));
                  com.spire.presentation.packages.sprtvja recoveredValue28 = recoveredValue27;
                  if (recoveredValue27 != null) {
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue28);
                  } else {
                     if (recoveredValue1 != 0) {
                        return (com.spire.presentation.packages.sprtvja)(recoveredValue28);
                     } else {
                        boolean recoveredValue29 = com.spire.presentation.packages.sprsfka.spr_uFEFF__u2014__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0));
                        if ((recoveredValue29 ? 1 : 0) == 0) {
                           return (com.spire.presentation.packages.sprtvja)(recoveredValue28);
                        } else {
                           int recoveredValue30 = 1;
                           com.spire.presentation.packages.sprtvja recoveredValue31 = this.spr_u233B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0), (java.lang.Object)(arg1));
                           com.spire.presentation.packages.sprtvja recoveredValue32 = recoveredValue31;
                           return (com.spire.presentation.packages.sprtvja)(recoveredValue32);
                        }
                     }
                  }
               } else {
                  int recoveredValue33 = 1;
                  com.spire.presentation.packages.sprtvja recoveredValue34 = this.spr_u233B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0), (java.lang.Object)(arg1));
                  com.spire.presentation.packages.sprtvja recoveredValue35 = recoveredValue34;
                  if (recoveredValue34 != null) {
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue35);
                  } else {
                     if (recoveredValue33 != 0) {
                        return (com.spire.presentation.packages.sprtvja)(recoveredValue35);
                     } else {
                        boolean recoveredValue36 = com.spire.presentation.packages.sprsfka.spr_uFEFF__u2014__u244A__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0));
                        if ((recoveredValue36 ? 1 : 0) == 0) {
                           return (com.spire.presentation.packages.sprtvja)(recoveredValue35);
                        } else {
                           int recoveredValue37 = 1;
                           com.spire.presentation.packages.sprtvja recoveredValue38 = this.spr_u233B__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprheka)(arg0), (java.lang.Object)(arg1));
                           com.spire.presentation.packages.sprtvja recoveredValue39 = recoveredValue38;
                           return (com.spire.presentation.packages.sprtvja)(recoveredValue39);
                        }
                     }
                  }
               }
            }
         }
      } else {
         return (com.spire.presentation.packages.sprtvja)(null);
      }
   }

   private sprtvja spr_u233B__u2449__uFEFF__u2014_(sprheka arg0, Object arg1) {
      if (spr_u2020_ != null && spr_u2020_.size() > 0) {
         Object var3 = null;
         Collection var7;
         synchronized(spr_u2018_) {
            var7 = spr_u2020_.values();
         }

         for (Object __recoveredObject239 : var7) { sprtvja var5 = (sprtvja)__recoveredObject239;
            var5.spr_u253D__u2521_();
            if (spricka.spr_u257B__u2449__uFEFF__u2014_(var5, arg0, arg1) != null) {
               return spr_u2026_.spr_u257B__u2449__uFEFF__u2014_(var5, arg0, arg1);
            }
         }
      }

      return null;
   }

   private static com.spire.presentation.packages.sprtvja spr_u2502__u244A__uFEFF__u2014_(com.spire.presentation.packages.sprheka arg0) throws java.lang.ClassNotFoundException, javax.xml.parsers.ParserConfigurationException, org.xml.sax.SAXException, java.io.IOException {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprsfka.spr_u2019_;
      if (recoveredValue0 == null) {
         java.io.InputStream recoveredValue1 = com.spire.presentation.packages.sprsfka.spr_u00B6_;
         if (!(recoveredValue1 == null)) {
            java.io.InputStream recoveredValue2 = com.spire.presentation.packages.sprsfka.spr_u00B6_;
            com.spire.presentation.packages.sprtvja recoveredValue3 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue2));
            return (com.spire.presentation.packages.sprtvja)(recoveredValue3);
         }
         java.io.File recoveredValue4 = com.spire.presentation.packages.sprsfka.spr_u201C_;
         if (recoveredValue4 == null) {
            java.lang.String recoveredValue5 = com.spire.presentation.packages.sprsfka.spr_u201D_;
            if (recoveredValue5 == null) {
               java.lang.String recoveredValue6 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
               if (recoveredValue6 == null) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               } else {
                  java.io.File recoveredValue10 = new java.io.File((java.lang.String)((java.lang.System.getProperty((java.lang.String)(("user.dir"))))));
                  java.io.File recoveredValue11 = recoveredValue10;
                  java.io.File[] recoveredValue12 = ((java.io.File)(recoveredValue10)).listFiles();
                  java.io.File[] recoveredValue13 = recoveredValue12;
                  if (recoveredValue12 == null) {
                     return (com.spire.presentation.packages.sprtvja)(null);
                  } else {
                     int recoveredValue14 = recoveredValue13.length;
                     if (!(recoveredValue14 != 0)) {
                        return (com.spire.presentation.packages.sprtvja)(null);
                     }
                     java.io.File[] recoveredValue15 = recoveredValue13;
                     int recoveredValue16 = recoveredValue13.length;
                     int recoveredValue17 = recoveredValue16;
                     int recoveredValue18 = 0;
                     int recoveredValue19 = (int)(recoveredValue18);
                     int recoveredValue20 = (int)(0);
                     looprecoveredValue21: while (true) {
                        if (recoveredValue20 >= recoveredValue17) {
                           return (com.spire.presentation.packages.sprtvja)(null);
                        } else {
                           java.io.File recoveredValue22 = recoveredValue15[recoveredValue19];
                           java.io.File recoveredValue23 = recoveredValue22;
                           boolean recoveredValue24 = ((java.io.File)(recoveredValue22)).isFile();
                           if ((recoveredValue24 ? 1 : 0) == 0) {
                              int recoveredValue25 = recoveredValue19 + (1);
                              int recoveredValue26 = (int)(recoveredValue25);
                              int recoveredValue27 = (int)(recoveredValue25);
                              recoveredValue19 = recoveredValue26;
                              recoveredValue20 = recoveredValue27;
                              continue looprecoveredValue21;
                           } else {
                              java.lang.String recoveredValue28 = ((java.io.File)(recoveredValue23)).getName();
                              java.lang.String recoveredValue29 = ((java.lang.String)(recoveredValue28)).trim();
                              java.lang.String recoveredValue30 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
                              boolean recoveredValue31 = ((java.lang.String)(recoveredValue29)).equalsIgnoreCase((java.lang.String)(recoveredValue30));
                              if (!((recoveredValue31 ? 1 : 0) == 0)) {
                                 java.net.URI recoveredValue32 = ((java.io.File)(recoveredValue23)).toURI();
                                 java.net.URL recoveredValue33 = ((java.net.URI)(recoveredValue32)).toURL();
                                 java.io.InputStream recoveredValue34 = ((java.net.URL)(recoveredValue33)).openStream();
                                 java.io.InputStream recoveredValue35 = recoveredValue34;
                                 com.spire.presentation.packages.sprtvja recoveredValue44;
                                 tryExitrecoveredValue36: {
                           try {
                                    com.spire.presentation.packages.sprtvja recoveredValue37 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue35));
                                    com.spire.presentation.packages.sprtvja recoveredValue38 = recoveredValue37;
                                    recoveredValue44 = (com.spire.presentation.packages.sprtvja)(recoveredValue38);
                                    break tryExitrecoveredValue36;
                                 } catch (java.lang.Throwable recoveredValue40) {
                                    tryExitrecoveredValue41: {
                              try {
                                       ((java.io.InputStream)(recoveredValue35)).close();
                                       
                                       break tryExitrecoveredValue41;
                                    } catch (java.io.IOException recoveredValue43) {
                                       ((java.io.IOException)(recoveredValue43)).printStackTrace();
                                       throw recoveredValue40;
                                    }
                                    }
                                    throw recoveredValue40;
                                 }
                                 }
                                 try {
                                    ((java.io.InputStream)(recoveredValue35)).close();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue44);
                                 } catch (java.io.IOException recoveredValue45) {
                                    ((java.io.IOException)(recoveredValue45)).printStackTrace();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue44);
                                 }
                              }
                              int recoveredValue46 = recoveredValue19 + (1);
                              int recoveredValue47 = (int)(recoveredValue46);
                              int recoveredValue48 = (int)(recoveredValue46);
                              recoveredValue19 = recoveredValue47;
                              recoveredValue20 = recoveredValue48;
                              continue looprecoveredValue21;
                           }
                        }
                     }
                  }
               }
            } else {
               java.io.File recoveredValue51 = new java.io.File((java.lang.String)((com.spire.presentation.packages.sprsfka.spr_u201D_)));
               java.io.File recoveredValue52 = recoveredValue51;
               boolean recoveredValue53 = ((java.io.File)(recoveredValue51)).exists();
               if (!((recoveredValue53 ? 1 : 0) == 0)) {
                  java.net.URI recoveredValue54 = ((java.io.File)(recoveredValue52)).toURI();
                  java.net.URL recoveredValue55 = ((java.net.URI)(recoveredValue54)).toURL();
                  java.io.InputStream recoveredValue56 = ((java.net.URL)(recoveredValue55)).openStream();
                  java.io.InputStream recoveredValue57 = recoveredValue56;
                  com.spire.presentation.packages.sprtvja recoveredValue63;
                  tryExitrecoveredValue58: {
            try {
                     com.spire.presentation.packages.sprtvja recoveredValue59 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue57));
                     com.spire.presentation.packages.sprtvja recoveredValue60 = recoveredValue59;
                     recoveredValue63 = (com.spire.presentation.packages.sprtvja)(recoveredValue60);
                     break tryExitrecoveredValue58;
                  } catch (java.lang.Throwable recoveredValue62) {
                     if (recoveredValue57 == null) {
                        throw recoveredValue62;
                     } else {
                        ((java.io.InputStream)(recoveredValue57)).close();
                        throw recoveredValue62;
                     }
                  }
                  }
                  if (recoveredValue57 == null) {
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue63);
                  } else {
                     ((java.io.InputStream)(recoveredValue57)).close();
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue63);
                  }
               }
               java.lang.String recoveredValue64 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
               if (recoveredValue64 == null) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               } else {
                  java.io.File recoveredValue68 = new java.io.File((java.lang.String)((java.lang.System.getProperty((java.lang.String)(("user.dir"))))));
                  java.io.File recoveredValue69 = recoveredValue68;
                  java.io.File[] recoveredValue70 = ((java.io.File)(recoveredValue68)).listFiles();
                  java.io.File[] recoveredValue71 = recoveredValue70;
                  if (recoveredValue70 == null) {
                     return (com.spire.presentation.packages.sprtvja)(null);
                  } else {
                     int recoveredValue72 = recoveredValue71.length;
                     if (!(recoveredValue72 != 0)) {
                        return (com.spire.presentation.packages.sprtvja)(null);
                     }
                     java.io.File[] recoveredValue73 = recoveredValue71;
                     int recoveredValue74 = recoveredValue71.length;
                     int recoveredValue75 = recoveredValue74;
                     int recoveredValue76 = 0;
                     int recoveredValue77 = (int)(recoveredValue76);
                     int recoveredValue78 = (int)(0);
                     looprecoveredValue79: while (true) {
                        if (recoveredValue78 >= recoveredValue75) {
                           return (com.spire.presentation.packages.sprtvja)(null);
                        } else {
                           java.io.File recoveredValue80 = recoveredValue73[recoveredValue77];
                           java.io.File recoveredValue81 = recoveredValue80;
                           boolean recoveredValue82 = ((java.io.File)(recoveredValue80)).isFile();
                           if ((recoveredValue82 ? 1 : 0) == 0) {
                              int recoveredValue83 = recoveredValue77 + (1);
                              int recoveredValue84 = (int)(recoveredValue83);
                              int recoveredValue85 = (int)(recoveredValue83);
                              recoveredValue77 = recoveredValue84;
                              recoveredValue78 = recoveredValue85;
                              continue looprecoveredValue79;
                           } else {
                              java.lang.String recoveredValue86 = ((java.io.File)(recoveredValue81)).getName();
                              java.lang.String recoveredValue87 = ((java.lang.String)(recoveredValue86)).trim();
                              java.lang.String recoveredValue88 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
                              boolean recoveredValue89 = ((java.lang.String)(recoveredValue87)).equalsIgnoreCase((java.lang.String)(recoveredValue88));
                              if (!((recoveredValue89 ? 1 : 0) == 0)) {
                                 java.net.URI recoveredValue90 = ((java.io.File)(recoveredValue81)).toURI();
                                 java.net.URL recoveredValue91 = ((java.net.URI)(recoveredValue90)).toURL();
                                 java.io.InputStream recoveredValue92 = ((java.net.URL)(recoveredValue91)).openStream();
                                 java.io.InputStream recoveredValue93 = recoveredValue92;
                                 com.spire.presentation.packages.sprtvja recoveredValue102;
                                 tryExitrecoveredValue94: {
                           try {
                                    com.spire.presentation.packages.sprtvja recoveredValue95 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue93));
                                    com.spire.presentation.packages.sprtvja recoveredValue96 = recoveredValue95;
                                    recoveredValue102 = (com.spire.presentation.packages.sprtvja)(recoveredValue96);
                                    break tryExitrecoveredValue94;
                                 } catch (java.lang.Throwable recoveredValue98) {
                                    tryExitrecoveredValue99: {
                              try {
                                       ((java.io.InputStream)(recoveredValue93)).close();
                                       
                                       break tryExitrecoveredValue99;
                                    } catch (java.io.IOException recoveredValue101) {
                                       ((java.io.IOException)(recoveredValue101)).printStackTrace();
                                       throw recoveredValue98;
                                    }
                                    }
                                    throw recoveredValue98;
                                 }
                                 }
                                 try {
                                    ((java.io.InputStream)(recoveredValue93)).close();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue102);
                                 } catch (java.io.IOException recoveredValue103) {
                                    ((java.io.IOException)(recoveredValue103)).printStackTrace();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue102);
                                 }
                              }
                              int recoveredValue104 = recoveredValue77 + (1);
                              int recoveredValue105 = (int)(recoveredValue104);
                              int recoveredValue106 = (int)(recoveredValue104);
                              recoveredValue77 = recoveredValue105;
                              recoveredValue78 = recoveredValue106;
                              continue looprecoveredValue79;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.io.File recoveredValue107 = com.spire.presentation.packages.sprsfka.spr_u201C_;
            boolean recoveredValue108 = ((java.io.File)(recoveredValue107)).exists();
            if (!((recoveredValue108 ? 1 : 0) == 0)) {
               java.io.File recoveredValue109 = com.spire.presentation.packages.sprsfka.spr_u201C_;
               java.net.URI recoveredValue110 = ((java.io.File)(recoveredValue109)).toURI();
               java.net.URL recoveredValue111 = ((java.net.URI)(recoveredValue110)).toURL();
               java.io.InputStream recoveredValue112 = ((java.net.URL)(recoveredValue111)).openStream();
               java.io.InputStream recoveredValue113 = recoveredValue112;
               com.spire.presentation.packages.sprtvja recoveredValue119;
               tryExitrecoveredValue114: {
         try {
                  com.spire.presentation.packages.sprtvja recoveredValue115 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue113));
                  com.spire.presentation.packages.sprtvja recoveredValue116 = recoveredValue115;
                  recoveredValue119 = (com.spire.presentation.packages.sprtvja)(recoveredValue116);
                  break tryExitrecoveredValue114;
               } catch (java.lang.Throwable recoveredValue118) {
                  if (recoveredValue113 == null) {
                     throw recoveredValue118;
                  } else {
                     ((java.io.InputStream)(recoveredValue113)).close();
                     throw recoveredValue118;
                  }
               }
               }
               if (recoveredValue113 == null) {
                  return (com.spire.presentation.packages.sprtvja)(recoveredValue119);
               } else {
                  ((java.io.InputStream)(recoveredValue113)).close();
                  return (com.spire.presentation.packages.sprtvja)(recoveredValue119);
               }
            }
            java.lang.String recoveredValue120 = com.spire.presentation.packages.sprsfka.spr_u201D_;
            if (recoveredValue120 == null) {
               java.lang.String recoveredValue121 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
               if (recoveredValue121 == null) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               } else {
                  java.io.File recoveredValue125 = new java.io.File((java.lang.String)((java.lang.System.getProperty((java.lang.String)(("user.dir"))))));
                  java.io.File recoveredValue126 = recoveredValue125;
                  java.io.File[] recoveredValue127 = ((java.io.File)(recoveredValue125)).listFiles();
                  java.io.File[] recoveredValue128 = recoveredValue127;
                  if (recoveredValue127 == null) {
                     return (com.spire.presentation.packages.sprtvja)(null);
                  } else {
                     int recoveredValue129 = recoveredValue128.length;
                     if (!(recoveredValue129 != 0)) {
                        return (com.spire.presentation.packages.sprtvja)(null);
                     }
                     java.io.File[] recoveredValue130 = recoveredValue128;
                     int recoveredValue131 = recoveredValue128.length;
                     int recoveredValue132 = recoveredValue131;
                     int recoveredValue133 = 0;
                     int recoveredValue134 = (int)(recoveredValue133);
                     int recoveredValue135 = (int)(0);
                     looprecoveredValue136: while (true) {
                        if (recoveredValue135 >= recoveredValue132) {
                           return (com.spire.presentation.packages.sprtvja)(null);
                        } else {
                           java.io.File recoveredValue137 = recoveredValue130[recoveredValue134];
                           java.io.File recoveredValue138 = recoveredValue137;
                           boolean recoveredValue139 = ((java.io.File)(recoveredValue137)).isFile();
                           if ((recoveredValue139 ? 1 : 0) == 0) {
                              int recoveredValue140 = recoveredValue134 + (1);
                              int recoveredValue141 = (int)(recoveredValue140);
                              int recoveredValue142 = (int)(recoveredValue140);
                              recoveredValue134 = recoveredValue141;
                              recoveredValue135 = recoveredValue142;
                              continue looprecoveredValue136;
                           } else {
                              java.lang.String recoveredValue143 = ((java.io.File)(recoveredValue138)).getName();
                              java.lang.String recoveredValue144 = ((java.lang.String)(recoveredValue143)).trim();
                              java.lang.String recoveredValue145 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
                              boolean recoveredValue146 = ((java.lang.String)(recoveredValue144)).equalsIgnoreCase((java.lang.String)(recoveredValue145));
                              if (!((recoveredValue146 ? 1 : 0) == 0)) {
                                 java.net.URI recoveredValue147 = ((java.io.File)(recoveredValue138)).toURI();
                                 java.net.URL recoveredValue148 = ((java.net.URI)(recoveredValue147)).toURL();
                                 java.io.InputStream recoveredValue149 = ((java.net.URL)(recoveredValue148)).openStream();
                                 java.io.InputStream recoveredValue150 = recoveredValue149;
                                 com.spire.presentation.packages.sprtvja recoveredValue159;
                                 tryExitrecoveredValue151: {
                           try {
                                    com.spire.presentation.packages.sprtvja recoveredValue152 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue150));
                                    com.spire.presentation.packages.sprtvja recoveredValue153 = recoveredValue152;
                                    recoveredValue159 = (com.spire.presentation.packages.sprtvja)(recoveredValue153);
                                    break tryExitrecoveredValue151;
                                 } catch (java.lang.Throwable recoveredValue155) {
                                    tryExitrecoveredValue156: {
                              try {
                                       ((java.io.InputStream)(recoveredValue150)).close();
                                       
                                       break tryExitrecoveredValue156;
                                    } catch (java.io.IOException recoveredValue158) {
                                       ((java.io.IOException)(recoveredValue158)).printStackTrace();
                                       throw recoveredValue155;
                                    }
                                    }
                                    throw recoveredValue155;
                                 }
                                 }
                                 try {
                                    ((java.io.InputStream)(recoveredValue150)).close();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue159);
                                 } catch (java.io.IOException recoveredValue160) {
                                    ((java.io.IOException)(recoveredValue160)).printStackTrace();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue159);
                                 }
                              }
                              int recoveredValue161 = recoveredValue134 + (1);
                              int recoveredValue162 = (int)(recoveredValue161);
                              int recoveredValue163 = (int)(recoveredValue161);
                              recoveredValue134 = recoveredValue162;
                              recoveredValue135 = recoveredValue163;
                              continue looprecoveredValue136;
                           }
                        }
                     }
                  }
               }
            } else {
               java.io.File recoveredValue166 = new java.io.File((java.lang.String)((com.spire.presentation.packages.sprsfka.spr_u201D_)));
               java.io.File recoveredValue167 = recoveredValue166;
               boolean recoveredValue168 = ((java.io.File)(recoveredValue166)).exists();
               if (!((recoveredValue168 ? 1 : 0) == 0)) {
                  java.net.URI recoveredValue169 = ((java.io.File)(recoveredValue167)).toURI();
                  java.net.URL recoveredValue170 = ((java.net.URI)(recoveredValue169)).toURL();
                  java.io.InputStream recoveredValue171 = ((java.net.URL)(recoveredValue170)).openStream();
                  java.io.InputStream recoveredValue172 = recoveredValue171;
                  com.spire.presentation.packages.sprtvja recoveredValue178;
                  tryExitrecoveredValue173: {
            try {
                     com.spire.presentation.packages.sprtvja recoveredValue174 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue172));
                     com.spire.presentation.packages.sprtvja recoveredValue175 = recoveredValue174;
                     recoveredValue178 = (com.spire.presentation.packages.sprtvja)(recoveredValue175);
                     break tryExitrecoveredValue173;
                  } catch (java.lang.Throwable recoveredValue177) {
                     if (recoveredValue172 == null) {
                        throw recoveredValue177;
                     } else {
                        ((java.io.InputStream)(recoveredValue172)).close();
                        throw recoveredValue177;
                     }
                  }
                  }
                  if (recoveredValue172 == null) {
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue178);
                  } else {
                     ((java.io.InputStream)(recoveredValue172)).close();
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue178);
                  }
               }
               java.lang.String recoveredValue179 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
               if (recoveredValue179 == null) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               } else {
                  java.io.File recoveredValue183 = new java.io.File((java.lang.String)((java.lang.System.getProperty((java.lang.String)(("user.dir"))))));
                  java.io.File recoveredValue184 = recoveredValue183;
                  java.io.File[] recoveredValue185 = ((java.io.File)(recoveredValue183)).listFiles();
                  java.io.File[] recoveredValue186 = recoveredValue185;
                  if (recoveredValue185 == null) {
                     return (com.spire.presentation.packages.sprtvja)(null);
                  } else {
                     int recoveredValue187 = recoveredValue186.length;
                     if (!(recoveredValue187 != 0)) {
                        return (com.spire.presentation.packages.sprtvja)(null);
                     }
                     java.io.File[] recoveredValue188 = recoveredValue186;
                     int recoveredValue189 = recoveredValue186.length;
                     int recoveredValue190 = recoveredValue189;
                     int recoveredValue191 = 0;
                     int recoveredValue192 = (int)(recoveredValue191);
                     int recoveredValue193 = (int)(0);
                     looprecoveredValue194: while (true) {
                        if (recoveredValue193 >= recoveredValue190) {
                           return (com.spire.presentation.packages.sprtvja)(null);
                        } else {
                           java.io.File recoveredValue195 = recoveredValue188[recoveredValue192];
                           java.io.File recoveredValue196 = recoveredValue195;
                           boolean recoveredValue197 = ((java.io.File)(recoveredValue195)).isFile();
                           if ((recoveredValue197 ? 1 : 0) == 0) {
                              int recoveredValue198 = recoveredValue192 + (1);
                              int recoveredValue199 = (int)(recoveredValue198);
                              int recoveredValue200 = (int)(recoveredValue198);
                              recoveredValue192 = recoveredValue199;
                              recoveredValue193 = recoveredValue200;
                              continue looprecoveredValue194;
                           } else {
                              java.lang.String recoveredValue201 = ((java.io.File)(recoveredValue196)).getName();
                              java.lang.String recoveredValue202 = ((java.lang.String)(recoveredValue201)).trim();
                              java.lang.String recoveredValue203 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
                              boolean recoveredValue204 = ((java.lang.String)(recoveredValue202)).equalsIgnoreCase((java.lang.String)(recoveredValue203));
                              if (!((recoveredValue204 ? 1 : 0) == 0)) {
                                 java.net.URI recoveredValue205 = ((java.io.File)(recoveredValue196)).toURI();
                                 java.net.URL recoveredValue206 = ((java.net.URI)(recoveredValue205)).toURL();
                                 java.io.InputStream recoveredValue207 = ((java.net.URL)(recoveredValue206)).openStream();
                                 java.io.InputStream recoveredValue208 = recoveredValue207;
                                 com.spire.presentation.packages.sprtvja recoveredValue217;
                                 tryExitrecoveredValue209: {
                           try {
                                    com.spire.presentation.packages.sprtvja recoveredValue210 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue208));
                                    com.spire.presentation.packages.sprtvja recoveredValue211 = recoveredValue210;
                                    recoveredValue217 = (com.spire.presentation.packages.sprtvja)(recoveredValue211);
                                    break tryExitrecoveredValue209;
                                 } catch (java.lang.Throwable recoveredValue213) {
                                    tryExitrecoveredValue214: {
                              try {
                                       ((java.io.InputStream)(recoveredValue208)).close();
                                       
                                       break tryExitrecoveredValue214;
                                    } catch (java.io.IOException recoveredValue216) {
                                       ((java.io.IOException)(recoveredValue216)).printStackTrace();
                                       throw recoveredValue213;
                                    }
                                    }
                                    throw recoveredValue213;
                                 }
                                 }
                                 try {
                                    ((java.io.InputStream)(recoveredValue208)).close();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue217);
                                 } catch (java.io.IOException recoveredValue218) {
                                    ((java.io.IOException)(recoveredValue218)).printStackTrace();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue217);
                                 }
                              }
                              int recoveredValue219 = recoveredValue192 + (1);
                              int recoveredValue220 = (int)(recoveredValue219);
                              int recoveredValue221 = (int)(recoveredValue219);
                              recoveredValue192 = recoveredValue220;
                              recoveredValue193 = recoveredValue221;
                              continue looprecoveredValue194;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         java.lang.String recoveredValue222 = com.spire.presentation.packages.sprsfka.spr_u2019_;
         int recoveredValue223 = ((java.lang.String)(recoveredValue222)).length();
         if (!(recoveredValue223 <= 0)) {
            java.lang.String recoveredValue224 = com.spire.presentation.packages.sprsfka.spr_u2019_;
            com.spire.presentation.packages.sprtvja recoveredValue225 = com.spire.presentation.packages.sprsfka.spr_uFE3C__u2449__uFEFF__u2014_((java.lang.String)(recoveredValue224));
            com.spire.presentation.packages.sprtvja recoveredValue226 = recoveredValue225;
            java.lang.String recoveredValue227 = ((com.spire.presentation.packages.sprtvja)(recoveredValue225)).spr_u2509__u244A__uFEFF__u2014_();
            boolean recoveredValue228 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue227));
            if ((recoveredValue228 ? 1 : 0) == 0) {
               return (com.spire.presentation.packages.sprtvja)(recoveredValue226);
            } else {
               java.lang.String recoveredValue229 = com.spire.presentation.packages.sprsfka.spr_u2031_;
               ((com.spire.presentation.packages.sprtvja)(recoveredValue226)).spr_uFE3C__u244A__uFEFF__u2014_((java.lang.String)(recoveredValue229));
               return (com.spire.presentation.packages.sprtvja)(recoveredValue226);
            }
         }
         java.io.InputStream recoveredValue230 = com.spire.presentation.packages.sprsfka.spr_u00B6_;
         if (!(recoveredValue230 == null)) {
            java.io.InputStream recoveredValue231 = com.spire.presentation.packages.sprsfka.spr_u00B6_;
            com.spire.presentation.packages.sprtvja recoveredValue232 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue231));
            return (com.spire.presentation.packages.sprtvja)(recoveredValue232);
         }
         java.io.File recoveredValue233 = com.spire.presentation.packages.sprsfka.spr_u201C_;
         if (recoveredValue233 == null) {
            java.lang.String recoveredValue234 = com.spire.presentation.packages.sprsfka.spr_u201D_;
            if (recoveredValue234 == null) {
               java.lang.String recoveredValue235 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
               if (recoveredValue235 == null) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               } else {
                  java.io.File recoveredValue239 = new java.io.File((java.lang.String)((java.lang.System.getProperty((java.lang.String)(("user.dir"))))));
                  java.io.File recoveredValue240 = recoveredValue239;
                  java.io.File[] recoveredValue241 = ((java.io.File)(recoveredValue239)).listFiles();
                  java.io.File[] recoveredValue242 = recoveredValue241;
                  if (recoveredValue241 == null) {
                     return (com.spire.presentation.packages.sprtvja)(null);
                  } else {
                     int recoveredValue243 = recoveredValue242.length;
                     if (!(recoveredValue243 != 0)) {
                        return (com.spire.presentation.packages.sprtvja)(null);
                     }
                     java.io.File[] recoveredValue244 = recoveredValue242;
                     int recoveredValue245 = recoveredValue242.length;
                     int recoveredValue246 = recoveredValue245;
                     int recoveredValue247 = 0;
                     int recoveredValue248 = (int)(recoveredValue247);
                     int recoveredValue249 = (int)(0);
                     looprecoveredValue250: while (true) {
                        if (recoveredValue249 >= recoveredValue246) {
                           return (com.spire.presentation.packages.sprtvja)(null);
                        } else {
                           java.io.File recoveredValue251 = recoveredValue244[recoveredValue248];
                           java.io.File recoveredValue252 = recoveredValue251;
                           boolean recoveredValue253 = ((java.io.File)(recoveredValue251)).isFile();
                           if ((recoveredValue253 ? 1 : 0) == 0) {
                              int recoveredValue254 = recoveredValue248 + (1);
                              int recoveredValue255 = (int)(recoveredValue254);
                              int recoveredValue256 = (int)(recoveredValue254);
                              recoveredValue248 = recoveredValue255;
                              recoveredValue249 = recoveredValue256;
                              continue looprecoveredValue250;
                           } else {
                              java.lang.String recoveredValue257 = ((java.io.File)(recoveredValue252)).getName();
                              java.lang.String recoveredValue258 = ((java.lang.String)(recoveredValue257)).trim();
                              java.lang.String recoveredValue259 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
                              boolean recoveredValue260 = ((java.lang.String)(recoveredValue258)).equalsIgnoreCase((java.lang.String)(recoveredValue259));
                              if (!((recoveredValue260 ? 1 : 0) == 0)) {
                                 java.net.URI recoveredValue261 = ((java.io.File)(recoveredValue252)).toURI();
                                 java.net.URL recoveredValue262 = ((java.net.URI)(recoveredValue261)).toURL();
                                 java.io.InputStream recoveredValue263 = ((java.net.URL)(recoveredValue262)).openStream();
                                 java.io.InputStream recoveredValue264 = recoveredValue263;
                                 com.spire.presentation.packages.sprtvja recoveredValue273;
                                 tryExitrecoveredValue265: {
                           try {
                                    com.spire.presentation.packages.sprtvja recoveredValue266 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue264));
                                    com.spire.presentation.packages.sprtvja recoveredValue267 = recoveredValue266;
                                    recoveredValue273 = (com.spire.presentation.packages.sprtvja)(recoveredValue267);
                                    break tryExitrecoveredValue265;
                                 } catch (java.lang.Throwable recoveredValue269) {
                                    tryExitrecoveredValue270: {
                              try {
                                       ((java.io.InputStream)(recoveredValue264)).close();
                                       
                                       break tryExitrecoveredValue270;
                                    } catch (java.io.IOException recoveredValue272) {
                                       ((java.io.IOException)(recoveredValue272)).printStackTrace();
                                       throw recoveredValue269;
                                    }
                                    }
                                    throw recoveredValue269;
                                 }
                                 }
                                 try {
                                    ((java.io.InputStream)(recoveredValue264)).close();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue273);
                                 } catch (java.io.IOException recoveredValue274) {
                                    ((java.io.IOException)(recoveredValue274)).printStackTrace();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue273);
                                 }
                              }
                              int recoveredValue275 = recoveredValue248 + (1);
                              int recoveredValue276 = (int)(recoveredValue275);
                              int recoveredValue277 = (int)(recoveredValue275);
                              recoveredValue248 = recoveredValue276;
                              recoveredValue249 = recoveredValue277;
                              continue looprecoveredValue250;
                           }
                        }
                     }
                  }
               }
            } else {
               java.io.File recoveredValue280 = new java.io.File((java.lang.String)((com.spire.presentation.packages.sprsfka.spr_u201D_)));
               java.io.File recoveredValue281 = recoveredValue280;
               boolean recoveredValue282 = ((java.io.File)(recoveredValue280)).exists();
               if (!((recoveredValue282 ? 1 : 0) == 0)) {
                  java.net.URI recoveredValue283 = ((java.io.File)(recoveredValue281)).toURI();
                  java.net.URL recoveredValue284 = ((java.net.URI)(recoveredValue283)).toURL();
                  java.io.InputStream recoveredValue285 = ((java.net.URL)(recoveredValue284)).openStream();
                  java.io.InputStream recoveredValue286 = recoveredValue285;
                  com.spire.presentation.packages.sprtvja recoveredValue292;
                  tryExitrecoveredValue287: {
            try {
                     com.spire.presentation.packages.sprtvja recoveredValue288 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue286));
                     com.spire.presentation.packages.sprtvja recoveredValue289 = recoveredValue288;
                     recoveredValue292 = (com.spire.presentation.packages.sprtvja)(recoveredValue289);
                     break tryExitrecoveredValue287;
                  } catch (java.lang.Throwable recoveredValue291) {
                     if (recoveredValue286 == null) {
                        throw recoveredValue291;
                     } else {
                        ((java.io.InputStream)(recoveredValue286)).close();
                        throw recoveredValue291;
                     }
                  }
                  }
                  if (recoveredValue286 == null) {
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue292);
                  } else {
                     ((java.io.InputStream)(recoveredValue286)).close();
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue292);
                  }
               }
               java.lang.String recoveredValue293 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
               if (recoveredValue293 == null) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               } else {
                  java.io.File recoveredValue297 = new java.io.File((java.lang.String)((java.lang.System.getProperty((java.lang.String)(("user.dir"))))));
                  java.io.File recoveredValue298 = recoveredValue297;
                  java.io.File[] recoveredValue299 = ((java.io.File)(recoveredValue297)).listFiles();
                  java.io.File[] recoveredValue300 = recoveredValue299;
                  if (recoveredValue299 == null) {
                     return (com.spire.presentation.packages.sprtvja)(null);
                  } else {
                     int recoveredValue301 = recoveredValue300.length;
                     if (!(recoveredValue301 != 0)) {
                        return (com.spire.presentation.packages.sprtvja)(null);
                     }
                     java.io.File[] recoveredValue302 = recoveredValue300;
                     int recoveredValue303 = recoveredValue300.length;
                     int recoveredValue304 = recoveredValue303;
                     int recoveredValue305 = 0;
                     int recoveredValue306 = (int)(recoveredValue305);
                     int recoveredValue307 = (int)(0);
                     looprecoveredValue308: while (true) {
                        if (recoveredValue307 >= recoveredValue304) {
                           return (com.spire.presentation.packages.sprtvja)(null);
                        } else {
                           java.io.File recoveredValue309 = recoveredValue302[recoveredValue306];
                           java.io.File recoveredValue310 = recoveredValue309;
                           boolean recoveredValue311 = ((java.io.File)(recoveredValue309)).isFile();
                           if ((recoveredValue311 ? 1 : 0) == 0) {
                              int recoveredValue312 = recoveredValue306 + (1);
                              int recoveredValue313 = (int)(recoveredValue312);
                              int recoveredValue314 = (int)(recoveredValue312);
                              recoveredValue306 = recoveredValue313;
                              recoveredValue307 = recoveredValue314;
                              continue looprecoveredValue308;
                           } else {
                              java.lang.String recoveredValue315 = ((java.io.File)(recoveredValue310)).getName();
                              java.lang.String recoveredValue316 = ((java.lang.String)(recoveredValue315)).trim();
                              java.lang.String recoveredValue317 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
                              boolean recoveredValue318 = ((java.lang.String)(recoveredValue316)).equalsIgnoreCase((java.lang.String)(recoveredValue317));
                              if (!((recoveredValue318 ? 1 : 0) == 0)) {
                                 java.net.URI recoveredValue319 = ((java.io.File)(recoveredValue310)).toURI();
                                 java.net.URL recoveredValue320 = ((java.net.URI)(recoveredValue319)).toURL();
                                 java.io.InputStream recoveredValue321 = ((java.net.URL)(recoveredValue320)).openStream();
                                 java.io.InputStream recoveredValue322 = recoveredValue321;
                                 com.spire.presentation.packages.sprtvja recoveredValue331;
                                 tryExitrecoveredValue323: {
                           try {
                                    com.spire.presentation.packages.sprtvja recoveredValue324 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue322));
                                    com.spire.presentation.packages.sprtvja recoveredValue325 = recoveredValue324;
                                    recoveredValue331 = (com.spire.presentation.packages.sprtvja)(recoveredValue325);
                                    break tryExitrecoveredValue323;
                                 } catch (java.lang.Throwable recoveredValue327) {
                                    tryExitrecoveredValue328: {
                              try {
                                       ((java.io.InputStream)(recoveredValue322)).close();
                                       
                                       break tryExitrecoveredValue328;
                                    } catch (java.io.IOException recoveredValue330) {
                                       ((java.io.IOException)(recoveredValue330)).printStackTrace();
                                       throw recoveredValue327;
                                    }
                                    }
                                    throw recoveredValue327;
                                 }
                                 }
                                 try {
                                    ((java.io.InputStream)(recoveredValue322)).close();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue331);
                                 } catch (java.io.IOException recoveredValue332) {
                                    ((java.io.IOException)(recoveredValue332)).printStackTrace();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue331);
                                 }
                              }
                              int recoveredValue333 = recoveredValue306 + (1);
                              int recoveredValue334 = (int)(recoveredValue333);
                              int recoveredValue335 = (int)(recoveredValue333);
                              recoveredValue306 = recoveredValue334;
                              recoveredValue307 = recoveredValue335;
                              continue looprecoveredValue308;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.io.File recoveredValue336 = com.spire.presentation.packages.sprsfka.spr_u201C_;
            boolean recoveredValue337 = ((java.io.File)(recoveredValue336)).exists();
            if (!((recoveredValue337 ? 1 : 0) == 0)) {
               java.io.File recoveredValue338 = com.spire.presentation.packages.sprsfka.spr_u201C_;
               java.net.URI recoveredValue339 = ((java.io.File)(recoveredValue338)).toURI();
               java.net.URL recoveredValue340 = ((java.net.URI)(recoveredValue339)).toURL();
               java.io.InputStream recoveredValue341 = ((java.net.URL)(recoveredValue340)).openStream();
               java.io.InputStream recoveredValue342 = recoveredValue341;
               com.spire.presentation.packages.sprtvja recoveredValue348;
               tryExitrecoveredValue343: {
         try {
                  com.spire.presentation.packages.sprtvja recoveredValue344 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue342));
                  com.spire.presentation.packages.sprtvja recoveredValue345 = recoveredValue344;
                  recoveredValue348 = (com.spire.presentation.packages.sprtvja)(recoveredValue345);
                  break tryExitrecoveredValue343;
               } catch (java.lang.Throwable recoveredValue347) {
                  if (recoveredValue342 == null) {
                     throw recoveredValue347;
                  } else {
                     ((java.io.InputStream)(recoveredValue342)).close();
                     throw recoveredValue347;
                  }
               }
               }
               if (recoveredValue342 == null) {
                  return (com.spire.presentation.packages.sprtvja)(recoveredValue348);
               } else {
                  ((java.io.InputStream)(recoveredValue342)).close();
                  return (com.spire.presentation.packages.sprtvja)(recoveredValue348);
               }
            }
            java.lang.String recoveredValue349 = com.spire.presentation.packages.sprsfka.spr_u201D_;
            if (recoveredValue349 == null) {
               java.lang.String recoveredValue350 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
               if (recoveredValue350 == null) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               } else {
                  java.io.File recoveredValue354 = new java.io.File((java.lang.String)((java.lang.System.getProperty((java.lang.String)(("user.dir"))))));
                  java.io.File recoveredValue355 = recoveredValue354;
                  java.io.File[] recoveredValue356 = ((java.io.File)(recoveredValue354)).listFiles();
                  java.io.File[] recoveredValue357 = recoveredValue356;
                  if (recoveredValue356 == null) {
                     return (com.spire.presentation.packages.sprtvja)(null);
                  } else {
                     int recoveredValue358 = recoveredValue357.length;
                     if (!(recoveredValue358 != 0)) {
                        return (com.spire.presentation.packages.sprtvja)(null);
                     }
                     java.io.File[] recoveredValue359 = recoveredValue357;
                     int recoveredValue360 = recoveredValue357.length;
                     int recoveredValue361 = recoveredValue360;
                     int recoveredValue362 = 0;
                     int recoveredValue363 = (int)(recoveredValue362);
                     int recoveredValue364 = (int)(0);
                     looprecoveredValue365: while (true) {
                        if (recoveredValue364 >= recoveredValue361) {
                           return (com.spire.presentation.packages.sprtvja)(null);
                        } else {
                           java.io.File recoveredValue366 = recoveredValue359[recoveredValue363];
                           java.io.File recoveredValue367 = recoveredValue366;
                           boolean recoveredValue368 = ((java.io.File)(recoveredValue366)).isFile();
                           if ((recoveredValue368 ? 1 : 0) == 0) {
                              int recoveredValue369 = recoveredValue363 + (1);
                              int recoveredValue370 = (int)(recoveredValue369);
                              int recoveredValue371 = (int)(recoveredValue369);
                              recoveredValue363 = recoveredValue370;
                              recoveredValue364 = recoveredValue371;
                              continue looprecoveredValue365;
                           } else {
                              java.lang.String recoveredValue372 = ((java.io.File)(recoveredValue367)).getName();
                              java.lang.String recoveredValue373 = ((java.lang.String)(recoveredValue372)).trim();
                              java.lang.String recoveredValue374 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
                              boolean recoveredValue375 = ((java.lang.String)(recoveredValue373)).equalsIgnoreCase((java.lang.String)(recoveredValue374));
                              if (!((recoveredValue375 ? 1 : 0) == 0)) {
                                 java.net.URI recoveredValue376 = ((java.io.File)(recoveredValue367)).toURI();
                                 java.net.URL recoveredValue377 = ((java.net.URI)(recoveredValue376)).toURL();
                                 java.io.InputStream recoveredValue378 = ((java.net.URL)(recoveredValue377)).openStream();
                                 java.io.InputStream recoveredValue379 = recoveredValue378;
                                 com.spire.presentation.packages.sprtvja recoveredValue388;
                                 tryExitrecoveredValue380: {
                           try {
                                    com.spire.presentation.packages.sprtvja recoveredValue381 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue379));
                                    com.spire.presentation.packages.sprtvja recoveredValue382 = recoveredValue381;
                                    recoveredValue388 = (com.spire.presentation.packages.sprtvja)(recoveredValue382);
                                    break tryExitrecoveredValue380;
                                 } catch (java.lang.Throwable recoveredValue384) {
                                    tryExitrecoveredValue385: {
                              try {
                                       ((java.io.InputStream)(recoveredValue379)).close();
                                       
                                       break tryExitrecoveredValue385;
                                    } catch (java.io.IOException recoveredValue387) {
                                       ((java.io.IOException)(recoveredValue387)).printStackTrace();
                                       throw recoveredValue384;
                                    }
                                    }
                                    throw recoveredValue384;
                                 }
                                 }
                                 try {
                                    ((java.io.InputStream)(recoveredValue379)).close();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue388);
                                 } catch (java.io.IOException recoveredValue389) {
                                    ((java.io.IOException)(recoveredValue389)).printStackTrace();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue388);
                                 }
                              }
                              int recoveredValue390 = recoveredValue363 + (1);
                              int recoveredValue391 = (int)(recoveredValue390);
                              int recoveredValue392 = (int)(recoveredValue390);
                              recoveredValue363 = recoveredValue391;
                              recoveredValue364 = recoveredValue392;
                              continue looprecoveredValue365;
                           }
                        }
                     }
                  }
               }
            } else {
               java.io.File recoveredValue395 = new java.io.File((java.lang.String)((com.spire.presentation.packages.sprsfka.spr_u201D_)));
               java.io.File recoveredValue396 = recoveredValue395;
               boolean recoveredValue397 = ((java.io.File)(recoveredValue395)).exists();
               if (!((recoveredValue397 ? 1 : 0) == 0)) {
                  java.net.URI recoveredValue398 = ((java.io.File)(recoveredValue396)).toURI();
                  java.net.URL recoveredValue399 = ((java.net.URI)(recoveredValue398)).toURL();
                  java.io.InputStream recoveredValue400 = ((java.net.URL)(recoveredValue399)).openStream();
                  java.io.InputStream recoveredValue401 = recoveredValue400;
                  com.spire.presentation.packages.sprtvja recoveredValue407;
                  tryExitrecoveredValue402: {
            try {
                     com.spire.presentation.packages.sprtvja recoveredValue403 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue401));
                     com.spire.presentation.packages.sprtvja recoveredValue404 = recoveredValue403;
                     recoveredValue407 = (com.spire.presentation.packages.sprtvja)(recoveredValue404);
                     break tryExitrecoveredValue402;
                  } catch (java.lang.Throwable recoveredValue406) {
                     if (recoveredValue401 == null) {
                        throw recoveredValue406;
                     } else {
                        ((java.io.InputStream)(recoveredValue401)).close();
                        throw recoveredValue406;
                     }
                  }
                  }
                  if (recoveredValue401 == null) {
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue407);
                  } else {
                     ((java.io.InputStream)(recoveredValue401)).close();
                     return (com.spire.presentation.packages.sprtvja)(recoveredValue407);
                  }
               }
               java.lang.String recoveredValue408 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
               if (recoveredValue408 == null) {
                  return (com.spire.presentation.packages.sprtvja)(null);
               } else {
                  java.io.File recoveredValue412 = new java.io.File((java.lang.String)((java.lang.System.getProperty((java.lang.String)(("user.dir"))))));
                  java.io.File recoveredValue413 = recoveredValue412;
                  java.io.File[] recoveredValue414 = ((java.io.File)(recoveredValue412)).listFiles();
                  java.io.File[] recoveredValue415 = recoveredValue414;
                  if (recoveredValue414 == null) {
                     return (com.spire.presentation.packages.sprtvja)(null);
                  } else {
                     int recoveredValue416 = recoveredValue415.length;
                     if (!(recoveredValue416 != 0)) {
                        return (com.spire.presentation.packages.sprtvja)(null);
                     }
                     java.io.File[] recoveredValue417 = recoveredValue415;
                     int recoveredValue418 = recoveredValue415.length;
                     int recoveredValue419 = recoveredValue418;
                     int recoveredValue420 = 0;
                     int recoveredValue421 = (int)(recoveredValue420);
                     int recoveredValue422 = (int)(0);
                     looprecoveredValue423: while (true) {
                        if (recoveredValue422 >= recoveredValue419) {
                           return (com.spire.presentation.packages.sprtvja)(null);
                        } else {
                           java.io.File recoveredValue424 = recoveredValue417[recoveredValue421];
                           java.io.File recoveredValue425 = recoveredValue424;
                           boolean recoveredValue426 = ((java.io.File)(recoveredValue424)).isFile();
                           if ((recoveredValue426 ? 1 : 0) == 0) {
                              int recoveredValue427 = recoveredValue421 + (1);
                              int recoveredValue428 = (int)(recoveredValue427);
                              int recoveredValue429 = (int)(recoveredValue427);
                              recoveredValue421 = recoveredValue428;
                              recoveredValue422 = recoveredValue429;
                              continue looprecoveredValue423;
                           } else {
                              java.lang.String recoveredValue430 = ((java.io.File)(recoveredValue425)).getName();
                              java.lang.String recoveredValue431 = ((java.lang.String)(recoveredValue430)).trim();
                              java.lang.String recoveredValue432 = com.spire.presentation.packages.sprsfka.spr_u00A9_;
                              boolean recoveredValue433 = ((java.lang.String)(recoveredValue431)).equalsIgnoreCase((java.lang.String)(recoveredValue432));
                              if (!((recoveredValue433 ? 1 : 0) == 0)) {
                                 java.net.URI recoveredValue434 = ((java.io.File)(recoveredValue425)).toURI();
                                 java.net.URL recoveredValue435 = ((java.net.URI)(recoveredValue434)).toURL();
                                 java.io.InputStream recoveredValue436 = ((java.net.URL)(recoveredValue435)).openStream();
                                 java.io.InputStream recoveredValue437 = recoveredValue436;
                                 com.spire.presentation.packages.sprtvja recoveredValue446;
                                 tryExitrecoveredValue438: {
                           try {
                                    com.spire.presentation.packages.sprtvja recoveredValue439 = com.spire.presentation.packages.sprsfka.spr_u215C__u2449__uFEFF__u2014_((java.io.InputStream)(recoveredValue437));
                                    com.spire.presentation.packages.sprtvja recoveredValue440 = recoveredValue439;
                                    recoveredValue446 = (com.spire.presentation.packages.sprtvja)(recoveredValue440);
                                    break tryExitrecoveredValue438;
                                 } catch (java.lang.Throwable recoveredValue442) {
                                    tryExitrecoveredValue443: {
                              try {
                                       ((java.io.InputStream)(recoveredValue437)).close();
                                       
                                       break tryExitrecoveredValue443;
                                    } catch (java.io.IOException recoveredValue445) {
                                       ((java.io.IOException)(recoveredValue445)).printStackTrace();
                                       throw recoveredValue442;
                                    }
                                    }
                                    throw recoveredValue442;
                                 }
                                 }
                                 try {
                                    ((java.io.InputStream)(recoveredValue437)).close();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue446);
                                 } catch (java.io.IOException recoveredValue447) {
                                    ((java.io.IOException)(recoveredValue447)).printStackTrace();
                                    return (com.spire.presentation.packages.sprtvja)(recoveredValue446);
                                 }
                              }
                              int recoveredValue448 = recoveredValue421 + (1);
                              int recoveredValue449 = (int)(recoveredValue448);
                              int recoveredValue450 = (int)(recoveredValue448);
                              recoveredValue421 = recoveredValue449;
                              recoveredValue422 = recoveredValue450;
                              continue looprecoveredValue423;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u2544__u2449__uFEFF__u2014_(com.spire.presentation.packages.sprywq arg0) {
      com.spire.presentation.packages.sprqwq recoveredValue0 = ((com.spire.presentation.packages.sprywq)(arg0)).spr_u252F__u253B_();
      com.spire.presentation.packages.sprqwq recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprntga recoveredValue2 = ((com.spire.presentation.packages.sprqwq)(recoveredValue0)).spr_u2042_();
      java.lang.String recoveredValue3 = "Key";
      com.spire.presentation.packages.sprkgr recoveredValue4 = ((com.spire.presentation.packages.sprntga)(recoveredValue2)).spr_u00B6__u06E9__uFEFF__u2014_((java.lang.String)(recoveredValue3));
      com.spire.presentation.packages.sprkgr recoveredValue5 = recoveredValue4;
      if (recoveredValue4 == null) {
         java.lang.String recoveredValue6 = "ServerInfo";
         com.spire.presentation.packages.sprnxga recoveredValue7 = ((com.spire.presentation.packages.sprqwq)(recoveredValue1)).spr_u2545__u253B_((java.lang.String)(recoveredValue6));
         com.spire.presentation.packages.sprnxga recoveredValue8 = recoveredValue7;
         if (recoveredValue7 == null) {
            return;
         } else {
            int recoveredValue9 = ((com.spire.presentation.packages.sprnxga)(recoveredValue8)).spr_u2593__u00AC_();
            if (recoveredValue9 <= 0) {
               return;
            } else {
               com.spire.presentation.packages.sprkgr recoveredValue10 = ((com.spire.presentation.packages.sprnxga)(recoveredValue8)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(0));
               com.spire.presentation.packages.sprkgr recoveredValue11 = recoveredValue10;
               if (recoveredValue10 == null) {
                  return;
               } else {
                  java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprkgr)(recoveredValue11)).spr_u25A7__u253B_();
                  java.lang.String recoveredValue13 = "ServerInfo";
                  boolean recoveredValue14 = ((java.lang.String)(recoveredValue12)).equals((java.lang.Object)(recoveredValue13));
                  if ((recoveredValue14 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprkgr)(recoveredValue11)).spr_u201D__u253B_();
                     com.spire.presentation.packages.sprsfka.spr_u2031_ = recoveredValue15;
                     return;
                  }
               }
            }
         }
      } else {
         java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprkgr)(recoveredValue5)).spr_u2540_();
         java.lang.String recoveredValue17 = recoveredValue16;
         com.spire.presentation.packages.sprsfka.spr_u2019_ = recoveredValue16;
         java.lang.String recoveredValue18 = "ServerInfo";
         com.spire.presentation.packages.sprnxga recoveredValue19 = ((com.spire.presentation.packages.sprqwq)(recoveredValue1)).spr_u2545__u253B_((java.lang.String)(recoveredValue18));
         com.spire.presentation.packages.sprnxga recoveredValue20 = recoveredValue19;
         if (recoveredValue19 == null) {
            return;
         } else {
            int recoveredValue21 = ((com.spire.presentation.packages.sprnxga)(recoveredValue20)).spr_u2593__u00AC_();
            if (recoveredValue21 <= 0) {
               return;
            } else {
               com.spire.presentation.packages.sprkgr recoveredValue22 = ((com.spire.presentation.packages.sprnxga)(recoveredValue20)).spr_uFE3B__uFE3C__uFEFF__u2014_((int)(0));
               com.spire.presentation.packages.sprkgr recoveredValue23 = recoveredValue22;
               if (recoveredValue22 == null) {
                  return;
               } else {
                  java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprkgr)(recoveredValue23)).spr_u25A7__u253B_();
                  java.lang.String recoveredValue25 = "ServerInfo";
                  boolean recoveredValue26 = ((java.lang.String)(recoveredValue24)).equals((java.lang.Object)(recoveredValue25));
                  if ((recoveredValue26 ? 1 : 0) == 0) {
                     return;
                  } else {
                     java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprkgr)(recoveredValue23)).spr_u201D__u253B_();
                     com.spire.presentation.packages.sprsfka.spr_u2031_ = recoveredValue27;
                     return;
                  }
               }
            }
         }
      }
   }

   private static /* synthetic */ sprtvja spr_u215C__u2449__uFEFF__u2014_(InputStream arg0) throws ClassNotFoundException, ParserConfigurationException, SAXException, IOException {
        return spryvja.spr_u2444__u2449__uFEFF__u2014_((InputStream)arg0);
    }

   private static com.spire.presentation.packages.sprtvja spr_uFE3C__u2449__uFEFF__u2014_(java.lang.String arg0) throws java.lang.ClassNotFoundException, javax.xml.parsers.ParserConfigurationException, org.xml.sax.SAXException, java.io.IOException {
      com.spire.presentation.packages.sprtvja recoveredValue0 = com.spire.presentation.packages.spryvja.spr_u2502__u2449__uFEFF__u2014_((java.lang.String)(arg0));
      return recoveredValue0;
   }

   private static com.spire.presentation.packages.sprheka spr_u2247__u244A__uFEFF__u2014_(java.lang.String arg0) {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprsfka.spr_u215C__u2447__uFEFF__u2014_((java.lang.String)(arg0));
      java.lang.String recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return (com.spire.presentation.packages.sprheka)(null);
      } else {
         java.lang.String recoveredValue2 = "";
         boolean recoveredValue3 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue1));
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            return (com.spire.presentation.packages.sprheka)(null);
         }
         java.lang.String recoveredValue4 = ";;";
         java.lang.String recoveredValue5 = com.spire.presentation.packages.sprxqo.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
         java.lang.String[] recoveredValue6 = ((java.lang.String)(recoveredValue1)).split((java.lang.String)(recoveredValue5));
         com.spire.presentation.packages.sprheka recoveredValue7 = com.spire.presentation.packages.sprsfka.spr_u2579__u2449__uFEFF__u2014_((java.lang.String[])(recoveredValue6));
         return (com.spire.presentation.packages.sprheka)(recoveredValue7);
      }
   }

   private static java.lang.String spr_u215C__u2447__uFEFF__u2014_(java.lang.String arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.spryvja.spr_u2031__u244A__uFEFF__u2014_((java.lang.String)(arg0));
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      if (recoveredValue2 != 0) {
         java.lang.String recoveredValue4 = new java.lang.String((byte[])(recoveredValue1));
         return (java.lang.String)(recoveredValue4);
      } else {
         return (java.lang.String)(null);
      }
   }

   private static com.spire.presentation.packages.sprheka spr_u2579__u2449__uFEFF__u2014_(java.lang.String[] arg0) {
      int recoveredValue0 = arg0.length;
      if (recoveredValue0 >= 3) {
         java.lang.String recoveredValue1 = arg0[0];
         java.lang.String recoveredValue2 = recoveredValue1;
         java.lang.String recoveredValue3 = arg0[1];
         java.lang.String recoveredValue4 = recoveredValue3;
         java.util.Date recoveredValue9 = new java.util.Date((java.lang.String)((arg0[(((arg0.length) - 1))])));
         java.util.Date recoveredValue10 = recoveredValue9;
         int recoveredValue11 = arg0.length;
         int recoveredValue12 = (recoveredValue11 - 3);
         int recoveredValue13 = recoveredValue12;
         if (recoveredValue12 == 0) {
            return (com.spire.presentation.packages.sprheka)(null);
         } else {
            int recoveredValue14 = (recoveredValue13 % 2);
            if (recoveredValue14 != 0) {
               return (com.spire.presentation.packages.sprheka)(null);
            } else {
               int recoveredValue15 = (recoveredValue13 / 2);
               com.spire.presentation.packages.sprzxja[] recoveredValue16 = new com.spire.presentation.packages.sprzxja[recoveredValue15];
               com.spire.presentation.packages.sprzxja[] recoveredValue17 = recoveredValue16;
               int recoveredValue18 = 0;
               int recoveredValue19 = 2;
               int recoveredValue20 = (int)(recoveredValue18);
               int recoveredValue21 = (int)(recoveredValue19);
               int recoveredValue22 = (int)(2);
               looprecoveredValue23: while (true) {
                  int recoveredValue24 = (recoveredValue13 + 1);
                  if (recoveredValue22 > recoveredValue24) {
                     com.spire.presentation.packages.sprheka recoveredValue26 = new com.spire.presentation.packages.sprheka((java.lang.String)(recoveredValue2), (java.lang.String)(recoveredValue4), (com.spire.presentation.packages.sprzxja[])(recoveredValue17), (java.util.Date)(recoveredValue10));
                     return (com.spire.presentation.packages.sprheka)(recoveredValue26);
                  } else {
                     com.spire.presentation.packages.sprzxja recoveredValue31 = new com.spire.presentation.packages.sprzxja((java.lang.String)((arg0[recoveredValue21])), (java.lang.String)((arg0[((recoveredValue21 + 1))])));
                     com.spire.presentation.packages.sprzxja recoveredValue32 = recoveredValue31;
                     int recoveredValue33 = recoveredValue20 + (1);
                     ((java.lang.Object[])(recoveredValue17))[recoveredValue20] = recoveredValue32;
                     int recoveredValue34 = (recoveredValue21 + 2);
                     int recoveredValue35 = recoveredValue34;
                     int recoveredValue36 = (int)(recoveredValue33);
                     int recoveredValue37 = (int)(recoveredValue35);
                     int recoveredValue38 = (int)(recoveredValue34);
                     recoveredValue20 = recoveredValue36;
                     recoveredValue21 = recoveredValue37;
                     recoveredValue22 = recoveredValue38;
                     continue looprecoveredValue23;
                  }
               }
            }
         }
      } else {
         return (com.spire.presentation.packages.sprheka)(null);
      }
   }

   private boolean spr_u215E__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprheka arg0, java.lang.Object arg1) {
      int recoveredValue0 = 1;
      int recoveredValue1 = (int)(recoveredValue0);
      try {
         java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprheka)(arg0)).spr_u2019__u2018_();
         java.lang.String recoveredValue3 = ((java.lang.String)(recoveredValue2)).toLowerCase();
         java.lang.String recoveredValue4 = recoveredValue3;
         java.lang.Class recoveredValue5 = ((java.lang.Object)(arg1)).getClass();
         java.lang.Package recoveredValue6 = ((java.lang.Class)(recoveredValue5)).getPackage();
         java.lang.String recoveredValue7 = ((java.lang.Package)(recoveredValue6)).getName();
         java.lang.String recoveredValue8 = ((java.lang.String)(recoveredValue7)).toLowerCase();
         boolean recoveredValue9 = ((java.lang.String)(recoveredValue8)).contains((java.lang.CharSequence)(recoveredValue4));
         int recoveredValue14;
         joinrecoveredValue10: {
   if ((recoveredValue9 ? 1 : 0) != 0) {
            recoveredValue14 = (int)(recoveredValue0);
            break joinrecoveredValue10;
         } else {
            int recoveredValue12 = 0;
            recoveredValue1 = (int)(recoveredValue12);
            recoveredValue14 = (int)(recoveredValue12);
            break joinrecoveredValue10;
         }
         }
         return ((recoveredValue14 & 1) != 0);
      } catch (java.lang.Exception recoveredValue15) {
         int recoveredValue16 = recoveredValue1;
         int recoveredValue17 = (int)(recoveredValue16);
         try {
            int recoveredValue18 = 0;
            recoveredValue17 = (int)(recoveredValue18);
            return ((recoveredValue18 & 1) != 0);
         } catch (java.lang.Throwable recoveredValue19) {
            int recoveredValue20 = recoveredValue17;
            return ((recoveredValue20 & 1) != 0);
         }
      } catch (java.lang.Throwable recoveredValue21) {
         int recoveredValue22 = recoveredValue1;
         return ((recoveredValue22 & 1) != 0);
      }
   }
}
