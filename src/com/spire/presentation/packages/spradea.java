package com.spire.presentation.packages;

import java.lang.reflect.Array;

import java.awt.image.ColorModel;
import java.awt.image.ImageConsumer;
import java.util.Hashtable;

public class spradea implements ImageConsumer {
   public final sprydea spr_u2031_;

   private spradea(sprydea context) {
      this.spr_u2031_ = context;
   }

   public spradea(sprydea context, sprucea marker) {
      this(context);
   }

   @Override
   public void setDimensions(int i, int j) {
      if (sprydea.spr_u250E__u2120_/* $VF was: spr┎℠ */(this.spr_u2031_) < 0) {
         sprydea.spr_u2535__u2120_/* $VF was: spr┵℠ */(this.spr_u2031_, i - sprydea.spr_u2504__u2120_/* $VF was: spr┄℠ */(this.spr_u2031_));
      }

      if (sprydea.spr_u2555__u2120_/* $VF was: spr╕℠ */(this.spr_u2031_) < 0) {
         sprydea.spr_u2516__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┖﻿—﻿— */(this.spr_u2031_, j - sprydea.spr_u2507__u2120_/* $VF was: spr┇℠ */(this.spr_u2031_));
      }

      if (sprydea.spr_u250E__u2120_/* $VF was: spr┎℠ */(this.spr_u2031_) <= 0 || sprydea.spr_u2555__u2120_/* $VF was: spr╕℠ */(this.spr_u2031_) <= 0) {
         this.imageComplete(3);
      }
   }

   @Override
   public void imageComplete(int i) {
      sprydea.spr_u00A7__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr§﻿—﻿— */(this.spr_u2031_, false);
      if (sprydea.spr_u2326__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌦﻿—﻿— */(this.spr_u2031_) != null) {
         sprydea.spr_u2326__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌦﻿—﻿— */(this.spr_u2031_).removeConsumer(this);
      }

      if (i == 1) {
         sprydea.spr_u2527__u2120_/* $VF was: spr┧℠ */(this.spr_u2031_, new sprilea(sprnlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".~\u0006t\u0002P\b}\u0014f\nv\u0015=.^&T\"V5A(A")));
      }

