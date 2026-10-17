package com.spire.presentation.packages;

public final class sprakia {
   private static final int spr_u2031_ = 54;

   public static sprvfia spr_u2446__u222F__uFEFF__u2014_/* $VF was: spr⑆∯﻿— */(sprllia sprllia, String s) {
      if (sprllia == null) {
         throw new sprkyja(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("JKX]F"));
      } else if (s == null) {
         throw new sprkyja("name");
      } else {
         return sprllia.spr_u233A__u222F__uFEFF__u2014_/* $VF was: spr⌺∯﻿— */(s);
      }
   }

   public static sprwjia[] spr_u203C__u222F__uFEFF__u2014_/* $VF was: spr‼∯﻿— */(sprvfia sprvfia) {
      sprpjia sprpjia = new sprpjia(255);
      return spr_u2595__u222E__uFEFF__u2014_/* $VF was: spr▕∮﻿— */(sprvfia, sprpjia.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
   }

   public static Object spr_u250E__u222F__uFEFF__u2014_/* $VF was: spr┎∯﻿— */(sprvfia sprvfia) {
      if (sprvfia == null) {
         throw new sprkyja("type");
      } else if (sprvfia == spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(String.class)) {
         throw new sprquha(spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c/ / 5  %(3$-a\u001a5;('&:a* '/&5i#,a*3, =$-o"));
      } else {
         return spr_u251E__u222F__uFEFF__u2014_/* $VF was: spr┞∯﻿— */(sprvfia);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = 4 << 3 ^ 2;
      int i2 = (3 ^ 5) << 3 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static Object spr_u2591__u222E__uFEFF__u2014_/* $VF was: spr░∮﻿— */(sprvfia sprvfia) {
      return spr_u250E__u222F__uFEFF__u2014_/* $VF was: spr┎∯﻿— */(sprvfia);
   }

   public static sprwjia[] spr_u2595__u222E__uFEFF__u2014_/* $VF was: spr▕∮﻿— */(sprvfia sprvfia, sprpjia sprpjia) {
      if (sprvfia == null) {
         throw new sprkyja("type");
      }

      sprwvn sprwvnx = new sprwvn();
      sprvfia sprvfiax = sprvfia;
      String s = "";

      sprwvn sprwvnx__local75_14 = sprwvnx;
      while (true) {
         if (sprvfiax != null) {
            if (!sprvfiax.spr_u2593__u222F__uFEFF__u2014_/* $VF was: spr▓∯﻿— */()) {
               String[] astring = new String[2];
               boolean flag = true;
               astring[0] = sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("lRHN\u0018P\bV\u0018BV\u000bYXKNUITR\u0018P\tV\u0018BK\u000bVDL\u000b");
               astring[1] = spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */(",(3\"$-a(2i2,3  %(3 +-,o");
               String s2 = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
               Object[] aobject = new Object[2];
               boolean flag2 = true;
               aobject[0] = sprvfiax;
               aobject[1] = sprvfiax.spr_u2555__u222B__uFEFF__u2014_/* $VF was: spr╕∫﻿— */().spr_u2551__u250C_/* $VF was: spr║┌ */();
               String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject);
               throw new sprnmia(s1);
            }

            spr_u2587__u222F__uFEFF__u2014_/* $VF was: spr▇∯﻿— */(sprvfia, sprvfiax, sprwvnx__local75_14);
            if (!(sprvfiax = sprvfiax.spr_u2583__u232E_/* $VF was: spr▃⌮ */()).equals(sprvfia.spr_u2031_)) {
               if (!sprvfiax.equals(sprvfia.spr_u201D_)) {
                  continue;
               }

               break;
            }
         }

         break;
      }

      sprwjia[] asprwjia1 = new sprwjia[sprwvnx__local75_14.size()];
      boolean flag1 = true;
      sprwjia[] asprwjia = asprwjia1;
      sprwvnx__local75_14.spr_u2509__u2510_/* $VF was: spr┉┐ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprwjia));
      return asprwjia;
   }

   public static Object[] spr_u233B__u222F__uFEFF__u2014_/* $VF was: spr⌻∯﻿— */(Object object, sprwjia[] asprwjia) {
      if (object == null) {
         throw new sprkyja("obj");
      }

      if (asprwjia == null) {
         throw new sprkyja("members");
      }

      int i;
      Object[] aobject2 = new Object[i = asprwjia.length];
      boolean flag1 = true;
      Object[] aobject = aobject2;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprwjia sprwjia;
         if ((sprwjia = asprwjia[j]) == null) {
            String s1 = sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("UNUI]YKpC\u001bEv");
            Object[] aobject1 = new Object[1];
            boolean flag = true;
            aobject1[0] = j;
            throw new sprkyja(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject1));
         }

         if (sprwjia.spr_u252E__u2019_/* $VF was: spr┮’ */() != 4) {
            String s = spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */(",,,+$;2i\u001a2q4\u001ci(:a'.=a(a/(,--o");
            Object[] aobject3 = new Object[1];
            boolean flag2 = true;
            aobject3[0] = j;
            throw new sprnmia(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject3));
         }

         sprhlia sprhlia = sprwjia instanceof sprhlia ? (sprhlia)sprwjia : null;
         int l = j;
         sprhlia.spr_u252D__u222E__uFEFF__u2014_/* $VF was: spr┭∮﻿— */().setAccessible(true);
         flag1 = (boolean)sprhlia.spr_u2511__u2521_/* $VF was: spr┑┡ */(object);
         j++;
         aobject[l] = flag1;
      }

      return aobject;
   }

   public static Object spr_u232C__u222F__uFEFF__u2014_/* $VF was: spr⌬∯﻿— */(Object object, sprwjia[] asprwjia, Object[] aobject) {
      if (object == null) {
         throw new sprkyja("obj");
      }

      if (asprwjia == null) {
         throw new sprkyja("members");
      }

      if (aobject == null) {
         throw new sprkyja("data");
      }

      int i;
      if ((i = asprwjia.length) != aobject.length) {
         throw new sprquha(sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\B^M]Y]EL\u000bTNVLLC\u0018BV\u000bUNUI]YK\u000bYE\\\u000b\\JLJ"));
      }

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprwjia sprwjia;
         if ((sprwjia = asprwjia[j]) == null) {
            String s = spravo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$$$#,3:\u001a2q4\u001c");
            Object[] aobject2 = new Object[1];
            boolean flag = true;
            aobject2[0] = j;
            throw new sprkyja(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject2));
         }

         if (sprwjia.spr_u252E__u2019_/* $VF was: spr┮’ */() != 4) {
            String s1 = sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("F]FZNJX\u0018pC\u001bEv\u0018BK\u000bVDL\u000bY\u000b^B]G\\\u0005");
            Object[] aobject1 = new Object[1];
            boolean flag1 = true;
            aobject1[0] = j;
            throw new sprnmia(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject1));
         }

