package com.spire.presentation.packages;

import java.util.Map.Entry;

public final class sprkbq<K, V> implements Entry<K, V> {
   public sprkbq<K, V> spr_u2019_;
   public int spr_u00B6_;
   public sprkbq<K, V> spr_u201C_;
   public sprkbq<K, V> spr_u2018_;
   public sprkbq<K, V> spr_u2020_;
   public final int spr_u2026_;
   public sprkbq<K, V> spr_u203C_;
   public final K spr_u201D_;
   public V spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof Entry)) {
         return false;
      }

      Entry entry = (Entry)object;
      sprkbq sprkbq;
      if (this.spr_u201D_ == null) {
         if (entry.getKey() != null) {
            return false;
         }

         sprkbq = this;
      } else {
         if (!this.spr_u201D_.equals(entry.getKey())) {
            return false;
         }

         sprkbq = this;
      }

      return sprkbq.spr_u2031_ == null ? entry.getValue() == null : this.spr_u2031_.equals(entry.getValue());
   }

      public sprkbq() {
      super();
      this.spr_u201D_ = (K)(null);
      this.spr_u2026_ = -1;
      this.spr_u2019_ = (com.spire.presentation.packages.sprkbq<K, V>)(this);
      this.spr_u201C_ = (com.spire.presentation.packages.sprkbq<K, V>)(this);
      return;
   }


   @Override
   public K getKey() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      int i;
      sprkbq sprkbq;
      if (this.spr_u201D_ == null) {
         i = 0;
         sprkbq = this;
      } else {
         i = this.spr_u201D_.hashCode();
         sprkbq = this;
      }

      return i ^ (sprkbq.spr_u2031_ == null ? 0 : this.spr_u2031_.hashCode());
   }

      public sprkbq(com.spire.presentation.packages.sprkbq<K, V> arg0, K arg1, int arg2, com.spire.presentation.packages.sprkbq<K, V> arg3, com.spire.presentation.packages.sprkbq<K, V> arg4) {
      super();
      this.spr_u2018_ = (com.spire.presentation.packages.sprkbq<K, V>)(arg0);
      this.spr_u201D_ = (K)(arg1);
      this.spr_u2026_ = arg2;
      this.spr_u00B6_ = 1;
      this.spr_u201C_ = (com.spire.presentation.packages.sprkbq<K, V>)(arg3);
      this.spr_u2019_ = (com.spire.presentation.packages.sprkbq<K, V>)(arg4);
      ((com.spire.presentation.packages.sprkbq)(arg4)).spr_u201C_ = this;
      ((com.spire.presentation.packages.sprkbq)(arg3)).spr_u2019_ = this;
      return;
   }


   public sprkbq<K, V> spr_u2444__u2506_/* $VF was: spr⑄┆ */() {
      sprkbq sprkbqxx = this;

      sprkbq sprkbqx;
      for (sprkbq sprkbqxx__local82_19 = sprkbqx = this.spr_u203C_; sprkbqxx__local82_19 != null; sprkbqxx__local82_19 = sprkbqx = sprkbqx.spr_u203C_) {
         sprkbqxx__local82_19 = sprkbqx;
      }

      return sprkbqxx;
   }

   public sprkbq<K, V> spr_u254B__u2532_/* $VF was: spr╋┲ */() {
      sprkbq sprkbqxx = this;

      sprkbq sprkbqx;
      for (sprkbq sprkbqxx__local93_19 = sprkbqx = this.spr_u2020_; sprkbqxx__local93_19 != null; sprkbqxx__local93_19 = sprkbqx = sprkbqx.spr_u2020_) {
         sprkbqxx__local93_19 = sprkbqx;
      }

      return sprkbqxx;
   }

   @Override
   public String toString() {
      return this.spr_u201D_ + "=" + this.spr_u2031_;
   }

   @Override
   public V setValue(V object) {
      Object object1 = this.spr_u2031_;
      this.spr_u2031_ = (V)object;
      return (V)object1;
   }

   @Override
   public V getValue() {
      return this.spr_u2031_;
   }
}
