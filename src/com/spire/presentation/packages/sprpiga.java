package com.spire.presentation.packages;

import java.util.Iterator;

public class sprpiga implements sprdsa, sproq {
   public static final String spr_u2021_ = "xmlns";
   private spruiha spr_u2022_;
   public static final String spr_u00AE_ = "xml";
   public boolean spr_u00A9_;
   private String spr_u2019_;
   private sprzuga[] spr_u00B6_;
   private int spr_u201C_;
   private sprdbha[] spr_u2018_;
   public static final String spr_u2020_ = "http://www.w3.org/XML/1998/namespace";
   private static final sprusca spr_u2026_;
   private int spr_u203C_ = -1;
   private int spr_u201D_ = -1;
   public static final String spr_u2031_ = "http://www.w3.org/2000/xmlns/";

   @Override
   public sprtq<String, String> spr_u2578__u2019_/* $VF was: spr╸’ */(int i) {
      sprmy sprmy = this.spr_u2582__u203C__uFEFF__u2014_/* $VF was: spr▂‼﻿— */(i);
      sprtyo sprtyo = new sprtyo(sprmy.size());

      Iterator iterator;
      for (Iterator iterator1 = iterator = sprmy.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprnyja sprnyja = (sprnyja)iterator.next();
         sprtyo.spr_u257A__u00AC_/* $VF was: spr╺¬ */((String)sprnyja.getKey(), (String)sprnyja.getValue());
      }

      return sprtyo;
   }

   public String spr_u253A__u203C__uFEFF__u2014_/* $VF was: spr┺‼﻿— */() {
      return this.spr_u2019_ == null ? sprraia.spr_u201D_ : this.spr_u2019_;
   }

