package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;

public class spraor extends spryqr {
   private sprupr[] spr_u2026_;
   private sprear spr_u203C_;
   private sprwvn spr_u201D_;
   private sprupr[] spr_u2031_;

   public sprebr spr_u232C__u253C_/* $VF was: spr⌬┼ */(sprrjr sprrjr) {
      Iterator iterator = this.spr_u203C_.iterator();

      while (iterator.hasNext()) {
         sprebr a;
         if ((a = (sprebr)iterator.next()).spr_u2026_ == sprrjr) {
            return a;
         }
      }

      return null;
   }

   public spraor(sprear sprear) {
      this.spr_u203C_ = sprear;
      this.spr_u201D_ = new sprwvn();
   }

   public sprupr[] spr_u258B__u253C_/* $VF was: spr▋┼ */() {
      if (this.spr_u2026_ == null) {
         ArrayList arraylist = new ArrayList();
         Iterator iterator = this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

         while (iterator.hasNext()) {
            sprupr a;
            if (!Double.isNaN((a = (sprupr)iterator.next()).spr_u252C__u233B_/* $VF was: spr┬⌻ */())) {
               arraylist.add(a);
            }
         }

         sprupr[] asprupr = new sprupr[0];
         boolean flag = true;
         this.spr_u2026_ = (com.spire.presentation.packages.sprupr[]) arraylist.toArray(asprupr);
      }

      return this.spr_u2026_;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "";
   }

   public sprear spr_u25D0__u253C_/* $VF was: spr◐┼ */() {
      return this.spr_u203C_;
   }

   public sprupr[] spr_u2154__u253C_/* $VF was: spr⅔┼ */() {
      if (this.spr_u2031_ == null) {
         ArrayList arraylist = new ArrayList();
         Iterator iterator = this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

         while (iterator.hasNext()) {
            sprupr a;
            if (!Double.isNaN((a = (sprupr)iterator.next()).spr_u2540_/* $VF was: spr╀ */())) {
               int i = 0;

               int k;
               label41: {
                  int ax;
                  for (int l = ax = 0; l < arraylist.size(); l = ++ax) {
                     sprupr axx;
                     if ((axx = (sprupr)arraylist.get(ax)).spr_u2523__u253C_/* $VF was: spr┣┼ */() == a.spr_u2523__u253C_/* $VF was: spr┣┼ */()
                        && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(axx.spr_u2540__u253C_/* $VF was: spr╀┼ */(), a.spr_u2540__u253C_/* $VF was: spr╀┼ */())
                        && axx.spr_u2583_/* $VF was: spr▃ */() == a.spr_u2583_/* $VF was: spr▃ */()) {
                        i = 1;
                        if (a.spr_u2540_/* $VF was: spr╀ */() < axx.spr_u2540_/* $VF was: spr╀ */()) {
                           k = i;
                           arraylist.set(ax, a);
                           break label41;
                        }
                        break;
                     }
                  }

                  k = i;
               }

               if (k == 0) {
                  arraylist.add(a);
               }
            }
         }

         sprupr[] asprupr = new sprupr[0];
         boolean flag = true;
         this.spr_u2031_ = (com.spire.presentation.packages.sprupr[]) arraylist.toArray(asprupr);
      }

      return this.spr_u2031_;
   }

   @Override
   public void spr_u2518__u253D_/* $VF was: spr┘┽ */(sprhor sprhor, sprmpr sprmpr) {
      this.spr_u201D_.add(sprhor);
      sprhor.spr_u25A8__u253E_/* $VF was: spr▨┾ */(this);
   }
}
