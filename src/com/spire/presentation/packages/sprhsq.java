package com.spire.presentation.packages;

public class sprhsq extends sprxjq {
   public static final String spr_u203C_ = "prep";
   public byte[] spr_u201D_;
   public static final String spr_u2031_ = "prep";

   public sprhsq(sprelq sprelq, long i, long j, long k) {
      super(sprelq, i, j, k);
   }

   public sprhsq(sprxsq sprxsq) {
      super(sprxsq);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u232E__u252E_/* $VF was: spr⌮┮ */(byte[][] abyte, long[] along, long[] along1) {
      if (this.spr_u2447__u252E_/* $VF was: spr⑇┮ */()) {
         sprpdja sprpdja = new sprpdja();
         boolean flag = false /* VF: Semaphore variable */;

         sprpdja sprpdjax;
         label114: {
            try {
               flag = true;
               sprmnq a = new sprmnq(sprpdja, true);
               boolean flag1 = false /* VF: Semaphore variable */;

               try {
                  flag1 = true;
                  if (this.spr_u201D_ != null) {
                     a.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u201D_);
                  }

                  this.spr_u215E__u252E_/* $VF was: spr⅞┮ */(a, sprpdja, abyte, along, along1);
                  flag1 = false;
               } finally {
                  if (flag1) {
                     if (a != null) {
                        a.dispose();
                     }
                  }
               }

               if (a != null) {
                  sprpdjax = sprpdja;
                  a.dispose();
                  flag = false;
                  break label114;
               }

               flag = false;
            } finally {
               if (flag) {
                  if (sprpdja != null) {
                     sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            }

            sprpdjax = sprpdja;
         }

         if (sprpdjax != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            return;
         }
      } else {
         super.spr_u232E__u252E_/* $VF was: spr⌮┮ */(abyte, along, along1);
      }
   }
}
