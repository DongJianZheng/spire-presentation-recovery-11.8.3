package com.spire.presentation.packages;

public class sprtpk implements sprbj {
   private byte[] spr_u2031_;

   

   public int spr_u2513__u21C7_/* $VF was: spr┓⇇ */() {
      return this.spr_u2031_.length;
   }

   

   public com.spire.presentation.packages.sprtpk spr_u25A4__u2444_() {
      com.spire.presentation.packages.sprtpk recoveredValue3 = new com.spire.presentation.packages.sprtpk((int)(((this.spr_u2031_).length)));
      com.spire.presentation.packages.sprtpk recoveredValue4 = recoveredValue3;
      byte[] recoveredValue5 = this.spr_u2031_;
      byte[] recoveredValue6 = recoveredValue4.spr_u2031_;
      com.spire.presentation.packages.sproze.spr_u2594__u222C_((byte[])(recoveredValue5), (byte[])(recoveredValue6));
      return (com.spire.presentation.packages.sprtpk)(recoveredValue4);
   }

   public void spr_u2556__u2444_/* $VF was: spr╖⑄ */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_.length != j) {
         throw new IllegalArgumentException("len");
      }

      System.arraycopy(this.spr_u2031_, 0, abyte, i, j);
   }

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u2031_;
   }


   public sprtpk(byte[] arg0, int arg1, int arg2) {
      this((int)(arg2));
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprtpk)(this)).spr_u2031_;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue0), (int)(0), (int)(arg2));
      return;
   }

   private sprtpk(int arg0) {
      super();
      byte[] recoveredValue0 = new byte[arg0];
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   public sprtpk(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      this((byte[])(arg0), (int)(0), (int)(recoveredValue0));
      return;
   }
}
