package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public class sprubka implements Set {
   public final spralq spr_u201D_;

   private sprvvja spr_u2031_;

   @Override
   public boolean add(Object object) {
      throw new sprmmia(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tn&m/b>h%ojh9!8d+ejn$m3"));
   }

   @Override
   public boolean retainAll(Collection collection) {
      throw new sprmmia(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("V/y,p#a)z.5)f`g%t$5/{,l"));
   }

   @Override
   public boolean removeAll(Collection collection) {
      throw new sprmmia(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tn&m/b>h%ojh9!8d+ejn$m3"));
   }

   @Override
   public boolean remove(Object object) {
      throw new sprmmia(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("V/y,p#a)z.5)f`g%t$5/{,l"));
   }

   @Override
   public Iterator iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public boolean isEmpty() {
      return this.spr_u2031_.size() == 0;
   }

   @Override
   public boolean addAll(Collection collection) {
      throw new sprmmia(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tn&m/b>h%ojh9!8d+ejn$m3"));
   }

   @Override
   public void clear() {
      throw new sprmmia(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("V/y,p#a)z.5)f`g%t$5/{,l"));
   }

   public sprubka(spralq spralq, sprvvja sprvvja) {
      this.spr_u201D_ = spralq;
      this.spr_u2031_ = sprvvja;
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   @Override
   public Object[] toArray(Object[] aobject) {
      if (aobject.length <= this.size()) {
         Object[] aobject1 = new Object[this.size()];
         boolean flag = true;
         aobject = aobject1;
      }

      this.spr_u2031_.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject), 0);
      return aobject;
   }

   @Override
   public boolean contains(Object object) {
      return this.spr_u2031_.contains(object);
   }

   @Override
   public Object[] toArray() {
      Object[] aobject = new Object[this.size()];
      boolean flag = true;
      sprvvja sprvvja = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject);
      this.spr_u2031_.copyTo(sprvvja, 0);
      return aobject;
   }

   @Override
   public boolean containsAll(Collection collection) {
      for (Object object : collection) {
         if (!this.contains(object)) {
            return false;
         }
      }

      return true;
   }
}
