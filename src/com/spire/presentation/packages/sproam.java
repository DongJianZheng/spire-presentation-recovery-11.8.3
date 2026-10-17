package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;

public class sproam extends sprxam implements spreq {
   public static final int spr_u201C_ = 2;
   public int spr_u2018_;
   public byte[] spr_u2020_;
   public int spr_u2026_;
   public static final int spr_u203C_ = 1;
   public int spr_u201D_;
   public int spr_u2031_;

   public byte[] spr_u2533__u2476_/* $VF was: spr┳⑶ */() {
      return spr_u2522__u2476_/* $VF was: spr┢⑶ */(
         this.spr_u201D_/* $VF was: spr” */(), this.spr_u2018__u2500_/* $VF was: spr‘─ */(), this.spr_u2247__u2013_/* $VF was: spr≇– */(), this.spr_u233E__u00AC_/* $VF was: spr⌾¬ */()
      );
   }

   public int spr_u233E__u00AC_/* $VF was: spr⌾¬ */() {
      return this.spr_u201D_;
   }

   /** @deprecated */
   

   public static sproam spr_u233B__u2500_/* $VF was: spr⌻─ */() {
      return new sproam();
   }

   @Override
   public int spr_u2583_/* $VF was: spr▃ */() {
      return 18;
   }

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.write(this.spr_u201D_/* $VF was: spr” */());
      if (this.spr_u2026_ == 2) {
         sprjah.write(this.spr_u2031_);
         sprjah.write(this.spr_u2018_);
         sprjah.write(this.spr_u201D_);
         sprjah.write(this.spr_u2020_);
      }
   }

   public static com.spire.presentation.packages.sproam spr_u253D__u2476_(int arg0, int arg1, int arg2, byte[] arg3) {
      com.spire.presentation.packages.sproam recoveredValue1 = new com.spire.presentation.packages.sproam((int)(2), (int)(arg0), (int)(arg1), (int)(arg2), (byte[])(arg3));
      return (com.spire.presentation.packages.sproam)(recoveredValue1);
   }

   public static byte[] spr_u2522__u2476_/* $VF was: spr┢⑶ */(int i, int j, int k, int l) {
      byte[] abyte = new byte[5];
      boolean flag = true;
      abyte[0] = -46;
      abyte[1] = (byte)(i & 0xFF);
      abyte[2] = (byte)(j & 0xFF);
      abyte[3] = (byte)(k & 0xFF);
      abyte[4] = (byte)(l & 0xFF);
      return abyte;
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return sproze.spr_u2023__u201D_/* $VF was: spr‣” */(this.spr_u2020_, this.spr_u2020_.length);
   }

   

   public int spr_u2247__u2013_/* $VF was: spr≇– */() {
      return this.spr_u2018_;
   }

   public int spr_u2018__u2500_/* $VF was: spr‘─ */() {
      return this.spr_u2031_;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2026_;
   }


   public sproam() {
      super((com.spire.presentation.packages.sprmam)(null));
      this.spr_u2026_ = 1;
      return;
   }

   public sproam(com.spire.presentation.packages.sprmam arg0) throws java.io.IOException {
      super((com.spire.presentation.packages.sprmam)(arg0));
      int recoveredValue0 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
      this.spr_u2026_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sproam)(this)).spr_u2026_;
      if (recoveredValue1 != 2) {
         return;
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
         this.spr_u2031_ = recoveredValue2;
         int recoveredValue3 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
         this.spr_u2018_ = recoveredValue3;
         int recoveredValue4 = ((com.spire.presentation.packages.sprmam)(arg0)).read();
         this.spr_u201D_ = recoveredValue4;
         byte[] recoveredValue5 = new byte[32];
         this.spr_u2020_ = recoveredValue5;
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sproam)(this)).spr_u2020_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprmam)(arg0)).read((byte[])(recoveredValue6));
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sproam)(this)).spr_u2020_;
         int recoveredValue9 = recoveredValue8.length;
         if (!(recoveredValue7 == recoveredValue9)) {
            java.io.EOFException recoveredValue13 = new java.io.EOFException((java.lang.String)((com.spire.presentation.packages.sprqbz.spr_u2156__u201C_((java.lang.String)(("%\u0012\u0010\r\u0014\u0014\u0000\u0012\u0010@\u0010\u000e\u0011@\u001a\u0006U\u0013\u0001\u0012\u0010\u0001\u0018N"))))));
            throw recoveredValue13;
         }
         return;
      }
   }

   private sproam(int arg0, int arg1, int arg2, int arg3, byte[] arg4) {
      super((com.spire.presentation.packages.sprmam)(null));
      this.spr_u2026_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u2018_ = arg2;
      this.spr_u201D_ = arg3;
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg4));
      this.spr_u2020_ = recoveredValue0;
      return;
   }
}
