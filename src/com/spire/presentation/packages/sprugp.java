package com.spire.presentation.packages;

@sprtea
public class sprugp extends sprudp {
   private sprrpp spr_u203C_ = new sprrpp();
   private byte[] spr_u201D_;
   @sprtea
   public static final int spr_u2031_ = Integer.MAX_VALUE;

   @sprtea
   public sprugp(byte[] abyte, spryqo spryqo) {
      super(abyte.length, spryqo);
      byte[] abyte1 = new byte[7168 + abyte.length];
      boolean flag = true;
      this.spr_u201D_ = abyte1;
      System.arraycopy(this.spr_u06E9__u2525_/* $VF was: spr۩┥ */(), 0, this.spr_u201D_, 0, this.spr_u06E9__u2525_/* $VF was: spr۩┥ */().length);
      System.arraycopy(abyte, 0, this.spr_u201D_, 7168, abyte.length);

      int i;
      for (int j = i = 1; j < 7168; j = i) {
         this.spr_u2446__u251E_/* $VF was: spr⑆┞ */(i++);
      }
   }

      public void spr_u2500__u2525_(int arg0, com.spire.presentation.packages.sprgep arg1, com.spire.presentation.packages.sprgep arg2) {
      com.spire.presentation.packages.sprrpp recoveredValue0 = ((com.spire.presentation.packages.sprugp)(this)).spr_u2553__u2525_();
      java.lang.Object recoveredValue1 = ((com.spire.presentation.packages.sprrpp)(recoveredValue0)).spr_u2534_((int)(arg0));
      joinrecoveredValue2: {
if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(arg2))) {
         joinrecoveredValue3: {
   if (arg1 == null) {
            
            break joinrecoveredValue3;
         } else {
            ((com.spire.presentation.packages.sprgep)(arg1)).spr_u2557__u2526_((com.spire.presentation.packages.sprgep)(null));
            
            break joinrecoveredValue3;
         }
         }
         
         break joinrecoveredValue2;
      } else {
         com.spire.presentation.packages.sprrpp recoveredValue7 = ((com.spire.presentation.packages.sprugp)(this)).spr_u2553__u2525_();
         boolean recoveredValue8 = ((com.spire.presentation.packages.sprrpp)(recoveredValue7)).spr_u258B__u2514_((int)(arg0));
         
         break joinrecoveredValue2;
      }
      }
      com.spire.presentation.packages.sprgep recoveredValue10 = arg2;
      com.spire.presentation.packages.sprgep recoveredValue11 = (com.spire.presentation.packages.sprgep)(recoveredValue10);
      com.spire.presentation.packages.sprgep recoveredValue12 = (com.spire.presentation.packages.sprgep)(recoveredValue10);
      looprecoveredValue13: while (true) {
         if (recoveredValue12 == null) {
            return;
         } else {
            com.spire.presentation.packages.sprgep recoveredValue14 = recoveredValue11;
            com.spire.presentation.packages.sprgep recoveredValue15 = ((com.spire.presentation.packages.sprgep)(recoveredValue11)).spr_u215A__u2506_();
            com.spire.presentation.packages.sprgep recoveredValue16 = recoveredValue15;
            ((com.spire.presentation.packages.sprgep)(recoveredValue14)).spr_u2557__u2526_((com.spire.presentation.packages.sprgep)(null));
            com.spire.presentation.packages.sprgep recoveredValue17 = (com.spire.presentation.packages.sprgep)(recoveredValue16);
            com.spire.presentation.packages.sprgep recoveredValue18 = (com.spire.presentation.packages.sprgep)(recoveredValue15);
            recoveredValue11 = recoveredValue17;
            recoveredValue12 = recoveredValue18;
            continue looprecoveredValue13;
         }
      }
   }


   @sprtea
   public sprrpp spr_u2553__u2525_/* $VF was: spr╓┥ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public int spr_u25A1__u2525_/* $VF was: spr□┥ */(int i) {
      return (this.spr_u201D_[i] & 0xFF) << 8 | this.spr_u201D_[i + 1] & 0xFF;
   }

   @sprtea
   public byte spr_u2521__u2525_/* $VF was: spr┡┥ */(int i) {
      return this.spr_u201D_[i];
   }

   @sprtea
   public void spr_u2446__u251E_/* $VF was: spr⑆┞ */(int i) {
      if (i >= 1) {
         byte b0 = this.spr_u201D_[i];
         int j = (this.spr_u201D_[i - 1] & 255 & 65535) << 8 | b0 & 255;
         sprgep sprgep = new sprgep(i - 1, (sprgep)this.spr_u2553__u2525_/* $VF was: spr╓┥ */().spr_u2534_/* $VF was: spr┴ */(j));
         this.spr_u2553__u2525_/* $VF was: spr╓┥ */().spr_u222F__u2506_/* $VF was: spr∯┆ */(j, sprgep);
      }
   }

   @sprtea
   public int spr_u2030__u251E_/* $VF was: spr‰┞ */(int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = ++l) {
         byte b0 = this.spr_u201D_[i];
         i++;
         byte b1 = this.spr_u201D_[j];
         j++;
         if (b0 != b1) {
            return l;
         }
      }

      return l;
   }
}
