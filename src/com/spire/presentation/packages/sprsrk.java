package com.spire.presentation.packages;

public abstract class sprsrk extends sprcvk implements sprvv {
   private final sprmr spr_u2031_;

   public sprsrk(sprmr sprmr) {
      this.spr_u2031_ = sprmr;
   }

   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2031_;
   }

   public abstract byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte b0);

   @Override
   public final byte spr_u2536_/* $VF was: spr┶ */(byte i) {
      return this.spr_u00A7__u06E9_/* $VF was: spr§۩ */((byte)i);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      if (i + j > abyte.length) {
         throw new sprddl(sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0004W\u001fSJE\u001fA\fB\u0018\u0007\u001eH\u0005\u0007\u0019J\u000bK\u0006"));
      }

      if (k + j > abyte1.length) {
         throw new sprwjl(sprxrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("[J@OAK\u0014]AYRZF\u001f@P[\u001fGW[M@"));
      }

      int l = i;
      int i1 = i + j;
      int j1 = k;

      for (int k1 = l; k1 < i1; k1 = l) {
         int l1 = j1++;
         byte b0 = this.spr_u00A7__u06E9_/* $VF was: spr§۩ */(abyte[l]);
         l++;
         abyte1[l1] = b0;
      }

      return j;
   }
}
