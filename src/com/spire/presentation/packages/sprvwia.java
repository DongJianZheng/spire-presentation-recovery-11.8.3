package com.spire.presentation.packages;

import java.util.Iterator;

public class sprvwia {
   public static final char[] spr_u2018_;
   public static char[] spr_u2020_;
   private String spr_u2026_;
   private sprzmja spr_u203C_ = new sprzmja();
   public static char[] spr_u201D_;
   public static sprszca spr_u2031_;

   public void spr_u2020__u2328__uFEFF__u2014_/* $VF was: spr†⌨﻿— */(String s) {
      this.spr_u203C_.spr_u2540__u222E__uFEFF__u2014_/* $VF was: spr╀∮﻿— */(sprugk.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u00051\u0004 \u000b6\u0013"), s);
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u203C_.spr_u2540__u222E__uFEFF__u2014_/* $VF was: spr╀∮﻿— */("name", s);
   }

   public String spr_u257F__u201D_/* $VF was: spr╿” */() {
      return this.spr_u2026_;
   }

   public void spr_u2505__u2328__uFEFF__u2014_/* $VF was: spr┅⌨﻿— */(String s) {
      this.spr_u203C_.spr_u2540__u222E__uFEFF__u2014_/* $VF was: spr╀∮﻿— */("charset", s);
   }

   public String spr_u2586__u233A_/* $VF was: spr▆⌺ */() {
      return this.spr_u203C_.spr_u2243__u253B_/* $VF was: spr≃┻ */(sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("q\u0017f\u0016w\u0019a\u0001"));
   }

   public String spr_u258F__u2513_/* $VF was: spr▏┓ */() {
      return this.spr_u203C_.spr_u2243__u253B_/* $VF was: spr≃┻ */("charset");
   }

   public static String spr_u2328__u2328__uFEFF__u2014_/* $VF was: spr⌨⌨﻿— */(String s) {
      if (sprraia.spr_u2521__u222B__uFEFF__u2014_/* $VF was: spr┡∫﻿— */(
            s = sprraia.spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(s, sprugk.spr_u2156__u201C_/* $VF was: spr⅖“ */("H"), sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("OZ")), spr_u2018_
         )
         >= 0) {
         Object[] aobject = new Object[3];
         boolean flag = true;
         aobject[0] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */('"');
         aobject[1] = s;
         aobject[2] = spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */('"');
         return sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject);
      } else {
         return s;
      }
   }

   public static sprszca spr_u2531__u215B_/* $VF was: spr┱⅛ */() {
      if (spr_u2031_ == null) {
         spr_u2031_ = new sprkfha(false);
      }

      return spr_u2031_;
   }

