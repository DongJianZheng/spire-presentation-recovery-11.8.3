package com.spire.presentation.packages;

public class sprjpq extends sprqtq {
   @Override
   public int compare(Object object, Object object1) {
      int i = ((sprxkq)object).spr_u201D_;
      int j = ((sprxkq)object).spr_u203C_;
      int k = ((sprxkq)object1).spr_u201D_;
      int l = ((sprxkq)object1).spr_u203C_;
      if (j == l) {
         int j1;
         return (j1 = i - k) == 0 ? -1 : j1;
      } else {
         int a;
         return (a = j - l) == 0 ? -1 : a;
      }
   }
}