         sprhlia sprhlia = sprwjia instanceof sprhlia ? (sprhlia)sprwjia : null;
         sprhlia.spr_u2339__u2031__uFEFF__u2014_/* $VF was: spr⌹‱﻿— */(object, aobject[j++]);
      }

      return object;
   }

   private static java.lang.Object spr_u251E__u222F__uFEFF__u2014_(com.spire.presentation.packages.sprvfia arg0) {
      java.lang.Object recoveredValue0 = com.spire.presentation.packages.sprvwja.spr_u25D1__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvfia)(arg0));
      return recoveredValue0;
   }

   private static void spr_u2587__u222F__uFEFF__u2014_(com.spire.presentation.packages.sprvfia arg0, com.spire.presentation.packages.sprvfia arg1, com.spire.presentation.packages.sprwvn arg2) {
      com.spire.presentation.packages.sprhlia[] recoveredValue0 = ((com.spire.presentation.packages.sprvfia)(arg1)).spr_u2587__u201C_((int)(54));
      com.spire.presentation.packages.sprhlia[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue3) {
            return;
         } else {
            com.spire.presentation.packages.sprhlia recoveredValue8 = recoveredValue1[recoveredValue5];
            com.spire.presentation.packages.sprhlia recoveredValue9 = recoveredValue8;
            boolean recoveredValue10 = ((com.spire.presentation.packages.sprhlia)(recoveredValue8)).spr_u21C7__u222E__uFEFF__u2014_();
            if ((recoveredValue10 ? 1 : 0) != 0) {
               int recoveredValue11 = recoveredValue5 + (1);
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue5 = recoveredValue12;
               recoveredValue6 = recoveredValue13;
               continue looprecoveredValue7;
            } else {
               java.lang.String recoveredValue14 = "";
               java.lang.String recoveredValue15 = recoveredValue14;
               boolean recoveredValue16 = ((com.spire.presentation.packages.sprvfia)(arg0)).spr_u224C__u222F__uFEFF__u2014_((com.spire.presentation.packages.sprvfia)(arg1));
               if ((recoveredValue16 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprelia recoveredValue19 = new com.spire.presentation.packages.sprelia((com.spire.presentation.packages.sprjdia)(((com.spire.presentation.packages.sprjdia)((java.lang.Object)(recoveredValue9)))), (java.lang.String)(recoveredValue15));
                  int recoveredValue20 = ((com.spire.presentation.packages.sprwvn)(arg2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue19));
                  int recoveredValue21 = recoveredValue5 + (1);
                  int recoveredValue22 = (int)(recoveredValue21);
                  int recoveredValue23 = (int)(recoveredValue21);
                  recoveredValue5 = recoveredValue22;
                  recoveredValue6 = recoveredValue23;
                  continue looprecoveredValue7;
               } else {
                  boolean recoveredValue24 = ((com.spire.presentation.packages.sprhlia)(recoveredValue9)).spr_u250B__u2532_();
                  if ((recoveredValue24 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprelia recoveredValue27 = new com.spire.presentation.packages.sprelia((com.spire.presentation.packages.sprjdia)(((com.spire.presentation.packages.sprjdia)((java.lang.Object)(recoveredValue9)))), (java.lang.String)(recoveredValue15));
                     int recoveredValue28 = ((com.spire.presentation.packages.sprwvn)(arg2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue27));
                     int recoveredValue29 = recoveredValue5 + (1);
                     int recoveredValue30 = (int)(recoveredValue29);
                     int recoveredValue31 = (int)(recoveredValue29);
                     recoveredValue5 = recoveredValue30;
                     recoveredValue6 = recoveredValue31;
                     continue looprecoveredValue7;
                  } else {
                     java.lang.StringBuilder recoveredValue33 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue34 = ((com.spire.presentation.packages.sprvfia)(arg1)).spr_u232D__uFEFF__u2014_();
                     java.lang.StringBuilder recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue33)).insert((int)(0), (java.lang.String)(recoveredValue34));
                     java.lang.String recoveredValue36 = "+";
                     java.lang.StringBuilder recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue35)).append((java.lang.String)(recoveredValue36));
                     java.lang.String recoveredValue38 = ((java.lang.StringBuilder)(recoveredValue37)).toString();
                     java.lang.String recoveredValue39 = recoveredValue38;
                     com.spire.presentation.packages.sprelia recoveredValue42 = new com.spire.presentation.packages.sprelia((com.spire.presentation.packages.sprjdia)(((com.spire.presentation.packages.sprjdia)((java.lang.Object)(recoveredValue9)))), (java.lang.String)(recoveredValue39));
                     int recoveredValue43 = ((com.spire.presentation.packages.sprwvn)(arg2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue42));
                     int recoveredValue44 = recoveredValue5 + (1);
                     int recoveredValue45 = (int)(recoveredValue44);
                     int recoveredValue46 = (int)(recoveredValue44);
                     recoveredValue5 = recoveredValue45;
                     recoveredValue6 = recoveredValue46;
                     continue looprecoveredValue7;
                  }
               }
            }
         }
      }
   }
}
