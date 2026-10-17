package com.spire.presentation.packages;

import java.util.Iterator;

@sprrsa
public final class sprlqha {
   private String spr_u2019_;
   private static final char[] spr_u00B6_;
   private sprwvn spr_u201C_;
   private String spr_u2018_;
   private static final char[] spr_u2020_;
   private static final char[] spr_u2026_;
   private static final char[] spr_u203C_;
   private static final char[] spr_u201D_;
   private sprwvn spr_u2031_;

   public sprlqha(String s, String s1) {
      if (s == null) {
         throw new sprkyja("tag");
      }

      if (!spr_u258F__u222C__uFEFF__u2014_/* $VF was: spr▏∬﻿— */(s)) {
         throw new sprquha(new StringBuilder().insert(0, sprixz.spr_u2156__u201C_/* $VF was: spr⅖“ */("YLfC|Kt\u0002Ho\\\u0002cVbK~E*\u0002")).append(s).toString());
      }

      this.spr_u2018_ = s;
      this.spr_u2511__u00A7_/* $VF was: spr┑§ */(s1);
   }

   public String spr_u201D__u2512_/* $VF was: spr”┒ */(String s) {
      if (s == null) {
         throw new sprkyja("name");
      }

      sprvuha sprvuha;
      return (sprvuha = this.spr_u251B__u253B_/* $VF was: spr┛┻ */(s)) == null ? null : sprvuha.spr_u2540_/* $VF was: spr╀ */();
   }

   public void spr_u2020__u222C__uFEFF__u2014_/* $VF was: spr†∬﻿— */(sprwvn sprwvn) {
      if (sprwvn != null) {
         Iterator iterator = sprwvn.iterator();

         while (iterator.hasNext()) {
            if (iterator.next() == null) {
               throw new sprkyja();
            }
         }
      }

      this.spr_u2031_ = sprwvn;
   }

   static {
      char[] achar = new char[3];
      boolean flag = true;
      achar[0] = ' ';
      achar[1] = '<';
      achar[2] = '>';
      spr_u201D_ = achar;
      achar = new char[2];
      flag = true;
      achar[0] = '<';
      achar[1] = '>';
      spr_u203C_ = achar;
      achar = new char[3];
      flag = true;
      achar[0] = ' ';
      achar[1] = '<';
      achar[2] = '>';
      spr_u00B6_ = achar;
      achar = new char[3];
      flag = true;
      achar[0] = '"';
      achar[1] = '<';
      achar[2] = '>';
      spr_u2020_ = achar;
      achar = new char[5];
      flag = true;
      achar[0] = '<';
      achar[1] = '>';
      achar[2] = '"';
      achar[3] = '\'';
      achar[4] = '&';
      spr_u2026_ = achar;
   }