      synchronized (this.spr_u2031_) {
         this.spr_u2031_.notifyAll();
      }
   }

   @Override
   public void setProperties(Hashtable hashtable) {
      sprydea.spr_u2532__u2120_/* $VF was: spr┲℠ */(this.spr_u2031_, hashtable);
   }

   @Override
   public void setPixels(int i, int j, int k, int l, ColorModel colormodel, byte[] abyte, int i1, int j1) {
      this.spr_u2503__u2120_/* $VF was: spr┃℠ */(i, j, k, l, colormodel, abyte, i1, j1);
   }

   @Override
   public void setColorModel(ColorModel colormodel) {
      this.spr_u250F__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┏﻿—﻿— */(colormodel);
   }

   @Override
   public void setPixels(int i, int j, int k, int l, ColorModel colormodel, int[] aint, int i1, int j1) {
      if (colormodel.getTransferType() == 1) {
         this.spr_u2503__u2120_/* $VF was: spr┃℠ */(i, j, k, l, colormodel, sprydea.spr_u2591__u2120_/* $VF was: spr░℠ */(aint), i1, j1);
      } else {
         this.spr_u2503__u2120_/* $VF was: spr┃℠ */(i, j, k, l, colormodel, aint, i1, j1);
      }
   }

   public void spr_u2539__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┹﻿—﻿— */(int i, int j, int k, int l, ColorModel colormodel, short[] ashort, int i1, int j1) {
      this.spr_u2503__u2120_/* $VF was: spr┃℠ */(i, j, k, l, colormodel, ashort, i1, j1);
   }

   @Override
   public void setHints(int i) {
   }

   private void spr_u2503__u2120_(int arg0, int arg1, int arg2, int arg3, ColorModel arg4, Object arg5, int arg6, int arg7) {
      this.spr_u250F__uFEFF__u2014__uFEFF__u2014_(arg4);
      if (arg5 != null) {
         int var10000;
         if (sprydea.spr_u252B__u2120_(this.spr_u2031_) == null) {
            var10000 = arg1;
            sprydea.spr_u253C__uFEFF__u2014__uFEFF__u2014_(this.spr_u2031_, Array.newInstance(arg5.getClass().getComponentType(), sprydea.spr_u250E__u2120_(this.spr_u2031_) * sprydea.spr_u2555__u2120_(this.spr_u2031_)));
            sprydea.spr_u258D__u2120_(this.spr_u2031_, sprydea.spr_u250E__u2120_(this.spr_u2031_));
            sprydea.spr_u222B__uFEFF__u2014__uFEFF__u2014_(this.spr_u2031_, 0);
         } else {
            if (sprydea.spr_u252B__u2120_(this.spr_u2031_).getClass() != arg5.getClass()) {
               throw new IllegalStateException(sprtig.spr_u2156__u201C_("J-i:%,k&%3l;`/%7|3`cd/i,r&a"));
            }

            var10000 = arg1;
         }

         if (var10000 < sprydea.spr_u2507__u2120_(this.spr_u2031_)) {
            int var9;
            if ((var9 = sprydea.spr_u2507__u2120_(this.spr_u2031_) - arg1) >= arg3) {
               return;
            }

            arg6 += arg7 * var9;
            arg1 += var9;
            arg3 -= var9;
         }

         var10000 = arg1 + arg3;
         if (var10000 <= sprydea.spr_u2507__u2120_(this.spr_u2031_) + sprydea.spr_u2555__u2120_(this.spr_u2031_) || (arg3 = sprydea.spr_u2507__u2120_(this.spr_u2031_) + sprydea.spr_u2555__u2120_(this.spr_u2031_) - arg1) > 0) {
            if (arg0 < sprydea.spr_u2504__u2120_(this.spr_u2031_)) {
               int var11;
               if ((var11 = sprydea.spr_u2504__u2120_(this.spr_u2031_) - arg0) >= arg2) {
                  return;
               }

               arg6 += var11;
               arg0 += var11;
               arg2 -= var11;
            }

            var10000 = arg0 + arg2;
            if (var10000 <= sprydea.spr_u2504__u2120_(this.spr_u2031_) + sprydea.spr_u250E__u2120_(this.spr_u2031_) || (arg2 = sprydea.spr_u2504__u2120_(this.spr_u2031_) + sprydea.spr_u250E__u2120_(this.spr_u2031_) - arg0) > 0) {
               int var12 = sprydea.spr_u2521__uFEFF__u2014__uFEFF__u2014_(this.spr_u2031_) + (arg1 - sprydea.spr_u2507__u2120_(this.spr_u2031_)) * sprydea.spr_uFEFF__u2014__uFEFF__u2014__uFEFF__u2014_(this.spr_u2031_) + (arg0 - sprydea.spr_u2504__u2120_(this.spr_u2031_));

               int var10;
               for(int var15 = var10 = arg3; var15 > 0; var15 = var10) {
                  System.arraycopy(arg5, arg6, sprydea.spr_u252B__u2120_(this.spr_u2031_), var12, arg2);
                  arg6 += arg7;
                  --var10;
                  var12 += sprydea.spr_uFEFF__u2014__uFEFF__u2014__uFEFF__u2014_(this.spr_u2031_);
               }

               sprydea.spr_u251A__u2120_(this.spr_u2031_, arg1 + arg3);
            }
         }
      }
   }

   private void spr_u250F__uFEFF__u2014__uFEFF__u2014_(ColorModel arg0) {
      spradea var10000;
      if (sprydea.spr_u2524__uFEFF__u2014__uFEFF__u2014_(this.spr_u2031_) != arg0) {
         if (sprydea.spr_u252B__u2120_(this.spr_u2031_) != null) {
            throw new IllegalStateException(sprtig.spr_u2156__u201C_("F+d-b&%,ccF,i,w\u000ej'`/%\"c7`1%3l;`/%'`/l5`1|ck,qcv6u3j1q&a"));
         }

         var10000 = this;
         sprydea.spr_u252F__u2120_(this.spr_u2031_, arg0);
      } else {
         var10000 = this;
      }

      if (sprydea.spr_u2542__uFEFF__u2014__uFEFF__u2014_(var10000.spr_u2031_)) {
         sprydea.spr_u2516__u2120_(this.spr_u2031_).imageComplete(4);
      }

   }
}
