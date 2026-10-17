package com.spire.presentation.packages;

import java.io.IOException;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.Iterator;

public class sprpuda {
   public static void spr_u2514__u2122_(java.nio.channels.Selector selector) {
      java.util.Iterator<?> keys = selector.keys().iterator();
      try { selector.close(); } catch (java.lang.Exception ignored) { }
      while (keys.hasNext()) {
         java.nio.channels.SelectionKey key = (java.nio.channels.SelectionKey)keys.next();
         com.spire.presentation.packages.spriwia attachment = (com.spire.presentation.packages.spriwia)key.attachment();
         key.cancel();
         try {
            if (attachment.spr_u215C__u224B__uFEFF__u2014_()) attachment.spr_uFE3B__u2247__uFEFF__u2014_(true);
         } catch (java.lang.RuntimeException ignored) { }
      }
      try { selector.close(); } catch (java.lang.Exception ignored) { }
   }

   public static void spr_u2583__u215F_/* $VF was: spr▃⅟ */(spriwia[][] aspriwia, int i, int[] aint) {
      aint[0] = 0;
      Selector selector = null;

      try {
         selector = Selector.open();
      } catch (IOException ioexception) {
         aint[0] = 0;
      }

      int j = 0;
      int k = aspriwia[0].length;

      int l;
      for (int k3 = l = 0; k3 < k; k3 = ++l) {
         if (aspriwia[0][l] == null) {
            j++;
         } else {
            sprwea sprwea;
            if ((sprwea = aspriwia[0][l].spr_u2158__u224B__uFEFF__u2014_/* $VF was: spr⅘≋﻿— */()) == null) {
               throw new sprkyja(sprrnm.spr_u2156__u201C_/* $VF was: spr⅖“ */("_QKv{r}m8qyw|u}9qj8wmut"));
            }

            sprwea.spr_u3020__u2018_/* $VF was: spr〠‘ */(selector, j, aspriwia[0][l], aint);
            if (aint[0] != 0) {
               aspriwia[aint[0] = 0] = null;
               spr_u2514__u2122_/* $VF was: spr└™ */(selector);
               return;
            }
         }
      }

      aspriwia[0] = null;
      long i2 = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(1, 9);
      if (i < 0) {
         i2 = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(0, 9);
      } else if (i > 999) {
         i2 = spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(i / 1000, 9);
      }

      int i1 = 0;

      int l2;
      label95: {
         try {
            i1 = selector.select(i2);
         } catch (Exception exception1) {
            l2 = i1;
            aint[0] = 10022;
            break label95;
         }

         l2 = i1;
      }

      if (l2 > 0) {
         try {
            spriwia[] aspriwia8 = new spriwia[i1 + 2];
            boolean flag2 = true;
            aspriwia[0] = aspriwia8;
            spriwia[] aspriwia3 = new spriwia[i1];
            boolean flag = true;
            spriwia[] aspriwia1 = aspriwia3;
            spriwia[] aspriwia4 = new spriwia[i1];
            boolean flag1 = true;
            spriwia[] aspriwia2 = aspriwia4;
            int j1 = 0;
            int k1 = 0;
            int l1 = 0;
            Iterator iterator = selector.selectedKeys().iterator();

            while (iterator.hasNext()) {
               SelectionKey selectionkey;
               if ((selectionkey = (SelectionKey)iterator.next()).isAcceptable() || selectionkey.isReadable()) {
                  spriwia[] aspriwia5 = aspriwia[0];
                  int l3 = j1;
                  spriwia spriwiaxx = (spriwia)selectionkey.attachment();
                  j1++;
                  aspriwia5[l3] = spriwiaxx;
               }

               if (selectionkey.isWritable()) {
                  int j3 = k1;
                  spriwia spriwiaxxxx = (spriwia)selectionkey.attachment();
                  k1++;
                  aspriwia1[j3] = spriwiaxxxx;
               }

               if (selectionkey.isConnectable()) {
                  spriwia spriwia;
                  if ((spriwia = (spriwia)selectionkey.attachment()).spr_u2158__u224B__uFEFF__u2014_/* $VF was: spr⅘≋﻿— */().spr_uFEFF__u2014__u2019_/* $VF was: spr﻿—’ */()) {
                     aspriwia1[k1++] = spriwia;
                  } else {
                     aspriwia2[l1++] = spriwia;
                  }
               }
            }

            aspriwia[0][j1++] = null;

            int j2;
            for (int i3 = j2 = 0; i3 < k1; i3 = j2) {
               spriwia[] aspriwia6 = aspriwia[0];
               spriwia spriwiax = aspriwia1[j2];
               j2++;
               aspriwia6[j1] = spriwiax;
               j1++;
            }

            aspriwia[0][j1++] = null;

            for (int k2 = 0; k2 < l1; j1++) {
               spriwia[] aspriwia7 = aspriwia[0];
               spriwia spriwiaxxx = aspriwia2[k2];
               k2++;
               aspriwia7[j1] = spriwiaxxx;
            }
         } catch (Exception exception) {
            aint[0] = 10022;
         }
      }

      spr_u2514__u2122_/* $VF was: spr└™ */(selector);
   }

   public static sprwea spr_u2521__u2122_/* $VF was: spr┡™ */(int i, int j, int k, int[] aint) {
      if (i != 2 || j != 1 && j != -1 || k != 6 && k != -1 && k != 0) {
         if (i == 2 && j == 2 && k == 17) {
            aint[0] = 0;
            return new sprgxda();
         } else {
            aint[0] = 10044;
            return null;
         }
      } else {
         aint[0] = 0;
         return new sprnaea();
      }
   }
}
