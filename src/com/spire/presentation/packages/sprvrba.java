package com.spire.presentation.packages;

import com.spire.presentation.Comment;

public class sprvrba extends sprqtq {
   public static sprvrba spr_u2031_ = new sprvrba();

   @Override
   public int compare(Object object, Object object1) {
      int i = ((Comment)object).spr_u00A7_;
      int j = ((Comment)object1).spr_u00A7_;
      return String.valueOf(i).compareTo(String.valueOf(j));
   }
}
