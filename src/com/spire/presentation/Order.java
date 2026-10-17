package com.spire.presentation;

public enum Order {
   Horizontal,
   Vertical;

   static {
      Order[] aorder = new Order[2];
      boolean flag = true;
      aorder[0] = Horizontal;
      aorder[1] = Vertical;
   }
}
