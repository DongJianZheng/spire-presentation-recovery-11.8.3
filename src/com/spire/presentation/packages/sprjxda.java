package com.spire.presentation.packages;

public class sprjxda extends sprmrda {
   public sprjxda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public int spr_u2533__u2121_/* $VF was: spr┳℡ */(sprdrda sprdrda) {
      int i = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int j = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int k = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int l = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int i1 = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int j1 = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int k1 = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int l1 = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int i2 = this.spr_u2587__u2121_/* $VF was: spr▇℡ */(k1, l1);

      int j2;
      int k2;
      int l2;
      int j3;
      label57: {
         int k3;
         label56: {
            label55: {
               label54: {
                  label53: {
                     label52: {
                        try {
                           int i3;
                           j3 = (i3 = sprpdga.spr_u2158__u2046__uFEFF__u2014_/* $VF was: spr⅘⁆﻿— */(l1 << 24 | k1 << 16 | j1 << 8 | i1)) >> 8 & 0xFF;
                           j2 = i3 & 0xFF;
                        } catch (IllegalStateException illegalstateexception4) {
                           j3 = i2;
                           j2 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(j1 << 8 | i1) & 255;
                           if (i2 != 0) {
                              j2 = j2 * 255 / i2;
                           }

                           try {
                              k3 = l1;
                              break label52;
                           } catch (IllegalStateException illegalstateexception3) {
                              j3 = i2;
                              k2 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(l << 8 | k) & 255;
                              if (i2 == 0) {
                                 break label54;
                              }
                              break label53;
                           }
                        }

                        k3 = l1;
                     }

                     try {
                        k2 = sprpdga.spr_u2158__u2046__uFEFF__u2014_/* $VF was: spr⅘⁆﻿— */(k3 << 24 | k1 << 16 | l << 8 | k) & 0xFF;
                        break label55;
                     } catch (IllegalStateException illegalstateexception2) {
                        j3 = i2;
                        k2 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(l << 8 | k) & 255;
                        if (i2 == 0) {
                           break label54;
                        }
                     }
                  }

                  k2 = k2 * 255 / i2;
               }

               try {
                  k3 = l1;
                  break label56;
               } catch (IllegalStateException illegalstateexception1) {
                  j3 = i2;
                  l2 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(j << 8 | i) & 255;
                  if (i2 == 0) {
                     return j3 << 24 | j2 << 16 | k2 << 8 | l2;
                  }
                  break label57;
               }
            }

            k3 = l1;
         }

         try {
            l2 = sprpdga.spr_u2158__u2046__uFEFF__u2014_/* $VF was: spr⅘⁆﻿— */(k3 << 24 | k1 << 16 | j << 8 | i) & 0xFF;
            return j3 << 24 | j2 << 16 | k2 << 8 | l2;
         } catch (IllegalStateException illegalstateexception) {
            j3 = i2;
            l2 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(j << 8 | i) & 255;
            if (i2 == 0) {
               return j3 << 24 | j2 << 16 | k2 << 8 | l2;
            }
         }
      }

      l2 = l2 * 255 / i2;
      return j3 << 24 | j2 << 16 | k2 << 8 | l2;
   }
}
