package com.spire.presentation.packages;

import java.util.Iterator;

public class sprohja {
   public static sprwvn spr_u203C_;
   public static sprsua spr_u201D_ = null;
   public static Object spr_u2031_ = new Object();

   public static sprtca spr_u215F__u2327__uFEFF__u2014_/* $VF was: spr⅟⌧﻿— */() {
      spr_u25CD__u2326__uFEFF__u2014_/* $VF was: spr◍⌦﻿— */();
      return spr_u203C_.iterator();
   }

   public static sprsua spr_u2500__u2326__uFEFF__u2014_/* $VF was: spr─⌦﻿— */() {
      return spr_u201D_;
   }

   public static void spr_u258E__u2326__uFEFF__u2014_/* $VF was: spr▎⌦﻿— */(String s) {
      if (s == null) {
         throw new sprkyja(spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("HX]ELC]DJL]DFCzNAHDH"));
      }

      spr_u2247__u232B__uFEFF__u2014_/* $VF was: spr≇⌫﻿— */(s, true);
   }

   public static sprafja spr_u2517__u2326__uFEFF__u2014_/* $VF was: spr┗⌦﻿— */(String s, sprrqia sprrqia, sprxla sprxla) {
      spr_u25CD__u2326__uFEFF__u2014_/* $VF was: spr◍⌦﻿— */();
      synchronized (spr_u203C_) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
            sprhja sprhja;
            sprafja sprafja;
            if ((sprafja = (sprhja = (sprhja)iterator.next()).spr_u222E__u2019_/* $VF was: spr∮’ */(s, sprrqia, sprxla)) != null) {
               sprafja.spr_u233E__u232B__uFEFF__u2014_/* $VF was: spr⌾⌫﻿— */(sprhja);
               return sprafja;
            }
         }

         return null;
      }
   }

   public static void spr_u2156__u2326__uFEFF__u2014_/* $VF was: spr⅖⌦﻿— */(sprhja sprhja) {
      if (sprhja == null) {
         throw new sprkyja(sprdso.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0019b\u0004s\u0002b\u0005u\rb\u0005y\u0002[\u0003r\u0019z\t"));
      }

      spr_u2247__u232B__uFEFF__u2014_/* $VF was: spr≇⌫﻿— */(sprhja.spr_u233E__u2019_/* $VF was: spr⌾’ */(), false);
      synchronized (spr_u203C_) {
         spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprhja);
      }
   }

   public static void spr_u2520__u2326__uFEFF__u2014_/* $VF was: spr┠⌦﻿— */(sprhja sprhja) {
      if (sprhja == null) {
         throw new sprkyja(spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("HX]ELC]DJL]DFCdBMXEH"));
      }

      spr_u2247__u232B__uFEFF__u2014_/* $VF was: spr≇⌫﻿— */(sprhja.spr_u233E__u2019_/* $VF was: spr⌾’ */(), true);
   }

   public static void spr_u222D_/* $VF was: spr∭ */() {
      spr_u25CD__u2326__uFEFF__u2014_/* $VF was: spr◍⌦﻿— */();
      synchronized (spr_u203C_) {
         spr_u203C_.clear();
      }
   }

   public static void spr_u203B__u232B__uFEFF__u2014_/* $VF was: spr※⌫﻿— */(sprsua sprsua) {
      spr_u201D_ = sprsua;
   }

   public static sprafja spr_u222E__u2019_/* $VF was: spr∮’ */(String s, sprrqia sprrqia, sprxla sprxla) {
      if (sprrqia == null) {
         throw new sprkyja(sprdso.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001es\u001dc\te\u0018"));
      } else if (sprxla == null) {
         throw new sprkyja("credentials");
      } else if (s == null) {
         throw new sprkyja(spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("NALEALCNH"));
      } else {
         return spr_u2517__u2326__uFEFF__u2014_/* $VF was: spr┗⌦﻿— */(s, sprrqia, sprxla);
      }
   }

   public static sprafja spr_u2525__u2019_/* $VF was: spr┥’ */(sprrqia sprrqia, sprxla sprxla) {
      if (sprrqia == null) {
         throw new sprkyja(sprdso.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001es\u001dc\te\u0018"));
      }

      if (sprxla == null) {
         return null;
      }

      spr_u25CD__u2326__uFEFF__u2014_/* $VF was: spr◍⌦﻿— */();
      synchronized (spr_u203C_) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
            sprhja sprhja;
            sprafja sprafja;
            if ((sprafja = (sprhja = (sprhja)iterator.next()).spr_u2525__u2019_/* $VF was: spr┥’ */(sprrqia, sprxla)) != null) {
               sprafja.spr_u233E__u232B__uFEFF__u2014_/* $VF was: spr⌾⌫﻿— */(sprhja);
               return sprafja;
            }
         }

         return null;
      }
   }

   public static void spr_u2247__u232B__uFEFF__u2014_/* $VF was: spr≇⌫﻿— */(String s, boolean i) {
      spr_u25CD__u2326__uFEFF__u2014_/* $VF was: spr◍⌦﻿— */();
      synchronized (spr_u203C_) {
         sprhja sprhjaxx = null;
         Iterator iterator = spr_u203C_.iterator();

         sprhja sprhjax;
         while (true) {
            if (iterator.hasNext()) {
               sprhja sprhjaxx__local120_23;
               if (sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */((sprhjaxx__local120_23 = (sprhja)iterator.next()).spr_u233E__u2019_/* $VF was: spr⌾’ */(), s, true) != 0) {
                  continue;
               }

               sprhjax = sprhjaxx__local120_23 = sprhjaxx__local120_23;
               break;
            }

            sprhjax = sprhjaxx;
            break;
         }

         if (sprhjax == null) {
            if (i) {
               throw new spreica(spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("zNAHDH\tCFY\t_LJ@^]H[HM\u0003"));
            }
         } else {
            spr_u203C_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(sprhjaxx);
         }
      }
   }

   public static sprcqq spr_u251E__u224C__uFEFF__u2014_/* $VF was: spr┞≌﻿— */() {
      return new sprrdia();
   }

   public static void spr_u25CD__u2326__uFEFF__u2014_/* $VF was: spr◍⌦﻿— */() {
      synchronized (spr_u2031_) {
         if (spr_u203C_ == null) {
            spr_u203C_ = new sprwvn();
            spr_u203C_.add(new sprqnia());
            spr_u203C_.add(new sprkuia());
            spr_u203C_.add(new sprzbja());
         }
      }
   }

   public static sprzmja spr_u00AE__u232B__uFEFF__u2014_/* $VF was: spr®⌫﻿— */() {
      throw spr_u251E__u224C__uFEFF__u2014_/* $VF was: spr┞≌﻿— */();
   }
}
