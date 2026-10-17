package com.spire.presentation.packages;

public class sprlyz {
   public static void spr_u2529__u25A0_/* $VF was: spr┩■ */(sprrraa sprrraa, spreen spreen, sprawz sprawz) {
      sprpnja sprpnja = null;
      sprpnja[] a;
      int i = (a = sprpnja.spr_u232B__u233B__uFEFF__u2014_/* $VF was: spr⌫⌻﻿— */()).length;

      int ax;
      for (int j1 = ax = 0; j1 < i; j1 = ++ax) {
         sprpnja axx;
         if ((axx = a[ax]).spr_u2031__u2516_/* $VF was: spr‱┖ */().toLowerCase().equals("image/tiff")) {
            sprpnja = axx;
         }
      }

      sprfkja sprfkja = com.spire.presentation.packages.sprfkja.spr_u201C_;
      if (sprpnja == null) {
         try {
            throw new sprftaa(
               sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "0\u001f\u0011\u001e\u0014G\r\u000b\u001a\u000f]>4,;J\u0018\u0004\u001e\u0005\u0019\u000f\u000fJ\u0013\u0005\tJ\u001b\u0005\b\u0004\u0019D"
               )
            );
         } catch (sprftaa sprftaa) {
            sprftaa.printStackTrace();
         }
      }

      sprctja sprctja;
      if (sprawz.spr_u2449__u25A1_/* $VF was: spr⑉□ */() != sprgvz.spr_u2020_) {
         sprjuja[] asprjuja = (sprctja = new sprctja(2)).spr_u2544__u2022_/* $VF was: spr╄• */();
         boolean flag = true;
         asprjuja[1] = new sprjuja(sprfkja.spr_u00A9_, (int)spr_u222C__u25A1_/* $VF was: spr∬□ */(sprawz.spr_u2449__u25A1_/* $VF was: spr⑉□ */()));
      } else {
         sprctja = new sprctja(1);
      }

      sprvkja sprvkja = null;
      int l = sprrraa.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().spr_u253F__u3180_/* $VF was: spr┿ㆀ */();

      int axx;
      for (int i1 = axx = 1; i1 <= l; i1 = ++axx) {
         sprccba axxx;
         if ((axxx = sprrraa.spr_u2555__u3181_/* $VF was: spr╕ㆁ */(axx)) != null) {
            sprvkja sprvkjax = null;

            label58: {
               try {
                  sprvkjax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axxx.spr_u215F__u322E__u20DE_/* $VF was: spr⅟㈮⃞ */(sprawz.spr_u2579__u2509_/* $VF was: spr╹┉ */()), sprvkja.class);
               } catch (Exception exception) {
                  sprvkja = sprvkjax;
                  exception.printStackTrace();
                  break label58;
               }

               sprvkja = sprvkjax;
            }

            sprvkja.spr_u215F__u2517_/* $VF was: spr⅟┗ */((float)sprawz.spr_u2500__u00B6_/* $VF was: spr─¶ */(), (float)sprawz.spr_u233A__u00B6_/* $VF was: spr⌺¶ */());
            if (axx == 1) {
               sprvkja = sprvkjax;
            }

            if (sprvkja != null && sprvkjax != null) {
               if (axx == 1) {
                  sprctja.spr_u2544__u2022_/* $VF was: spr╄• */()[0] = new sprjuja(sprfkja, 18);
                  sprvkja.spr_u2553__u233A__uFEFF__u2014_/* $VF was: spr╓⌺﻿— */(spreen, sprpnja, sprctja);
               } else {
                  sprctja.spr_u2544__u2022_/* $VF was: spr╄• */()[0] = new sprjuja(sprfkja, 23);
                  sprvkja.spr_u2551__u2339__uFEFF__u2014_/* $VF was: spr║⌹﻿— */(sprvkjax, sprctja);
               }
            }
         }
      }

      sprctja.spr_u2544__u2022_/* $VF was: spr╄• */()[0] = new sprjuja(sprfkja, 20);
      if (sprvkja != null) {
         sprvkja.spr_u233E__u2517_/* $VF was: spr⌾┗ */(sprctja);
      }
   }

   private static long spr_u222C__u25A1_(com.spire.presentation.packages.sprgvz arg0) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprybaa.spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprgvz)(arg0)).ordinal();
      int recoveredValue2 = recoveredValue0[recoveredValue1];
      switch (recoveredValue2) {
         case 1: {
         long recoveredValue3 = (long)(3L);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               long recoveredValue5 = (long)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               return (long)(recoveredValue3);
            }
         }
         }
         case 2: {
         return (long)(4L);
         }
         case 3: {
         return (long)(5L);
         }
         case 4: {
         return (long)(6L);
         }
         default: {
         return (long)(2L);
         }
      }
   }
}
