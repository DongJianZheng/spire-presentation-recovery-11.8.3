package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbhp;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprsjp;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxll;
@sprtea
public class sprbmp {
   private int[] spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public int[] spr_u2121__u251E_/* $VF was: spr℡┞ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2022__u2526_/* $VF was: spr•┦ */(int i) {
      if (i >= 0 && i <= this.spr_u2031_) {
         int j = this.spr_u203C_[i] - 1;
         int k;
         byte[] abyte1 = new byte[k = this.spr_u203C_[i + 1] - this.spr_u203C_[i]];
         byte b0 = 1;
         byte[] abyte = abyte1;

         int l;
         for (int i1 = l = 0; i1 < k; i1 = l) {
            int j1 = l;
            b0 = this.spr_u201D_[j + l];
            l++;
            abyte[j1] = b0;
         }

         return abyte;
      } else {
         throw new IllegalArgumentException(sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00005\"5=1$1\"t>5=1jt9:41("));
      }
   }

   public int spr_u2557__u2514_/* $VF was: spr╗└ */() {
      return this.spr_u201D_.length;
   }

   public void spr_u2476__u2526_/* $VF was: spr⑶┦ */(sprsjp sprsjp) {
      sprsjp.spr_u252E__u2526_/* $VF was: spr┮┦ */(this.spr_u2031_);
      if (this.spr_u2031_ != 0) {
         short short1 = spr_u2504__u2526_/* $VF was: spr┄┦ */(this.spr_u201D_.length);
         sprsjp.spr_u2019__u2526_/* $VF was: spr’┦ */(short1);
         sprsjp.spr_u2513__u2526_/* $VF was: spr┓┦ */(this.spr_u203C_, short1);
         sprsjp.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u201D_);
      }
   }

   

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return spr_u250D__u2526_/* $VF was: spr┍┦ */(this.spr_u2031_, this.spr_u201D_.length);
   }

   public static com.spire.presentation.packages.sprbmp spr_u2247__u2526_(com.spire.presentation.packages.sprbhp arg0) {
      com.spire.presentation.packages.sprbmp recoveredValue1 = new com.spire.presentation.packages.sprbmp();
      com.spire.presentation.packages.sprbmp recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u215B__u251E_();
      int recoveredValue4 = (recoveredValue3 & 65535);
      recoveredValue1.spr_u2031_ = recoveredValue4;
      int recoveredValue5 = recoveredValue1.spr_u2031_;
      if (recoveredValue5 != 0) {
         short recoveredValue6 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u2525__u2526_();
         short recoveredValue7 = recoveredValue6;
         int recoveredValue8 = recoveredValue2.spr_u2031_;
         int recoveredValue9 = (recoveredValue8 + 1);
         int[] recoveredValue10 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u252D__u2526_((short)(recoveredValue7), (int)(recoveredValue9));
         recoveredValue2.spr_u203C_ = recoveredValue10;
         int[] recoveredValue11 = recoveredValue2.spr_u203C_;
         int recoveredValue12 = recoveredValue2.spr_u2031_;
         int recoveredValue13 = recoveredValue11[recoveredValue12];
         int recoveredValue14 = (recoveredValue13 - 1);
         byte[] recoveredValue15 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u2046__u2514_((int)(recoveredValue14));
         recoveredValue2.spr_u201D_ = recoveredValue15;
         return (com.spire.presentation.packages.sprbmp)(recoveredValue2);
      } else {
         byte[] recoveredValue16 = new byte[0];
         recoveredValue2.spr_u201D_ = recoveredValue16;
         int[] recoveredValue17 = new int[0];
         recoveredValue2.spr_u203C_ = recoveredValue17;
         return (com.spire.presentation.packages.sprbmp)(recoveredValue2);
      }
   }

   public int spr_u2541__u2526_/* $VF was: spr╁┦ */() {
      return this.spr_u2031_;
   }

   public static int spr_u250D__u2526_/* $VF was: spr┍┦ */(int i, int j) {
      if (i == 0) {
         return 2;
      }

      short short1 = spr_u2504__u2526_/* $VF was: spr┄┦ */(j);
      return 3 + short1 * (i + 1) + j;
   }

   private static /* synthetic */ short spr_u2504__u2526_(int arg0) {
        int n = arg0 + 1;
        if (n < 256) {
            return 1;
        }
        if (n < 65536) {
            return 2;
        }
        if (n < 0x1000000) {
            return 3;
        }
        return 4;
    }


   public sprbmp(com.spire.presentation.packages.sprwvn arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
      if (!(recoveredValue0 != 0)) {
         byte[] recoveredValue1 = new byte[0];
         this.spr_u201D_ = recoveredValue1;
         int[] recoveredValue2 = new int[0];
         this.spr_u203C_ = recoveredValue2;
         this.spr_u2031_ = 0;
         return;
      }
      com.spire.presentation.packages.sprpdja recoveredValue4 = new com.spire.presentation.packages.sprpdja();
      com.spire.presentation.packages.sprpdja recoveredValue5 = recoveredValue4;
      int recoveredValue33;
      tryExitrecoveredValue6: {
try {
         int recoveredValue7 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
         this.spr_u2031_ = recoveredValue7;
         int recoveredValue8 = ((com.spire.presentation.packages.sprbmp)(this)).spr_u2031_;
         int recoveredValue9 = (recoveredValue8 + 1);
         int[] recoveredValue10 = new int[recoveredValue9];
         this.spr_u203C_ = recoveredValue10;
         int[] recoveredValue11 = ((com.spire.presentation.packages.sprbmp)(this)).spr_u203C_;
         recoveredValue11[0] = 1;
         int recoveredValue12 = 0;
         int recoveredValue13 = (int)(recoveredValue12);
         int recoveredValue14 = (int)(0);
         looprecoveredValue15: while (true) {
            int recoveredValue16 = ((com.spire.presentation.packages.sprbmp)(this)).spr_u2031_;
            if (recoveredValue14 >= recoveredValue16) {
               byte[] recoveredValue17 = ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u2584__u222B_();
               this.spr_u201D_ = recoveredValue17;
               recoveredValue33 = (int)(recoveredValue13);
               break tryExitrecoveredValue6;
            } else {
               java.lang.Object recoveredValue19 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue13));
               byte[] recoveredValue20 = (byte[])((java.lang.Object)(recoveredValue19));
               byte[] recoveredValue21 = (byte[])((java.lang.Object)(recoveredValue20));
               byte[] recoveredValue22 = recoveredValue21;
               int recoveredValue23 = recoveredValue22.length;
               ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u215F__u00A9_((byte[])(recoveredValue22), (int)(0), (int)(recoveredValue23));
               int[] recoveredValue24 = ((com.spire.presentation.packages.sprbmp)(this)).spr_u203C_;
               int recoveredValue25 = (recoveredValue13 + 1);
               long recoveredValue26 = ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u25A6_();
               int recoveredValue27 = (int)(recoveredValue26);
               int recoveredValue28 = (recoveredValue27 + 1);
               int recoveredValue29 = recoveredValue13 + (1);
               recoveredValue24[recoveredValue25] = recoveredValue28;
               int recoveredValue30 = (int)(recoveredValue29);
               int recoveredValue31 = (int)(recoveredValue29);
               recoveredValue13 = recoveredValue30;
               recoveredValue14 = recoveredValue31;
               continue looprecoveredValue15;
            }
         }
      } catch (java.lang.Throwable recoveredValue32) {
         if (recoveredValue5 == null) {
            throw recoveredValue32;
         } else {
            ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u222C__uFEFF__u2014_();
            throw recoveredValue32;
         }
      }
      }
      if (!(recoveredValue5 == null)) {
         ((com.spire.presentation.packages.sprpdja)(recoveredValue5)).spr_u222C__uFEFF__u2014_();
         return;
      }
      return;
   }

   private sprbmp() {
      super();
      return;
   }
}