   public void spr_u257E__u203C__uFEFF__u2014_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201D_;
      int recoveredValue1 = (recoveredValue0 + 1);
      ((com.spire.presentation.packages.sprpiga)(this)).spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201D_;
      com.spire.presentation.packages.sprdbha[] recoveredValue3 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u2018_;
      int recoveredValue4 = recoveredValue3.length;
      if (recoveredValue2 != recoveredValue4) {
         com.spire.presentation.packages.sprdbha[] recoveredValue5 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u2018_;
         int recoveredValue6 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201D_;
         com.spire.presentation.packages.sprdbha recoveredValue7 = recoveredValue5[recoveredValue6];
         java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u2019_;
         ((com.spire.presentation.packages.sprdbha)(recoveredValue7)).spr_u203C_ = recoveredValue8;
         com.spire.presentation.packages.sprdbha[] recoveredValue9 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u2018_;
         int recoveredValue10 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201D_;
         com.spire.presentation.packages.sprdbha recoveredValue11 = recoveredValue9[recoveredValue10];
         int recoveredValue12 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
         ((com.spire.presentation.packages.sprdbha)(recoveredValue11)).spr_u201D_ = recoveredValue12;
         ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_ = 0;
         return;
      } else {
         this.spr_u258D__u203C__uFEFF__u2014_();
         com.spire.presentation.packages.sprdbha[] recoveredValue13 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u2018_;
         int recoveredValue14 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201D_;
         com.spire.presentation.packages.sprdbha recoveredValue15 = recoveredValue13[recoveredValue14];
         java.lang.String recoveredValue16 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u2019_;
         ((com.spire.presentation.packages.sprdbha)(recoveredValue15)).spr_u203C_ = recoveredValue16;
         com.spire.presentation.packages.sprdbha[] recoveredValue17 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u2018_;
         int recoveredValue18 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201D_;
         com.spire.presentation.packages.sprdbha recoveredValue19 = recoveredValue17[recoveredValue18];
         int recoveredValue20 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
         ((com.spire.presentation.packages.sprdbha)(recoveredValue19)).spr_u201D_ = recoveredValue20;
         ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_ = 0;
         return;
      }
   }

   public sprmy spr_u2582__u203C__uFEFF__u2014_/* $VF was: spr▂‼﻿— */(int i) {
      spralq spralq = new spralq();
      if (i == 2) {
         int k;
         for (int l = k = 0; l < this.spr_u201C_; l = ++k) {
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00B6_[this.spr_u203C_ - k].spr_u201D_, sprraia.spr_u201D_)
               && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00B6_[this.spr_u203C_ - k].spr_u2031_, sprraia.spr_u201D_)) {
               if (spralq.spr_u2444__u00A9_/* $VF was: spr⑄© */(sprraia.spr_u201D_)) {
                  spralq.spr_u2527__u00AC_/* $VF was: spr┧¬ */(sprraia.spr_u201D_);
               }
            } else if (this.spr_u00B6_[this.spr_u203C_ - k].spr_u2031_ != null) {
               spralq.spr_u2545__u00AC_/* $VF was: spr╅¬ */(this.spr_u00B6_[this.spr_u203C_ - k].spr_u201D_, this.spr_u00B6_[this.spr_u203C_ - k].spr_u2031_);
            }
         }

         return spralq;
      } else {
         int j;
         for (int i1 = j = 0; i1 <= this.spr_u203C_; i1 = ++j) {
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00B6_[j].spr_u201D_, sprraia.spr_u201D_)
               && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00B6_[j].spr_u2031_, sprraia.spr_u201D_)) {
               if (spralq.spr_u2444__u00A9_/* $VF was: spr⑄© */(sprraia.spr_u201D_)) {
                  spralq.spr_u2527__u00AC_/* $VF was: spr┧¬ */(sprraia.spr_u201D_);
               }
            } else if (this.spr_u00B6_[j].spr_u2031_ != null) {
               spralq.spr_u257A__u00AC_/* $VF was: spr╺¬ */(this.spr_u00B6_[j].spr_u201D_, this.spr_u00B6_[j].spr_u2031_);
            }
         }

         if (i == 0) {
            spralq.spr_u2545__u00AC_/* $VF was: spr╅¬ */("xml", "http://www.w3.org/XML/1998/namespace");
         }

         return spralq;
      }
   }

   public static String spr_u215E__u203B__uFEFF__u2014_/* $VF was: spr⅞※﻿— */(String s, String s1, boolean i) {
      String s2 = null;
      String s3;
      if ("xml".equals(s) && !"http://www.w3.org/XML/1998/namespace".equals(s1)) {
         s3 = sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0011N$Z(Da\u001e9Q-\u001ea_ RaS/P8\u001c#Ya^.I/XaH.\u001c5T$\u001c'U9Y%\u001c/],Y2L _$\u001c\u0014n\b\u001ccGqAc\u0012a\u001e:\r<\u001eaU2\u001c(R7]-U%\u0012"
         );
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = "http://www.w3.org/XML/1998/namespace";
         aobject[1] = s1;
         s3 = s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
      } else {
         if (s2 == null && "http://www.w3.org/2000/xmlns/".equals(s1)) {
            s3 = sprdrc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001c\u0004?\u0000!\u00153\u00067E\u00077\u001bEp\u001eb\u0018pE1\u0004<\u000b=\u0011r\u00077E6\u00001\t3\u00177\u0001r\u0012;\u0011:E3\u000b+E<\u0004?\u0000!\u00153\u00067K"
            );
            Object[] aobject1 = new Object[1];
            boolean flag1 = true;
            aobject1[0] = "http://www.w3.org/2000/xmlns/";
            s2 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject1);
         }

         s3 = s2;
      }

      if (s3 != null && i) {
         throw new sprquha(s2);
      } else {
         return s2;
      }
   }

   public void spr_uFE3C__u203C__uFEFF__u2014_(java.lang.String arg0, java.lang.String arg1) {
      this.spr_u252C__u203C__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(arg1), (boolean)(((0 & 1) != 0)));
      return;
   }

   public String spr_u2522__u203B__uFEFF__u2014_/* $VF was: spr┢※﻿— */(String s, boolean i) {
      return this.spr_u2521__u203C__uFEFF__u2014_/* $VF was: spr┡‼﻿— */(s, (boolean)i, false);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "xmlns";
      astring[1] = "xml";
      astring[2] = "";
      spr_u2026_ = new sprusca(astring);
   }

   @Override
   public String spr_u3027__u2018_/* $VF was: spr〧‘ */(String s) {
      return this.spr_u2522__u203B__uFEFF__u2014_/* $VF was: spr┢※﻿— */(s, false);
   }

   public String spr_u215D__u203B__uFEFF__u2014_/* $VF was: spr⅝※﻿— */(String s, boolean i) {
      return this.spr_u2521__u203C__uFEFF__u2014_/* $VF was: spr┡‼﻿— */(s, (boolean)i, true);
   }

   @Override
   public String spr_u2525__u2018_/* $VF was: spr┥‘ */(String s) {
      if (s == null) {
         return null;
      }

      switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return this.spr_u2022_.spr_u251A_/* $VF was: spr┚ */("http://www.w3.org/2000/xmlns/");
         case 1:
            return this.spr_u2022_.spr_u251A_/* $VF was: spr┚ */("http://www.w3.org/XML/1998/namespace");
         case 2:
            return this.spr_u253A__u203C__uFEFF__u2014_/* $VF was: spr┺‼﻿— */();
         default:
            int i;
            for (int j = i = this.spr_u203C_; j >= 0; j = --i) {
               if (this.spr_u2593__u203B__uFEFF__u2014_/* $VF was: spr▓※﻿— */(this.spr_u00B6_[i].spr_u201D_, s, this.spr_u00A9_) && this.spr_u00B6_[i].spr_u2031_ != null) {
                  return this.spr_u00B6_[i].spr_u2031_;
               }
            }

            return null;
      }
   }

   public boolean spr_u2507__u203C__uFEFF__u2014_/* $VF was: spr┇‼﻿— */() {
      if (this.spr_u201D_ == -1) {
         return false;
      }

      this.spr_u203C_ = this.spr_u203C_ - this.spr_u201C_;
      this.spr_u2019_ = this.spr_u2018_[this.spr_u201D_].spr_u203C_;
      this.spr_u201C_ = this.spr_u2018_[this.spr_u201D_].spr_u201D_;
      this.spr_u201D_--;
      return true;
   }

   public sprpiga(spruiha spruiha) {
      if (spruiha == null) {
         throw new sprkyja(sprtgba.spr_u2156__u201C_/* $VF was: spr⅖“ */("R Q$h ^-Y"));
      }

      this.spr_u2022_ = spruiha;
      spruiha.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */("xmlns");
      spruiha.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */("xml");
      spruiha.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(sprraia.spr_u201D_);
      spruiha.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */("http://www.w3.org/2000/xmlns/");
      spruiha.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */("http://www.w3.org/XML/1998/namespace");
      this.spr_u2528__u203C__uFEFF__u2014_/* $VF was: spr┨‼﻿— */();
   }

   public spruiha spr_u3027__u252E_/* $VF was: spr〧┮ */() {
      return this.spr_u2022_;
   }

   @Override
   public sprtca iterator() {
      spralq spralq = new spralq();

      int i;
      for (int j = i = 0; j <= this.spr_u203C_; j = ++i) {
         if (!sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u00B6_[i].spr_u201D_, sprraia.spr_u201D_) && this.spr_u00B6_[i].spr_u2031_ != null) {
            spralq.spr_u257A__u00AC_/* $VF was: spr╺¬ */(this.spr_u00B6_[i].spr_u201D_, this.spr_u00B6_[i].spr_u2031_);
         }
      }

      spralq.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprraia.spr_u201D_, this.spr_u253A__u203C__uFEFF__u2014_/* $VF was: spr┺‼﻿— */());
      spralq.spr_u257A__u00AC_/* $VF was: spr╺¬ */("xml", "http://www.w3.org/XML/1998/namespace");
      spralq.spr_u257A__u00AC_/* $VF was: spr╺¬ */("xmlns", "http://www.w3.org/2000/xmlns/");
      return spralq.spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator();
   }

   public String spr_u233B__u203C__uFEFF__u2014_/* $VF was: spr⌻‼﻿— */(String s, boolean i) {
      this.spr_u00A9_ = (boolean)i;
      String s1 = this.spr_u2525__u2018_/* $VF was: spr┥‘ */(s);
      this.spr_u00A9_ = false;
      return s1 == null && s.equals("p14") ? "http://schemas.microsoft.com/office/powerpoint/2010/main" : s1;
   }

   public void spr_u2122__u2591_(java.lang.String arg0, java.lang.String arg1) {
      this.spr_u258C__u203C__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(arg1), (boolean)(((0 & 1) != 0)));
      return;
   }

   public boolean spr_u2546__u203B__uFEFF__u2014_(java.lang.String arg0) {
      boolean recoveredValue0 = this.spr_u2533__u203B__uFEFF__u2014_((java.lang.String)(arg0), (boolean)(((0 & 1) != 0)));
      return recoveredValue0;
   }

   private String spr_u2521__u203C__uFEFF__u2014_(String arg0, boolean arg1, boolean arg2) {
      if (arg0 == null) {
         return null;
      } else if (this.spr_u2593__u203B__uFEFF__u2014_(arg0, this.spr_u253A__u203C__uFEFF__u2014_(), (boolean)arg1)) {
         return sprraia.spr_u201D_;
      } else if (this.spr_u2593__u203B__uFEFF__u2014_(arg0, "http://www.w3.org/XML/1998/namespace", (boolean)arg1)) {
         return "xml";
      } else if (this.spr_u2593__u203B__uFEFF__u2014_(arg0, "http://www.w3.org/2000/xmlns/", (boolean)arg1)) {
         return "xmlns";
      } else {
         int var4;
         for(int var10000 = var4 = this.spr_u203C_; var10000 >= 0; var10000 = var4) {
            if (this.spr_u2593__u203B__uFEFF__u2014_(this.spr_u00B6_[var4].spr_u2031_, arg0, (boolean)arg1) && this.spr_u00B6_[var4].spr_u201D_.length() > 0 && (!arg2 || !this.spr_u2159__u203B__uFEFF__u2014_(var4))) {
               return this.spr_u00B6_[var4].spr_u201D_;
            }

            --var4;
         }

         return null;
      }
   }

   private boolean spr_u2593__u203B__uFEFF__u2014_(String arg0, String arg1, boolean arg2) {
      return arg2 ? sprriia.spr_u250F__u2242__uFEFF__u2014_(arg0, arg1) : sprraia.spr_u25A5__u21C6__uFEFF__u2014_(arg0, arg1);
   }

   private boolean spr_u2533__u203B__uFEFF__u2014_(java.lang.String arg0, boolean arg1) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue0 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
         if (recoveredValue0 != 0) {
            int recoveredValue1 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
            int recoveredValue2 = recoveredValue1;
            int recoveredValue3 = (int)(recoveredValue2);
            int recoveredValue4 = (int)(recoveredValue1);
            looprecoveredValue5: while (true) {
               int recoveredValue6 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
               int recoveredValue7 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
               int recoveredValue8 = (recoveredValue6 - recoveredValue7);
               if (recoveredValue4 <= recoveredValue8) {
                  return ((0 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprzuga[] recoveredValue9 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                  com.spire.presentation.packages.sprzuga recoveredValue10 = recoveredValue9[recoveredValue3];
                  java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprzuga)(recoveredValue10)).spr_u201D_;
                  boolean recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue11), (java.lang.String)(arg0));
                  if ((recoveredValue12 ? 1 : 0) == 0) {
                     int recoveredValue13 = recoveredValue3 + (-1);
                     int recoveredValue14 = (int)(recoveredValue13);
                     int recoveredValue15 = (int)(recoveredValue13);
                     recoveredValue3 = recoveredValue14;
                     recoveredValue4 = recoveredValue15;
                     continue looprecoveredValue5;
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         } else {
            return ((0 & 1) != 0);
         }
      }
   }

   private void spr_u258C__u203C__uFEFF__u2014_(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue4 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprtgba.spr_u2156__u201C_((java.lang.String)(("1N$Z(D"))))), (java.lang.String)(("Value cannot be null.")));
         throw recoveredValue4;
      }
      if (!(arg1 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue8 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("uri")), (java.lang.String)(("Value cannot be null.")));
         throw recoveredValue8;
      }
      if ((arg2 ? 1 : 0) != 0) {
         java.lang.String recoveredValue9 = "xml";
         boolean recoveredValue10 = ((java.lang.String)(recoveredValue9)).equals((java.lang.Object)(arg0));
         if ((recoveredValue10 ? 1 : 0) == 0) {
            java.lang.String recoveredValue11 = com.spire.presentation.packages.sprpiga.spr_u215E__u203B__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(arg1), (boolean)(((1 & 1) != 0)));
            int recoveredValue12 = ((java.lang.String)(arg0)).length();
            if (recoveredValue12 != 0) {
               int recoveredValue13 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
               int recoveredValue14 = recoveredValue13;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(recoveredValue13);
               looprecoveredValue17: while (true) {
                  int recoveredValue18 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                  int recoveredValue19 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                  int recoveredValue20 = (recoveredValue18 - recoveredValue19);
                  if (recoveredValue16 <= recoveredValue20) {
                     int recoveredValue21 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     int recoveredValue22 = (recoveredValue21 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_ = recoveredValue22;
                     int recoveredValue23 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                     int recoveredValue24 = (recoveredValue23 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_ = recoveredValue24;
                     int recoveredValue25 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprzuga[] recoveredValue26 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     int recoveredValue27 = recoveredValue26.length;
                     if (recoveredValue25 != recoveredValue27) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue28 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue29 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue30 = recoveredValue28[recoveredValue29];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue30)).spr_u201D_ = arg0;
                        com.spire.presentation.packages.sprzuga[] recoveredValue31 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue32 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue33 = recoveredValue31[recoveredValue32];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue33)).spr_u2031_ = arg1;
                        return;
                     } else {
                        this.spr_u2122__u203B__uFEFF__u2014_();
                        com.spire.presentation.packages.sprzuga[] recoveredValue34 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue35 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue36 = recoveredValue34[recoveredValue35];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue36)).spr_u201D_ = arg0;
                        com.spire.presentation.packages.sprzuga[] recoveredValue37 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue38 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue39 = recoveredValue37[recoveredValue38];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue39)).spr_u2031_ = arg1;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprzuga[] recoveredValue40 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprzuga recoveredValue41 = recoveredValue40[recoveredValue15];
                     java.lang.String recoveredValue42 = ((com.spire.presentation.packages.sprzuga)(recoveredValue41)).spr_u201D_;
                     boolean recoveredValue43 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue42), (java.lang.Object)(arg0));
                     if (!((recoveredValue43 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue44 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprzuga recoveredValue45 = recoveredValue44[recoveredValue15];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue45)).spr_u2031_ = arg1;
                        return;
                     }
                     int recoveredValue46 = recoveredValue15 + (-1);
                     int recoveredValue47 = (int)(recoveredValue46);
                     int recoveredValue48 = (int)(recoveredValue46);
                     recoveredValue15 = recoveredValue47;
                     recoveredValue16 = recoveredValue48;
                     continue looprecoveredValue17;
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprpiga)(this)).spr_u2019_ = arg1;
               int recoveredValue49 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
               int recoveredValue50 = recoveredValue49;
               int recoveredValue51 = (int)(recoveredValue50);
               int recoveredValue52 = (int)(recoveredValue49);
               looprecoveredValue53: while (true) {
                  int recoveredValue54 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                  int recoveredValue55 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                  int recoveredValue56 = (recoveredValue54 - recoveredValue55);
                  if (recoveredValue52 <= recoveredValue56) {
                     int recoveredValue57 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     int recoveredValue58 = (recoveredValue57 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_ = recoveredValue58;
                     int recoveredValue59 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                     int recoveredValue60 = (recoveredValue59 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_ = recoveredValue60;
                     int recoveredValue61 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprzuga[] recoveredValue62 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     int recoveredValue63 = recoveredValue62.length;
                     if (recoveredValue61 != recoveredValue63) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue64 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue65 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue66 = recoveredValue64[recoveredValue65];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue66)).spr_u201D_ = arg0;
                        com.spire.presentation.packages.sprzuga[] recoveredValue67 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue68 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue69 = recoveredValue67[recoveredValue68];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue69)).spr_u2031_ = arg1;
                        return;
                     } else {
                        this.spr_u2122__u203B__uFEFF__u2014_();
                        com.spire.presentation.packages.sprzuga[] recoveredValue70 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue71 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue72 = recoveredValue70[recoveredValue71];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue72)).spr_u201D_ = arg0;
                        com.spire.presentation.packages.sprzuga[] recoveredValue73 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue74 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue75 = recoveredValue73[recoveredValue74];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue75)).spr_u2031_ = arg1;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprzuga[] recoveredValue76 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprzuga recoveredValue77 = recoveredValue76[recoveredValue51];
                     java.lang.String recoveredValue78 = ((com.spire.presentation.packages.sprzuga)(recoveredValue77)).spr_u201D_;
                     boolean recoveredValue79 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue78), (java.lang.Object)(arg0));
                     if (!((recoveredValue79 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue80 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprzuga recoveredValue81 = recoveredValue80[recoveredValue51];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue81)).spr_u2031_ = arg1;
                        return;
                     }
                     int recoveredValue82 = recoveredValue51 + (-1);
                     int recoveredValue83 = (int)(recoveredValue82);
                     int recoveredValue84 = (int)(recoveredValue82);
                     recoveredValue51 = recoveredValue83;
                     recoveredValue52 = recoveredValue84;
                     continue looprecoveredValue53;
                  }
               }
            }
         } else {
            java.lang.String recoveredValue85 = "http://www.w3.org/XML/1998/namespace";
            boolean recoveredValue86 = ((java.lang.String)(recoveredValue85)).equals((java.lang.Object)(arg1));
            if (!((recoveredValue86 ? 1 : 0) == 0)) {
               return;
            }
            java.lang.String recoveredValue87 = com.spire.presentation.packages.sprpiga.spr_u215E__u203B__uFEFF__u2014_((java.lang.String)(arg0), (java.lang.String)(arg1), (boolean)(((1 & 1) != 0)));
            int recoveredValue88 = ((java.lang.String)(arg0)).length();
            if (recoveredValue88 != 0) {
               int recoveredValue89 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
               int recoveredValue90 = recoveredValue89;
               int recoveredValue91 = (int)(recoveredValue90);
               int recoveredValue92 = (int)(recoveredValue89);
               looprecoveredValue93: while (true) {
                  int recoveredValue94 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                  int recoveredValue95 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                  int recoveredValue96 = (recoveredValue94 - recoveredValue95);
                  if (recoveredValue92 <= recoveredValue96) {
                     int recoveredValue97 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     int recoveredValue98 = (recoveredValue97 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_ = recoveredValue98;
                     int recoveredValue99 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                     int recoveredValue100 = (recoveredValue99 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_ = recoveredValue100;
                     int recoveredValue101 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprzuga[] recoveredValue102 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     int recoveredValue103 = recoveredValue102.length;
                     if (recoveredValue101 != recoveredValue103) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue104 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue105 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue106 = recoveredValue104[recoveredValue105];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue106)).spr_u201D_ = arg0;
                        com.spire.presentation.packages.sprzuga[] recoveredValue107 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue108 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue109 = recoveredValue107[recoveredValue108];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue109)).spr_u2031_ = arg1;
                        return;
                     } else {
                        this.spr_u2122__u203B__uFEFF__u2014_();
                        com.spire.presentation.packages.sprzuga[] recoveredValue110 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue111 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue112 = recoveredValue110[recoveredValue111];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue112)).spr_u201D_ = arg0;
                        com.spire.presentation.packages.sprzuga[] recoveredValue113 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue114 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue115 = recoveredValue113[recoveredValue114];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue115)).spr_u2031_ = arg1;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprzuga[] recoveredValue116 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprzuga recoveredValue117 = recoveredValue116[recoveredValue91];
                     java.lang.String recoveredValue118 = ((com.spire.presentation.packages.sprzuga)(recoveredValue117)).spr_u201D_;
                     boolean recoveredValue119 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue118), (java.lang.Object)(arg0));
                     if (!((recoveredValue119 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue120 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprzuga recoveredValue121 = recoveredValue120[recoveredValue91];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue121)).spr_u2031_ = arg1;
                        return;
                     }
                     int recoveredValue122 = recoveredValue91 + (-1);
                     int recoveredValue123 = (int)(recoveredValue122);
                     int recoveredValue124 = (int)(recoveredValue122);
                     recoveredValue91 = recoveredValue123;
                     recoveredValue92 = recoveredValue124;
                     continue looprecoveredValue93;
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprpiga)(this)).spr_u2019_ = arg1;
               int recoveredValue125 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
               int recoveredValue126 = recoveredValue125;
               int recoveredValue127 = (int)(recoveredValue126);
               int recoveredValue128 = (int)(recoveredValue125);
               looprecoveredValue129: while (true) {
                  int recoveredValue130 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                  int recoveredValue131 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                  int recoveredValue132 = (recoveredValue130 - recoveredValue131);
                  if (recoveredValue128 <= recoveredValue132) {
                     int recoveredValue133 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     int recoveredValue134 = (recoveredValue133 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_ = recoveredValue134;
                     int recoveredValue135 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                     int recoveredValue136 = (recoveredValue135 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_ = recoveredValue136;
                     int recoveredValue137 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprzuga[] recoveredValue138 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     int recoveredValue139 = recoveredValue138.length;
                     if (recoveredValue137 != recoveredValue139) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue140 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue141 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue142 = recoveredValue140[recoveredValue141];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue142)).spr_u201D_ = arg0;
                        com.spire.presentation.packages.sprzuga[] recoveredValue143 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue144 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue145 = recoveredValue143[recoveredValue144];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue145)).spr_u2031_ = arg1;
                        return;
                     } else {
                        this.spr_u2122__u203B__uFEFF__u2014_();
                        com.spire.presentation.packages.sprzuga[] recoveredValue146 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue147 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue148 = recoveredValue146[recoveredValue147];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue148)).spr_u201D_ = arg0;
                        com.spire.presentation.packages.sprzuga[] recoveredValue149 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue150 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue151 = recoveredValue149[recoveredValue150];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue151)).spr_u2031_ = arg1;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprzuga[] recoveredValue152 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprzuga recoveredValue153 = recoveredValue152[recoveredValue127];
                     java.lang.String recoveredValue154 = ((com.spire.presentation.packages.sprzuga)(recoveredValue153)).spr_u201D_;
                     boolean recoveredValue155 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue154), (java.lang.Object)(arg0));
                     if (!((recoveredValue155 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue156 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprzuga recoveredValue157 = recoveredValue156[recoveredValue127];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue157)).spr_u2031_ = arg1;
                        return;
                     }
                     int recoveredValue158 = recoveredValue127 + (-1);
                     int recoveredValue159 = (int)(recoveredValue158);
                     int recoveredValue160 = (int)(recoveredValue158);
                     recoveredValue127 = recoveredValue159;
                     recoveredValue128 = recoveredValue160;
                     continue looprecoveredValue129;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.spruiha recoveredValue161 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u2022_;
         java.lang.String recoveredValue162 = ((com.spire.presentation.packages.spruiha)(recoveredValue161)).spr_u2518__uFEFF__u2014_((java.lang.String)(arg0));
         java.lang.String recoveredValue163 = recoveredValue162;
         com.spire.presentation.packages.spruiha recoveredValue164 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u2022_;
         java.lang.String recoveredValue165 = ((com.spire.presentation.packages.spruiha)(recoveredValue164)).spr_u2518__uFEFF__u2014_((java.lang.String)(arg1));
         java.lang.String recoveredValue166 = recoveredValue165;
         java.lang.String recoveredValue167 = "xml";
         boolean recoveredValue168 = ((java.lang.String)(recoveredValue167)).equals((java.lang.Object)(recoveredValue163));
         if ((recoveredValue168 ? 1 : 0) == 0) {
            java.lang.String recoveredValue169 = com.spire.presentation.packages.sprpiga.spr_u215E__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue163), (java.lang.String)(recoveredValue166), (boolean)(((1 & 1) != 0)));
            int recoveredValue170 = ((java.lang.String)(recoveredValue163)).length();
            if (recoveredValue170 != 0) {
               int recoveredValue171 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
               int recoveredValue172 = recoveredValue171;
               int recoveredValue173 = (int)(recoveredValue172);
               int recoveredValue174 = (int)(recoveredValue171);
               looprecoveredValue175: while (true) {
                  int recoveredValue176 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                  int recoveredValue177 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                  int recoveredValue178 = (recoveredValue176 - recoveredValue177);
                  if (recoveredValue174 <= recoveredValue178) {
                     int recoveredValue179 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     int recoveredValue180 = (recoveredValue179 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_ = recoveredValue180;
                     int recoveredValue181 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                     int recoveredValue182 = (recoveredValue181 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_ = recoveredValue182;
                     int recoveredValue183 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprzuga[] recoveredValue184 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     int recoveredValue185 = recoveredValue184.length;
                     if (recoveredValue183 != recoveredValue185) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue186 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue187 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue188 = recoveredValue186[recoveredValue187];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue188)).spr_u201D_ = recoveredValue163;
                        com.spire.presentation.packages.sprzuga[] recoveredValue189 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue190 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue191 = recoveredValue189[recoveredValue190];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue191)).spr_u2031_ = recoveredValue166;
                        return;
                     } else {
                        this.spr_u2122__u203B__uFEFF__u2014_();
                        com.spire.presentation.packages.sprzuga[] recoveredValue192 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue193 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue194 = recoveredValue192[recoveredValue193];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue194)).spr_u201D_ = recoveredValue163;
                        com.spire.presentation.packages.sprzuga[] recoveredValue195 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue196 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue197 = recoveredValue195[recoveredValue196];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue197)).spr_u2031_ = recoveredValue166;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprzuga[] recoveredValue198 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprzuga recoveredValue199 = recoveredValue198[recoveredValue173];
                     java.lang.String recoveredValue200 = ((com.spire.presentation.packages.sprzuga)(recoveredValue199)).spr_u201D_;
                     boolean recoveredValue201 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue200), (java.lang.Object)(recoveredValue163));
                     if (!((recoveredValue201 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue202 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprzuga recoveredValue203 = recoveredValue202[recoveredValue173];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue203)).spr_u2031_ = recoveredValue166;
                        return;
                     }
                     int recoveredValue204 = recoveredValue173 + (-1);
                     int recoveredValue205 = (int)(recoveredValue204);
                     int recoveredValue206 = (int)(recoveredValue204);
                     recoveredValue173 = recoveredValue205;
                     recoveredValue174 = recoveredValue206;
                     continue looprecoveredValue175;
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprpiga)(this)).spr_u2019_ = recoveredValue166;
               int recoveredValue207 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
               int recoveredValue208 = recoveredValue207;
               int recoveredValue209 = (int)(recoveredValue208);
               int recoveredValue210 = (int)(recoveredValue207);
               looprecoveredValue211: while (true) {
                  int recoveredValue212 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                  int recoveredValue213 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                  int recoveredValue214 = (recoveredValue212 - recoveredValue213);
                  if (recoveredValue210 <= recoveredValue214) {
                     int recoveredValue215 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     int recoveredValue216 = (recoveredValue215 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_ = recoveredValue216;
                     int recoveredValue217 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                     int recoveredValue218 = (recoveredValue217 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_ = recoveredValue218;
                     int recoveredValue219 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprzuga[] recoveredValue220 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     int recoveredValue221 = recoveredValue220.length;
                     if (recoveredValue219 != recoveredValue221) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue222 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue223 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue224 = recoveredValue222[recoveredValue223];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue224)).spr_u201D_ = recoveredValue163;
                        com.spire.presentation.packages.sprzuga[] recoveredValue225 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue226 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue227 = recoveredValue225[recoveredValue226];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue227)).spr_u2031_ = recoveredValue166;
                        return;
                     } else {
                        this.spr_u2122__u203B__uFEFF__u2014_();
                        com.spire.presentation.packages.sprzuga[] recoveredValue228 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue229 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue230 = recoveredValue228[recoveredValue229];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue230)).spr_u201D_ = recoveredValue163;
                        com.spire.presentation.packages.sprzuga[] recoveredValue231 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue232 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue233 = recoveredValue231[recoveredValue232];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue233)).spr_u2031_ = recoveredValue166;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprzuga[] recoveredValue234 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprzuga recoveredValue235 = recoveredValue234[recoveredValue209];
                     java.lang.String recoveredValue236 = ((com.spire.presentation.packages.sprzuga)(recoveredValue235)).spr_u201D_;
                     boolean recoveredValue237 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue236), (java.lang.Object)(recoveredValue163));
                     if (!((recoveredValue237 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue238 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprzuga recoveredValue239 = recoveredValue238[recoveredValue209];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue239)).spr_u2031_ = recoveredValue166;
                        return;
                     }
                     int recoveredValue240 = recoveredValue209 + (-1);
                     int recoveredValue241 = (int)(recoveredValue240);
                     int recoveredValue242 = (int)(recoveredValue240);
                     recoveredValue209 = recoveredValue241;
                     recoveredValue210 = recoveredValue242;
                     continue looprecoveredValue211;
                  }
               }
            }
         } else {
            java.lang.String recoveredValue243 = "http://www.w3.org/XML/1998/namespace";
            boolean recoveredValue244 = ((java.lang.String)(recoveredValue243)).equals((java.lang.Object)(recoveredValue166));
            if (!((recoveredValue244 ? 1 : 0) == 0)) {
               return;
            }
            java.lang.String recoveredValue245 = com.spire.presentation.packages.sprpiga.spr_u215E__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue163), (java.lang.String)(recoveredValue166), (boolean)(((1 & 1) != 0)));
            int recoveredValue246 = ((java.lang.String)(recoveredValue163)).length();
            if (recoveredValue246 != 0) {
               int recoveredValue247 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
               int recoveredValue248 = recoveredValue247;
               int recoveredValue249 = (int)(recoveredValue248);
               int recoveredValue250 = (int)(recoveredValue247);
               looprecoveredValue251: while (true) {
                  int recoveredValue252 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                  int recoveredValue253 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                  int recoveredValue254 = (recoveredValue252 - recoveredValue253);
                  if (recoveredValue250 <= recoveredValue254) {
                     int recoveredValue255 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     int recoveredValue256 = (recoveredValue255 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_ = recoveredValue256;
                     int recoveredValue257 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                     int recoveredValue258 = (recoveredValue257 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_ = recoveredValue258;
                     int recoveredValue259 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprzuga[] recoveredValue260 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     int recoveredValue261 = recoveredValue260.length;
                     if (recoveredValue259 != recoveredValue261) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue262 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue263 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue264 = recoveredValue262[recoveredValue263];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue264)).spr_u201D_ = recoveredValue163;
                        com.spire.presentation.packages.sprzuga[] recoveredValue265 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue266 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue267 = recoveredValue265[recoveredValue266];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue267)).spr_u2031_ = recoveredValue166;
                        return;
                     } else {
                        this.spr_u2122__u203B__uFEFF__u2014_();
                        com.spire.presentation.packages.sprzuga[] recoveredValue268 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue269 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue270 = recoveredValue268[recoveredValue269];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue270)).spr_u201D_ = recoveredValue163;
                        com.spire.presentation.packages.sprzuga[] recoveredValue271 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue272 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue273 = recoveredValue271[recoveredValue272];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue273)).spr_u2031_ = recoveredValue166;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprzuga[] recoveredValue274 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprzuga recoveredValue275 = recoveredValue274[recoveredValue249];
                     java.lang.String recoveredValue276 = ((com.spire.presentation.packages.sprzuga)(recoveredValue275)).spr_u201D_;
                     boolean recoveredValue277 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue276), (java.lang.Object)(recoveredValue163));
                     if (!((recoveredValue277 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue278 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprzuga recoveredValue279 = recoveredValue278[recoveredValue249];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue279)).spr_u2031_ = recoveredValue166;
                        return;
                     }
                     int recoveredValue280 = recoveredValue249 + (-1);
                     int recoveredValue281 = (int)(recoveredValue280);
                     int recoveredValue282 = (int)(recoveredValue280);
                     recoveredValue249 = recoveredValue281;
                     recoveredValue250 = recoveredValue282;
                     continue looprecoveredValue251;
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprpiga)(this)).spr_u2019_ = recoveredValue166;
               int recoveredValue283 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
               int recoveredValue284 = recoveredValue283;
               int recoveredValue285 = (int)(recoveredValue284);
               int recoveredValue286 = (int)(recoveredValue283);
               looprecoveredValue287: while (true) {
                  int recoveredValue288 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                  int recoveredValue289 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                  int recoveredValue290 = (recoveredValue288 - recoveredValue289);
                  if (recoveredValue286 <= recoveredValue290) {
                     int recoveredValue291 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     int recoveredValue292 = (recoveredValue291 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_ = recoveredValue292;
                     int recoveredValue293 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
                     int recoveredValue294 = (recoveredValue293 + 1);
                     ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_ = recoveredValue294;
                     int recoveredValue295 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprzuga[] recoveredValue296 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     int recoveredValue297 = recoveredValue296.length;
                     if (recoveredValue295 != recoveredValue297) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue298 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue299 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue300 = recoveredValue298[recoveredValue299];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue300)).spr_u201D_ = recoveredValue163;
                        com.spire.presentation.packages.sprzuga[] recoveredValue301 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue302 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue303 = recoveredValue301[recoveredValue302];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue303)).spr_u2031_ = recoveredValue166;
                        return;
                     } else {
                        this.spr_u2122__u203B__uFEFF__u2014_();
                        com.spire.presentation.packages.sprzuga[] recoveredValue304 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue305 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue306 = recoveredValue304[recoveredValue305];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue306)).spr_u201D_ = recoveredValue163;
                        com.spire.presentation.packages.sprzuga[] recoveredValue307 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        int recoveredValue308 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
                        com.spire.presentation.packages.sprzuga recoveredValue309 = recoveredValue307[recoveredValue308];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue309)).spr_u2031_ = recoveredValue166;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprzuga[] recoveredValue310 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprzuga recoveredValue311 = recoveredValue310[recoveredValue285];
                     java.lang.String recoveredValue312 = ((com.spire.presentation.packages.sprzuga)(recoveredValue311)).spr_u201D_;
                     boolean recoveredValue313 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(recoveredValue312), (java.lang.Object)(recoveredValue163));
                     if (!((recoveredValue313 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprzuga[] recoveredValue314 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprzuga recoveredValue315 = recoveredValue314[recoveredValue285];
                        ((com.spire.presentation.packages.sprzuga)(recoveredValue315)).spr_u2031_ = recoveredValue166;
                        return;
                     }
                     int recoveredValue316 = recoveredValue285 + (-1);
                     int recoveredValue317 = (int)(recoveredValue316);
                     int recoveredValue318 = (int)(recoveredValue316);
                     recoveredValue285 = recoveredValue317;
                     recoveredValue286 = recoveredValue318;
                     continue looprecoveredValue287;
                  }
               }
            }
         }
      }
   }

   private void spr_u252C__u203C__uFEFF__u2014_(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprdrc.spr_u2156__u201C_((java.lang.String)(("\"\u00177\u0003;\u001d"))))));
         throw recoveredValue3;
      }
      if (!(arg1 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue6 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("uri")));
         throw recoveredValue6;
      }
      int recoveredValue7 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
      if (!(recoveredValue7 != 0)) {
         return;
      }
      int recoveredValue8 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (int)(recoveredValue8);
      looprecoveredValue12: while (true) {
         int recoveredValue13 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
         int recoveredValue14 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201C_;
         int recoveredValue15 = (recoveredValue13 - recoveredValue14);
         if (recoveredValue11 <= recoveredValue15) {
            return;
         } else {
            com.spire.presentation.packages.sprzuga[] recoveredValue16 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
            com.spire.presentation.packages.sprzuga recoveredValue17 = recoveredValue16[recoveredValue10];
            java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprzuga)(recoveredValue17)).spr_u201D_;
            boolean recoveredValue19 = this.spr_u2593__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue18), (java.lang.String)(arg0), (boolean)(arg2));
            if ((recoveredValue19 ? 1 : 0) == 0) {
               int recoveredValue20 = recoveredValue10 + (-1);
               int recoveredValue21 = (int)(recoveredValue20);
               int recoveredValue22 = (int)(recoveredValue20);
               recoveredValue10 = recoveredValue21;
               recoveredValue11 = recoveredValue22;
               continue looprecoveredValue12;
            } else {
               com.spire.presentation.packages.sprzuga[] recoveredValue23 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprzuga recoveredValue24 = recoveredValue23[recoveredValue10];
               java.lang.String recoveredValue25 = ((com.spire.presentation.packages.sprzuga)(recoveredValue24)).spr_u2031_;
               boolean recoveredValue26 = this.spr_u2593__u203B__uFEFF__u2014_((java.lang.String)(recoveredValue25), (java.lang.String)(arg1), (boolean)(arg2));
               if ((recoveredValue26 ? 1 : 0) == 0) {
                  int recoveredValue27 = recoveredValue10 + (-1);
                  int recoveredValue28 = (int)(recoveredValue27);
                  int recoveredValue29 = (int)(recoveredValue27);
                  recoveredValue10 = recoveredValue28;
                  recoveredValue11 = recoveredValue29;
                  continue looprecoveredValue12;
               } else {
                  com.spire.presentation.packages.sprzuga[] recoveredValue30 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
                  com.spire.presentation.packages.sprzuga recoveredValue31 = recoveredValue30[recoveredValue10];
                  ((com.spire.presentation.packages.sprzuga)(recoveredValue31)).spr_u2031_ = null;
                  int recoveredValue32 = recoveredValue10 + (-1);
                  int recoveredValue33 = (int)(recoveredValue32);
                  int recoveredValue34 = (int)(recoveredValue32);
                  recoveredValue10 = recoveredValue33;
                  recoveredValue11 = recoveredValue34;
                  continue looprecoveredValue12;
               }
            }
         }
      }
   }

   private boolean spr_u2159__u203B__uFEFF__u2014_(int arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
      if (arg0 != recoveredValue0) {
         com.spire.presentation.packages.sprzuga[] recoveredValue1 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
         int recoveredValue2 = (arg0 + 1);
         com.spire.presentation.packages.sprzuga recoveredValue3 = recoveredValue1[recoveredValue2];
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprzuga)(recoveredValue3)).spr_u201D_;
         java.lang.String recoveredValue5 = recoveredValue4;
         int recoveredValue6 = (arg0 + 1);
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(recoveredValue6);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
            if (recoveredValue9 > recoveredValue11) {
               return ((0 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprzuga[] recoveredValue12 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
               com.spire.presentation.packages.sprzuga recoveredValue13 = recoveredValue12[arg0];
               java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprzuga)(recoveredValue13)).spr_u201D_;
               if (((java.lang.Object)(recoveredValue14)) != ((java.lang.Object)(recoveredValue5))) {
                  int recoveredValue15 = recoveredValue8 + (1);
                  int recoveredValue16 = (int)(recoveredValue15);
                  int recoveredValue17 = (int)(recoveredValue15);
                  recoveredValue8 = recoveredValue16;
                  recoveredValue9 = recoveredValue17;
                  continue looprecoveredValue10;
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private void spr_u2122__u203B__uFEFF__u2014_() {
      com.spire.presentation.packages.sprzuga[] recoveredValue0 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
      com.spire.presentation.packages.sprzuga[] recoveredValue1 = recoveredValue0;
      java.lang.Class recoveredValue2 = com.spire.presentation.packages.sprzuga.class;
      int recoveredValue3 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
      int recoveredValue4 = (recoveredValue3 * 2);
      int recoveredValue5 = (recoveredValue4 + 1);
      java.lang.Object[] recoveredValue6 = com.spire.presentation.packages.sprhdga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue2), (int)(recoveredValue5));
      com.spire.presentation.packages.sprzuga[] recoveredValue7 = (com.spire.presentation.packages.sprzuga[])((java.lang.Object)(recoveredValue6));
      ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_ = recoveredValue7;
      int recoveredValue8 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
      if (recoveredValue8 <= 0) {
         return;
      } else {
         com.spire.presentation.packages.sprvvja recoveredValue9 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
         com.spire.presentation.packages.sprzuga[] recoveredValue10 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprvvja recoveredValue11 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue10));
         int recoveredValue12 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u203C_;
         com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue9), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue11), (int)(0), (int)(recoveredValue12));
         return;
      }
   }

   private void spr_u258D__u203C__uFEFF__u2014_() {
      com.spire.presentation.packages.sprdbha[] recoveredValue0 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u2018_;
      com.spire.presentation.packages.sprdbha[] recoveredValue1 = recoveredValue0;
      java.lang.Class recoveredValue2 = com.spire.presentation.packages.sprdbha.class;
      int recoveredValue3 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201D_;
      int recoveredValue4 = (recoveredValue3 * 2);
      int recoveredValue5 = (recoveredValue4 + 1);
      java.lang.Object[] recoveredValue6 = com.spire.presentation.packages.sprhdga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue2), (int)(recoveredValue5));
      com.spire.presentation.packages.sprdbha[] recoveredValue7 = (com.spire.presentation.packages.sprdbha[])((java.lang.Object)(recoveredValue6));
      ((com.spire.presentation.packages.sprpiga)(this)).spr_u2018_ = recoveredValue7;
      int recoveredValue8 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201D_;
      if (recoveredValue8 <= 0) {
         return;
      } else {
         com.spire.presentation.packages.sprvvja recoveredValue9 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue1));
         com.spire.presentation.packages.sprdbha[] recoveredValue10 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u2018_;
         com.spire.presentation.packages.sprvvja recoveredValue11 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue10));
         int recoveredValue12 = ((com.spire.presentation.packages.sprpiga)(this)).spr_u201D_;
         com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue9), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue11), (int)(0), (int)(recoveredValue12));
         return;
      }
   }

   private void spr_u2528__u203C__uFEFF__u2014_() {
      java.lang.Class recoveredValue0 = com.spire.presentation.packages.sprzuga.class;
      java.lang.Object[] recoveredValue1 = com.spire.presentation.packages.sprhdga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue0), (int)(10));
      com.spire.presentation.packages.sprzuga[] recoveredValue2 = (com.spire.presentation.packages.sprzuga[])((java.lang.Object)(recoveredValue1));
      ((com.spire.presentation.packages.sprpiga)(this)).spr_u00B6_ = recoveredValue2;
      java.lang.Class recoveredValue3 = com.spire.presentation.packages.sprdbha.class;
      java.lang.Object[] recoveredValue4 = com.spire.presentation.packages.sprhdga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue3), (int)(40));
      com.spire.presentation.packages.sprdbha[] recoveredValue5 = (com.spire.presentation.packages.sprdbha[])((java.lang.Object)(recoveredValue4));
      ((com.spire.presentation.packages.sprpiga)(this)).spr_u2018_ = recoveredValue5;
      return;
   }
}