   public void spr_u25A8__u222B__uFEFF__u2014_/* $VF was: spr▨∫﻿— */(spralq spralq) {
      if (spralq != null && spralq.size() != 0) {
         spralq spralqx;
         if (this.spr_u201C_ == null) {
            spralqx = spralq;
            this.spr_u201C_ = new sprwvn();
         } else {
            this.spr_u201C_.clear();
            spralqx = spralq;
         }

         spryra spryrax;
         for (spryra spryrax__local99_22 = spryrax = spralqx.spr_u222D__u00AC_/* $VF was: spr∭¬ */(); spryrax__local99_22.hasNext(); spryrax__local99_22 = spryrax__local99_22) {
            this.spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprvuha((String)spryrax__local99_22.spr_u2447_/* $VF was: spr⑇ */(), (String)spryrax__local99_22.spr_u2540_/* $VF was: spr╀ */()));
         }
      } else {
         this.spr_u201C_.clear();
      }
   }

   public String spr_u232E__u00AC_/* $VF was: spr⌮¬ */() {
      return this.spr_u2018_;
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2019_;
   }

   public static boolean spr_u258F__u222C__uFEFF__u2014_/* $VF was: spr▏∬﻿— */(String s) {
      return s != null && sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u201D_) == -1;
   }

   public static sprlqha spr_u00B6__uFEFF__u2014_/* $VF was: spr¶﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("xml");
      }

      if (s.length() == 0) {
         throw new spreyha(sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0010\u001a\t\u0013]\u0019\t\u0018\u0014\u0004\u001aD"));
      }

      try {
         sprcida sprcida = new sprcida();
         sprcida.spr_u224B__u253B_/* $VF was: spr≋┻ */(s);
         return sprcida.spr_u3181__u2018_/* $VF was: sprㆁ‘ */();
      } catch (sprcqq sprcqq) {
         String s1 = sprixz.spr_u2156__u201C_/* $VF was: spr⅖“ */("YLfC|Kt\u0002Ho\\\f");
         throw new spreyha(s1, sprcqq);
      }
   }

   public static boolean spr_u246B__u222C__uFEFF__u2014_/* $VF was: spr⑫∬﻿— */(String s) {
      return s != null && sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u203C_) == -1;
   }

   public spralq spr_u2042_/* $VF was: spr⁂ */() {
      if (this.spr_u201C_ == null) {
         return null;
      }

      spralq spralq = new spralq(this.spr_u201C_.size());
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u201C_.iterator();

      while (iterator1.hasNext()) {
         sprvuha sprvuha = (sprvuha)iterator.next();
         iterator1 = iterator;
         spralq.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprvuha.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvuha.spr_u2540_/* $VF was: spr╀ */());
      }

      return spralq;
   }

   public sprlqha spr_u2586__u222B__uFEFF__u2014_/* $VF was: spr▆∫﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("tag");
      }

      if (this.spr_u2031_ == null) {
         return null;
      }

      int i;
      for (int j = i = 0; j < this.spr_u2031_.size(); j = ++i) {
         sprlqha sprlqha;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprlqha = (sprlqha)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u2018_, s)) {
            return sprlqha;
         }
      }

      return null;
   }

   public static String spr_u2534__u21C6__uFEFF__u2014_/* $VF was: spr┴⇆﻿— */(String s) {
      if (s == null) {
         return null;
      }

      if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u2026_) == -1) {
         return s;
      }

      sprghha sprghha = new sprghha();
      int i = s.length();

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         char c0;
         switch (c0 = s.charAt(j)) {
            case '"':

               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u001b\b\u0005\tQ"));
               break;
            case '&':
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u001c\u0007\rQ"));
               break;
            case '\'':
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprixz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6C`Mc\u0019"));
               break;
            case '<':
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0006\tQ"));
               break;
            case '>':
               sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprixz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6Ed\u0019"));
               break;
            default:
               sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(c0);
         }
      }

      return sprghha.toString();
   }

   public sprlqha(String s) {
      this(s, null);
   }

   public void spr_u258E__u2511_/* $VF was: spr▎┑ */(String s, String s1) {
      if (s == null) {
         throw new sprkyja("name");
      }

      if (s1 == null) {
         throw new sprkyja("value");
      }

      if (this.spr_u251B__u253B_/* $VF was: spr┛┻ */(s) != null) {
         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = sprixz.spr_u2156__u201C_/* $VF was: spr⅖“ */("TW`NyAqVu\u0002qVdPy@eVu\u0002*\u0002");
         astring[1] = s;
         throw new sprquha(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }

      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = new sprwvn();
      }

      this.spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(new sprvuha(s, s1));
   }

   public static boolean spr_u233C__u222B__uFEFF__u2014_/* $VF was: spr⌼∫﻿— */(String s) {
      return s != null && sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u2020_) == -1;
   }

   public void spr_u21C7__u222B__uFEFF__u2014_/* $VF was: spr⇇∫﻿— */(sprlqha sprlqha) {
      if (sprlqha == null) {
         throw new sprkyja(sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u0015\u0003\u0011\u000e"));
      }

      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new sprwvn();
      }

      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprlqha);
   }

   public sprlqha(sprlqha sprlqha) {
      this.spr_u251F__u2525_/* $VF was: spr┟┥ */(sprlqha.spr_u232E__u00AC_/* $VF was: spr⌮¬ */());
      this.spr_u2511__u00A7_/* $VF was: spr┑§ */(sprlqha.spr_u2523__u00AC_/* $VF was: spr┣¬ */());
      if (sprlqha.spr_u201C_ != null) {
         Iterator iterator;
         Iterator iterator3 = iterator = sprlqha.spr_u201C_.iterator();

         while (iterator3.hasNext()) {
            sprvuha sprvuha = (sprvuha)iterator.next();
            iterator3 = iterator;
            this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprvuha.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprvuha.spr_u2540_/* $VF was: spr╀ */());
         }
      }

      if (sprlqha.spr_u2031_ != null) {
         Iterator iterator1;
         Iterator iterator2 = iterator1 = sprlqha.spr_u2031_.iterator();

         while (iterator2.hasNext()) {
            sprlqha sprlqhax = (sprlqha)iterator1.next();
            iterator2 = iterator1;
            this.spr_u21C7__u222B__uFEFF__u2014_/* $VF was: spr⇇∫﻿— */(sprlqhax);
         }
      }
   }

   @Override
   public java.lang.String toString() {
      com.spire.presentation.packages.sprghha recoveredValue1 = new com.spire.presentation.packages.sprghha();
      com.spire.presentation.packages.sprghha recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprghha[] recoveredValue3 = new com.spire.presentation.packages.sprghha[1];
      ((java.lang.Object[])(recoveredValue3))[0] = recoveredValue2;
      com.spire.presentation.packages.sprghha[] recoveredValue4 = recoveredValue3;
      this.spr_u2582__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprghha[])(recoveredValue4), (int)(0));
      com.spire.presentation.packages.sprghha recoveredValue5 = recoveredValue4[0];
      com.spire.presentation.packages.sprghha recoveredValue6 = recoveredValue5;
      java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprghha)(recoveredValue5)).toString();
      return (java.lang.String)(recoveredValue7);
   }

   public boolean spr_u253A__u222B__uFEFF__u2014_(com.spire.presentation.packages.sprlqha arg0) {
      if (!(arg0 != null)) {
         return ((0 & 1) != 0);
      }
      if (!(((java.lang.Object)(this)) != ((java.lang.Object)(arg0)))) {
         return ((1 & 1) != 0);
      }
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2019_;
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2019_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) != 0)) {
         return ((0 & 1) != 0);
      }
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2018_;
      boolean recoveredValue5 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue4));
      if (!((recoveredValue5 ? 1 : 0) != 0)) {
         return ((0 & 1) != 0);
      }
      com.spire.presentation.packages.sprwvn recoveredValue6 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u201C_;
      joinrecoveredValue7: {
if (recoveredValue6 != null) {
         
         break joinrecoveredValue7;
      } else {
         com.spire.presentation.packages.sprwvn recoveredValue9 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u201C_;
         if (recoveredValue9 == null) {
            
            break joinrecoveredValue7;
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue11 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u201C_;
            int recoveredValue12 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).size();
            if (!(recoveredValue12 == 0)) {
               return ((0 & 1) != 0);
            }
            
            break joinrecoveredValue7;
         }
      }
      }
      com.spire.presentation.packages.sprwvn recoveredValue14 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u201C_;
      joinrecoveredValue15: {
if (recoveredValue14 != null) {
         
         break joinrecoveredValue15;
      } else {
         com.spire.presentation.packages.sprwvn recoveredValue17 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u201C_;
         if (recoveredValue17 == null) {
            
            break joinrecoveredValue15;
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue19 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u201C_;
            int recoveredValue20 = ((com.spire.presentation.packages.sprwvn)(recoveredValue19)).size();
            if (!(recoveredValue20 == 0)) {
               return ((0 & 1) != 0);
            }
            
            break joinrecoveredValue15;
         }
      }
      }
      com.spire.presentation.packages.sprwvn recoveredValue22 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u201C_;
      if (recoveredValue22 == null) {
         com.spire.presentation.packages.sprwvn recoveredValue23 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
         joinrecoveredValue24: {
   if (recoveredValue23 != null) {
            
            break joinrecoveredValue24;
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue26 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
            if (recoveredValue26 == null) {
               
               break joinrecoveredValue24;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue28 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
               int recoveredValue29 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
               if (!(recoveredValue29 == 0)) {
                  return ((0 & 1) != 0);
               }
               
               break joinrecoveredValue24;
            }
         }
         }
         com.spire.presentation.packages.sprwvn recoveredValue31 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
         joinrecoveredValue32: {
   if (recoveredValue31 != null) {
            
            break joinrecoveredValue32;
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue34 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
            if (recoveredValue34 == null) {
               
               break joinrecoveredValue32;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue36 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
               int recoveredValue37 = ((com.spire.presentation.packages.sprwvn)(recoveredValue36)).size();
               if (!(recoveredValue37 == 0)) {
                  return ((0 & 1) != 0);
               }
               
               break joinrecoveredValue32;
            }
         }
         }
         com.spire.presentation.packages.sprwvn recoveredValue39 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
         if (recoveredValue39 == null) {
            return ((1 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue40 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
            if (recoveredValue40 == null) {
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue41 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
               int recoveredValue42 = ((com.spire.presentation.packages.sprwvn)(recoveredValue41)).size();
               com.spire.presentation.packages.sprwvn recoveredValue43 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
               int recoveredValue44 = ((com.spire.presentation.packages.sprwvn)(recoveredValue43)).size();
               if (!(recoveredValue42 == recoveredValue44)) {
                  return ((0 & 1) != 0);
               }
               int recoveredValue45 = 0;
               int recoveredValue47 = (int)(recoveredValue45);
               int recoveredValue48 = (int)(0);
               loopExitrecoveredValue46: {
         looprecoveredValue49: while (true) {
                  com.spire.presentation.packages.sprwvn recoveredValue50 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                  int recoveredValue51 = ((com.spire.presentation.packages.sprwvn)(recoveredValue50)).size();
                  if (recoveredValue48 >= recoveredValue51) {
                     
                     break loopExitrecoveredValue46;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue53 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                     java.lang.Object recoveredValue54 = ((com.spire.presentation.packages.sprwvn)(recoveredValue53)).spr_u232C__u00A9_((int)(recoveredValue47));
                     com.spire.presentation.packages.sprlqha recoveredValue55 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue54));
                     com.spire.presentation.packages.sprwvn recoveredValue56 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
                     java.lang.Object recoveredValue57 = ((com.spire.presentation.packages.sprwvn)(recoveredValue56)).spr_u232C__u00A9_((int)(recoveredValue47));
                     com.spire.presentation.packages.sprlqha recoveredValue58 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue57));
                     boolean recoveredValue59 = ((com.spire.presentation.packages.sprlqha)(recoveredValue55)).spr_u253A__u222B__uFEFF__u2014_((com.spire.presentation.packages.sprlqha)(recoveredValue58));
                     if (!((recoveredValue59 ? 1 : 0) != 0)) {
                        return ((0 & 1) != 0);
                     }
                     int recoveredValue60 = recoveredValue47 + (1);
                     int recoveredValue61 = (int)(recoveredValue60);
                     int recoveredValue62 = (int)(recoveredValue60);
                     recoveredValue47 = recoveredValue61;
                     recoveredValue48 = recoveredValue62;
                     continue looprecoveredValue49;
                  }
               }
               }
               return ((1 & 1) != 0);
            }
         }
      } else {
         com.spire.presentation.packages.sprwvn recoveredValue63 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u201C_;
         if (recoveredValue63 == null) {
            com.spire.presentation.packages.sprwvn recoveredValue64 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
            joinrecoveredValue65: {
      if (recoveredValue64 != null) {
               
               break joinrecoveredValue65;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue67 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
               if (recoveredValue67 == null) {
                  
                  break joinrecoveredValue65;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue69 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
                  int recoveredValue70 = ((com.spire.presentation.packages.sprwvn)(recoveredValue69)).size();
                  if (!(recoveredValue70 == 0)) {
                     return ((0 & 1) != 0);
                  }
                  
                  break joinrecoveredValue65;
               }
            }
            }
            com.spire.presentation.packages.sprwvn recoveredValue72 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
            joinrecoveredValue73: {
      if (recoveredValue72 != null) {
               
               break joinrecoveredValue73;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue75 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
               if (recoveredValue75 == null) {
                  
                  break joinrecoveredValue73;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue77 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                  int recoveredValue78 = ((com.spire.presentation.packages.sprwvn)(recoveredValue77)).size();
                  if (!(recoveredValue78 == 0)) {
                     return ((0 & 1) != 0);
                  }
                  
                  break joinrecoveredValue73;
               }
            }
            }
            com.spire.presentation.packages.sprwvn recoveredValue80 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
            if (recoveredValue80 == null) {
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue81 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
               if (recoveredValue81 == null) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue82 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                  int recoveredValue83 = ((com.spire.presentation.packages.sprwvn)(recoveredValue82)).size();
                  com.spire.presentation.packages.sprwvn recoveredValue84 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
                  int recoveredValue85 = ((com.spire.presentation.packages.sprwvn)(recoveredValue84)).size();
                  if (!(recoveredValue83 == recoveredValue85)) {
                     return ((0 & 1) != 0);
                  }
                  int recoveredValue86 = 0;
                  int recoveredValue88 = (int)(recoveredValue86);
                  int recoveredValue89 = (int)(0);
                  loopExitrecoveredValue87: {
            looprecoveredValue90: while (true) {
                     com.spire.presentation.packages.sprwvn recoveredValue91 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                     int recoveredValue92 = ((com.spire.presentation.packages.sprwvn)(recoveredValue91)).size();
                     if (recoveredValue89 >= recoveredValue92) {
                        
                        break loopExitrecoveredValue87;
                     } else {
                        com.spire.presentation.packages.sprwvn recoveredValue94 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                        java.lang.Object recoveredValue95 = ((com.spire.presentation.packages.sprwvn)(recoveredValue94)).spr_u232C__u00A9_((int)(recoveredValue88));
                        com.spire.presentation.packages.sprlqha recoveredValue96 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue95));
                        com.spire.presentation.packages.sprwvn recoveredValue97 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
                        java.lang.Object recoveredValue98 = ((com.spire.presentation.packages.sprwvn)(recoveredValue97)).spr_u232C__u00A9_((int)(recoveredValue88));
                        com.spire.presentation.packages.sprlqha recoveredValue99 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue98));
                        boolean recoveredValue100 = ((com.spire.presentation.packages.sprlqha)(recoveredValue96)).spr_u253A__u222B__uFEFF__u2014_((com.spire.presentation.packages.sprlqha)(recoveredValue99));
                        if (!((recoveredValue100 ? 1 : 0) != 0)) {
                           return ((0 & 1) != 0);
                        }
                        int recoveredValue101 = recoveredValue88 + (1);
                        int recoveredValue102 = (int)(recoveredValue101);
                        int recoveredValue103 = (int)(recoveredValue101);
                        recoveredValue88 = recoveredValue102;
                        recoveredValue89 = recoveredValue103;
                        continue looprecoveredValue90;
                     }
                  }
                  }
                  return ((1 & 1) != 0);
               }
            }
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue104 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u201C_;
            int recoveredValue105 = ((com.spire.presentation.packages.sprwvn)(recoveredValue104)).size();
            com.spire.presentation.packages.sprwvn recoveredValue106 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u201C_;
            int recoveredValue107 = ((com.spire.presentation.packages.sprwvn)(recoveredValue106)).size();
            if (!(recoveredValue105 == recoveredValue107)) {
               return ((0 & 1) != 0);
            }
            com.spire.presentation.packages.sprwvn recoveredValue108 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u201C_;
            java.util.Iterator recoveredValue109 = ((java.lang.Iterable)(recoveredValue108)).iterator();
            java.util.Iterator recoveredValue110 = recoveredValue109;
            looprecoveredValue111: while (true) {
               boolean recoveredValue112 = ((java.util.Iterator)(recoveredValue110)).hasNext();
               if ((recoveredValue112 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprwvn recoveredValue113 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                  joinrecoveredValue114: {
            if (recoveredValue113 != null) {
                     
                     break joinrecoveredValue114;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue116 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
                     if (recoveredValue116 == null) {
                        
                        break joinrecoveredValue114;
                     } else {
                        com.spire.presentation.packages.sprwvn recoveredValue118 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
                        int recoveredValue119 = ((com.spire.presentation.packages.sprwvn)(recoveredValue118)).size();
                        if (!(recoveredValue119 == 0)) {
                           return ((0 & 1) != 0);
                        }
                        
                        break joinrecoveredValue114;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprwvn recoveredValue121 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
                  joinrecoveredValue122: {
            if (recoveredValue121 != null) {
                     
                     break joinrecoveredValue122;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue124 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                     if (recoveredValue124 == null) {
                        
                        break joinrecoveredValue122;
                     } else {
                        com.spire.presentation.packages.sprwvn recoveredValue126 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                        int recoveredValue127 = ((com.spire.presentation.packages.sprwvn)(recoveredValue126)).size();
                        if (!(recoveredValue127 == 0)) {
                           return ((0 & 1) != 0);
                        }
                        
                        break joinrecoveredValue122;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprwvn recoveredValue129 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                  if (recoveredValue129 == null) {
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue130 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
                     if (recoveredValue130 == null) {
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.packages.sprwvn recoveredValue131 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                        int recoveredValue132 = ((com.spire.presentation.packages.sprwvn)(recoveredValue131)).size();
                        com.spire.presentation.packages.sprwvn recoveredValue133 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
                        int recoveredValue134 = ((com.spire.presentation.packages.sprwvn)(recoveredValue133)).size();
                        if (!(recoveredValue132 == recoveredValue134)) {
                           return ((0 & 1) != 0);
                        }
                        int recoveredValue135 = 0;
                        int recoveredValue137 = (int)(recoveredValue135);
                        int recoveredValue138 = (int)(0);
                        loopExitrecoveredValue136: {
                  looprecoveredValue139: while (true) {
                           com.spire.presentation.packages.sprwvn recoveredValue140 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                           int recoveredValue141 = ((com.spire.presentation.packages.sprwvn)(recoveredValue140)).size();
                           if (recoveredValue138 >= recoveredValue141) {
                              
                              break loopExitrecoveredValue136;
                           } else {
                              com.spire.presentation.packages.sprwvn recoveredValue143 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                              java.lang.Object recoveredValue144 = ((com.spire.presentation.packages.sprwvn)(recoveredValue143)).spr_u232C__u00A9_((int)(recoveredValue137));
                              com.spire.presentation.packages.sprlqha recoveredValue145 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue144));
                              com.spire.presentation.packages.sprwvn recoveredValue146 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u2031_;
                              java.lang.Object recoveredValue147 = ((com.spire.presentation.packages.sprwvn)(recoveredValue146)).spr_u232C__u00A9_((int)(recoveredValue137));
                              com.spire.presentation.packages.sprlqha recoveredValue148 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue147));
                              boolean recoveredValue149 = ((com.spire.presentation.packages.sprlqha)(recoveredValue145)).spr_u253A__u222B__uFEFF__u2014_((com.spire.presentation.packages.sprlqha)(recoveredValue148));
                              if (!((recoveredValue149 ? 1 : 0) != 0)) {
                                 return ((0 & 1) != 0);
                              }
                              int recoveredValue150 = recoveredValue137 + (1);
                              int recoveredValue151 = (int)(recoveredValue150);
                              int recoveredValue152 = (int)(recoveredValue150);
                              recoveredValue137 = recoveredValue151;
                              recoveredValue138 = recoveredValue152;
                              continue looprecoveredValue139;
                           }
                        }
                        }
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  java.lang.Object recoveredValue153 = ((java.util.Iterator)(recoveredValue110)).next();
                  com.spire.presentation.packages.sprvuha recoveredValue154 = (com.spire.presentation.packages.sprvuha)((java.lang.Object)(recoveredValue153));
                  com.spire.presentation.packages.sprvuha recoveredValue155 = recoveredValue154;
                  java.lang.String recoveredValue156 = ((com.spire.presentation.packages.sprvuha)(recoveredValue155)).spr_u232D__uFEFF__u2014_();
                  com.spire.presentation.packages.sprvuha recoveredValue157 = ((com.spire.presentation.packages.sprlqha)(arg0)).spr_u251B__u253B_((java.lang.String)(recoveredValue156));
                  com.spire.presentation.packages.sprvuha recoveredValue158 = recoveredValue157;
                  if (recoveredValue157 == null) {
                     return ((0 & 1) != 0);
                  } else {
                     java.lang.String recoveredValue159 = ((com.spire.presentation.packages.sprvuha)(recoveredValue155)).spr_u2540_();
                     java.lang.String recoveredValue160 = ((com.spire.presentation.packages.sprvuha)(recoveredValue158)).spr_u2540_();
                     boolean recoveredValue161 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue159), (java.lang.String)(recoveredValue160));
                     if ((recoveredValue161 ? 1 : 0) != 0) {
                        continue looprecoveredValue111;
                     } else {
                        return ((0 & 1) != 0);
                     }
                  }
               }
            }
         }
      }
   }

   public sprvuha spr_u251B__u253B_/* $VF was: spr┛┻ */(String s) {
      if (this.spr_u201C_ != null) {
         Iterator iterator = this.spr_u201C_.iterator();

         while (iterator.hasNext()) {
            sprvuha sprvuha;
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((sprvuha = (sprvuha)iterator.next()).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s)) {
               return sprvuha;
            }
         }
      }

      return null;
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      if (s != null && !spr_u246B__u222C__uFEFF__u2014_/* $VF was: spr⑫∬﻿— */(s)) {
         throw new sprquha(new StringBuilder().insert(0, sprixz.spr_u2156__u201C_/* $VF was: spr⅖“ */("YLfC|Kt\u0002Ho\\\u0002cVbK~E*\u0002")).append(s).toString());
      }

      this.spr_u2019_ = spr_u2328__u2030_/* $VF was: spr⌨‰ */(s);
   }

   public void spr_u251F__u2525_/* $VF was: spr┟┥ */(String s) {
      if (s == null) {
         throw new sprkyja(sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u001c\r"));
      }

      if (!spr_u258F__u222C__uFEFF__u2014_/* $VF was: spr▏∬﻿— */(s)) {
         throw new sprquha(new StringBuilder().insert(0, sprixz.spr_u2156__u201C_/* $VF was: spr⅖“ */("YLfC|Kt\u0002Ho\\\u0002cVbK~E*\u0002")).append(s).toString());
      }

      this.spr_u2018_ = s;
   }

   public static boolean spr_u25D1__u21C6__uFEFF__u2014_/* $VF was: spr◑⇆﻿— */(String s) {
      return s != null && sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(s, spr_u00B6_) == -1;
   }

   public String spr_u250F__u222B__uFEFF__u2014_/* $VF was: spr┏∫﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("tag");
      }

      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2018_, s)) {
         return this.spr_u2019_;
      }

      if (this.spr_u2031_ == null) {
         return null;
      }

      int i;
      for (int j = i = 0; j < this.spr_u2031_.size(); j = ++i) {
         String s1;
         if ((s1 = ((sprlqha)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u250F__u222B__uFEFF__u2014_/* $VF was: spr┏∫﻿— */(s)) != null) {
            return s1;
         }
      }

      return null;
   }

   public sprlqha spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprlqha(this);
   }

   public sprwvn spr_u21C7__u2018_/* $VF was: spr⇇‘ */() {
      return this.spr_u2031_;
   }


   public static String spr_u2339__u2022_/* $VF was: spr⌹• */(String value) {
      return spr_u2328__u2030_/* $VF was: spr⌨‰ */(value);
   }

   private static String spr_u2328__u2030_/* $VF was: spr⌨‰ */(String value) {
      if (value == null) {
         return null;
      }

      sprghha builder = new sprghha(value);
      sprghha result = builder.spr_u2550__u21C7__uFEFF__u2014_(sprjjaa.spr_u2156__u201C_("[\u0006\tQ"), "<");
      sprghha result2 = builder;
      builder.spr_u2550__u21C7__uFEFF__u2014_(sprixz.spr_u2156__u201C_("6Ed\u0019"), ">");
      result2.spr_u2550__u21C7__uFEFF__u2014_(sprjjaa.spr_u2156__u201C_("L\u001c\u0007\rQ"), sprixz.spr_u2156__u201C_("\u0004"));
      builder.spr_u2550__u21C7__uFEFF__u2014_(sprjjaa.spr_u2156__u201C_("[\u001b\b\u0005\tQ"), sprixz.spr_u2156__u201C_("\u0000"));
      builder.spr_u2550__u21C7__uFEFF__u2014_(sprjjaa.spr_u2156__u201C_("[\u000b\r\u0005\u000eQ"), sprixz.spr_u2156__u201C_("\u0005"));
      return result2.toString();
   }

   private void spr_u2582__u21C6__uFEFF__u2014_(com.spire.presentation.packages.sprghha[] arg0, int arg1) {
      com.spire.presentation.packages.sprghha recoveredValue0 = arg0[0];
      java.lang.String recoveredValue1 = "<";
      com.spire.presentation.packages.sprghha recoveredValue2 = ((com.spire.presentation.packages.sprghha)(recoveredValue0)).spr_u253F__u2523_((java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprghha recoveredValue3 = arg0[0];
      java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
      com.spire.presentation.packages.sprghha recoveredValue5 = ((com.spire.presentation.packages.sprghha)(recoveredValue3)).spr_u253F__u2523_((java.lang.String)(recoveredValue4));
      com.spire.presentation.packages.sprwvn recoveredValue6 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u201C_;
      if (recoveredValue6 == null) {
         java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2019_;
         if (recoveredValue7 == null) {
            com.spire.presentation.packages.sprwvn recoveredValue8 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
            if (recoveredValue8 == null) {
               com.spire.presentation.packages.sprghha recoveredValue9 = arg0[0];
               java.lang.String recoveredValue10 = "?\u001c";
               java.lang.String recoveredValue11 = com.spire.presentation.packages.sprixz.spr_u2156__u201C_((java.lang.String)(recoveredValue10));
               com.spire.presentation.packages.sprghha recoveredValue12 = ((com.spire.presentation.packages.sprghha)(recoveredValue9)).spr_u253F__u2523_((java.lang.String)(recoveredValue11));
               java.lang.String recoveredValue13 = com.spire.presentation.packages.sprbcja.spr_u2026_;
               com.spire.presentation.packages.sprghha recoveredValue14 = ((com.spire.presentation.packages.sprghha)(recoveredValue12)).spr_u253F__u2523_((java.lang.String)(recoveredValue13));
               return;
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue15 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
               int recoveredValue16 = ((com.spire.presentation.packages.sprwvn)(recoveredValue15)).size();
               if (!(recoveredValue16 != 0)) {
                  com.spire.presentation.packages.sprghha recoveredValue17 = arg0[0];
                  java.lang.String recoveredValue18 = "?\u001c";
                  java.lang.String recoveredValue19 = com.spire.presentation.packages.sprixz.spr_u2156__u201C_((java.lang.String)(recoveredValue18));
                  com.spire.presentation.packages.sprghha recoveredValue20 = ((com.spire.presentation.packages.sprghha)(recoveredValue17)).spr_u253F__u2523_((java.lang.String)(recoveredValue19));
                  java.lang.String recoveredValue21 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                  com.spire.presentation.packages.sprghha recoveredValue22 = ((com.spire.presentation.packages.sprghha)(recoveredValue20)).spr_u253F__u2523_((java.lang.String)(recoveredValue21));
                  return;
               }
               com.spire.presentation.packages.sprghha recoveredValue23 = arg0[0];
               java.lang.String recoveredValue24 = ">";
               com.spire.presentation.packages.sprghha recoveredValue25 = ((com.spire.presentation.packages.sprghha)(recoveredValue23)).spr_u253F__u2523_((java.lang.String)(recoveredValue24));
               java.lang.String recoveredValue26 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2019_;
               java.lang.String recoveredValue27 = com.spire.presentation.packages.sprlqha.spr_u2534__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue26));
               com.spire.presentation.packages.sprghha recoveredValue28 = ((com.spire.presentation.packages.sprghha)(recoveredValue25)).spr_u253F__u2523_((java.lang.String)(recoveredValue27));
               com.spire.presentation.packages.sprwvn recoveredValue29 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
               if (recoveredValue29 == null) {
                  com.spire.presentation.packages.sprghha recoveredValue30 = arg0[0];
                  java.lang.String recoveredValue31 = "AE";
                  java.lang.String recoveredValue32 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue31));
                  com.spire.presentation.packages.sprghha recoveredValue33 = ((com.spire.presentation.packages.sprghha)(recoveredValue30)).spr_u253F__u2523_((java.lang.String)(recoveredValue32));
                  java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprghha recoveredValue35 = ((com.spire.presentation.packages.sprghha)(recoveredValue33)).spr_u253F__u2523_((java.lang.String)(recoveredValue34));
                  java.lang.String recoveredValue36 = ">";
                  com.spire.presentation.packages.sprghha recoveredValue37 = ((com.spire.presentation.packages.sprghha)(recoveredValue35)).spr_u253F__u2523_((java.lang.String)(recoveredValue36));
                  java.lang.String recoveredValue38 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                  com.spire.presentation.packages.sprghha recoveredValue39 = ((com.spire.presentation.packages.sprghha)(recoveredValue37)).spr_u253F__u2523_((java.lang.String)(recoveredValue38));
                  return;
               } else {
                  com.spire.presentation.packages.sprghha recoveredValue40 = arg0[0];
                  java.lang.String recoveredValue41 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                  com.spire.presentation.packages.sprghha recoveredValue42 = ((com.spire.presentation.packages.sprghha)(recoveredValue40)).spr_u253F__u2523_((java.lang.String)(recoveredValue41));
                  com.spire.presentation.packages.sprwvn recoveredValue43 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                  java.util.Iterator recoveredValue44 = ((java.lang.Iterable)(recoveredValue43)).iterator();
                  java.util.Iterator recoveredValue45 = recoveredValue44;
                  java.util.Iterator recoveredValue46 = (java.util.Iterator)(recoveredValue45);
                  looprecoveredValue47: while (true) {
                     boolean recoveredValue48 = ((java.util.Iterator)(recoveredValue46)).hasNext();
                     if ((recoveredValue48 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprghha recoveredValue49 = arg0[0];
                        java.lang.String recoveredValue50 = "AE";
                        java.lang.String recoveredValue51 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue50));
                        com.spire.presentation.packages.sprghha recoveredValue52 = ((com.spire.presentation.packages.sprghha)(recoveredValue49)).spr_u253F__u2523_((java.lang.String)(recoveredValue51));
                        java.lang.String recoveredValue53 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprghha recoveredValue54 = ((com.spire.presentation.packages.sprghha)(recoveredValue52)).spr_u253F__u2523_((java.lang.String)(recoveredValue53));
                        java.lang.String recoveredValue55 = ">";
                        com.spire.presentation.packages.sprghha recoveredValue56 = ((com.spire.presentation.packages.sprghha)(recoveredValue54)).spr_u253F__u2523_((java.lang.String)(recoveredValue55));
                        java.lang.String recoveredValue57 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                        com.spire.presentation.packages.sprghha recoveredValue58 = ((com.spire.presentation.packages.sprghha)(recoveredValue56)).spr_u253F__u2523_((java.lang.String)(recoveredValue57));
                        return;
                     } else {
                        java.lang.Object recoveredValue59 = ((java.util.Iterator)(recoveredValue45)).next();
                        com.spire.presentation.packages.sprlqha recoveredValue60 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue59));
                        com.spire.presentation.packages.sprlqha recoveredValue61 = recoveredValue60;
                        int recoveredValue62 = (arg1 + 1);
                        recoveredValue61.spr_u2582__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprghha[])(arg0), (int)(recoveredValue62));
                        java.util.Iterator recoveredValue63 = (java.util.Iterator)(recoveredValue45);
                        recoveredValue46 = recoveredValue63;
                        continue looprecoveredValue47;
                     }
                  }
               }
            }
         } else {
            java.lang.String recoveredValue64 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2019_;
            java.lang.String recoveredValue65 = com.spire.presentation.packages.sprraia.spr_u201D_;
            boolean recoveredValue66 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue64), (java.lang.String)(recoveredValue65));
            if ((recoveredValue66 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprghha recoveredValue67 = arg0[0];
               java.lang.String recoveredValue68 = ">";
               com.spire.presentation.packages.sprghha recoveredValue69 = ((com.spire.presentation.packages.sprghha)(recoveredValue67)).spr_u253F__u2523_((java.lang.String)(recoveredValue68));
               java.lang.String recoveredValue70 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2019_;
               java.lang.String recoveredValue71 = com.spire.presentation.packages.sprlqha.spr_u2534__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue70));
               com.spire.presentation.packages.sprghha recoveredValue72 = ((com.spire.presentation.packages.sprghha)(recoveredValue69)).spr_u253F__u2523_((java.lang.String)(recoveredValue71));
               com.spire.presentation.packages.sprwvn recoveredValue73 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
               if (recoveredValue73 == null) {
                  com.spire.presentation.packages.sprghha recoveredValue74 = arg0[0];
                  java.lang.String recoveredValue75 = "AE";
                  java.lang.String recoveredValue76 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue75));
                  com.spire.presentation.packages.sprghha recoveredValue77 = ((com.spire.presentation.packages.sprghha)(recoveredValue74)).spr_u253F__u2523_((java.lang.String)(recoveredValue76));
                  java.lang.String recoveredValue78 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprghha recoveredValue79 = ((com.spire.presentation.packages.sprghha)(recoveredValue77)).spr_u253F__u2523_((java.lang.String)(recoveredValue78));
                  java.lang.String recoveredValue80 = ">";
                  com.spire.presentation.packages.sprghha recoveredValue81 = ((com.spire.presentation.packages.sprghha)(recoveredValue79)).spr_u253F__u2523_((java.lang.String)(recoveredValue80));
                  java.lang.String recoveredValue82 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                  com.spire.presentation.packages.sprghha recoveredValue83 = ((com.spire.presentation.packages.sprghha)(recoveredValue81)).spr_u253F__u2523_((java.lang.String)(recoveredValue82));
                  return;
               } else {
                  com.spire.presentation.packages.sprghha recoveredValue84 = arg0[0];
                  java.lang.String recoveredValue85 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                  com.spire.presentation.packages.sprghha recoveredValue86 = ((com.spire.presentation.packages.sprghha)(recoveredValue84)).spr_u253F__u2523_((java.lang.String)(recoveredValue85));
                  com.spire.presentation.packages.sprwvn recoveredValue87 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                  java.util.Iterator recoveredValue88 = ((java.lang.Iterable)(recoveredValue87)).iterator();
                  java.util.Iterator recoveredValue89 = recoveredValue88;
                  java.util.Iterator recoveredValue90 = (java.util.Iterator)(recoveredValue89);
                  looprecoveredValue91: while (true) {
                     boolean recoveredValue92 = ((java.util.Iterator)(recoveredValue90)).hasNext();
                     if ((recoveredValue92 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprghha recoveredValue93 = arg0[0];
                        java.lang.String recoveredValue94 = "AE";
                        java.lang.String recoveredValue95 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue94));
                        com.spire.presentation.packages.sprghha recoveredValue96 = ((com.spire.presentation.packages.sprghha)(recoveredValue93)).spr_u253F__u2523_((java.lang.String)(recoveredValue95));
                        java.lang.String recoveredValue97 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprghha recoveredValue98 = ((com.spire.presentation.packages.sprghha)(recoveredValue96)).spr_u253F__u2523_((java.lang.String)(recoveredValue97));
                        java.lang.String recoveredValue99 = ">";
                        com.spire.presentation.packages.sprghha recoveredValue100 = ((com.spire.presentation.packages.sprghha)(recoveredValue98)).spr_u253F__u2523_((java.lang.String)(recoveredValue99));
                        java.lang.String recoveredValue101 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                        com.spire.presentation.packages.sprghha recoveredValue102 = ((com.spire.presentation.packages.sprghha)(recoveredValue100)).spr_u253F__u2523_((java.lang.String)(recoveredValue101));
                        return;
                     } else {
                        java.lang.Object recoveredValue103 = ((java.util.Iterator)(recoveredValue89)).next();
                        com.spire.presentation.packages.sprlqha recoveredValue104 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue103));
                        com.spire.presentation.packages.sprlqha recoveredValue105 = recoveredValue104;
                        int recoveredValue106 = (arg1 + 1);
                        recoveredValue105.spr_u2582__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprghha[])(arg0), (int)(recoveredValue106));
                        java.util.Iterator recoveredValue107 = (java.util.Iterator)(recoveredValue89);
                        recoveredValue90 = recoveredValue107;
                        continue looprecoveredValue91;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue108 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
               if (recoveredValue108 == null) {
                  com.spire.presentation.packages.sprghha recoveredValue109 = arg0[0];
                  java.lang.String recoveredValue110 = "?\u001c";
                  java.lang.String recoveredValue111 = com.spire.presentation.packages.sprixz.spr_u2156__u201C_((java.lang.String)(recoveredValue110));
                  com.spire.presentation.packages.sprghha recoveredValue112 = ((com.spire.presentation.packages.sprghha)(recoveredValue109)).spr_u253F__u2523_((java.lang.String)(recoveredValue111));
                  java.lang.String recoveredValue113 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                  com.spire.presentation.packages.sprghha recoveredValue114 = ((com.spire.presentation.packages.sprghha)(recoveredValue112)).spr_u253F__u2523_((java.lang.String)(recoveredValue113));
                  return;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue115 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                  int recoveredValue116 = ((com.spire.presentation.packages.sprwvn)(recoveredValue115)).size();
                  if (!(recoveredValue116 != 0)) {
                     com.spire.presentation.packages.sprghha recoveredValue117 = arg0[0];
                     java.lang.String recoveredValue118 = "?\u001c";
                     java.lang.String recoveredValue119 = com.spire.presentation.packages.sprixz.spr_u2156__u201C_((java.lang.String)(recoveredValue118));
                     com.spire.presentation.packages.sprghha recoveredValue120 = ((com.spire.presentation.packages.sprghha)(recoveredValue117)).spr_u253F__u2523_((java.lang.String)(recoveredValue119));
                     java.lang.String recoveredValue121 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                     com.spire.presentation.packages.sprghha recoveredValue122 = ((com.spire.presentation.packages.sprghha)(recoveredValue120)).spr_u253F__u2523_((java.lang.String)(recoveredValue121));
                     return;
                  }
                  com.spire.presentation.packages.sprghha recoveredValue123 = arg0[0];
                  java.lang.String recoveredValue124 = ">";
                  com.spire.presentation.packages.sprghha recoveredValue125 = ((com.spire.presentation.packages.sprghha)(recoveredValue123)).spr_u253F__u2523_((java.lang.String)(recoveredValue124));
                  java.lang.String recoveredValue126 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2019_;
                  java.lang.String recoveredValue127 = com.spire.presentation.packages.sprlqha.spr_u2534__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue126));
                  com.spire.presentation.packages.sprghha recoveredValue128 = ((com.spire.presentation.packages.sprghha)(recoveredValue125)).spr_u253F__u2523_((java.lang.String)(recoveredValue127));
                  com.spire.presentation.packages.sprwvn recoveredValue129 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                  if (recoveredValue129 == null) {
                     com.spire.presentation.packages.sprghha recoveredValue130 = arg0[0];
                     java.lang.String recoveredValue131 = "AE";
                     java.lang.String recoveredValue132 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue131));
                     com.spire.presentation.packages.sprghha recoveredValue133 = ((com.spire.presentation.packages.sprghha)(recoveredValue130)).spr_u253F__u2523_((java.lang.String)(recoveredValue132));
                     java.lang.String recoveredValue134 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                     com.spire.presentation.packages.sprghha recoveredValue135 = ((com.spire.presentation.packages.sprghha)(recoveredValue133)).spr_u253F__u2523_((java.lang.String)(recoveredValue134));
                     java.lang.String recoveredValue136 = ">";
                     com.spire.presentation.packages.sprghha recoveredValue137 = ((com.spire.presentation.packages.sprghha)(recoveredValue135)).spr_u253F__u2523_((java.lang.String)(recoveredValue136));
                     java.lang.String recoveredValue138 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                     com.spire.presentation.packages.sprghha recoveredValue139 = ((com.spire.presentation.packages.sprghha)(recoveredValue137)).spr_u253F__u2523_((java.lang.String)(recoveredValue138));
                     return;
                  } else {
                     com.spire.presentation.packages.sprghha recoveredValue140 = arg0[0];
                     java.lang.String recoveredValue141 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                     com.spire.presentation.packages.sprghha recoveredValue142 = ((com.spire.presentation.packages.sprghha)(recoveredValue140)).spr_u253F__u2523_((java.lang.String)(recoveredValue141));
                     com.spire.presentation.packages.sprwvn recoveredValue143 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                     java.util.Iterator recoveredValue144 = ((java.lang.Iterable)(recoveredValue143)).iterator();
                     java.util.Iterator recoveredValue145 = recoveredValue144;
                     java.util.Iterator recoveredValue146 = (java.util.Iterator)(recoveredValue145);
                     looprecoveredValue147: while (true) {
                        boolean recoveredValue148 = ((java.util.Iterator)(recoveredValue146)).hasNext();
                        if ((recoveredValue148 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprghha recoveredValue149 = arg0[0];
                           java.lang.String recoveredValue150 = "AE";
                           java.lang.String recoveredValue151 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue150));
                           com.spire.presentation.packages.sprghha recoveredValue152 = ((com.spire.presentation.packages.sprghha)(recoveredValue149)).spr_u253F__u2523_((java.lang.String)(recoveredValue151));
                           java.lang.String recoveredValue153 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprghha recoveredValue154 = ((com.spire.presentation.packages.sprghha)(recoveredValue152)).spr_u253F__u2523_((java.lang.String)(recoveredValue153));
                           java.lang.String recoveredValue155 = ">";
                           com.spire.presentation.packages.sprghha recoveredValue156 = ((com.spire.presentation.packages.sprghha)(recoveredValue154)).spr_u253F__u2523_((java.lang.String)(recoveredValue155));
                           java.lang.String recoveredValue157 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                           com.spire.presentation.packages.sprghha recoveredValue158 = ((com.spire.presentation.packages.sprghha)(recoveredValue156)).spr_u253F__u2523_((java.lang.String)(recoveredValue157));
                           return;
                        } else {
                           java.lang.Object recoveredValue159 = ((java.util.Iterator)(recoveredValue145)).next();
                           com.spire.presentation.packages.sprlqha recoveredValue160 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue159));
                           com.spire.presentation.packages.sprlqha recoveredValue161 = recoveredValue160;
                           int recoveredValue162 = (arg1 + 1);
                           recoveredValue161.spr_u2582__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprghha[])(arg0), (int)(recoveredValue162));
                           java.util.Iterator recoveredValue163 = (java.util.Iterator)(recoveredValue145);
                           recoveredValue146 = recoveredValue163;
                           continue looprecoveredValue147;
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprghha recoveredValue164 = arg0[0];
         java.lang.String recoveredValue165 = " ";
         com.spire.presentation.packages.sprghha recoveredValue166 = ((com.spire.presentation.packages.sprghha)(recoveredValue164)).spr_u253F__u2523_((java.lang.String)(recoveredValue165));
         int recoveredValue167 = 0;
         int recoveredValue168 = (int)(recoveredValue167);
         int recoveredValue169 = (int)(recoveredValue167);
         looprecoveredValue170: while (true) {
            com.spire.presentation.packages.sprwvn recoveredValue171 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u201C_;
            int recoveredValue172 = ((com.spire.presentation.packages.sprwvn)(recoveredValue171)).size();
            if (recoveredValue169 >= recoveredValue172) {
               java.lang.String recoveredValue173 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2019_;
               if (recoveredValue173 == null) {
                  com.spire.presentation.packages.sprwvn recoveredValue174 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                  if (recoveredValue174 == null) {
                     com.spire.presentation.packages.sprghha recoveredValue175 = arg0[0];
                     java.lang.String recoveredValue176 = "?\u001c";
                     java.lang.String recoveredValue177 = com.spire.presentation.packages.sprixz.spr_u2156__u201C_((java.lang.String)(recoveredValue176));
                     com.spire.presentation.packages.sprghha recoveredValue178 = ((com.spire.presentation.packages.sprghha)(recoveredValue175)).spr_u253F__u2523_((java.lang.String)(recoveredValue177));
                     java.lang.String recoveredValue179 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                     com.spire.presentation.packages.sprghha recoveredValue180 = ((com.spire.presentation.packages.sprghha)(recoveredValue178)).spr_u253F__u2523_((java.lang.String)(recoveredValue179));
                     return;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue181 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                     int recoveredValue182 = ((com.spire.presentation.packages.sprwvn)(recoveredValue181)).size();
                     if (!(recoveredValue182 != 0)) {
                        com.spire.presentation.packages.sprghha recoveredValue183 = arg0[0];
                        java.lang.String recoveredValue184 = "?\u001c";
                        java.lang.String recoveredValue185 = com.spire.presentation.packages.sprixz.spr_u2156__u201C_((java.lang.String)(recoveredValue184));
                        com.spire.presentation.packages.sprghha recoveredValue186 = ((com.spire.presentation.packages.sprghha)(recoveredValue183)).spr_u253F__u2523_((java.lang.String)(recoveredValue185));
                        java.lang.String recoveredValue187 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                        com.spire.presentation.packages.sprghha recoveredValue188 = ((com.spire.presentation.packages.sprghha)(recoveredValue186)).spr_u253F__u2523_((java.lang.String)(recoveredValue187));
                        return;
                     }
                     com.spire.presentation.packages.sprghha recoveredValue189 = arg0[0];
                     java.lang.String recoveredValue190 = ">";
                     com.spire.presentation.packages.sprghha recoveredValue191 = ((com.spire.presentation.packages.sprghha)(recoveredValue189)).spr_u253F__u2523_((java.lang.String)(recoveredValue190));
                     java.lang.String recoveredValue192 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2019_;
                     java.lang.String recoveredValue193 = com.spire.presentation.packages.sprlqha.spr_u2534__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue192));
                     com.spire.presentation.packages.sprghha recoveredValue194 = ((com.spire.presentation.packages.sprghha)(recoveredValue191)).spr_u253F__u2523_((java.lang.String)(recoveredValue193));
                     com.spire.presentation.packages.sprwvn recoveredValue195 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                     if (recoveredValue195 == null) {
                        com.spire.presentation.packages.sprghha recoveredValue196 = arg0[0];
                        java.lang.String recoveredValue197 = "AE";
                        java.lang.String recoveredValue198 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue197));
                        com.spire.presentation.packages.sprghha recoveredValue199 = ((com.spire.presentation.packages.sprghha)(recoveredValue196)).spr_u253F__u2523_((java.lang.String)(recoveredValue198));
                        java.lang.String recoveredValue200 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprghha recoveredValue201 = ((com.spire.presentation.packages.sprghha)(recoveredValue199)).spr_u253F__u2523_((java.lang.String)(recoveredValue200));
                        java.lang.String recoveredValue202 = ">";
                        com.spire.presentation.packages.sprghha recoveredValue203 = ((com.spire.presentation.packages.sprghha)(recoveredValue201)).spr_u253F__u2523_((java.lang.String)(recoveredValue202));
                        java.lang.String recoveredValue204 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                        com.spire.presentation.packages.sprghha recoveredValue205 = ((com.spire.presentation.packages.sprghha)(recoveredValue203)).spr_u253F__u2523_((java.lang.String)(recoveredValue204));
                        return;
                     } else {
                        com.spire.presentation.packages.sprghha recoveredValue206 = arg0[0];
                        java.lang.String recoveredValue207 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                        com.spire.presentation.packages.sprghha recoveredValue208 = ((com.spire.presentation.packages.sprghha)(recoveredValue206)).spr_u253F__u2523_((java.lang.String)(recoveredValue207));
                        com.spire.presentation.packages.sprwvn recoveredValue209 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                        java.util.Iterator recoveredValue210 = ((java.lang.Iterable)(recoveredValue209)).iterator();
                        java.util.Iterator recoveredValue211 = recoveredValue210;
                        java.util.Iterator recoveredValue212 = (java.util.Iterator)(recoveredValue211);
                        looprecoveredValue213: while (true) {
                           boolean recoveredValue214 = ((java.util.Iterator)(recoveredValue212)).hasNext();
                           if ((recoveredValue214 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprghha recoveredValue215 = arg0[0];
                              java.lang.String recoveredValue216 = "AE";
                              java.lang.String recoveredValue217 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue216));
                              com.spire.presentation.packages.sprghha recoveredValue218 = ((com.spire.presentation.packages.sprghha)(recoveredValue215)).spr_u253F__u2523_((java.lang.String)(recoveredValue217));
                              java.lang.String recoveredValue219 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                              com.spire.presentation.packages.sprghha recoveredValue220 = ((com.spire.presentation.packages.sprghha)(recoveredValue218)).spr_u253F__u2523_((java.lang.String)(recoveredValue219));
                              java.lang.String recoveredValue221 = ">";
                              com.spire.presentation.packages.sprghha recoveredValue222 = ((com.spire.presentation.packages.sprghha)(recoveredValue220)).spr_u253F__u2523_((java.lang.String)(recoveredValue221));
                              java.lang.String recoveredValue223 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                              com.spire.presentation.packages.sprghha recoveredValue224 = ((com.spire.presentation.packages.sprghha)(recoveredValue222)).spr_u253F__u2523_((java.lang.String)(recoveredValue223));
                              return;
                           } else {
                              java.lang.Object recoveredValue225 = ((java.util.Iterator)(recoveredValue211)).next();
                              com.spire.presentation.packages.sprlqha recoveredValue226 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue225));
                              com.spire.presentation.packages.sprlqha recoveredValue227 = recoveredValue226;
                              int recoveredValue228 = (arg1 + 1);
                              recoveredValue227.spr_u2582__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprghha[])(arg0), (int)(recoveredValue228));
                              java.util.Iterator recoveredValue229 = (java.util.Iterator)(recoveredValue211);
                              recoveredValue212 = recoveredValue229;
                              continue looprecoveredValue213;
                           }
                        }
                     }
                  }
               } else {
                  java.lang.String recoveredValue230 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2019_;
                  java.lang.String recoveredValue231 = com.spire.presentation.packages.sprraia.spr_u201D_;
                  boolean recoveredValue232 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue230), (java.lang.String)(recoveredValue231));
                  if ((recoveredValue232 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprghha recoveredValue233 = arg0[0];
                     java.lang.String recoveredValue234 = ">";
                     com.spire.presentation.packages.sprghha recoveredValue235 = ((com.spire.presentation.packages.sprghha)(recoveredValue233)).spr_u253F__u2523_((java.lang.String)(recoveredValue234));
                     java.lang.String recoveredValue236 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2019_;
                     java.lang.String recoveredValue237 = com.spire.presentation.packages.sprlqha.spr_u2534__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue236));
                     com.spire.presentation.packages.sprghha recoveredValue238 = ((com.spire.presentation.packages.sprghha)(recoveredValue235)).spr_u253F__u2523_((java.lang.String)(recoveredValue237));
                     com.spire.presentation.packages.sprwvn recoveredValue239 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                     if (recoveredValue239 == null) {
                        com.spire.presentation.packages.sprghha recoveredValue240 = arg0[0];
                        java.lang.String recoveredValue241 = "AE";
                        java.lang.String recoveredValue242 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue241));
                        com.spire.presentation.packages.sprghha recoveredValue243 = ((com.spire.presentation.packages.sprghha)(recoveredValue240)).spr_u253F__u2523_((java.lang.String)(recoveredValue242));
                        java.lang.String recoveredValue244 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                        com.spire.presentation.packages.sprghha recoveredValue245 = ((com.spire.presentation.packages.sprghha)(recoveredValue243)).spr_u253F__u2523_((java.lang.String)(recoveredValue244));
                        java.lang.String recoveredValue246 = ">";
                        com.spire.presentation.packages.sprghha recoveredValue247 = ((com.spire.presentation.packages.sprghha)(recoveredValue245)).spr_u253F__u2523_((java.lang.String)(recoveredValue246));
                        java.lang.String recoveredValue248 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                        com.spire.presentation.packages.sprghha recoveredValue249 = ((com.spire.presentation.packages.sprghha)(recoveredValue247)).spr_u253F__u2523_((java.lang.String)(recoveredValue248));
                        return;
                     } else {
                        com.spire.presentation.packages.sprghha recoveredValue250 = arg0[0];
                        java.lang.String recoveredValue251 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                        com.spire.presentation.packages.sprghha recoveredValue252 = ((com.spire.presentation.packages.sprghha)(recoveredValue250)).spr_u253F__u2523_((java.lang.String)(recoveredValue251));
                        com.spire.presentation.packages.sprwvn recoveredValue253 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                        java.util.Iterator recoveredValue254 = ((java.lang.Iterable)(recoveredValue253)).iterator();
                        java.util.Iterator recoveredValue255 = recoveredValue254;
                        java.util.Iterator recoveredValue256 = (java.util.Iterator)(recoveredValue255);
                        looprecoveredValue257: while (true) {
                           boolean recoveredValue258 = ((java.util.Iterator)(recoveredValue256)).hasNext();
                           if ((recoveredValue258 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprghha recoveredValue259 = arg0[0];
                              java.lang.String recoveredValue260 = "AE";
                              java.lang.String recoveredValue261 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue260));
                              com.spire.presentation.packages.sprghha recoveredValue262 = ((com.spire.presentation.packages.sprghha)(recoveredValue259)).spr_u253F__u2523_((java.lang.String)(recoveredValue261));
                              java.lang.String recoveredValue263 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                              com.spire.presentation.packages.sprghha recoveredValue264 = ((com.spire.presentation.packages.sprghha)(recoveredValue262)).spr_u253F__u2523_((java.lang.String)(recoveredValue263));
                              java.lang.String recoveredValue265 = ">";
                              com.spire.presentation.packages.sprghha recoveredValue266 = ((com.spire.presentation.packages.sprghha)(recoveredValue264)).spr_u253F__u2523_((java.lang.String)(recoveredValue265));
                              java.lang.String recoveredValue267 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                              com.spire.presentation.packages.sprghha recoveredValue268 = ((com.spire.presentation.packages.sprghha)(recoveredValue266)).spr_u253F__u2523_((java.lang.String)(recoveredValue267));
                              return;
                           } else {
                              java.lang.Object recoveredValue269 = ((java.util.Iterator)(recoveredValue255)).next();
                              com.spire.presentation.packages.sprlqha recoveredValue270 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue269));
                              com.spire.presentation.packages.sprlqha recoveredValue271 = recoveredValue270;
                              int recoveredValue272 = (arg1 + 1);
                              recoveredValue271.spr_u2582__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprghha[])(arg0), (int)(recoveredValue272));
                              java.util.Iterator recoveredValue273 = (java.util.Iterator)(recoveredValue255);
                              recoveredValue256 = recoveredValue273;
                              continue looprecoveredValue257;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue274 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                     if (recoveredValue274 == null) {
                        com.spire.presentation.packages.sprghha recoveredValue275 = arg0[0];
                        java.lang.String recoveredValue276 = "?\u001c";
                        java.lang.String recoveredValue277 = com.spire.presentation.packages.sprixz.spr_u2156__u201C_((java.lang.String)(recoveredValue276));
                        com.spire.presentation.packages.sprghha recoveredValue278 = ((com.spire.presentation.packages.sprghha)(recoveredValue275)).spr_u253F__u2523_((java.lang.String)(recoveredValue277));
                        java.lang.String recoveredValue279 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                        com.spire.presentation.packages.sprghha recoveredValue280 = ((com.spire.presentation.packages.sprghha)(recoveredValue278)).spr_u253F__u2523_((java.lang.String)(recoveredValue279));
                        return;
                     } else {
                        com.spire.presentation.packages.sprwvn recoveredValue281 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                        int recoveredValue282 = ((com.spire.presentation.packages.sprwvn)(recoveredValue281)).size();
                        if (!(recoveredValue282 != 0)) {
                           com.spire.presentation.packages.sprghha recoveredValue283 = arg0[0];
                           java.lang.String recoveredValue284 = "?\u001c";
                           java.lang.String recoveredValue285 = com.spire.presentation.packages.sprixz.spr_u2156__u201C_((java.lang.String)(recoveredValue284));
                           com.spire.presentation.packages.sprghha recoveredValue286 = ((com.spire.presentation.packages.sprghha)(recoveredValue283)).spr_u253F__u2523_((java.lang.String)(recoveredValue285));
                           java.lang.String recoveredValue287 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                           com.spire.presentation.packages.sprghha recoveredValue288 = ((com.spire.presentation.packages.sprghha)(recoveredValue286)).spr_u253F__u2523_((java.lang.String)(recoveredValue287));
                           return;
                        }
                        com.spire.presentation.packages.sprghha recoveredValue289 = arg0[0];
                        java.lang.String recoveredValue290 = ">";
                        com.spire.presentation.packages.sprghha recoveredValue291 = ((com.spire.presentation.packages.sprghha)(recoveredValue289)).spr_u253F__u2523_((java.lang.String)(recoveredValue290));
                        java.lang.String recoveredValue292 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2019_;
                        java.lang.String recoveredValue293 = com.spire.presentation.packages.sprlqha.spr_u2534__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue292));
                        com.spire.presentation.packages.sprghha recoveredValue294 = ((com.spire.presentation.packages.sprghha)(recoveredValue291)).spr_u253F__u2523_((java.lang.String)(recoveredValue293));
                        com.spire.presentation.packages.sprwvn recoveredValue295 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                        if (recoveredValue295 == null) {
                           com.spire.presentation.packages.sprghha recoveredValue296 = arg0[0];
                           java.lang.String recoveredValue297 = "AE";
                           java.lang.String recoveredValue298 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue297));
                           com.spire.presentation.packages.sprghha recoveredValue299 = ((com.spire.presentation.packages.sprghha)(recoveredValue296)).spr_u253F__u2523_((java.lang.String)(recoveredValue298));
                           java.lang.String recoveredValue300 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprghha recoveredValue301 = ((com.spire.presentation.packages.sprghha)(recoveredValue299)).spr_u253F__u2523_((java.lang.String)(recoveredValue300));
                           java.lang.String recoveredValue302 = ">";
                           com.spire.presentation.packages.sprghha recoveredValue303 = ((com.spire.presentation.packages.sprghha)(recoveredValue301)).spr_u253F__u2523_((java.lang.String)(recoveredValue302));
                           java.lang.String recoveredValue304 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                           com.spire.presentation.packages.sprghha recoveredValue305 = ((com.spire.presentation.packages.sprghha)(recoveredValue303)).spr_u253F__u2523_((java.lang.String)(recoveredValue304));
                           return;
                        } else {
                           com.spire.presentation.packages.sprghha recoveredValue306 = arg0[0];
                           java.lang.String recoveredValue307 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                           com.spire.presentation.packages.sprghha recoveredValue308 = ((com.spire.presentation.packages.sprghha)(recoveredValue306)).spr_u253F__u2523_((java.lang.String)(recoveredValue307));
                           com.spire.presentation.packages.sprwvn recoveredValue309 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2031_;
                           java.util.Iterator recoveredValue310 = ((java.lang.Iterable)(recoveredValue309)).iterator();
                           java.util.Iterator recoveredValue311 = recoveredValue310;
                           java.util.Iterator recoveredValue312 = (java.util.Iterator)(recoveredValue311);
                           looprecoveredValue313: while (true) {
                              boolean recoveredValue314 = ((java.util.Iterator)(recoveredValue312)).hasNext();
                              if ((recoveredValue314 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.sprghha recoveredValue315 = arg0[0];
                                 java.lang.String recoveredValue316 = "AE";
                                 java.lang.String recoveredValue317 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue316));
                                 com.spire.presentation.packages.sprghha recoveredValue318 = ((com.spire.presentation.packages.sprghha)(recoveredValue315)).spr_u253F__u2523_((java.lang.String)(recoveredValue317));
                                 java.lang.String recoveredValue319 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u2018_;
                                 com.spire.presentation.packages.sprghha recoveredValue320 = ((com.spire.presentation.packages.sprghha)(recoveredValue318)).spr_u253F__u2523_((java.lang.String)(recoveredValue319));
                                 java.lang.String recoveredValue321 = ">";
                                 com.spire.presentation.packages.sprghha recoveredValue322 = ((com.spire.presentation.packages.sprghha)(recoveredValue320)).spr_u253F__u2523_((java.lang.String)(recoveredValue321));
                                 java.lang.String recoveredValue323 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                                 com.spire.presentation.packages.sprghha recoveredValue324 = ((com.spire.presentation.packages.sprghha)(recoveredValue322)).spr_u253F__u2523_((java.lang.String)(recoveredValue323));
                                 return;
                              } else {
                                 java.lang.Object recoveredValue325 = ((java.util.Iterator)(recoveredValue311)).next();
                                 com.spire.presentation.packages.sprlqha recoveredValue326 = (com.spire.presentation.packages.sprlqha)((java.lang.Object)(recoveredValue325));
                                 com.spire.presentation.packages.sprlqha recoveredValue327 = recoveredValue326;
                                 int recoveredValue328 = (arg1 + 1);
                                 recoveredValue327.spr_u2582__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprghha[])(arg0), (int)(recoveredValue328));
                                 java.util.Iterator recoveredValue329 = (java.util.Iterator)(recoveredValue311);
                                 recoveredValue312 = recoveredValue329;
                                 continue looprecoveredValue313;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprwvn recoveredValue330 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u201C_;
               java.lang.Object recoveredValue331 = ((com.spire.presentation.packages.sprwvn)(recoveredValue330)).spr_u232C__u00A9_((int)(recoveredValue168));
               com.spire.presentation.packages.sprvuha recoveredValue332 = (com.spire.presentation.packages.sprvuha)((java.lang.Object)(recoveredValue331));
               com.spire.presentation.packages.sprvuha recoveredValue333 = recoveredValue332;
               com.spire.presentation.packages.sprghha recoveredValue334 = arg0[0];
               java.lang.String recoveredValue335 = ((com.spire.presentation.packages.sprvuha)(recoveredValue333)).spr_u232D__uFEFF__u2014_();
               com.spire.presentation.packages.sprghha recoveredValue336 = ((com.spire.presentation.packages.sprghha)(recoveredValue334)).spr_u253F__u2523_((java.lang.String)(recoveredValue335));
               java.lang.String recoveredValue337 = "-\u0000";
               java.lang.String recoveredValue338 = com.spire.presentation.packages.sprixz.spr_u2156__u201C_((java.lang.String)(recoveredValue337));
               com.spire.presentation.packages.sprghha recoveredValue339 = ((com.spire.presentation.packages.sprghha)(recoveredValue336)).spr_u253F__u2523_((java.lang.String)(recoveredValue338));
               java.lang.String recoveredValue340 = ((com.spire.presentation.packages.sprvuha)(recoveredValue333)).spr_u2540_();
               java.lang.String recoveredValue341 = com.spire.presentation.packages.sprlqha.spr_u2534__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue340));
               com.spire.presentation.packages.sprghha recoveredValue342 = ((com.spire.presentation.packages.sprghha)(recoveredValue339)).spr_u253F__u2523_((java.lang.String)(recoveredValue341));
               java.lang.String recoveredValue343 = "H";
               java.lang.String recoveredValue344 = com.spire.presentation.packages.sprjjaa.spr_u2156__u201C_((java.lang.String)(recoveredValue343));
               com.spire.presentation.packages.sprghha recoveredValue345 = ((com.spire.presentation.packages.sprghha)(recoveredValue342)).spr_u253F__u2523_((java.lang.String)(recoveredValue344));
               com.spire.presentation.packages.sprwvn recoveredValue346 = ((com.spire.presentation.packages.sprlqha)(this)).spr_u201C_;
               int recoveredValue347 = ((com.spire.presentation.packages.sprwvn)(recoveredValue346)).size();
               int recoveredValue348 = (recoveredValue347 - 1);
               if (recoveredValue168 == recoveredValue348) {
                  int recoveredValue349 = recoveredValue168 + (1);
                  int recoveredValue350 = (int)(recoveredValue349);
                  int recoveredValue351 = (int)(recoveredValue349);
                  recoveredValue168 = recoveredValue350;
                  recoveredValue169 = recoveredValue351;
                  continue looprecoveredValue170;
               } else {
                  com.spire.presentation.packages.sprghha recoveredValue352 = arg0[0];
                  java.lang.String recoveredValue353 = com.spire.presentation.packages.sprbcja.spr_u2026_;
                  com.spire.presentation.packages.sprghha recoveredValue354 = ((com.spire.presentation.packages.sprghha)(recoveredValue352)).spr_u253F__u2523_((java.lang.String)(recoveredValue353));
                  int recoveredValue355 = recoveredValue168 + (1);
                  int recoveredValue356 = (int)(recoveredValue355);
                  int recoveredValue357 = (int)(recoveredValue355);
                  recoveredValue168 = recoveredValue356;
                  recoveredValue169 = recoveredValue357;
                  continue looprecoveredValue170;
               }
            }
         }
      }
   }
}
