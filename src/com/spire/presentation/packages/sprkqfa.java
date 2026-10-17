package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;

public abstract class sprkqfa {
   public Rectangle spr_u2018_;
   public int spr_u2020_;
   public byte[] spr_u2026_;
   public int[] spr_u203C_;
   public Point spr_u201D_;
   public String spr_u2031_ = null;

   public static byte[] spr_u2546__u2020__uFEFF__u2014_/* $VF was: spr╆†﻿— */(byte[] abyte, int i, int j) throws sprrofa {
      byte[] abyte2 = new byte[j];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = k;
         b0 = abyte[i];
         k++;
         abyte1[i1] = b0;
         i++;
      }

      return abyte1;
   }

   public sprkqfa() {
      this.spr_u2026_ = null;
   }
}
