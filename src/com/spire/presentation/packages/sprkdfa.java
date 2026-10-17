package com.spire.presentation.packages;

public class sprkdfa {
   private static final int spr_u2026_ = 8192;
   private long spr_u203C_;
   private static final long[] spr_u201D_;
   private long spr_u2031_ = 4294967295L;

   public int spr_u2550__u2504_/* $VF was: spr═┄ */(spreen spreen) {
      return this.spr_u2122__u2505_/* $VF was: spr™┅ */(spreen, null);
   }

      public int spr_u2122__u2505_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprquha recoveredValue3 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprvof.spr_u2156__u201C_((java.lang.String)(("E\u001ek\u0001t\u0014u\u0002i\u0003C\te\u0014v\u0005o\u001ehK&%n\u0014&\u0018h\u0001s\u0005&\u0002r\u0003c\u0010kQk\u0004u\u0005&\u001fi\u0005&\u0013cQh\u0004j\u001d("))))));
         throw recoveredValue3;
      }
      byte[] recoveredValue4 = new byte[8192];
      byte[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 8192;
      ((com.spire.presentation.packages.sprkdfa)(this)).spr_u203C_ = 0L;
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
      long recoveredValue12 = ((com.spire.presentation.packages.sprkdfa)(this)).spr_u203C_;
      long recoveredValue13 = (long)(recoveredValue8);
      long recoveredValue14 = (recoveredValue12 + recoveredValue13);
      ((com.spire.presentation.packages.sprkdfa)(this)).spr_u203C_ = recoveredValue14;
      int recoveredValue15 = (int)(recoveredValue8);
      int recoveredValue16 = (int)(recoveredValue8);
      looprecoveredValue17: while (true) {
         if (recoveredValue16 <= 0) {
            long recoveredValue18 = ((com.spire.presentation.packages.sprkdfa)(this)).spr_u2031_;
            java.lang.Long recoveredValue19 = java.lang.Long.valueOf((long)(recoveredValue18));
            long recoveredValue20 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue19), (int)(10));
            long recoveredValue21 = (recoveredValue20 ^ -1L);
            java.lang.Long recoveredValue22 = java.lang.Long.valueOf((long)(recoveredValue21));
            int recoveredValue23 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue22), (int)(10));
            return (int)(recoveredValue23);
         } else {
            ((com.spire.presentation.packages.sprkdfa)(this)).spr_u2242__u2505_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue15));
            int recoveredValue24 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2586__u00AC_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue6));
            int recoveredValue25 = recoveredValue24;
            joinrecoveredValue26: {
      if (arg1 == null) {
               
               break joinrecoveredValue26;
            } else {
               ((com.spire.presentation.packages.spreen)(arg1)).spr_u215F__u00A9_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue25));
               
               break joinrecoveredValue26;
            }
            }
            long recoveredValue29 = ((com.spire.presentation.packages.sprkdfa)(this)).spr_u203C_;
            long recoveredValue30 = (long)(recoveredValue25);
            long recoveredValue31 = (recoveredValue29 + recoveredValue30);
            ((com.spire.presentation.packages.sprkdfa)(this)).spr_u203C_ = recoveredValue31;
            int recoveredValue32 = (int)(recoveredValue25);
            int recoveredValue33 = (int)(recoveredValue25);
            recoveredValue15 = recoveredValue32;
            recoveredValue16 = recoveredValue33;
            continue looprecoveredValue17;
         }
      }
   }


   static {
      long i = 3988292384L;
      long[] along = new long[256];
      boolean flag = true;
      spr_u201D_ = along;

      long j;
      for (long i1 = j = 0L; spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i1, 10) < 256L; i1 = ++j) {
         long l = j;
         long k;
         long j1 = k = 8L;

         while (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(j1, 10) > 0L) {
            long k1;
            if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(l, 10) & 1L, 10) == 1L) {
               l = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                  spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(l, 10) >> 1, 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10), 10
               );
               k1 = k;
            } else {
               l = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(l, 10) >> 1, 10);
               k1 = k;
            }

            j1 = k = k1 - 1L;
         }

         spr_u201D_[(int)j] = l;
      }
   }

   public int spr_u2531__u2505_/* $VF was: spr┱┅ */() {
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(~spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2031_, 10), 10);
   }

   public long spr_u2594__u2504_/* $VF was: spr▔┄ */() {
      return this.spr_u203C_;
   }

   public int spr_u2539__u2505_/* $VF was: spr┹┅ */(long i, byte j) {
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(
         spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
               spr_u201D_[(int)spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(
                  spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(Byte.valueOf((byte)j), 6), 10)
                     & 255L,
                  10
               )],
               10
            )
            ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) >> 8, 10),
         10
      );
   }

   public void spr_u2242__u2505_/* $VF was: spr≂┅ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprquha(
            sprxbc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ".!\u0000>\u001f+\u001e=\u0002<(6\u000e+\u001d:\u0004!\u0003tM\u001a\u0005+M*\f:\fn\u000f;\u000b(\b<M#\u0018=\u0019n\u0003!\u0019n\u000f+M \u0018\"\u0001`"
            )
         );
      }

      int k;
      for (int i1 = k = 0; i1 < j; i1 = k) {
         int l = i + k;
         long j1 = this.spr_u2031_ >> 8;
         int k1 = (int)(abyte[l] & 0xFF ^ this.spr_u2031_ & 255L);
         k++;
         this.spr_u2031_ = j1 ^ spr_u201D_[k1];
      }

      this.spr_u203C_ += j;
   }

   public int spr_u21C6__u2505_/* $VF was: spr⇆┅ */(int i, byte j) {
      return this.spr_u2539__u2505_/* $VF was: spr┹┅ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 9), (byte)j);
   }
}
