package com.spire.presentation.packages;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

public final class sprkvp implements sprrca {
   private static final byte spr_u2021_ = 1;
   private final spriwp spr_u2022_;
   private int spr_u00AE_ = 0;
   private static final byte spr_u00A9_ = 3;
   private final Inflater spr_u2019_;
   private static final byte spr_u00B6_ = 0;
   private static final byte spr_u201C_ = 2;
   private static final byte spr_u2018_ = 2;
   private static final byte spr_u2020_ = 1;
   private static final byte spr_u2026_ = 4;
   private static final byte spr_u203C_ = 3;
   private final sprsia spr_u201D_;
   private final CRC32 spr_u2031_ = new CRC32();

   @Override
   public long spr_u251F__u00A9_(com.spire.presentation.packages.sprhrp arg0, long arg1) throws java.io.IOException {
      int recoveredValue0 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
      if (!(recoveredValue0 >= 0)) {
         java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdih.spr_u2156__u201C_((java.lang.String)(("@]VAaKWJV\u0004\u001e\u0004\u0012\u001e\u0002"))))))))).append((long)(arg1))))).toString())));
         throw recoveredValue9;
      }
      int recoveredValue10 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
      if (!(recoveredValue10 != 0)) {
         return (long)(0L);
      }
      int recoveredValue11 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_;
      if (recoveredValue11 != 0) {
         int recoveredValue12 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_;
         if (recoveredValue12 != 1) {
            int recoveredValue13 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_;
            if (recoveredValue13 != 2) {
               return (long)(-1L);
            } else {
               this.spr_u258E__u2536_();
               ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_ = 3;
               com.spire.presentation.packages.sprsia recoveredValue14 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
               boolean recoveredValue15 = ((com.spire.presentation.packages.sprsia)(recoveredValue14)).spr_u2550__u00A9_();
               if (!((recoveredValue15 ? 1 : 0) != 0)) {
                  java.io.IOException recoveredValue19 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sproxl.spr_u2156__u201C_((java.lang.String)(("E\rK\u0007\u0002\u0011K\u0019K\u0004J\u0012FWU\u001eV\u001fM\u0002VWG\u000fJ\u0016W\u0004V\u001eL\u0010\u0002\u0004M\u0002P\u0014G"))))));
                  throw recoveredValue19;
               }
               return (long)(-1L);
            }
         } else {
            long recoveredValue20 = ((com.spire.presentation.packages.sprhrp)(arg0)).spr_u2031_;
            long recoveredValue21 = recoveredValue20;
            com.spire.presentation.packages.spriwp recoveredValue22 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2022_;
            long recoveredValue23 = ((com.spire.presentation.packages.spriwp)(recoveredValue22)).spr_u251F__u00A9_((com.spire.presentation.packages.sprhrp)(arg0), (long)(arg1));
            long recoveredValue24 = recoveredValue23;
            int recoveredValue25 = (recoveredValue23 > -1L ? 1 : recoveredValue23 == -1L ? 0 : -1);
            if (!(recoveredValue25 == 0)) {
               this.spr_u2524__u2536_((com.spire.presentation.packages.sprhrp)(arg0), (long)(recoveredValue21), (long)(recoveredValue24));
               return (long)(recoveredValue24);
            }
            ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_ = 2;
            int recoveredValue26 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_;
            if (recoveredValue26 != 2) {
               return (long)(-1L);
            } else {
               this.spr_u258E__u2536_();
               ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_ = 3;
               com.spire.presentation.packages.sprsia recoveredValue27 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
               boolean recoveredValue28 = ((com.spire.presentation.packages.sprsia)(recoveredValue27)).spr_u2550__u00A9_();
               if (!((recoveredValue28 ? 1 : 0) != 0)) {
                  java.io.IOException recoveredValue32 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sproxl.spr_u2156__u201C_((java.lang.String)(("E\rK\u0007\u0002\u0011K\u0019K\u0004J\u0012FWU\u001eV\u001fM\u0002VWG\u000fJ\u0016W\u0004V\u001eL\u0010\u0002\u0004M\u0002P\u0014G"))))));
                  throw recoveredValue32;
               }
               return (long)(-1L);
            }
         }
      } else {
         this.spr_u2586__u252B_();
         ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_ = 1;
         int recoveredValue33 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_;
         if (recoveredValue33 != 1) {
            int recoveredValue34 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_;
            if (recoveredValue34 != 2) {
               return (long)(-1L);
            } else {
               this.spr_u258E__u2536_();
               ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_ = 3;
               com.spire.presentation.packages.sprsia recoveredValue35 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
               boolean recoveredValue36 = ((com.spire.presentation.packages.sprsia)(recoveredValue35)).spr_u2550__u00A9_();
               if (!((recoveredValue36 ? 1 : 0) != 0)) {
                  java.io.IOException recoveredValue40 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sproxl.spr_u2156__u201C_((java.lang.String)(("E\rK\u0007\u0002\u0011K\u0019K\u0004J\u0012FWU\u001eV\u001fM\u0002VWG\u000fJ\u0016W\u0004V\u001eL\u0010\u0002\u0004M\u0002P\u0014G"))))));
                  throw recoveredValue40;
               }
               return (long)(-1L);
            }
         } else {
            long recoveredValue41 = ((com.spire.presentation.packages.sprhrp)(arg0)).spr_u2031_;
            long recoveredValue42 = recoveredValue41;
            com.spire.presentation.packages.spriwp recoveredValue43 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2022_;
            long recoveredValue44 = ((com.spire.presentation.packages.spriwp)(recoveredValue43)).spr_u251F__u00A9_((com.spire.presentation.packages.sprhrp)(arg0), (long)(arg1));
            long recoveredValue45 = recoveredValue44;
            int recoveredValue46 = (recoveredValue44 > -1L ? 1 : recoveredValue44 == -1L ? 0 : -1);
            if (!(recoveredValue46 == 0)) {
               this.spr_u2524__u2536_((com.spire.presentation.packages.sprhrp)(arg0), (long)(recoveredValue42), (long)(recoveredValue45));
               return (long)(recoveredValue45);
            }
            ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_ = 2;
            int recoveredValue47 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_;
            if (recoveredValue47 != 2) {
               return (long)(-1L);
            } else {
               this.spr_u258E__u2536_();
               ((com.spire.presentation.packages.sprkvp)(this)).spr_u00AE_ = 3;
               com.spire.presentation.packages.sprsia recoveredValue48 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
               boolean recoveredValue49 = ((com.spire.presentation.packages.sprsia)(recoveredValue48)).spr_u2550__u00A9_();
               if (!((recoveredValue49 ? 1 : 0) != 0)) {
                  java.io.IOException recoveredValue53 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sproxl.spr_u2156__u201C_((java.lang.String)(("E\rK\u0007\u0002\u0011K\u0019K\u0004J\u0012FWU\u001eV\u001fM\u0002VWG\u000fJ\u0016W\u0004V\u001eL\u0010\u0002\u0004M\u0002P\u0014G"))))));
                  throw recoveredValue53;
               }
               return (long)(-1L);
            }
         }
      }
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u201D_.spr_u2527__u00A9_/* $VF was: spr┧© */();
   }

   public sprkvp(sprrca sprrca) {
      if (sprrca == null) {
         throw new IllegalArgumentException(sprdih.spr_u2156__u201C_/* $VF was: spr⅖“ */("WMQPGG\u0004\u001f\u0019\u0002JWHN"));
      }

      this.spr_u2019_ = new Inflater(true);
      this.spr_u201D_ = sprvwp.spr_u2021__u2535_/* $VF was: spr‡┵ */(sprrca);
      this.spr_u2022_ = new spriwp(this.spr_u201D_, this.spr_u2019_);
   }

   @Override
   public void close() throws IOException {
      this.spr_u2022_.close();
   }

   private void spr_u258E__u2536_() throws java.io.IOException {
      java.lang.String recoveredValue0 = "k$k-g";
      java.lang.String recoveredValue1 = "ava";
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprdih.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprsia recoveredValue3 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprsia)(recoveredValue3)).spr_u2525__u00A9_();
      java.util.zip.CRC32 recoveredValue5 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2031_;
      long recoveredValue6 = ((java.util.zip.CRC32)(recoveredValue5)).getValue();
      int recoveredValue7 = (int)(recoveredValue6);
      this.spr_u06E9__u2536_((java.lang.String)(recoveredValue2), (int)(recoveredValue4), (int)(recoveredValue7));
      java.lang.String recoveredValue8 = com.spire.presentation.packages.sproxl.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprsia recoveredValue9 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprsia)(recoveredValue9)).spr_u2525__u00A9_();
      java.util.zip.Inflater recoveredValue11 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2019_;
      int recoveredValue12 = ((java.util.zip.Inflater)(recoveredValue11)).getTotalOut();
      this.spr_u06E9__u2536_((java.lang.String)(recoveredValue8), (int)(recoveredValue10), (int)(recoveredValue12));
      return;
   }

   private void spr_u2524__u2536_(com.spire.presentation.packages.sprhrp arg0, long arg1, long arg2) {
      com.spire.presentation.packages.sprdwp recoveredValue0 = ((com.spire.presentation.packages.sprhrp)(arg0)).spr_u201D_;
      com.spire.presentation.packages.sprdwp recoveredValue1 = recoveredValue0;
      long recoveredValue2 = (long)(arg1);
      com.spire.presentation.packages.sprdwp recoveredValue3 = (com.spire.presentation.packages.sprdwp)(recoveredValue1);
      long recoveredValue4 = (long)(arg1);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprdwp)(recoveredValue3)).spr_u201C_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprdwp)(recoveredValue3)).spr_u2020_;
         int recoveredValue8 = (recoveredValue6 - recoveredValue7);
         long recoveredValue9 = (long)(recoveredValue8);
         int recoveredValue10 = (recoveredValue4 > recoveredValue9 ? 1 : recoveredValue4 == recoveredValue9 ? 0 : -1);
         if (recoveredValue10 < 0) {
            long recoveredValue11 = (long)(recoveredValue2);
            long recoveredValue12 = (long)(arg2);
            com.spire.presentation.packages.sprdwp recoveredValue13 = (com.spire.presentation.packages.sprdwp)(recoveredValue3);
            long recoveredValue14 = (long)(arg2);
            looprecoveredValue15: while (true) {
               int recoveredValue16 = (recoveredValue14 > 0L ? 1 : recoveredValue14 == 0L ? 0 : -1);
               if (recoveredValue16 <= 0) {
                  return;
               } else {
                  int recoveredValue17 = ((com.spire.presentation.packages.sprdwp)(recoveredValue13)).spr_u2020_;
                  long recoveredValue18 = (long)(recoveredValue17);
                  long recoveredValue19 = (recoveredValue18 + recoveredValue11);
                  int recoveredValue20 = (int)(recoveredValue19);
                  int recoveredValue21 = recoveredValue20;
                  int recoveredValue22 = ((com.spire.presentation.packages.sprdwp)(recoveredValue13)).spr_u201C_;
                  int recoveredValue23 = (recoveredValue22 - recoveredValue21);
                  long recoveredValue24 = (long)(recoveredValue23);
                  long recoveredValue25 = java.lang.Math.min((long)(recoveredValue24), (long)(recoveredValue12));
                  int recoveredValue26 = (int)(recoveredValue25);
                  int recoveredValue27 = recoveredValue26;
                  java.util.zip.CRC32 recoveredValue28 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2031_;
                  byte[] recoveredValue29 = ((com.spire.presentation.packages.sprdwp)(recoveredValue13)).spr_u2026_;
                  ((java.util.zip.CRC32)(recoveredValue28)).update((byte[])(recoveredValue29), (int)(recoveredValue21), (int)(recoveredValue27));
                  long recoveredValue30 = (long)(recoveredValue27);
                  long recoveredValue31 = (recoveredValue12 - recoveredValue30);
                  long recoveredValue32 = recoveredValue31;
                  long recoveredValue33 = 0L;
                  com.spire.presentation.packages.sprdwp recoveredValue34 = ((com.spire.presentation.packages.sprdwp)(recoveredValue13)).spr_u2018_;
                  com.spire.presentation.packages.sprdwp recoveredValue35 = recoveredValue34;
                  long recoveredValue36 = (long)(recoveredValue33);
                  long recoveredValue37 = (long)(recoveredValue32);
                  com.spire.presentation.packages.sprdwp recoveredValue38 = (com.spire.presentation.packages.sprdwp)(recoveredValue35);
                  long recoveredValue39 = (long)(recoveredValue32);
                  recoveredValue11 = recoveredValue36;
                  recoveredValue12 = recoveredValue37;
                  recoveredValue13 = recoveredValue38;
                  recoveredValue14 = recoveredValue39;
                  continue looprecoveredValue15;
               }
            }
         } else {
            int recoveredValue40 = ((com.spire.presentation.packages.sprdwp)(recoveredValue3)).spr_u201C_;
            int recoveredValue41 = ((com.spire.presentation.packages.sprdwp)(recoveredValue3)).spr_u2020_;
            int recoveredValue42 = (recoveredValue40 - recoveredValue41);
            long recoveredValue43 = (long)(recoveredValue42);
            long recoveredValue44 = (recoveredValue2 - recoveredValue43);
            long recoveredValue45 = recoveredValue44;
            com.spire.presentation.packages.sprdwp recoveredValue46 = ((com.spire.presentation.packages.sprdwp)(recoveredValue3)).spr_u2018_;
            com.spire.presentation.packages.sprdwp recoveredValue47 = recoveredValue46;
            long recoveredValue48 = (long)(recoveredValue45);
            com.spire.presentation.packages.sprdwp recoveredValue49 = (com.spire.presentation.packages.sprdwp)(recoveredValue47);
            long recoveredValue50 = (long)(recoveredValue45);
            recoveredValue2 = recoveredValue48;
            recoveredValue3 = recoveredValue49;
            recoveredValue4 = recoveredValue50;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u2586__u252B_() throws java.io.IOException {
      com.spire.presentation.packages.sprsia recoveredValue0 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprsia)(recoveredValue0)).spr_u2590__u00AC_((long)(10L));
      com.spire.presentation.packages.sprsia recoveredValue1 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
      com.spire.presentation.packages.sprhrp recoveredValue2 = ((com.spire.presentation.packages.sprsia)(recoveredValue1)).spr_u2476__u00AC_();
      byte recoveredValue3 = ((com.spire.presentation.packages.sprhrp)(recoveredValue2)).spr_u258E__u252B_((long)(3L));
      byte recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (recoveredValue3 >> 1);
      int recoveredValue6 = (recoveredValue5 & 1);
      int recoveredValue10;
      joinrecoveredValue7: {
if (recoveredValue6 != 1) {
         recoveredValue10 = (int)(0);
         break joinrecoveredValue7;
      } else {
         recoveredValue10 = (int)(1);
         break joinrecoveredValue7;
      }
      }
      int recoveredValue11 = recoveredValue10;
      joinrecoveredValue12: {
if (recoveredValue11 == 0) {
         
         break joinrecoveredValue12;
      } else {
         com.spire.presentation.packages.sprsia recoveredValue14 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
         com.spire.presentation.packages.sprhrp recoveredValue15 = ((com.spire.presentation.packages.sprsia)(recoveredValue14)).spr_u2476__u00AC_();
         this.spr_u2524__u2536_((com.spire.presentation.packages.sprhrp)(recoveredValue15), (long)(0L), (long)(10L));
         
         break joinrecoveredValue12;
      }
      }
      com.spire.presentation.packages.sprsia recoveredValue17 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
      short recoveredValue18 = ((com.spire.presentation.packages.sprsia)(recoveredValue17)).spr_u2592__u00AE_();
      short recoveredValue19 = recoveredValue18;
      java.lang.String recoveredValue20 = "mf\u0015k`\u0010";
      java.lang.String recoveredValue21 = com.spire.presentation.packages.sprdih.spr_u2156__u201C_((java.lang.String)(recoveredValue20));
      this.spr_u06E9__u2536_((java.lang.String)(recoveredValue21), (int)(8075), (int)(recoveredValue19));
      com.spire.presentation.packages.sprsia recoveredValue22 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprsia)(recoveredValue22)).spr_u21A1__uFEFF__u2014_((long)(8L));
      int recoveredValue23 = (recoveredValue4 >> 2);
      int recoveredValue24 = (recoveredValue23 & 1);
      joinrecoveredValue25: {
if (recoveredValue24 != 1) {
         
         break joinrecoveredValue25;
      } else {
         com.spire.presentation.packages.sprsia recoveredValue27 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprsia)(recoveredValue27)).spr_u2590__u00AC_((long)(2L));
         joinrecoveredValue28: {
   if (recoveredValue11 == 0) {
            
            break joinrecoveredValue28;
         } else {
            com.spire.presentation.packages.sprsia recoveredValue30 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
            com.spire.presentation.packages.sprhrp recoveredValue31 = ((com.spire.presentation.packages.sprsia)(recoveredValue30)).spr_u2476__u00AC_();
            this.spr_u2524__u2536_((com.spire.presentation.packages.sprhrp)(recoveredValue31), (long)(0L), (long)(2L));
            
            break joinrecoveredValue28;
         }
         }
         com.spire.presentation.packages.sprsia recoveredValue33 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
         com.spire.presentation.packages.sprhrp recoveredValue34 = ((com.spire.presentation.packages.sprsia)(recoveredValue33)).spr_u2476__u00AC_();
         short recoveredValue35 = ((com.spire.presentation.packages.sprhrp)(recoveredValue34)).spr_u2503__u00A9_();
         short recoveredValue36 = recoveredValue35;
         com.spire.presentation.packages.sprsia recoveredValue37 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
         long recoveredValue38 = (long)(recoveredValue36);
         ((com.spire.presentation.packages.sprsia)(recoveredValue37)).spr_u2590__u00AC_((long)(recoveredValue38));
         joinrecoveredValue39: {
   if (recoveredValue11 == 0) {
            
            break joinrecoveredValue39;
         } else {
            com.spire.presentation.packages.sprsia recoveredValue41 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
            com.spire.presentation.packages.sprhrp recoveredValue42 = ((com.spire.presentation.packages.sprsia)(recoveredValue41)).spr_u2476__u00AC_();
            long recoveredValue43 = (long)(recoveredValue36);
            this.spr_u2524__u2536_((com.spire.presentation.packages.sprhrp)(recoveredValue42), (long)(0L), (long)(recoveredValue43));
            
            break joinrecoveredValue39;
         }
         }
         com.spire.presentation.packages.sprsia recoveredValue45 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
         long recoveredValue46 = (long)(recoveredValue36);
         ((com.spire.presentation.packages.sprsia)(recoveredValue45)).spr_u21A1__uFEFF__u2014_((long)(recoveredValue46));
         
         break joinrecoveredValue25;
      }
      }
      int recoveredValue48 = (recoveredValue4 >> 3);
      int recoveredValue49 = (recoveredValue48 & 1);
      if (recoveredValue49 != 1) {
         int recoveredValue50 = (recoveredValue4 >> 4);
         int recoveredValue51 = (recoveredValue50 & 1);
         if (recoveredValue51 != 1) {
            joinrecoveredValue52: {
      if (recoveredValue11 == 0) {
               
               break joinrecoveredValue52;
            } else {
               java.lang.String recoveredValue54 = "d?a%a";
               java.lang.String recoveredValue55 = com.spire.presentation.packages.sproxl.spr_u2156__u201C_((java.lang.String)(recoveredValue54));
               com.spire.presentation.packages.sprsia recoveredValue56 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
               short recoveredValue57 = ((com.spire.presentation.packages.sprsia)(recoveredValue56)).spr_u2503__u00A9_();
               java.util.zip.CRC32 recoveredValue58 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2031_;
               long recoveredValue59 = ((java.util.zip.CRC32)(recoveredValue58)).getValue();
               int recoveredValue60 = (int)(recoveredValue59);
               short recoveredValue61 = (short)(recoveredValue60);
               this.spr_u06E9__u2536_((java.lang.String)(recoveredValue55), (int)(recoveredValue57), (int)(recoveredValue61));
               java.util.zip.CRC32 recoveredValue62 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2031_;
               ((java.util.zip.CRC32)(recoveredValue62)).reset();
               
               break joinrecoveredValue52;
            }
            }
            return;
         } else {
            com.spire.presentation.packages.sprsia recoveredValue64 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
            long recoveredValue65 = ((com.spire.presentation.packages.sprsia)(recoveredValue64)).spr_u253A__u00AE_((byte)((byte)(0)));
            long recoveredValue66 = recoveredValue65;
            int recoveredValue67 = (recoveredValue65 > -1L ? 1 : recoveredValue65 == -1L ? 0 : -1);
            if (!(recoveredValue67 != 0)) {
               java.io.EOFException recoveredValue69 = new java.io.EOFException();
               throw recoveredValue69;
            }
            joinrecoveredValue70: {
      if (recoveredValue11 == 0) {
               
               break joinrecoveredValue70;
            } else {
               com.spire.presentation.packages.sprsia recoveredValue72 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
               com.spire.presentation.packages.sprhrp recoveredValue73 = ((com.spire.presentation.packages.sprsia)(recoveredValue72)).spr_u2476__u00AC_();
               long recoveredValue74 = (recoveredValue66 + 1L);
               this.spr_u2524__u2536_((com.spire.presentation.packages.sprhrp)(recoveredValue73), (long)(0L), (long)(recoveredValue74));
               
               break joinrecoveredValue70;
            }
            }
            com.spire.presentation.packages.sprsia recoveredValue76 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
            long recoveredValue77 = (recoveredValue66 + 1L);
            ((com.spire.presentation.packages.sprsia)(recoveredValue76)).spr_u21A1__uFEFF__u2014_((long)(recoveredValue77));
            joinrecoveredValue78: {
      if (recoveredValue11 == 0) {
               
               break joinrecoveredValue78;
            } else {
               java.lang.String recoveredValue80 = "d?a%a";
               java.lang.String recoveredValue81 = com.spire.presentation.packages.sproxl.spr_u2156__u201C_((java.lang.String)(recoveredValue80));
               com.spire.presentation.packages.sprsia recoveredValue82 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
               short recoveredValue83 = ((com.spire.presentation.packages.sprsia)(recoveredValue82)).spr_u2503__u00A9_();
               java.util.zip.CRC32 recoveredValue84 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2031_;
               long recoveredValue85 = ((java.util.zip.CRC32)(recoveredValue84)).getValue();
               int recoveredValue86 = (int)(recoveredValue85);
               short recoveredValue87 = (short)(recoveredValue86);
               this.spr_u06E9__u2536_((java.lang.String)(recoveredValue81), (int)(recoveredValue83), (int)(recoveredValue87));
               java.util.zip.CRC32 recoveredValue88 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2031_;
               ((java.util.zip.CRC32)(recoveredValue88)).reset();
               
               break joinrecoveredValue78;
            }
            }
            return;
         }
      } else {
         com.spire.presentation.packages.sprsia recoveredValue90 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
         long recoveredValue91 = ((com.spire.presentation.packages.sprsia)(recoveredValue90)).spr_u253A__u00AE_((byte)((byte)(0)));
         long recoveredValue92 = recoveredValue91;
         int recoveredValue93 = (recoveredValue91 > -1L ? 1 : recoveredValue91 == -1L ? 0 : -1);
         if (!(recoveredValue93 != 0)) {
            java.io.EOFException recoveredValue95 = new java.io.EOFException();
            throw recoveredValue95;
         }
         joinrecoveredValue96: {
   if (recoveredValue11 == 0) {
            
            break joinrecoveredValue96;
         } else {
            com.spire.presentation.packages.sprsia recoveredValue98 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
            com.spire.presentation.packages.sprhrp recoveredValue99 = ((com.spire.presentation.packages.sprsia)(recoveredValue98)).spr_u2476__u00AC_();
            long recoveredValue100 = (recoveredValue92 + 1L);
            this.spr_u2524__u2536_((com.spire.presentation.packages.sprhrp)(recoveredValue99), (long)(0L), (long)(recoveredValue100));
            
            break joinrecoveredValue96;
         }
         }
         com.spire.presentation.packages.sprsia recoveredValue102 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
         long recoveredValue103 = (recoveredValue92 + 1L);
         ((com.spire.presentation.packages.sprsia)(recoveredValue102)).spr_u21A1__uFEFF__u2014_((long)(recoveredValue103));
         int recoveredValue104 = (recoveredValue4 >> 4);
         int recoveredValue105 = (recoveredValue104 & 1);
         if (recoveredValue105 != 1) {
            joinrecoveredValue106: {
      if (recoveredValue11 == 0) {
               
               break joinrecoveredValue106;
            } else {
               java.lang.String recoveredValue108 = "d?a%a";
               java.lang.String recoveredValue109 = com.spire.presentation.packages.sproxl.spr_u2156__u201C_((java.lang.String)(recoveredValue108));
               com.spire.presentation.packages.sprsia recoveredValue110 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
               short recoveredValue111 = ((com.spire.presentation.packages.sprsia)(recoveredValue110)).spr_u2503__u00A9_();
               java.util.zip.CRC32 recoveredValue112 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2031_;
               long recoveredValue113 = ((java.util.zip.CRC32)(recoveredValue112)).getValue();
               int recoveredValue114 = (int)(recoveredValue113);
               short recoveredValue115 = (short)(recoveredValue114);
               this.spr_u06E9__u2536_((java.lang.String)(recoveredValue109), (int)(recoveredValue111), (int)(recoveredValue115));
               java.util.zip.CRC32 recoveredValue116 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2031_;
               ((java.util.zip.CRC32)(recoveredValue116)).reset();
               
               break joinrecoveredValue106;
            }
            }
            return;
         } else {
            com.spire.presentation.packages.sprsia recoveredValue118 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
            long recoveredValue119 = ((com.spire.presentation.packages.sprsia)(recoveredValue118)).spr_u253A__u00AE_((byte)((byte)(0)));
            long recoveredValue120 = recoveredValue119;
            int recoveredValue121 = (recoveredValue119 > -1L ? 1 : recoveredValue119 == -1L ? 0 : -1);
            if (!(recoveredValue121 != 0)) {
               java.io.EOFException recoveredValue123 = new java.io.EOFException();
               throw recoveredValue123;
            }
            joinrecoveredValue124: {
      if (recoveredValue11 == 0) {
               
               break joinrecoveredValue124;
            } else {
               com.spire.presentation.packages.sprsia recoveredValue126 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
               com.spire.presentation.packages.sprhrp recoveredValue127 = ((com.spire.presentation.packages.sprsia)(recoveredValue126)).spr_u2476__u00AC_();
               long recoveredValue128 = (recoveredValue120 + 1L);
               this.spr_u2524__u2536_((com.spire.presentation.packages.sprhrp)(recoveredValue127), (long)(0L), (long)(recoveredValue128));
               
               break joinrecoveredValue124;
            }
            }
            com.spire.presentation.packages.sprsia recoveredValue130 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
            long recoveredValue131 = (recoveredValue120 + 1L);
            ((com.spire.presentation.packages.sprsia)(recoveredValue130)).spr_u21A1__uFEFF__u2014_((long)(recoveredValue131));
            joinrecoveredValue132: {
      if (recoveredValue11 == 0) {
               
               break joinrecoveredValue132;
            } else {
               java.lang.String recoveredValue134 = "d?a%a";
               java.lang.String recoveredValue135 = com.spire.presentation.packages.sproxl.spr_u2156__u201C_((java.lang.String)(recoveredValue134));
               com.spire.presentation.packages.sprsia recoveredValue136 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u201D_;
               short recoveredValue137 = ((com.spire.presentation.packages.sprsia)(recoveredValue136)).spr_u2503__u00A9_();
               java.util.zip.CRC32 recoveredValue138 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2031_;
               long recoveredValue139 = ((java.util.zip.CRC32)(recoveredValue138)).getValue();
               int recoveredValue140 = (int)(recoveredValue139);
               short recoveredValue141 = (short)(recoveredValue140);
               this.spr_u06E9__u2536_((java.lang.String)(recoveredValue135), (int)(recoveredValue137), (int)(recoveredValue141));
               java.util.zip.CRC32 recoveredValue142 = ((com.spire.presentation.packages.sprkvp)(this)).spr_u2031_;
               ((java.util.zip.CRC32)(recoveredValue142)).reset();
               
               break joinrecoveredValue132;
            }
            }
            return;
         }
      }
   }

   private void spr_u06E9__u2536_(java.lang.String arg0, int arg1, int arg2) throws java.io.IOException {
      if (!(arg2 == arg1)) {
         java.lang.String recoveredValue1;
         java.lang.String recoveredValue2;
         java.lang.Object[] recoveredValue3;
         java.lang.Integer recoveredValue4;
         java.lang.Integer recoveredValue5;
         java.lang.String recoveredValue6;
         java.io.IOException recoveredValue7 = new java.io.IOException((switch (0) { default -> {
            recoveredValue1 = "RQM\u0002\u0016A\u0003W\u0016NW\u0012\u000f\u0007G\u001a\u000f\u0002V\u001fWG\u000fR\u0012A\u0003G\u0013\u0002GZR\u0012OZ";
            recoveredValue2 = com.spire.presentation.packages.sproxl.spr_u2156__u201C_((java.lang.String)(recoveredValue1));
            recoveredValue3 = new java.lang.Object[3];
            ((java.lang.Object[])(recoveredValue3))[0] = arg0;
            recoveredValue4 = java.lang.Integer.valueOf((int)(arg2));
            ((java.lang.Object[])(recoveredValue3))[1] = recoveredValue4;
            recoveredValue5 = java.lang.Integer.valueOf((int)(arg1));
            ((java.lang.Object[])(recoveredValue3))[2] = recoveredValue5;
            recoveredValue6 = java.lang.String.format((java.lang.String)(recoveredValue2), (java.lang.Object[])(recoveredValue3));
            yield (java.lang.String)(recoveredValue6);
         } }));
         throw recoveredValue7;
      }
      return;
   }
}
