package com.spire.presentation.packages;

import java.util.Comparator;

public class sprhef implements Comparator {
   @Override
   public int compare(Object object, Object object1) {
      byte[] abyte = (byte[])object;
      byte[] abyte1 = (byte[])object1;

      int i;
      for (int l = i = 0; l < abyte.length && i < abyte1.length; l = ++i) {
         int j = abyte[i] & 255;
         int k = abyte1[i] & 255;
         if (j != k) {
            return j - k;
         }
      }

      return abyte.length - abyte1.length;
   }
}
