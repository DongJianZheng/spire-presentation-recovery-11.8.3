package com.spire.presentation.packages;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class sprzvh implements sprfo {
   private final int spr_u201D_;
   private final sprfo[] spr_u2031_;

   public sprzvh(int i, sprfo sprfo) {
      this.spr_u201D_ = i;
      sprfo[] asprfo = new sprfo[1];
      boolean flag = true;
      asprfo[0] = sprfo;
      this.spr_u2031_ = asprfo;
   }

   @Override
   public byte spr_u2583_/* $VF was: spr▃ */() {
      return 1;
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      long i = 0L;

      int j;
      for (int l = j = 0; l != this.spr_u2031_.length; l = ++j) {
         long k = this.spr_u2031_[j].spr_u2031__u2013_/* $VF was: spr‱– */();
         i += 8L;
         if (k <= 8L) {
            i += 8L;
         } else if (k % 8L == 0L) {
            i += k;
         } else {
            i += (k / 8L + 1L) * 8L;
         }
      }

      return i;
   }

   @Override
   public int spr_u232E__u00AC_/* $VF was: spr⌮¬ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprfo spr_u2242__u2013_/* $VF was: spr≂– */() {
      return this;
   }

   public List<sprfo> spr_u2540_/* $VF was: spr╀ */() {
      return Collections.unmodifiableList(Arrays.asList(this.spr_u2031_));
   }

   public sprzvh(int i, sprfo[] asprfo) {
      this.spr_u201D_ = i;
      sprfo[] asprfo1 = new sprfo[asprfo.length];
      boolean flag = true;
      this.spr_u2031_ = asprfo1;
      System.arraycopy(asprfo, 0, this.spr_u2031_, 0, asprfo.length);
   }

   public sprzvh(int i, List<sprfo> list) {
      this.spr_u201D_ = i;
      sprfo[] asprfo = new sprfo[list.size()];
      boolean flag = true;
      this.spr_u2031_ = list.toArray(asprfo);
   }
}
