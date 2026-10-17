package com.spire.presentation.packages;

public class sprgqy {
   private int spr_u201D_;
   private byte spr_u2031_;

   public sprgqy(int i, byte j) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(i != 5 && i != 6);
      if (i != 5 && i != 6) {
         this.spr_u201D_ = i;
         this.spr_u2031_ = (byte)j;
      } else {
         throw new IllegalArgumentException(
            sprmqba.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "eWA^\u0015BLFP\u0016VW[\u0011A\u0016WS\u0015sFUTFP\u0016\u001d\u0006M\u0003\u001c\u0016TXQ\u0016vZ\\S[BpEVWES\u0015\u001e\u0005N\u0003\u001f\u0015_[\u0016xeewa~|xsy\u0015EAD@UACGS\u001b;?fTDT[PBPD\u0015XT[P\f\u0015BLFP"
            )
         );
      }
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return (this.spr_u2583_/* $VF was: spr▃ */() & 7) << 13 & 65535 & 65535 | this.spr_u251E__u250F_/* $VF was: spr┞┏ */() & 0xFF & 0xFF;
   }

   public static sprgqy spr_u2593__u258B_/* $VF was: spr▓▋ */(int i) {
      int j = (i & 65535) >> 13;
      int k = (i & 65535) >> 8 & 31;
      int l = j & 65535;
      int i1 = k;
      int j1 = (byte)(i & 65535 & 0xFF & 0xFF);
      return l != 5 && l != 6 ? new sprgqy(l, (byte)j1) : new sprgpy(l, i1, (byte)j1);
   }

   public byte spr_u251E__u250F_/* $VF was: spr┞┏ */() {
      return this.spr_u2031_;
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public sprgqy(int i, byte j, boolean k) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = (byte)j;
   }

   @Override
   public String toString() {
      String s = sprxan.spr_u2156__u201C_/* $VF was: spr⅖“ */(
         "*\u000e?\u001c\u001b\u0015&\u0013\t\u0012<\t\u001d\b\f\t\u001a\u000f\nGO)\u0016\r\nGO\u0006_\u0000C]<\u0018\b\u0010\n\u0013\u001b\u000eU]\u0014L\u0012S"
      );
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = sprspy.spr_u2243_/* $VF was: spr≃ */(this.spr_u2583_/* $VF was: spr▃ */());
      aobject[1] = this.spr_u251E__u250F_/* $VF was: spr┞┏ */();
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }
}
