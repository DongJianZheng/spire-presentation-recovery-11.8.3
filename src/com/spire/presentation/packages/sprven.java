package com.spire.presentation.packages;

@sprtea
public class sprven {
   private static final int spr_u2026_ = 8192;
   private long spr_u203C_ = 4294967295L;
   private static long[] spr_u201D_;
   private long spr_u2031_;

   public int spr_u2550__u2504_/* $VF was: spr═┄ */(spreen spreen) {
      return this.spr_u2122__u2505_/* $VF was: spr™┅ */(spreen, null);
   }

      public int spr_u2122__u2505_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprurca recoveredValue3 = new com.spire.presentation.packages.sprurca((java.lang.String)((com.spire.presentation.packages.sprwvd.spr_u2156__u201C_((java.lang.String)(("z\tKAG\u000f^\u0014ZA]\u0015\\\u0004O\f\u000e\f[\u0012ZA@\u000eZAL\u0004\u000e\u000f[\rBO"))))));
         throw recoveredValue3;
      }
      byte[] recoveredValue4 = new byte[8192];
      byte[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 8192;
      ((com.spire.presentation.packages.sprven)(this)).spr_u2031_ = 0L;
      int recoveredValue7 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue6));
      int recoveredValue8 = recoveredValue7;
      joinrecoveredValue9: {
if (arg1 == null) {
         
         break joinrecoveredValue9;
      } else {
         ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue8));
         
         break joinrecoveredValue9;
      }
      }
      long recoveredValue12 = ((com.spire.presentation.packages.sprven)(this)).spr_u2031_;
      long recoveredValue13 = (long)(recoveredValue8);
      long recoveredValue14 = (recoveredValue12 + recoveredValue13);
      ((com.spire.presentation.packages.sprven)(this)).spr_u2031_ = recoveredValue14;
      int recoveredValue15 = (int)(recoveredValue8);
      int recoveredValue16 = (int)(recoveredValue8);
      looprecoveredValue17: while (true) {
         if (recoveredValue16 <= 0) {
            long recoveredValue18 = ((com.spire.presentation.packages.sprven)(this)).spr_u203C_;
            long recoveredValue19 = (recoveredValue18 & 4294967295L);
            long recoveredValue20 = (recoveredValue19 ^ -1L);
            int recoveredValue21 = (int)(recoveredValue20);
            return (int)(recoveredValue21);
         } else {
            ((com.spire.presentation.packages.sprven)(this)).spr_u2242__u2505_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue15));
            int recoveredValue22 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue6));
            int recoveredValue23 = recoveredValue22;
            joinrecoveredValue24: {
      if (arg1 == null) {
               
               break joinrecoveredValue24;
            } else {
               ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue23));
               
               break joinrecoveredValue24;
            }
            }
            long recoveredValue27 = ((com.spire.presentation.packages.sprven)(this)).spr_u2031_;
            long recoveredValue28 = (long)(recoveredValue23);
            long recoveredValue29 = (recoveredValue27 + recoveredValue28);
            ((com.spire.presentation.packages.sprven)(this)).spr_u2031_ = recoveredValue29;
            int recoveredValue30 = (int)(recoveredValue23);
            int recoveredValue31 = (int)(recoveredValue23);
            recoveredValue15 = recoveredValue30;
            recoveredValue16 = recoveredValue31;
            continue looprecoveredValue17;
         }
      }
   }


   public int spr_u2531__u2505_/* $VF was: spr┱┅ */() {
      return (int)(~(this.spr_u203C_ & 4294967295L));
   }

   static {
      long i = 3988292384L;
      long[] along = new long[256];
      boolean flag = true;
      spr_u201D_ = along;

      long j;
      for (long i1 = j = 0L; (i1 & 4294967295L) < 256L; i1 = ++j) {
         long l = j;
         long k;
         long j1 = k = 8L;

         while ((j1 & 4294967295L) > 0L) {
            long k1;
            if ((l & 4294967295L & 1L) == 1L) {
               l = (l & 4294967295L) >> 1 ^ i & 4294967295L;
               k1 = k;
            } else {
               l = (l & 4294967295L) >> 1;
               k1 = k;
            }

            j1 = k = k1 - 1L;
         }

         spr_u201D_[(int)j] = l;
      }
   }

   @sprtea
   public int spr_u2539__u2505_/* $VF was: spr┹┅ */(long i, byte j) {
      return (int)(spr_u201D_[(int)(i & 4294967295L ^ j & 0xFF) & 0xFF] & 4294967295L ^ (i & 4294967295L) >> 8);
   }

   public long spr_u2594__u2504_/* $VF was: spr▔┄ */() {
      return this.spr_u2031_;
   }

   public void spr_u2242__u2505_/* $VF was: spr≂┅ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprurca(
            sprlhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\n:B;\u0003+\u0003\u007f\u0000*\u00049\u0007-B2\u0017,\u0016\u007f\f0\u0016\u007f\u0000:B1\u00173\u000eq")
         );
      }

      int k;
      for (int i1 = k = 0; i1 < j; i1 = k) {
         int l = i + k;
         long j1 = (this.spr_u203C_ & 4294967295L) >> 8;
         long k1 = spr_u201D_[(int)(abyte[l] & 0xFF ^ this.spr_u203C_ & 4294967295L & 255L)];
         k++;
         this.spr_u203C_ = j1 ^ k1 & 4294967295L;
      }

      this.spr_u2031_ += j;
   }

   public int spr_u21C6__u2505_/* $VF was: spr⇆┅ */(int i, byte j) {
      return this.spr_u2539__u2505_/* $VF was: spr┹┅ */(i, (byte)j);
   }
}
