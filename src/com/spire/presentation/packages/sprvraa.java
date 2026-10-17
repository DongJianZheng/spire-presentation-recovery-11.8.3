package com.spire.presentation.packages;

import java.util.ArrayList;

public final class sprvraa implements sprvz {
   public sprwvn spr_u2031_ = new sprwvn();

   @Override
   public boolean contains(Object object) {
      return this.spr_u2031_.contains(object);
   }

   @Override
   public int size() {
      return this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public void spr_u2527__u00AC_/* $VF was: spr┧¬ */(Object object) {
   }

   @Override
   public boolean spr_u233E__u00A9_/* $VF was: spr⌾© */() {
      return false;
   }

   @Override
   public void clear() {
      this.spr_u2031_.clear();
   }

   public long spr_u2534_/* $VF was: spr┴ */(int i) {
      return (Long)this.spr_u2031_.get(i);
   }

   @Override
   public void spr_u2500__u00AC_/* $VF was: spr─¬ */(int i, Object object) {
   }

   public void spr_u222B__u2514_/* $VF was: spr∫└ */(int i, Object object) {
      this.spr_u257A__u2522_/* $VF was: spr╺┢ */(i, (Long)object);
   }

   public int spr_u322B__u20E1__u251F_/* $VF was: spr㈫⃡┟ */(long i) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, i);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u215C__u2505_/* $VF was: spr⅜┅ */(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_), aobject, i);
   }

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   @Override
   public int spr_u3028__u00AC_/* $VF was: spr〨¬ */(Object object) {
      return 0;
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public void spr_u2527__u3180_/* $VF was: spr┧ㆀ */(sprrraa sprrraa) {
      int i = 0;

      while (i < this.spr_u2031_.size()) {
         if (sprrraa.spr_u2243__u322E__u20DE_/* $VF was: spr≃㈮⃞ */(this.spr_u2534_/* $VF was: spr┴ */(i)) == null) {
            this.spr_u2031_.remove(i);
         } else {
            i++;
         }
      }
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public void spr_u258B__u2514_/* $VF was: spr▋└ */(int i) {
      this.spr_u2031_.remove(i);
   }

   public void spr_u222F__u2506_/* $VF was: spr∯┆ */(int i, Object object) {
      this.spr_u2031_.set(i, (Long)object);
   }

   public boolean spr_u2122__u00AC_/* $VF was: spr™¬ */(Object object) {
      return this.spr_u2122__u00AC_/* $VF was: spr™¬ */((Long)object);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   public void spr_u257A__u2522_/* $VF was: spr╺┢ */(int i, long j) {
      this.spr_u2031_.add(i, j);
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, Object object) {
   }

   public void spr_u00AC__u224C_/* $VF was: spr¬≌ */(int i, long j) {
      this.spr_u2031_.set(i, j);
   }

   public void spr_u253F__u00A9_/* $VF was: spr┿© */(Object object) {
      this.spr_u2031_.remove(object);
   }

   @Override
   public void removeAt(int i) {
   }

   @Override
   public int indexOf(Object object) {
      return this.spr_u2031_.indexOf(object);
   }

   @Override
   public Object spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return null;
   }
}