   public static String spr_u25A6__u2247__uFEFF__u2014_/* $VF was: spr▦≇﻿— */(byte[] abyte) {
      sprghha sprghha = new sprghha();
      byte[] abyte1 = abyte;
      int i = abyte.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         byte b0;
         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0 = abyte1[j], 6) >= 33
            && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) <= 126
            && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) != 63
            && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) != 61
            && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) != 95) {
            sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(b0, 6));
         } else {
            sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */('=');
            sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(spr_u201D_[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) >> 4 & 15]);
            sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(spr_u201D_[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) & 15]);
         }
      }

      return sprghha.toString();
   }

   public sprvwia() {
      this.spr_u2026_ = "application/octet-stream";
   }

   @Override
   public int hashCode() {
      return this.toString().hashCode();
   }

   public static int spr_u322C__u20DD__u2247__uFEFF__u2014_/* $VF was: spr㈬⃝≇﻿— */(sprszca sprszca) {
      if (sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().equals(sprszca)) {
         return 2;
      } else {
         return sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */().spr_u2533__u2506_/* $VF was: spr┳┆ */() != sprszca.spr_u2533__u2506_/* $VF was: spr┳┆ */()
               && sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2533__u2506_/* $VF was: spr┳┆ */() != sprszca.spr_u2533__u2506_/* $VF was: spr┳┆ */()
               && sprszca.spr_u2031__u215C_/* $VF was: spr‱⅜ */().spr_u2533__u2506_/* $VF was: spr┳┆ */() != sprszca.spr_u2533__u2506_/* $VF was: spr┳┆ */()
            ? 0
            : 1;
      }
   }

   @Override
   public java.lang.String toString() {
      com.spire.presentation.packages.sprghha recoveredValue1 = new com.spire.presentation.packages.sprghha();
      com.spire.presentation.packages.sprghha recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u258F__u2513_();
      if (recoveredValue3 == null) {
         com.spire.presentation.packages.sprszca recoveredValue4 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
         com.spire.presentation.packages.sprszca recoveredValue5 = recoveredValue4;
         java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u257F__u201D_();
         com.spire.presentation.packages.sprghha recoveredValue7 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue6));
         com.spire.presentation.packages.sprzmja recoveredValue8 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u25D1_();
         if (recoveredValue8 == null) {
            java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).toString();
            return (java.lang.String)(recoveredValue9);
         } else {
            com.spire.presentation.packages.sprzmja recoveredValue10 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u25D1_();
            int recoveredValue11 = ((com.spire.presentation.packages.sprzmja)(recoveredValue10)).spr_u2593__u00AC_();
            if (recoveredValue11 <= 0) {
               java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).toString();
               return (java.lang.String)(recoveredValue12);
            } else {
               com.spire.presentation.packages.sprzmja recoveredValue13 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u203C_;
               java.util.Iterator recoveredValue14 = ((java.lang.Iterable)(recoveredValue13)).iterator();
               java.util.Iterator recoveredValue15 = recoveredValue14;
               looprecoveredValue16: while (true) {
                  boolean recoveredValue17 = ((java.util.Iterator)(recoveredValue15)).hasNext();
                  if ((recoveredValue17 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue18 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).toString();
                     return (java.lang.String)(recoveredValue18);
                  } else {
                     java.lang.Object recoveredValue19 = ((java.util.Iterator)(recoveredValue15)).next();
                     com.spire.presentation.packages.sprnyja recoveredValue20 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue19));
                     com.spire.presentation.packages.sprnyja recoveredValue21 = recoveredValue20;
                     java.lang.Object recoveredValue22 = ((com.spire.presentation.packages.sprnyja)(recoveredValue20)).getValue();
                     if (recoveredValue22 == null) {
                        continue looprecoveredValue16;
                     } else {
                        java.lang.Object recoveredValue23 = ((com.spire.presentation.packages.sprnyja)(recoveredValue21)).getValue();
                        java.lang.String recoveredValue24 = ((java.lang.Object)(recoveredValue23)).toString();
                        int recoveredValue25 = ((java.lang.String)(recoveredValue24)).length();
                        if (recoveredValue25 <= 0) {
                           continue looprecoveredValue16;
                        } else {
                           java.lang.String recoveredValue26 = "\u007fJ";
                           java.lang.String recoveredValue27 = com.spire.presentation.packages.sprugk.spr_u2156__u201C_((java.lang.String)(recoveredValue26));
                           com.spire.presentation.packages.sprghha recoveredValue28 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue27));
                           java.lang.Object recoveredValue29 = ((com.spire.presentation.packages.sprnyja)(recoveredValue21)).getKey();
                           com.spire.presentation.packages.sprghha recoveredValue30 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u2526__u21C7__uFEFF__u2014_((java.lang.Object)(recoveredValue29));
                           java.lang.String recoveredValue31 = "=";
                           com.spire.presentation.packages.sprghha recoveredValue32 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue31));
                           java.lang.Object recoveredValue33 = ((com.spire.presentation.packages.sprnyja)(recoveredValue21)).getValue();
                           java.lang.Class recoveredValue34 = java.lang.String.class;
                           java.lang.Object recoveredValue35 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue33), (java.lang.Class)(recoveredValue34));
                           java.lang.String recoveredValue36 = (java.lang.String)((java.lang.Object)(recoveredValue35));
                           java.lang.String recoveredValue37 = com.spire.presentation.packages.sprvwia.spr_u2540__u2247__uFEFF__u2014_((java.lang.String)(recoveredValue36), (com.spire.presentation.packages.sprszca)(recoveredValue5));
                           java.lang.String recoveredValue38 = com.spire.presentation.packages.sprvwia.spr_u2328__u2328__uFEFF__u2014_((java.lang.String)(recoveredValue37));
                           com.spire.presentation.packages.sprghha recoveredValue39 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue38));
                           continue looprecoveredValue16;
                        }
                     }
                  }
               }
            }
         }
      } else {
         java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u258F__u2513_();
         com.spire.presentation.packages.sprszca recoveredValue41 = com.spire.presentation.packages.sprszca.spr_u3181__u252E_((java.lang.String)(recoveredValue40));
         com.spire.presentation.packages.sprszca recoveredValue42 = recoveredValue41;
         java.lang.String recoveredValue43 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u257F__u201D_();
         com.spire.presentation.packages.sprghha recoveredValue44 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue43));
         com.spire.presentation.packages.sprzmja recoveredValue45 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u25D1_();
         if (recoveredValue45 == null) {
            java.lang.String recoveredValue46 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).toString();
            return (java.lang.String)(recoveredValue46);
         } else {
            com.spire.presentation.packages.sprzmja recoveredValue47 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u25D1_();
            int recoveredValue48 = ((com.spire.presentation.packages.sprzmja)(recoveredValue47)).spr_u2593__u00AC_();
            if (recoveredValue48 <= 0) {
               java.lang.String recoveredValue49 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).toString();
               return (java.lang.String)(recoveredValue49);
            } else {
               com.spire.presentation.packages.sprzmja recoveredValue50 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u203C_;
               java.util.Iterator recoveredValue51 = ((java.lang.Iterable)(recoveredValue50)).iterator();
               java.util.Iterator recoveredValue52 = recoveredValue51;
               looprecoveredValue53: while (true) {
                  boolean recoveredValue54 = ((java.util.Iterator)(recoveredValue52)).hasNext();
                  if ((recoveredValue54 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue55 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).toString();
                     return (java.lang.String)(recoveredValue55);
                  } else {
                     java.lang.Object recoveredValue56 = ((java.util.Iterator)(recoveredValue52)).next();
                     com.spire.presentation.packages.sprnyja recoveredValue57 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue56));
                     com.spire.presentation.packages.sprnyja recoveredValue58 = recoveredValue57;
                     java.lang.Object recoveredValue59 = ((com.spire.presentation.packages.sprnyja)(recoveredValue57)).getValue();
                     if (recoveredValue59 == null) {
                        continue looprecoveredValue53;
                     } else {
                        java.lang.Object recoveredValue60 = ((com.spire.presentation.packages.sprnyja)(recoveredValue58)).getValue();
                        java.lang.String recoveredValue61 = ((java.lang.Object)(recoveredValue60)).toString();
                        int recoveredValue62 = ((java.lang.String)(recoveredValue61)).length();
                        if (recoveredValue62 <= 0) {
                           continue looprecoveredValue53;
                        } else {
                           java.lang.String recoveredValue63 = "\u007fJ";
                           java.lang.String recoveredValue64 = com.spire.presentation.packages.sprugk.spr_u2156__u201C_((java.lang.String)(recoveredValue63));
                           com.spire.presentation.packages.sprghha recoveredValue65 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue64));
                           java.lang.Object recoveredValue66 = ((com.spire.presentation.packages.sprnyja)(recoveredValue58)).getKey();
                           com.spire.presentation.packages.sprghha recoveredValue67 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u2526__u21C7__uFEFF__u2014_((java.lang.Object)(recoveredValue66));
                           java.lang.String recoveredValue68 = "=";
                           com.spire.presentation.packages.sprghha recoveredValue69 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue68));
                           java.lang.Object recoveredValue70 = ((com.spire.presentation.packages.sprnyja)(recoveredValue58)).getValue();
                           java.lang.Class recoveredValue71 = java.lang.String.class;
                           java.lang.Object recoveredValue72 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue70), (java.lang.Class)(recoveredValue71));
                           java.lang.String recoveredValue73 = (java.lang.String)((java.lang.Object)(recoveredValue72));
                           java.lang.String recoveredValue74 = com.spire.presentation.packages.sprvwia.spr_u2540__u2247__uFEFF__u2014_((java.lang.String)(recoveredValue73), (com.spire.presentation.packages.sprszca)(recoveredValue42));
                           java.lang.String recoveredValue75 = com.spire.presentation.packages.sprvwia.spr_u2328__u2328__uFEFF__u2014_((java.lang.String)(recoveredValue74));
                           com.spire.presentation.packages.sprghha recoveredValue76 = ((com.spire.presentation.packages.sprghha)(recoveredValue2)).spr_u253F__u2523_((java.lang.String)(recoveredValue75));
                           continue looprecoveredValue53;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_.spr_u2243__u253B_/* $VF was: spr≃┻ */("name");
   }

   public static String spr_u2540__u2247__uFEFF__u2014_/* $VF was: spr╀≇﻿— */(String s, sprszca sprszca) {
      if (s != null && !sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().equals(sprszca)) {
         int i;
         for (int j = i = 0; j < s.length(); j = ++i) {
            if (s.charAt(i) >= 128) {
               String s1 = spr_u25A6__u2247__uFEFF__u2014_/* $VF was: spr▦≇﻿— */(sprszca.spr_u2557__u2513_/* $VF was: spr╗┓ */(s));
               String[] astring = new String[5];
               boolean flag = true;
               astring[0] = sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */(".G");
               astring[1] = sprszca.spr_u2525__u215C_/* $VF was: spr┥⅜ */();
               astring[2] = sprugk.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0015U");
               astring[3] = s1;
               astring[4] = sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */(",E");
               return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
            }
         }

         return s;
      } else {
         return s;
      }
   }

   public sprvwia(String s) {
      if (s == null) {
         throw new sprkyja("contentType");
      }

      if (s.length() == 0) {
         throw new sprquha("contentType");
      }

      String[] astring = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(s, ';');
      int j = 1;
      this.spr_u25CD__u2247__uFEFF__u2014_/* $VF was: spr◍≇﻿— */(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(astring[0]));

      for (int i = 1; j < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(astring).spr_u2031__u2013_/* $VF was: spr‱– */(); j = i) {
         this.spr_u251E__u2512_/* $VF was: spr┞┒ */(sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(astring[i++]));
      }
   }

   @Override
   public boolean equals(Object object) {
      return this.spr_u2524__u2247__uFEFF__u2014_/* $VF was: spr┤≇﻿— */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprvwia.class));
   }

   public static sprszca spr_u252F__u2328__uFEFF__u2014_/* $VF was: spr┯⌨﻿— */(String s) {
      int i;
      for (int j = i = 0; j < s.length(); j = ++i) {
         if (s.charAt(i) >= 128) {
            return spr_u2531__u215B_/* $VF was: spr┱⅛ */();
         }
      }

      return null;
   }

   static {
      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = '=';
      spr_u2020_ = achar;
      achar = new char[16];
      flag = true;
      achar[0] = '(';
      achar[1] = ')';
      achar[2] = '<';
      achar[3] = '>';
      achar[4] = '@';
      achar[5] = ',';
      achar[6] = ';';
      achar[7] = ':';
      achar[8] = '<';
      achar[9] = '>';
      achar[10] = '/';
      achar[11] = '[';
      achar[12] = ']';
      achar[13] = '?';
      achar[14] = '.';
      achar[15] = '=';
      spr_u2018_ = achar;
      achar = new char[16];
      flag = true;
      achar[0] = '0';
      achar[1] = '1';
      achar[2] = '2';
      achar[3] = '3';
      achar[4] = '4';
      achar[5] = '5';
      achar[6] = '6';
      achar[7] = '7';
      achar[8] = '8';
      achar[9] = '9';
      achar[10] = 'A';
      achar[11] = 'B';
      achar[12] = 'C';
      achar[13] = 'D';
      achar[14] = 'E';
      achar[15] = 'F';
      spr_u201D_ = achar;
   }

   public sprzmja spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u203C_;
   }

   public void spr_u25CD__u2247__uFEFF__u2014_/* $VF was: spr◍≇﻿— */(String s) {
      if (s == null) {
         throw new sprkyja();
      }

      if (s.length() < 1) {
         throw new sprquha();
      }

      if (sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, '/') < 1) {
         throw new sprrpha();
      }

      if (sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, ';') != -1) {
         throw new sprrpha();
      }

      this.spr_u2026_ = s;
   }

   private boolean spr_u2524__u2247__uFEFF__u2014_(com.spire.presentation.packages.sprvwia arg0) {
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprvwia)(this)).toString();
         java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprvwia)(arg0)).toString();
         boolean recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue0), (java.lang.String)(recoveredValue1));
         if ((recoveredValue2 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private void spr_u251E__u2512_(java.lang.String arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(arg0));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return;
      }
      char[] recoveredValue1 = com.spire.presentation.packages.sprvwia.spr_u2020_;
      java.lang.String[] recoveredValue2 = com.spire.presentation.packages.sprraia.spr_u25A9__u21C6__uFEFF__u2014_((java.lang.String)(arg0), (char[])(recoveredValue1), (int)(2));
      java.lang.String[] recoveredValue3 = recoveredValue2;
      java.lang.String recoveredValue4 = recoveredValue2[0];
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue4));
      java.lang.String recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprvvja recoveredValue7 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue2));
      int recoveredValue8 = ((com.spire.presentation.packages.sprvvja)(recoveredValue7)).spr_u2031__u2013_();
      if (recoveredValue8 <= 1) {
         java.lang.String recoveredValue9 = "";
         java.lang.String recoveredValue10 = recoveredValue9;
         int recoveredValue11 = ((java.lang.String)(recoveredValue10)).length();
         int recoveredValue12 = recoveredValue11;
         if (recoveredValue11 < 2) {
            com.spire.presentation.packages.sprzmja recoveredValue13 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprzmja)(recoveredValue13)).spr_u2540__u222E__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue10));
            return;
         } else {
            char recoveredValue14 = ((java.lang.String)(recoveredValue10)).charAt((int)(0));
            if (recoveredValue14 != 34) {
               com.spire.presentation.packages.sprzmja recoveredValue15 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprzmja)(recoveredValue15)).spr_u2540__u222E__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue10));
               return;
            } else {
               int recoveredValue16 = (recoveredValue12 - 1);
               char recoveredValue17 = ((java.lang.String)(recoveredValue10)).charAt((int)(recoveredValue16));
               if (recoveredValue17 != 34) {
                  com.spire.presentation.packages.sprzmja recoveredValue18 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprzmja)(recoveredValue18)).spr_u2540__u222E__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue10));
                  return;
               } else {
                  int recoveredValue19 = (recoveredValue12 - 2);
                  java.lang.String recoveredValue20 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue10), (int)(1), (int)(recoveredValue19));
                  java.lang.String recoveredValue21 = recoveredValue20;
                  com.spire.presentation.packages.sprzmja recoveredValue22 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprzmja)(recoveredValue22)).spr_u2540__u222E__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue21));
                  return;
               }
            }
         }
      } else {
         java.lang.String recoveredValue23 = recoveredValue3[1];
         java.lang.String recoveredValue24 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue23));
         java.lang.String recoveredValue25 = recoveredValue24;
         int recoveredValue26 = ((java.lang.String)(recoveredValue25)).length();
         int recoveredValue27 = recoveredValue26;
         if (recoveredValue26 < 2) {
            com.spire.presentation.packages.sprzmja recoveredValue28 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprzmja)(recoveredValue28)).spr_u2540__u222E__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue25));
            return;
         } else {
            char recoveredValue29 = ((java.lang.String)(recoveredValue25)).charAt((int)(0));
            if (recoveredValue29 != 34) {
               com.spire.presentation.packages.sprzmja recoveredValue30 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprzmja)(recoveredValue30)).spr_u2540__u222E__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue25));
               return;
            } else {
               int recoveredValue31 = (recoveredValue27 - 1);
               char recoveredValue32 = ((java.lang.String)(recoveredValue25)).charAt((int)(recoveredValue31));
               if (recoveredValue32 != 34) {
                  com.spire.presentation.packages.sprzmja recoveredValue33 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprzmja)(recoveredValue33)).spr_u2540__u222E__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue25));
                  return;
               } else {
                  int recoveredValue34 = (recoveredValue27 - 2);
                  java.lang.String recoveredValue35 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue25), (int)(1), (int)(recoveredValue34));
                  java.lang.String recoveredValue36 = recoveredValue35;
                  com.spire.presentation.packages.sprzmja recoveredValue37 = ((com.spire.presentation.packages.sprvwia)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprzmja)(recoveredValue37)).spr_u2540__u222E__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue36));
                  return;
               }
            }
         }
      }
   }
}
