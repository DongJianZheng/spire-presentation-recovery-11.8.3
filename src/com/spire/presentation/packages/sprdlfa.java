package com.spire.presentation.packages;


import com.spire.presentation.packages.sprazia;
import com.spire.presentation.packages.sprbhja;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprgfja;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprnfja;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprqmfa;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprsyia;
import com.spire.presentation.packages.sprtny;
import com.spire.presentation.packages.sprvod;
import com.spire.presentation.packages.sprvrx;
import com.spire.presentation.packages.sprvsea;
import com.spire.presentation.packages.sprxlia;
import java.util.Iterator;

public class sprdlfa {
   private static int spr_u2018_;
   private static boolean spr_u2020_;
   private static int spr_u2026_;
   private static final sprvrx<sprqmfa> spr_u203C_ = new sprvrx<>();
   private static String spr_u201D_ = sprazia.spr_u2102__u2326__uFEFF__u2014_/* $VF was: sprℂ⌦﻿— */();
   private static int spr_u2031_;

   public static int spr_u215A__u2019__uFEFF__u2014_/* $VF was: spr⅚’﻿— */() {
      return spr_u2031_;
   }

   public static boolean spr_u257E__u201C__uFEFF__u2014_/* $VF was: spr╾“﻿— */() {
      return spr_u2020_;
   }

   public static void spr_u2556__u2019__uFEFF__u2014_/* $VF was: spr╖’﻿— */(int i) {
      spr_u2026_ = i;
   }

   public static sprvsea spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(long i) {
      sprqmfa sprqmfax;
      sprqmfa sprqmfa;
      label72: {
         sprqmfax = null;
         if (spr_u2026_ == 2 || spr_u2026_ == 0) {
            if (spr_u2031_ != 0 && spr_u2019__u201C__uFEFF__u2014_/* $VF was: spr’“﻿— */() + i > spr_u2031_) {
               if (spr_u2026_ == 2) {
                  String s = sprtny.spr_u2156__u201C_/* $VF was: spr⅖“ */("Udxkyq6dziyfwqs%m5k%t|b`e%\u007fk;hshywo%wv6pfusw6i\u007fh\u007fq6mwv6wsdumsa8");
                  Object[] aobject = new Object[1];
                  boolean flag = true;
                  aobject[0] = i;
                  throw new sprxlia(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
               }
            } else {
               label73: {
                  try {
                     (sprqmfax = new sprqmfa(new sprpdja(), 0)).spr_u215C__u2501_/* $VF was: spr⅜━ */(i);
                     spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprqmfax);
                  } catch (RuntimeException runtimeexception1) {
                     if (sprqmfax != null) {
                        sprqmfax.dispose();
                        sprqmfax = null;
                     }

                     if (spr_u2026_ == 2) {
                        throw runtimeexception1;
                     }
                     break label73;
                  }

                  sprqmfa = sprqmfax;
                  break label72;
               }
            }
         }

         sprqmfa = sprqmfax;
      }

      if (sprqmfa == null && (spr_u2026_ == 1 || spr_u2026_ == 0)) {
         spreen spreen = spr_u2539__u201C__uFEFF__u2014_/* $VF was: spr┹“﻿— */(i);

         try {
            sprqmfax = new sprqmfa(spreen, 1);
            spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprqmfax);
         } catch (RuntimeException runtimeexception) {
            if (sprqmfax != null) {
               sprqmfax.dispose();
            }

            spreen.dispose();
            throw runtimeexception;
         }
      }

