package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public abstract class sprkmn extends sprvjn implements Cloneable {
   private sprwvn spr_u2031_ = new sprwvn();

   @sprtea
   public sprvjn spr_u258B__u2509_/* $VF was: spr▋┉ */(sprvjn sprvjn) {
      int i;
      return (i = this.spr_u257B__u2509_/* $VF was: spr╻┉ */(sprvjn)) >= 1 && i <= this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1 ? this.spr_u2534_/* $VF was: spr┴ */(i - 1) : null;
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      if (0 <= i && i < this.spr_u2031_.size()) {
         this.spr_u2031_.remove(i);
      } else {
         throw new IllegalArgumentException(sprocaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("WVuVjRsRu\u0017iVjR=\u0017nYcR\u007f"));
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public int spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprvjn sprvjn) {
      sprvjn.spr_u251F__u2509_/* $VF was: spr┟┉ */(this);
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprvjn);
   }

   public sprvjn spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprvjn)this.spr_u2031_.get(i);
   }

   public void spr_u2013__u250A_/* $VF was: spr–┊ */(int i, sprvjn[] asprvjn) {
      if (asprvjn.length != 0) {
         int j;
         for (int k = j = 0; k < asprvjn.length; k = j) {
            int l = i;
            int i1 = j;
            i++;
            j++;
            this.spr_u2521__u2509_/* $VF was: spr┡┉ */(l, asprvjn[i1]);
         }
      }
   }

   public sprkmn spr_u3027__u2509_/* $VF was: spr〧┉ */(boolean i) {
      sprkmn sprkmn;
      (sprkmn = (sprkmn)this.spr_u201C__u2503_/* $VF was: spr“┃ */()).spr_u2031_ = i ? this.spr_u2581__u2509_/* $VF was: spr▁┉ */(sprkmn) : new sprwvn();
      return sprkmn;
   }

   public void spr_u215D__u2508_/* $VF was: spr⅝┈ */(int i, sprwvn sprwvn) {
      if (sprwvn.size() != 0) {
         Iterator iterator;
         Iterator iterator1 = iterator = sprwvn.iterator();

         while (iterator1.hasNext()) {
            sprvjn sprvjn = (sprvjn)iterator.next();
            iterator1 = iterator;
            this.spr_u2521__u2509_/* $VF was: spr┡┉ */(i, sprvjn);
            i++;
         }
      }
   }

   @Override
   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public void spr_u2521__u2509_/* $VF was: spr┡┉ */(int i, sprvjn sprvjn) {
      sprvjn.spr_u251F__u2509_/* $VF was: spr┟┉ */(this);
      this.spr_u2031_.add(i, sprvjn);
   }

   public sprwvn spr_u21C7__u2018_/* $VF was: spr⇇‘ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public sprvjn spr_u2541__u2509_/* $VF was: spr╁┉ */(sprvjn sprvjn) {
      int i;
      return (i = this.spr_u257B__u2509_/* $VF was: spr╻┉ */(sprvjn)) >= 0 && i <= this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 2 ? this.spr_u2534_/* $VF was: spr┴ */(i + 1) : null;
   }

   public void spr_u233B__u2509_/* $VF was: spr⌻┉ */(sprvjn[] asprvjn) {
      int i;
      for (int j = i = 0; j < asprvjn.length; j = i) {
         this.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(asprvjn[i++]);
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   @Override
   public void spr_u2591__u2509_/* $VF was: spr░┉ */(sprsmn sprsmn) {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.size(); j = i) {
         Object object = this.spr_u2031_.get(i);
         i++;
         ((sprvjn)object).spr_u2591__u2509_/* $VF was: spr░┉ */(sprsmn);
      }
   }

   public int spr_u257B__u2509_/* $VF was: spr╻┉ */(sprvjn sprvjn) {
      return this.spr_u2031_.indexOf(sprvjn);
   }

   @Override
   public sprvjn spr_u2547__u2509_/* $VF was: spr╇┉ */() {
      return this.spr_u3027__u2509_/* $VF was: spr〧┉ */(true);
   }

   public void spr_u2513__u2509_/* $VF was: spr┓┉ */(sprwvn sprwvn) {
      Iterator iterator;
      Iterator iterator1 = iterator = sprwvn.iterator();

      while (iterator1.hasNext()) {
         sprvjn sprvjn = (sprvjn)iterator.next();
         iterator1 = iterator;
         this.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprvjn);
      }
   }
   private sprwvn spr_u2581__u2509_(sprkmn owner) {
      sprwvn copy = new sprwvn();
      for (int i = 0; i < this.spr_u2031_.size(); i++) {
         sprvjn child = ((sprvjn)this.spr_u2031_.get(i)).spr_u2547__u2509_();
         child.spr_u251F__u2509_(owner);
         copy.add(i, child);
      }
      return copy;
   }

}
