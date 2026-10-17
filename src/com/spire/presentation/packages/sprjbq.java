package com.spire.presentation.packages;

import java.util.Iterator;

public class sprjbq implements spreka {
   private spryuq[] spr_u201D_;
   private spryuq[] spr_u2031_;

   public sprjbq(double[][] adouble, double[][] adouble1) {
      spryuq[] aspryuq = new spryuq[adouble.length];
      boolean flag = true;
      this.spr_u2031_ = aspryuq;
      aspryuq = new spryuq[adouble1.length];
      flag = true;
      this.spr_u201D_ = aspryuq;

      int a;
      for (int i1 = a = 0; i1 < adouble.length; i1 = ++a) {
         i1 = 0;
         this.spr_u2031_[a] = new spryuq();

         for (int ax = 0; i1 < adouble[a].length; i1 = ax) {
            spryuq spryuqx = this.spr_u2031_[a];
            double d0 = adouble[a][ax];
            ax++;
            spryuqx.spr_u2588__u252D_/* $VF was: spr█┭ */(new sprmbq(d0, adouble[a][ax++]));
         }
      }

      for (int l = a = 0; l < adouble1.length; l = ++a) {
         l = 0;
         this.spr_u201D_[a] = new spryuq();

         for (int k = 0; l < adouble1[a].length; l = k) {
            spryuq spryuq = this.spr_u201D_[a];
            double d1 = adouble1[a][k];
            k++;
            spryuq.spr_u2588__u252D_/* $VF was: spr█┭ */(new spryaq(d1, adouble1[a][k++]));
         }
      }
   }

   public spryuq[] spr_u2247__u252F_/* $VF was: spr≇┯ */() {
      return this.spr_u2031_;
   }

   @Override
   public double spr_u25A1__u00AE_/* $VF was: spr□® */(double d0) {
      spryuq[] a = this.spr_u2031_;
      int i = this.spr_u2031_.length;

      int ax;
      for (int l = ax = 0; l < i; l = ++ax) {
         spryuq axx;
         Iterator iterator = (axx = a[ax]).iterator();

         while (iterator.hasNext()) {
            sprmbq axxx;
            if ((axxx = (sprmbq)iterator.next()).spr_u2517__u00AE_/* $VF was: spr┗® */(d0)) {
               return axxx.spr_u25A1__u00AE_/* $VF was: spr□® */(d0);
            }
         }
      }

      a = this.spr_u201D_;
      i = this.spr_u201D_.length;

      for (int k = ax = 0; k < i; k = ++ax) {
         spryuq spryuq;
         Iterator iterator1 = (spryuq = a[ax]).iterator();

         while (iterator1.hasNext()) {
            sprmbq sprmbq;
            if ((sprmbq = (sprmbq)iterator1.next()).spr_u2517__u00AE_/* $VF was: spr┗® */(d0)) {
               return sprmbq.spr_u25A1__u00AE_/* $VF was: spr□® */(d0);
            }
         }
      }

      return d0;
   }

   public spryuq[] spr_u215D__u252F_/* $VF was: spr⅝┯ */() {
      return this.spr_u201D_;
   }

   @Override
   public boolean spr_u2517__u00AE_/* $VF was: spr┗® */(double d0) {
      spryuq[] a = this.spr_u2031_;
      int i = this.spr_u2031_.length;

      int ax;
      for (int l = ax = 0; l < i; l = ++ax) {
         spryuq axx;
         Iterator iterator = (axx = a[ax]).iterator();

         while (iterator.hasNext()) {
            if (((sprmbq)iterator.next()).spr_u2517__u00AE_/* $VF was: spr┗® */(d0)) {
               return true;
            }
         }
      }

      a = this.spr_u201D_;
      i = this.spr_u201D_.length;

      for (int k = ax = 0; k < i; k = ++ax) {
         spryuq spryuq;
         Iterator iterator1 = (spryuq = a[ax]).iterator();

         while (iterator1.hasNext()) {
            if (((sprmbq)iterator1.next()).spr_u2517__u00AE_/* $VF was: spr┗® */(d0)) {
               return true;
            }
         }
      }

      return false;
   }
}