      return new sprvsea(sprqmfax, true);
   }

   public static long spr_u2019__u201C__uFEFF__u2014_/* $VF was: spr’“﻿— */() {
      long i = 0L;
      Iterator iterator = spr_u203C_.iterator();

      while (iterator.hasNext()) {
         sprqmfa sprqmfa;
         if ((sprqmfa = (sprqmfa)iterator.next()).spr_u2026__u201C__uFEFF__u2014_/* $VF was: spr…“﻿— */() == 0) {
            i += sprqmfa.spr_u2523__u2019__uFEFF__u2014_/* $VF was: spr┣’﻿— */();
         }
      }

      return i;
   }

   public static long spr_u2545__u201C__uFEFF__u2014_/* $VF was: spr╅“﻿— */() {
      long i = 0L;
      Iterator iterator = spr_u203C_.iterator();

      while (iterator.hasNext()) {
         sprqmfa sprqmfa;
         if ((sprqmfa = (sprqmfa)iterator.next()).spr_u2026__u201C__uFEFF__u2014_/* $VF was: spr…“﻿— */() == 1) {
            i += sprqmfa.spr_u2523__u2019__uFEFF__u2014_/* $VF was: spr┣’﻿— */();
         }
      }

      return i;
   }

   public static void spr_u2541__u2019__uFEFF__u2014_/* $VF was: spr╁’﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("value");
      }

      if (!sprsyia.spr_u2547__u2516_/* $VF was: spr╇┖ */(s)) {
         String s1 = sprtny.spr_u2156__u201C_/* $VF was: spr⅖“ */("Bms%eusf\u007fc\u007f`r%rld`uqywo%1~&x1%rjsv6kyq6`nleq8");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = s;
         throw new sprnfja(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
      }

      spr_u201D_ = s;
   }

   public static void spr_u2539__u2515_/* $VF was: spr┹┕ */() {
      spr_u2031_ = 0;
      spr_u2018_ = 0;
      spr_u2026_ = 0;
      spr_u201D_ = sprazia.spr_u2102__u2326__uFEFF__u2014_/* $VF was: sprℂ⌦﻿— */();
      spr_u2020_ = false;
   }

   public static int spr_u254B__u2019__uFEFF__u2014_/* $VF was: spr╋’﻿— */() {
      return spr_u2026_;
   }

   public static void spr_u2529__u2019__uFEFF__u2014_/* $VF was: spr┩’﻿— */(int i) {
      spr_u2031_ = i;
   }

   public static void spr_u257F__u201C__uFEFF__u2014_/* $VF was: spr╿“﻿— */(int i) {
      spr_u2018_ = i;
   }

   public static void spr_u253E__u201C__uFEFF__u2014_/* $VF was: spr┾“﻿— */(boolean i) {
      spr_u2020_ = (boolean)i;
   }

   public static String spr_u2122__u2019__uFEFF__u2014_/* $VF was: spr™’﻿— */() {
      return spr_u201D_;
   }

   public static int spr_u2585__u201C__uFEFF__u2014_/* $VF was: spr▅“﻿— */() {
      return spr_u2018_;
   }

   public static void spr_u2547__u2019__uFEFF__u2014_(com.spire.presentation.packages.sprqmfa arg0, long arg1) {
      com.spire.presentation.packages.sprdlfa.spr_u252F__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprqmfa)(arg0), (long)(arg1));
      return;
   }

   public static void spr_u2592__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprqmfa arg0) {
      com.spire.presentation.packages.sprdlfa.spr_u2547__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprqmfa)(arg0));
      return;
   }

   private static void spr_u2547__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprqmfa arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = com.spire.presentation.packages.sprdlfa.spr_u203C_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).spr_u2527__u00AC_((java.lang.Object)(arg0));
      return;
   }

   private static void spr_u252F__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprqmfa arg0, long arg1) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprqmfa)(arg0)).spr_u2523__u2019__uFEFF__u2014_();
      long recoveredValue1 = (arg1 - recoveredValue0);
      long recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = com.spire.presentation.packages.sprdlfa.spr_u2020_;
      if ((recoveredValue3 ? 1 : 0) == 0) {
         return;
      } else {
         int recoveredValue4 = (recoveredValue2 > 0L ? 1 : recoveredValue2 == 0L ? 0 : -1);
         if (recoveredValue4 <= 0) {
            return;
         } else {
            int recoveredValue5 = ((com.spire.presentation.packages.sprqmfa)(arg0)).spr_u2026__u201C__uFEFF__u2014_();
            if (recoveredValue5 != 0) {
               int recoveredValue6 = com.spire.presentation.packages.sprdlfa.spr_u2018_;
               if (recoveredValue6 == 0) {
                  return;
               } else {
                  long recoveredValue7 = com.spire.presentation.packages.sprdlfa.spr_u2545__u201C__uFEFF__u2014_();
                  long recoveredValue8 = (recoveredValue7 + recoveredValue2);
                  int recoveredValue9 = com.spire.presentation.packages.sprdlfa.spr_u2018_;
                  long recoveredValue10 = (long)(recoveredValue9);
                  int recoveredValue11 = (recoveredValue8 > recoveredValue10 ? 1 : recoveredValue8 == recoveredValue10 ? 0 : -1);
                  if (!(recoveredValue11 <= 0)) {
                     java.lang.String recoveredValue13;
                     java.lang.String recoveredValue14;
                     java.lang.Object[] recoveredValue15;
                     java.lang.Long recoveredValue16;
                     java.lang.String recoveredValue17;
                     com.spire.presentation.packages.sprxlia recoveredValue18 = new com.spire.presentation.packages.sprxlia((switch (0) { default -> {
                        recoveredValue13 = "W5z:{ 4$q&r;f94&q5x8{7u qtr;ftu0p=`={:u84/$)46m q'4;ztp=g?45gta$d1ftx=y=`t|5gtf1u7|1pz";
                        recoveredValue14 = com.spire.presentation.packages.sprvod.spr_u2156__u201C_((java.lang.String)(recoveredValue13));
                        recoveredValue15 = new java.lang.Object[1];
                        recoveredValue16 = java.lang.Long.valueOf((long)(recoveredValue2));
                        ((java.lang.Object[])(recoveredValue15))[0] = recoveredValue16;
                        recoveredValue17 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue14), (java.lang.Object[])(recoveredValue15));
                        yield (java.lang.String)(recoveredValue17);
                     } }));
                     throw recoveredValue18;
                  }
                  return;
               }
            } else {
               int recoveredValue19 = com.spire.presentation.packages.sprdlfa.spr_u215A__u2019__uFEFF__u2014_();
               if (recoveredValue19 == 0) {
                  return;
               } else {
                  long recoveredValue20 = com.spire.presentation.packages.sprdlfa.spr_u2019__u201C__uFEFF__u2014_();
                  long recoveredValue21 = (recoveredValue20 + recoveredValue2);
                  int recoveredValue22 = com.spire.presentation.packages.sprdlfa.spr_u215A__u2019__uFEFF__u2014_();
                  long recoveredValue23 = (long)(recoveredValue22);
                  int recoveredValue24 = (recoveredValue21 > recoveredValue23 ? 1 : recoveredValue21 == recoveredValue23 ? 0 : -1);
                  if (!(recoveredValue24 <= 0)) {
                     long recoveredValue25 = ((com.spire.presentation.packages.sprqmfa)(arg0)).spr_u2031__u2013_();
                     com.spire.presentation.packages.spreen recoveredValue26 = com.spire.presentation.packages.sprdlfa.spr_u2539__u201C__uFEFF__u2014_((long)(recoveredValue25));
                     com.spire.presentation.packages.spreen recoveredValue27 = recoveredValue26;
                     try {
                        long recoveredValue28 = ((com.spire.presentation.packages.sprqmfa)(arg0)).spr_u25A6_();
                        long recoveredValue29 = recoveredValue28;
                        long recoveredValue30 = ((com.spire.presentation.packages.sprqmfa)(arg0)).spr_u2509__u2502_((long)(0L), (int)(0));
                        com.spire.presentation.packages.sprdlfa.spr_u246B__u201C__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.spreen)(recoveredValue27));
                        ((com.spire.presentation.packages.spreen)(recoveredValue27)).spr_u25CF__u2501_((long)(0L));
                        ((com.spire.presentation.packages.sprqmfa)(arg0)).spr_u2588__u201C__uFEFF__u2014_((com.spire.presentation.packages.spreen)(recoveredValue27), (int)(1));
                        ((com.spire.presentation.packages.spreen)(recoveredValue27)).spr_u25CF__u2501_((long)(recoveredValue29));
                        return;
                     } catch (java.lang.RuntimeException recoveredValue31) {
                        ((com.spire.presentation.packages.spreen)(recoveredValue27)).dispose();
                        throw recoveredValue31;
                     }
                  }
                  return;
               }
            }
         }
      }
   }

   private static void spr_u246B__u201C__uFEFF__u2014_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) {
      long recoveredValue0 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2031__u2013_();
      com.spire.presentation.packages.sprdlfa.spr_u222D__u201C__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.spreen)(arg1), (int)(4096), (long)(recoveredValue0));
      return;
   }

   private static void spr_u222D__u201C__uFEFF__u2014_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1, int arg2, long arg3) {
      long recoveredValue0 = (long)(arg2);
      long recoveredValue1 = java.lang.Math.min((long)(recoveredValue0), (long)(arg3));
      int recoveredValue2 = (int)(recoveredValue1);
      byte[] recoveredValue3 = new byte[recoveredValue2];
      byte[] recoveredValue4 = recoveredValue3;
      long recoveredValue5 = (long)(arg3);
      long recoveredValue6 = (long)(arg3);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = (recoveredValue6 > 0L ? 1 : recoveredValue6 == 0L ? 0 : -1);
         if (recoveredValue8 <= 0) {
            return;
         } else {
            int recoveredValue9 = recoveredValue4.length;
            long recoveredValue10 = (long)(recoveredValue9);
            long recoveredValue11 = com.spire.presentation.packages.sprrgga.spr_u25A6__u2042__uFEFF__u2014_((long)(recoveredValue10), (long)(recoveredValue5));
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue4), (int)(0), (int)(recoveredValue12));
            int recoveredValue14 = recoveredValue13;
            if (recoveredValue13 <= 0) {
               return;
            } else {
               ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue4), (int)(0), (int)(recoveredValue14));
               long recoveredValue15 = (long)(recoveredValue14);
               long recoveredValue16 = (recoveredValue5 - recoveredValue15);
               long recoveredValue17 = recoveredValue16;
               long recoveredValue18 = (long)(recoveredValue17);
               long recoveredValue19 = (long)(recoveredValue16);
               recoveredValue5 = recoveredValue18;
               recoveredValue6 = recoveredValue19;
               continue looprecoveredValue7;
            }
         }
      }
   }

   private static com.spire.presentation.packages.spreen spr_u2539__u201C__uFEFF__u2014_(long arg0) {
      java.lang.Object recoveredValue0 = null;
      int recoveredValue1 = com.spire.presentation.packages.sprdlfa.spr_u2018_;
      if (recoveredValue1 == 0) {
         java.lang.Object recoveredValue2 = null;
         java.lang.String recoveredValue3 = (java.lang.String)((java.lang.String)(recoveredValue2));
         looprecoveredValue4: while (true) {
            com.spire.presentation.packages.sprgfja recoveredValue5 = (com.spire.presentation.packages.sprgfja)((com.spire.presentation.packages.sprgfja)(recoveredValue0));
            try {
               java.lang.String recoveredValue6 = com.spire.presentation.packages.sprdlfa.spr_u201D_;
               java.lang.String[] recoveredValue7 = new java.lang.String[2];
               com.spire.presentation.packages.sprlzia recoveredValue8 = com.spire.presentation.packages.sprlzia.spr_u25A8__u2326__uFEFF__u2014_();
               java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprlzia)(recoveredValue8)).toString();
               ((java.lang.Object[])(recoveredValue7))[0] = recoveredValue9;
               java.lang.String recoveredValue10 = "+bhf";
               java.lang.String recoveredValue11 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
               ((java.lang.Object[])(recoveredValue7))[1] = recoveredValue11;
               java.lang.String recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue7));
               java.lang.String recoveredValue13 = com.spire.presentation.packages.sprazia.spr_u2023__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue12));
               java.lang.String recoveredValue14 = recoveredValue13;
               boolean recoveredValue15 = com.spire.presentation.packages.sprbhja.spr_u2547__u2516_((java.lang.String)(recoveredValue13));
               if ((recoveredValue15 ? 1 : 0) != 0) {
                  java.lang.String recoveredValue16 = (java.lang.String)(recoveredValue14);
                  recoveredValue3 = recoveredValue16;
                  continue looprecoveredValue4;
               } else {
                  com.spire.presentation.packages.sprgfja recoveredValue17 = com.spire.presentation.packages.sprbhja.spr_u252D__u215B_((java.lang.String)(recoveredValue14));
                  com.spire.presentation.packages.sprgfja recoveredValue18 = recoveredValue17;
                  recoveredValue5 = (com.spire.presentation.packages.sprgfja)(recoveredValue18);
                  ((com.spire.presentation.packages.spreen)(recoveredValue17)).spr_u215C__u2501_((long)(arg0));
                  return (com.spire.presentation.packages.spreen)(recoveredValue18);
               }
            } catch (java.lang.RuntimeException recoveredValue19) {
               com.spire.presentation.packages.sprgfja recoveredValue20 = recoveredValue5;
               if (recoveredValue20 == null) {
                  throw recoveredValue19;
               } else {
                  ((com.spire.presentation.packages.spreen)(recoveredValue20)).dispose();
                  throw recoveredValue19;
               }
            }
         }
      } else {
         long recoveredValue21 = com.spire.presentation.packages.sprdlfa.spr_u2545__u201C__uFEFF__u2014_();
         long recoveredValue22 = (recoveredValue21 + arg0);
         int recoveredValue23 = com.spire.presentation.packages.sprdlfa.spr_u2018_;
         long recoveredValue24 = (long)(recoveredValue23);
         int recoveredValue25 = (recoveredValue22 > recoveredValue24 ? 1 : recoveredValue22 == recoveredValue24 ? 0 : -1);
         if (recoveredValue25 > 0) {
            java.lang.String recoveredValue27;
            java.lang.String recoveredValue28;
            java.lang.Object[] recoveredValue29;
            java.lang.Long recoveredValue30;
            java.lang.String recoveredValue31;
            com.spire.presentation.packages.sprxlia recoveredValue32 = new com.spire.presentation.packages.sprxlia((switch (0) { default -> {
               recoveredValue27 = "\u0017u:z;`tu8x;w5`14/$)46m q'4;ztp=g?45gta$d1ftx=y=`t|5gtf1u7|1pz";
               recoveredValue28 = com.spire.presentation.packages.sprvod.spr_u2156__u201C_((java.lang.String)(recoveredValue27));
               recoveredValue29 = new java.lang.Object[1];
               recoveredValue30 = java.lang.Long.valueOf((long)(arg0));
               ((java.lang.Object[])(recoveredValue29))[0] = recoveredValue30;
               recoveredValue31 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue28), (java.lang.Object[])(recoveredValue29));
               yield (java.lang.String)(recoveredValue31);
            } }));
            throw recoveredValue32;
         } else {
            java.lang.Object recoveredValue33 = null;
            java.lang.String recoveredValue34 = (java.lang.String)((java.lang.String)(recoveredValue33));
            looprecoveredValue35: while (true) {
               com.spire.presentation.packages.sprgfja recoveredValue36 = (com.spire.presentation.packages.sprgfja)((com.spire.presentation.packages.sprgfja)(recoveredValue0));
               try {
                  java.lang.String recoveredValue37 = com.spire.presentation.packages.sprdlfa.spr_u201D_;
                  java.lang.String[] recoveredValue38 = new java.lang.String[2];
                  com.spire.presentation.packages.sprlzia recoveredValue39 = com.spire.presentation.packages.sprlzia.spr_u25A8__u2326__uFEFF__u2014_();
                  java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprlzia)(recoveredValue39)).toString();
                  ((java.lang.Object[])(recoveredValue38))[0] = recoveredValue40;
                  java.lang.String recoveredValue41 = "+bhf";
                  java.lang.String recoveredValue42 = com.spire.presentation.packages.sprtny.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
                  ((java.lang.Object[])(recoveredValue38))[1] = recoveredValue42;
                  java.lang.String recoveredValue43 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue38));
                  java.lang.String recoveredValue44 = com.spire.presentation.packages.sprazia.spr_u2023__u2326__uFEFF__u2014_((java.lang.String)(recoveredValue37), (java.lang.String)(recoveredValue43));
                  java.lang.String recoveredValue45 = recoveredValue44;
                  boolean recoveredValue46 = com.spire.presentation.packages.sprbhja.spr_u2547__u2516_((java.lang.String)(recoveredValue44));
                  if ((recoveredValue46 ? 1 : 0) != 0) {
                     java.lang.String recoveredValue47 = (java.lang.String)(recoveredValue45);
                     recoveredValue34 = recoveredValue47;
                     continue looprecoveredValue35;
                  } else {
                     com.spire.presentation.packages.sprgfja recoveredValue48 = com.spire.presentation.packages.sprbhja.spr_u252D__u215B_((java.lang.String)(recoveredValue45));
                     com.spire.presentation.packages.sprgfja recoveredValue49 = recoveredValue48;
                     recoveredValue36 = (com.spire.presentation.packages.sprgfja)(recoveredValue49);
                     ((com.spire.presentation.packages.spreen)(recoveredValue48)).spr_u215C__u2501_((long)(arg0));
                     return (com.spire.presentation.packages.spreen)(recoveredValue49);
                  }
               } catch (java.lang.RuntimeException recoveredValue50) {
                  com.spire.presentation.packages.sprgfja recoveredValue51 = recoveredValue36;
                  if (recoveredValue51 == null) {
                     throw recoveredValue50;
                  } else {
                     ((com.spire.presentation.packages.spreen)(recoveredValue51)).dispose();
                     throw recoveredValue50;
                  }
               }
            }
         }
      }
   }
}
