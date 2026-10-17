package com.spire.presentation.packages;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class sprcjq extends sprrbq implements Iterable<sprrbq> {
   private final List<sprrbq> spr_u2031_;

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   public sprcjq(int i) {
      this.spr_u2031_ = new ArrayList<>(i);
   }

   @Override
   public BigInteger spr_u2121__u2531_/* $VF was: spr℡┱ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u2121__u2531_/* $VF was: spr℡┱ */();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public String spr_u246B__u2531_/* $VF was: spr⑫┱ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u246B__u2531_/* $VF was: spr⑫┱ */();
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean spr_u252C__u2530_/* $VF was: spr┬┰ */(sprrbq sprrbq) {
      return this.spr_u2031_.remove(sprrbq);
   }

   public void spr_u253D__u2531_/* $VF was: spr┽┱ */(Character character) {
      this.spr_u2031_.add(character == null ? sprqiq.spr_u2031_ : new sprpcq(character));
   }

   @Override
   public byte spr_u2545__u2530_/* $VF was: spr╅┰ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u2545__u2530_/* $VF was: spr╅┰ */();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public int spr_u2508__u2530_/* $VF was: spr┈┰ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u2508__u2530_/* $VF was: spr┈┰ */();
      } else {
         throw new IllegalStateException();
      }
   }

   public void spr_u251B__u2531_/* $VF was: spr┛┱ */(sprrbq sprrbq) {
      if (sprrbq == null) {
         sprrbq = sprqiq.spr_u2031_;
      }

      this.spr_u2031_.add(sprrbq);
   }

   public boolean spr_u2534__u2530_/* $VF was: spr┴┰ */(sprrbq sprrbq) {
      return this.spr_u2031_.contains(sprrbq);
   }

   @Override
   public short spr_u252B__u2531_/* $VF was: spr┫┱ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u252B__u2531_/* $VF was: spr┫┱ */();
      } else {
         throw new IllegalStateException();
      }
   }

   public void spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      this.spr_u2031_.add(s == null ? sprqiq.spr_u2031_ : new sprpcq(s));
   }

   @Override
   public Number spr_u2504__u2530_/* $VF was: spr┄┰ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u2504__u2530_/* $VF was: spr┄┰ */();
      } else {
         throw new IllegalStateException();
      }
   }

   public sprcjq spr_u2547__u2509_/* $VF was: spr╇┉ */() {
      if (this.spr_u2031_.isEmpty()) {
         return new sprcjq();
      }

      sprcjq sprcjq = new sprcjq(this.spr_u2031_.size());
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2031_.iterator();

      while (iterator1.hasNext()) {
         sprrbq sprrbq = (sprrbq)iterator.next();
         iterator1 = iterator;
         sprcjq.spr_u251B__u2531_/* $VF was: spr┛┱ */(sprrbq.spr_u2547__u2509_/* $VF was: spr╇┉ */());
      }

      return sprcjq;
   }

   @Override
   public char spr_u2511__u2531_/* $VF was: spr┑┱ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u2511__u2531_/* $VF was: spr┑┱ */();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public float spr_u2533__u2531_/* $VF was: spr┳┱ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u2533__u2531_/* $VF was: spr┳┱ */();
      } else {
         throw new IllegalStateException();
      }
   }

   public void spr_u233A__u2530_/* $VF was: spr⌺┰ */(Number number) {
      this.spr_u2031_.add(number == null ? sprqiq.spr_u2031_ : new sprpcq(number));
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public sprrbq spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2031_.get(i);
   }

   public void spr_u2526__u2531_/* $VF was: spr┦┱ */(sprcjq sprcjq) {
      this.spr_u2031_.addAll(sprcjq.spr_u2031_);
   }

   public sprrbq spr_u2159__u2531_/* $VF was: spr⅙┱ */(int i, sprrbq sprrbq) {
      return this.spr_u2031_.set(i, sprrbq);
   }

   @Override
   public Iterator<sprrbq> iterator() {
      return this.spr_u2031_.iterator();
   }

   public sprrbq spr_u258B__u2514_/* $VF was: spr▋└ */(int i) {
      return this.spr_u2031_.remove(i);
   }

   public void spr_u2533__u2530_/* $VF was: spr┳┰ */(Boolean obool) {
      this.spr_u2031_.add(obool == null ? sprqiq.spr_u2031_ : new sprpcq(obool));
   }

   @Override
   public BigDecimal spr_u2544__u2531_/* $VF was: spr╄┱ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u2544__u2531_/* $VF was: spr╄┱ */();
      } else {
         throw new IllegalStateException();
      }
   }

   public sprcjq() {
      this.spr_u2031_ = new ArrayList<>();
   }

   @Override
   public long spr_u252F__u2530_/* $VF was: spr┯┰ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u252F__u2530_/* $VF was: spr┯┰ */();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean equals(Object object) {
      return object == this || object instanceof sprcjq && ((sprcjq)object).spr_u2031_.equals(this.spr_u2031_);
   }

   @Override
   public double spr_u2528__u2531_/* $VF was: spr┨┱ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u2528__u2531_/* $VF was: spr┨┱ */();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean spr_u25A2__u2531_/* $VF was: spr▢┱ */() {
      if (this.spr_u2031_.size() == 1) {
         return this.spr_u2031_.get(0).spr_u25A2__u2531_/* $VF was: spr▢┱ */();
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2031_.isEmpty();
   }
}
