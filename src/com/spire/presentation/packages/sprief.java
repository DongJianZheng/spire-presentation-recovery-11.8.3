package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class sprief<T> implements Iterator<T> {
   private int spr_u201D_ = 0;
   private final T[] spr_u2031_;

   @Override
   public T next() {
      if (this.spr_u201D_ == this.spr_u2031_.length) {
         throw new NoSuchElementException(
            new StringBuilder().insert(0, sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("NKu\u001enX![m[l[oJr\u0004!")).append(this.spr_u201D_).toString()
         );
      } else {
         return this.spr_u2031_[this.spr_u201D_++];
      }
   }

   public sprief(T[] aobject) {
      this.spr_u2031_ = (T[])aobject;
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException(sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Xzuuto;i~vtm~;~w~v~uo;}itv;zu;Ziizb5"));
   }

   @Override
   public boolean hasNext() {
      return this.spr_u201D_ < this.spr_u2031_.length;
   }
}
