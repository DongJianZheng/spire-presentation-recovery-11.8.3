package com.spire.presentation.packages;

import java.util.Map.Entry;

public final class sprpbq<K, V> implements Entry<K, V> {
   public sprpbq<K, V> spr_u00B6_;
   public int spr_u201C_;
   public V spr_u2018_;
   public sprpbq<K, V> spr_u2020_;
   public sprpbq<K, V> spr_u2026_;
   public sprpbq<K, V> spr_u203C_;
   public sprpbq<K, V> spr_u201D_;
   public final K spr_u2031_;

      public sprpbq() {
      super();
      this.spr_u2031_ = (K)(null);
      this.spr_u2020_ = (com.spire.presentation.packages.sprpbq<K, V>)(this);
      this.spr_u201D_ = (com.spire.presentation.packages.sprpbq<K, V>)(this);
      return;
   }


   public sprpbq<K, V> spr_u254B__u2532_/* $VF was: spr╋┲ */() {
      sprpbq sprpbqxx = this;

      sprpbq sprpbqx;
      for (sprpbq sprpbqxx__local24_19 = sprpbqx = this.spr_u00B6_; sprpbqxx__local24_19 != null; sprpbqxx__local24_19 = sprpbqx = sprpbqx.spr_u00B6_) {
         sprpbqxx__local24_19 = sprpbqx;
      }

      return sprpbqxx;
   }

   @Override
   public int hashCode() {
      int i;
      sprpbq sprpbq;
      if (this.spr_u2031_ == null) {
         i = 0;
         sprpbq = this;
      } else {
         i = this.spr_u2031_.hashCode();
         sprpbq = this;
      }

      return i ^ (sprpbq.spr_u2018_ == null ? 0 : this.spr_u2018_.hashCode());
   }

   @Override
   public K getKey() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return this.spr_u2031_ + "=" + this.spr_u2018_;
   }

   public sprpbq<K, V> spr_u2444__u2506_/* $VF was: spr⑄┆ */() {
      sprpbq sprpbqxx = this;

      sprpbq sprpbqx;
      for (sprpbq sprpbqxx__local60_19 = sprpbqx = this.spr_u203C_; sprpbqxx__local60_19 != null; sprpbqxx__local60_19 = sprpbqx = sprpbqx.spr_u203C_) {
         sprpbqxx__local60_19 = sprpbqx;
      }

      return sprpbqxx;
   }

   @Override
   public V setValue(V object) {
      Object object1 = this.spr_u2018_;
      this.spr_u2018_ = (V)object;
      return (V)object1;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof Entry)) {
         return false;
      }

      Entry entry = (Entry)object;
      sprpbq sprpbq;
      if (this.spr_u2031_ == null) {
         if (entry.getKey() != null) {
            return false;
         }

         sprpbq = this;
      } else {
         if (!this.spr_u2031_.equals(entry.getKey())) {
            return false;
         }

         sprpbq = this;
      }

      return sprpbq.spr_u2018_ == null ? entry.getValue() == null : this.spr_u2018_.equals(entry.getValue());
   }

   @Override
   public V getValue() {
      return this.spr_u2018_;
   }

      public sprpbq(com.spire.presentation.packages.sprpbq<K, V> arg0, K arg1, com.spire.presentation.packages.sprpbq<K, V> arg2, com.spire.presentation.packages.sprpbq<K, V> arg3) {
      super();
      this.spr_u2026_ = (com.spire.presentation.packages.sprpbq<K, V>)(arg0);
      this.spr_u2031_ = (K)(arg1);
      this.spr_u201C_ = 1;
      this.spr_u201D_ = (com.spire.presentation.packages.sprpbq<K, V>)(arg2);
      this.spr_u2020_ = (com.spire.presentation.packages.sprpbq<K, V>)(arg3);
      ((com.spire.presentation.packages.sprpbq)(arg3)).spr_u201D_ = this;
      ((com.spire.presentation.packages.sprpbq)(arg2)).spr_u2020_ = this;
      return;
   }

}
