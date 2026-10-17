package com.spire.presentation.packages;

import java.util.Iterator;

public class sproay extends sprppx {
   public static final int spr_u201D_ = 6002;
   private sprvrx spr_u2031_ = new sprvrx();

   public void spr_u251F__u2587_/* $VF was: spr┟▇ */(long i) {
      int a;
      for (int k = a = 0; k < this.spr_u2031_.size(); k = ++a) {
         if (((sprgfy)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2540__u2587_/* $VF was: spr╀▇ */() == i) {
            this.spr_u2031_.spr_u233B__u00A9_/* $VF was: spr⌻© */(a);
            return;
         }
      }
   }

   public sproay() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(6002);
   }

   public long spr_u2533__u2587_/* $VF was: spr┳▇ */(sprvrx sprvrx) throws Exception {
      long i = 0L;
      long a = 0L;
      int l = 0;
      this.spr_u2031_.clear();

      for (int ax = 0; l < sprvrx.size(); l = ++ax) {
         if ((((sprppx)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(ax)).spr_u2583_/* $VF was: spr▃ */() & 65535) != 6002
            && (((sprppx)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(ax)).spr_u2583_/* $VF was: spr▃ */() & 65535) != 4085) {
            spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(ax) instanceof sprzha);
            a = ((sprzha)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(ax)).spr_u2595__u00A9_/* $VF was: spr▕© */();
            this.spr_u2031_.add(new sprgfy(a, i));
            i = (i & 4294967295L) + (((sprppx)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(ax)).spr_u222B__u2518_/* $VF was: spr∫┘ */() + 8 & 4294967295L);
         }
      }

      return a;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      if (this.spr_u2031_.size() > 0) {
         long i = (((sprgfy)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u2540__u2587_/* $VF was: spr╀▇ */() & 4294967295L) - 1L;
         long j = 0L;
         sprvrx sprvrx = new sprvrx();

         Iterator a;
         for (Iterator iterator2 = a = this.spr_u2031_.iterator(); iterator2.hasNext(); iterator2 = a) {
            sprgfy ax;
            if (((j = (ax = (sprgfy)a.next()).spr_u2540__u2587_/* $VF was: spr╀▇ */()) & 4294967295L) > (i & 4294967295L) + 1L && sprvrx.size() > 0) {
               int i1 = 0;
               sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(sprvrx.size() << 20 & 4294967295L | (i & 4294967295L) - sprvrx.size() + 1L & 4294967295L);

               for (int axx = 0; i1 < sprvrx.size(); i1 = axx) {
                  Long olong = (Long)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(axx);
                  axx++;
                  sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(olong);
               }

               sprvrx.clear();
            }

            sprvrx.add(ax.spr_u257B__u00A7_/* $VF was: spr╻§ */());
            i = j;
         }

         if (sprvrx.size() > 0) {
            sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(sprvrx.size() << 20 & 4294967295L | (i & 4294967295L) - sprvrx.size() + 1L & 4294967295L);
            Iterator iterator1 = a = sprvrx.iterator();

            while (iterator1.hasNext()) {
               long l = (Long)a.next();
               iterator1 = a;
               sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(l);
            }
         }
      }
   }

   public sprgfy spr_u2582__u2587_/* $VF was: spr▂▇ */(long i) {
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprgfy a;
         if ((a = (sprgfy)iterator.next()).spr_u2540__u2587_/* $VF was: spr╀▇ */() == i) {
            return a;
         }
      }

      return null;
   }

   public sprvrx spr_u222B__u2588_/* $VF was: spr∫█ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      int i = 0;

      while (i < this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */()) {
         long a;
         long j = (a = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L) & 1048575L;
         i += 4;
         int ax = (int)(a >> 20);

         int axx;
         for (int k1 = axx = 0; k1 < ax && i < this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */(); k1 = axx) {
            long axxx = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L;
            i += 4;
            this.spr_u2031_.add(new sprgfy(j, axxx));
            axx++;
            j++;
         }
      }
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 0;
      if (this.spr_u2031_.size() > 0) {
         long j = (((sprgfy)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u2540__u2587_/* $VF was: spr╀▇ */() & 4294967295L) - 1L;
         int k = 0;

         Iterator a;
         for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
            long ax;
            if (((ax = ((sprgfy)a.next()).spr_u2540__u2587_/* $VF was: spr╀▇ */() & 4294967295L) & 4294967295L) > (j & 4294967295L) + 1L && k > 0) {
               i += (k + 1) * 4;
               k = 0;
            }

            k++;
            j = ax;
         }

         if (k > 0) {
            i += (k + 1) * 4;
         }
      }

      return i;
   }
}
