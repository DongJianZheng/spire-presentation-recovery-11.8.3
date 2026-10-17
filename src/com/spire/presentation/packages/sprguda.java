package com.spire.presentation.packages;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;

public class sprguda implements DataInput, DataOutput {
   public FileChannel spr_u203B_;
   public int spr_u00A7_;
   public byte[] spr_u2046_;
   public boolean spr_u2122_;
   public long spr_u2021_;
   public static final int spr_u2022_ = 0;
   public boolean spr_u00AE_;
   public boolean spr_u00A9_ = false;
   public long spr_u2019_;
   private long spr_u00B6_ = 0L;
   public static final int spr_u201C_ = 8092;
   public RandomAccessFile spr_u2018_;
   public long spr_u2020_;
   public static final int spr_u2026_ = 1;
   public boolean spr_u203C_ = false;
   public boolean spr_u201D_;
   public String spr_u2031_;

      public final void spr_u257B__u215F_(float[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            int recoveredValue5 = recoveredValue1 + (1);
            float recoveredValue6 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprguda)(this)).writeFloat((float)(recoveredValue6));
            int recoveredValue7 = (int)(recoveredValue5);
            int recoveredValue8 = (int)(recoveredValue5);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }


      public void spr_u2581__u2513_(byte[] arg0, int arg1, int arg2) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
      int recoveredValue1 = recoveredValue0.length;
      if (arg2 >= recoveredValue1) {
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A9_;
         joinrecoveredValue3: {
   if ((recoveredValue2 ? 1 : 0) == 0) {
            
            break joinrecoveredValue3;
         } else {
            ((com.spire.presentation.packages.sprguda)(this)).spr_u222D__u00AE_();
            
            break joinrecoveredValue3;
         }
         }
         try {
            java.io.RandomAccessFile recoveredValue6 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
            long recoveredValue7 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
            ((java.io.RandomAccessFile)(recoveredValue6)).seek((long)(recoveredValue7));
            java.io.RandomAccessFile recoveredValue8 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
            ((java.io.RandomAccessFile)(recoveredValue8)).write((byte[])(arg0), (int)(arg1), (int)(arg2));
            long recoveredValue9 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
            long recoveredValue10 = (long)(arg2);
            long recoveredValue11 = (recoveredValue9 + recoveredValue10);
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue11;
            long recoveredValue12 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_ = recoveredValue12;
            ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_ = 0;
            long recoveredValue13 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
            int recoveredValue14 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
            long recoveredValue15 = (long)(recoveredValue14);
            long recoveredValue16 = (recoveredValue13 + recoveredValue15);
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_ = recoveredValue16;
            return;
         } catch (java.io.IOException recoveredValue17) {
            com.spire.presentation.packages.sprwdda recoveredValue21 = new com.spire.presentation.packages.sprwdda((java.lang.String)((com.spire.presentation.packages.sprdiaa.spr_u2156__u201C_((java.lang.String)(("\r\u000b\u000b\u0016\u0018\u0007\u0001\u001c\u0006"))))), (java.lang.Throwable)(recoveredValue17));
            throw recoveredValue21;
         }
      } else {
         int recoveredValue22 = 0;
         int recoveredValue23 = 0;
         long recoveredValue24 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
         long recoveredValue25 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
         int recoveredValue26 = (recoveredValue24 > recoveredValue25 ? 1 : recoveredValue24 == recoveredValue25 ? 0 : -1);
         int recoveredValue39;
         joinrecoveredValue27: {
   if (recoveredValue26 < 0) {
            recoveredValue39 = (int)(recoveredValue22);
            break joinrecoveredValue27;
         } else {
            long recoveredValue29 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
            byte[] recoveredValue30 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
            int recoveredValue31 = recoveredValue30.length;
            long recoveredValue32 = (long)(recoveredValue31);
            long recoveredValue33 = (recoveredValue29 + recoveredValue32);
            long recoveredValue34 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
            long recoveredValue35 = (recoveredValue33 - recoveredValue34);
            int recoveredValue36 = (int)(recoveredValue35);
            int recoveredValue37 = recoveredValue36;
            recoveredValue39 = (int)(recoveredValue37);
            break joinrecoveredValue27;
         }
         }
         int recoveredValue71;
         joinrecoveredValue40: {
   if (recoveredValue39 <= 0) {
            recoveredValue71 = (int)(recoveredValue23);
            break joinrecoveredValue40;
         } else {
            int recoveredValue45;
            joinrecoveredValue42: {
      if (recoveredValue39 <= arg2) {
               recoveredValue45 = (int)(recoveredValue39);
               break joinrecoveredValue42;
            } else {
               recoveredValue45 = (int)(arg2);
               break joinrecoveredValue42;
            }
            }
            int recoveredValue46 = recoveredValue45;
            byte[] recoveredValue47 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
            long recoveredValue48 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
            long recoveredValue49 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
            long recoveredValue50 = (recoveredValue48 - recoveredValue49);
            int recoveredValue51 = (int)(recoveredValue50);
            java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue47), (int)(recoveredValue51), (int)(recoveredValue46));
            ((com.spire.presentation.packages.sprguda)(this)).spr_u00A9_ = ((1 & 1) != 0);
            long recoveredValue52 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
            long recoveredValue53 = (long)(recoveredValue46);
            long recoveredValue54 = (recoveredValue52 + recoveredValue53);
            long recoveredValue55 = recoveredValue54;
            long recoveredValue56 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
            int recoveredValue57 = (recoveredValue54 > recoveredValue56 ? 1 : recoveredValue54 == recoveredValue56 ? 0 : -1);
            long recoveredValue62;
            joinrecoveredValue58: {
      if (recoveredValue57 <= 0) {
               long recoveredValue59 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
               recoveredValue62 = (long)(recoveredValue59);
               break joinrecoveredValue58;
            } else {
               recoveredValue62 = (long)(recoveredValue55);
               break joinrecoveredValue58;
            }
            }
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_ = recoveredValue62;
            long recoveredValue63 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
            long recoveredValue64 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
            long recoveredValue65 = (recoveredValue63 - recoveredValue64);
            int recoveredValue66 = (int)(recoveredValue65);
            ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_ = recoveredValue66;
            long recoveredValue67 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
            long recoveredValue68 = (long)(recoveredValue46);
            long recoveredValue69 = (recoveredValue67 + recoveredValue68);
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue69;
            recoveredValue71 = (int)(recoveredValue46);
            break joinrecoveredValue40;
         }
         }
         if (!(recoveredValue71 >= arg2)) {
            long recoveredValue72 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
            ((com.spire.presentation.packages.sprguda)(this)).spr_u233C__u252D_((long)(recoveredValue72));
            int recoveredValue73 = (arg1 + recoveredValue71);
            byte[] recoveredValue74 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
            long recoveredValue75 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
            long recoveredValue76 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
            long recoveredValue77 = (recoveredValue75 - recoveredValue76);
            int recoveredValue78 = (int)(recoveredValue77);
            int recoveredValue79 = (arg2 - recoveredValue71);
            java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue73), (java.lang.Object)(recoveredValue74), (int)(recoveredValue78), (int)(recoveredValue79));
            ((com.spire.presentation.packages.sprguda)(this)).spr_u00A9_ = ((1 & 1) != 0);
            long recoveredValue80 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
            int recoveredValue81 = (arg2 - recoveredValue71);
            long recoveredValue82 = (long)(recoveredValue81);
            long recoveredValue83 = (recoveredValue80 + recoveredValue82);
            long recoveredValue84 = recoveredValue83;
            long recoveredValue85 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
            int recoveredValue86 = (recoveredValue83 > recoveredValue85 ? 1 : recoveredValue83 == recoveredValue85 ? 0 : -1);
            long recoveredValue91;
            joinrecoveredValue87: {
      if (recoveredValue86 <= 0) {
               long recoveredValue88 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
               recoveredValue91 = (long)(recoveredValue88);
               break joinrecoveredValue87;
            } else {
               recoveredValue91 = (long)(recoveredValue84);
               break joinrecoveredValue87;
            }
            }
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_ = recoveredValue91;
            long recoveredValue92 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
            long recoveredValue93 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
            long recoveredValue94 = (recoveredValue92 - recoveredValue93);
            int recoveredValue95 = (int)(recoveredValue94);
            ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_ = recoveredValue95;
            long recoveredValue96 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
            int recoveredValue97 = (arg2 - recoveredValue71);
            long recoveredValue98 = (long)(recoveredValue97);
            long recoveredValue99 = (recoveredValue96 + recoveredValue98);
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue99;
            return;
         }
         return;
      }
   }


      public final void spr_u2540__u2122_(double[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            long recoveredValue5 = ((com.spire.presentation.packages.sprguda)(this)).readLong();
            double recoveredValue6 = java.lang.Double.longBitsToDouble((long)(recoveredValue5));
            int recoveredValue7 = recoveredValue1 + (1);
            arg0[recoveredValue4] = recoveredValue6;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(recoveredValue7);
            recoveredValue1 = recoveredValue8;
            recoveredValue2 = recoveredValue9;
            continue looprecoveredValue3;
         }
      }
   }


      public long spr_u2543__u2122_() {
      long recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
      return (long)(recoveredValue0);
   }


      public int skipBytes(int arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2543__u2122_();
      long recoveredValue1 = (long)(arg0);
      long recoveredValue2 = (recoveredValue0 + recoveredValue1);
      ((com.spire.presentation.packages.sprguda)(this)).spr_u233C__u252D_((long)(recoveredValue2));
      return (int)(arg0);
   }


      public int spr_u253B__u2122_(long arg0, byte[] arg1, int arg2, int arg3) {
      int recoveredValue0 = 0;
      int recoveredValue12;
      tryExitrecoveredValue1: {
try {
         java.io.RandomAccessFile recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
         ((java.io.RandomAccessFile)(recoveredValue2)).seek((long)(arg0));
         java.io.RandomAccessFile recoveredValue3 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
         int recoveredValue4 = ((java.io.RandomAccessFile)(recoveredValue3)).read((byte[])(arg1), (int)(arg2), (int)(arg3));
         int recoveredValue5 = recoveredValue4;
         recoveredValue12 = (int)(recoveredValue5);
         break tryExitrecoveredValue1;
      } catch (java.io.IOException recoveredValue7) {
         com.spire.presentation.packages.sprwdda recoveredValue11 = new com.spire.presentation.packages.sprwdda((java.lang.String)((com.spire.presentation.packages.sprksz.spr_u2156__u201C_((java.lang.String)(("{C}^nOwTp"))))), (java.lang.Throwable)(recoveredValue7));
         throw recoveredValue11;
      }
      }
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprguda)(this)).spr_u203C_;
      int recoveredValue19;
      joinrecoveredValue14: {
if ((recoveredValue13 ? 1 : 0) == 0) {
         recoveredValue19 = (int)(recoveredValue12);
         break joinrecoveredValue14;
      } else {
         if (recoveredValue12 >= arg3) {
            recoveredValue19 = (int)(recoveredValue12);
            break joinrecoveredValue14;
         } else {
            int recoveredValue17 = arg3;
            recoveredValue19 = (int)(recoveredValue17);
            break joinrecoveredValue14;
         }
      }
      }
      return (int)(recoveredValue19);
   }


      public final char readChar() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue1 | recoveredValue3);
      if (!(recoveredValue4 >= 0)) {
         java.lang.RuntimeException recoveredValue6 = new java.lang.RuntimeException();
         throw recoveredValue6;
      }
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprguda)(this)).spr_u201D_;
      if (!((recoveredValue7 ? 1 : 0) == 0)) {
         int recoveredValue8 = (recoveredValue1 << 8);
         int recoveredValue9 = (recoveredValue8 + recoveredValue3);
         char recoveredValue10 = (char)(recoveredValue9);
         return (char)(recoveredValue10);
      }
      int recoveredValue11 = (recoveredValue3 << 8);
      int recoveredValue12 = (recoveredValue11 + recoveredValue1);
      char recoveredValue13 = (char)(recoveredValue12);
      return (char)(recoveredValue13);
   }


   public sprguda(int i) {
      this.spr_u2018_ = null;
      this.spr_u2122_ = true;
      this.spr_u2122__u06E9_/* $VF was: spr™۩ */(i);
   }

      public final void writeInt(int arg0) {
      int recoveredValue0 = (arg0 >>> 24);
      int recoveredValue1 = (recoveredValue0 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue1));
      int recoveredValue2 = (arg0 >>> 16);
      int recoveredValue3 = (recoveredValue2 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue3));
      int recoveredValue4 = (arg0 >>> 8);
      int recoveredValue5 = (recoveredValue4 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue5));
      int recoveredValue6 = (arg0 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue6));
      return;
   }


      public final int readInt() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue1 | recoveredValue3);
      int recoveredValue9 = (recoveredValue8 | recoveredValue5);
      int recoveredValue10 = (recoveredValue9 | recoveredValue7);
      if (!(recoveredValue10 >= 0)) {
         java.lang.RuntimeException recoveredValue12 = new java.lang.RuntimeException();
         throw recoveredValue12;
      }
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprguda)(this)).spr_u201D_;
      if (!((recoveredValue13 ? 1 : 0) == 0)) {
         int recoveredValue14 = (recoveredValue1 << 24);
         int recoveredValue15 = (recoveredValue3 << 16);
         int recoveredValue16 = (recoveredValue14 + recoveredValue15);
         int recoveredValue17 = (recoveredValue5 << 8);
         int recoveredValue18 = (recoveredValue16 + recoveredValue17);
         int recoveredValue19 = (recoveredValue18 + recoveredValue7);
         return (int)(recoveredValue19);
      }
      int recoveredValue20 = (recoveredValue7 << 24);
      int recoveredValue21 = (recoveredValue5 << 16);
      int recoveredValue22 = (recoveredValue20 + recoveredValue21);
      int recoveredValue23 = (recoveredValue3 << 8);
      int recoveredValue24 = (recoveredValue22 + recoveredValue23);
      int recoveredValue25 = (recoveredValue24 + recoveredValue1);
      return (int)(recoveredValue25);
   }


      public final void spr_u2583__u2122_(int[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            int recoveredValue5 = recoveredValue1 + (1);
            int recoveredValue6 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprguda)(this)).writeInt((int)(recoveredValue6));
            int recoveredValue7 = (int)(recoveredValue5);
            int recoveredValue8 = (int)(recoveredValue5);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }


      public final void writeUTF(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue1) {
            if (!(recoveredValue4 <= 65535)) {
               java.lang.RuntimeException recoveredValue9 = new java.lang.RuntimeException();
               throw recoveredValue9;
            }
            int recoveredValue10 = (recoveredValue4 >>> 8);
            int recoveredValue11 = (recoveredValue10 & 255);
            ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue11));
            int recoveredValue12 = (recoveredValue4 & 255);
            ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue12));
            int recoveredValue13 = 0;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(0);
            looprecoveredValue16: while (true) {
               if (recoveredValue15 >= recoveredValue1) {
                  return;
               } else {
                  char recoveredValue17 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue14));
                  char recoveredValue18 = recoveredValue17;
                  joinrecoveredValue19: {
            if (recoveredValue17 < 1) {
                     if (recoveredValue18 <= 2047) {
                        int recoveredValue20 = (recoveredValue18 >> 6);
                        int recoveredValue21 = (recoveredValue20 & 31);
                        int recoveredValue22 = (192 | recoveredValue21);
                        ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue22));
                        int recoveredValue23 = (recoveredValue18 & 63);
                        int recoveredValue24 = (128 | recoveredValue23);
                        ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue24));
                        
                        break joinrecoveredValue19;
                     } else {
                        int recoveredValue26 = (recoveredValue18 >> 12);
                        int recoveredValue27 = (recoveredValue26 & 15);
                        int recoveredValue28 = (224 | recoveredValue27);
                        ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue28));
                        int recoveredValue29 = (recoveredValue18 >> 6);
                        int recoveredValue30 = (recoveredValue29 & 63);
                        int recoveredValue31 = (128 | recoveredValue30);
                        ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue31));
                        int recoveredValue32 = (recoveredValue18 & 63);
                        int recoveredValue33 = (128 | recoveredValue32);
                        ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue33));
                        
                        break joinrecoveredValue19;
                     }
                  } else {
                     if (recoveredValue18 > 127) {
                        if (recoveredValue18 <= 2047) {
                           int recoveredValue35 = (recoveredValue18 >> 6);
                           int recoveredValue36 = (recoveredValue35 & 31);
                           int recoveredValue37 = (192 | recoveredValue36);
                           ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue37));
                           int recoveredValue38 = (recoveredValue18 & 63);
                           int recoveredValue39 = (128 | recoveredValue38);
                           ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue39));
                           
                           break joinrecoveredValue19;
                        } else {
                           int recoveredValue41 = (recoveredValue18 >> 12);
                           int recoveredValue42 = (recoveredValue41 & 15);
                           int recoveredValue43 = (224 | recoveredValue42);
                           ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue43));
                           int recoveredValue44 = (recoveredValue18 >> 6);
                           int recoveredValue45 = (recoveredValue44 & 63);
                           int recoveredValue46 = (128 | recoveredValue45);
                           ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue46));
                           int recoveredValue47 = (recoveredValue18 & 63);
                           int recoveredValue48 = (128 | recoveredValue47);
                           ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue48));
                           
                           break joinrecoveredValue19;
                        }
                     } else {
                        ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue18));
                        
                        break joinrecoveredValue19;
                     }
                  }
                  }
                  int recoveredValue51 = recoveredValue14 + (1);
                  int recoveredValue52 = (int)(recoveredValue51);
                  int recoveredValue53 = (int)(recoveredValue51);
                  recoveredValue14 = recoveredValue52;
                  recoveredValue15 = recoveredValue53;
                  continue looprecoveredValue16;
               }
            }
         } else {
            char recoveredValue54 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue5));
            char recoveredValue55 = recoveredValue54;
            int recoveredValue67;
            joinrecoveredValue56: {
      if (recoveredValue54 < 1) {
               if (recoveredValue55 <= 2047) {
                  int recoveredValue57 = recoveredValue4 + (2);
                  recoveredValue67 = (int)(recoveredValue57);
                  break joinrecoveredValue56;
               } else {
                  int recoveredValue59 = recoveredValue4 + (3);
                  recoveredValue67 = (int)(recoveredValue59);
                  break joinrecoveredValue56;
               }
            } else {
               if (recoveredValue55 > 127) {
                  if (recoveredValue55 <= 2047) {
                     int recoveredValue61 = recoveredValue4 + (2);
                     recoveredValue67 = (int)(recoveredValue61);
                     break joinrecoveredValue56;
                  } else {
                     int recoveredValue63 = recoveredValue4 + (3);
                     recoveredValue67 = (int)(recoveredValue63);
                     break joinrecoveredValue56;
                  }
               } else {
                  int recoveredValue65 = recoveredValue4 + (1);
                  recoveredValue67 = (int)(recoveredValue65);
                  break joinrecoveredValue56;
               }
            }
            }
            int recoveredValue68 = recoveredValue5 + (1);
            int recoveredValue69 = (int)(recoveredValue67);
            int recoveredValue70 = (int)(recoveredValue68);
            int recoveredValue71 = (int)(recoveredValue68);
            recoveredValue4 = recoveredValue69;
            recoveredValue5 = recoveredValue70;
            recoveredValue6 = recoveredValue71;
            continue looprecoveredValue7;
         }
      }
   }


      public byte[] spr_u2046__u2514_(int arg0) {
      byte[] recoveredValue0 = new byte[arg0];
      byte[] recoveredValue1 = recoveredValue0;
      ((com.spire.presentation.packages.sprguda)(this)).readFully((byte[])(recoveredValue1));
      return (byte[])(recoveredValue1);
   }


      public int spr_u00A7_() {
      long recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
      long recoveredValue1 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (!(recoveredValue2 >= 0)) {
         long recoveredValue3 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
         long recoveredValue4 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
         long recoveredValue5 = (recoveredValue3 - recoveredValue4);
         int recoveredValue6 = (int)(recoveredValue5);
         int recoveredValue7 = recoveredValue6;
         long recoveredValue8 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
         long recoveredValue9 = (recoveredValue8 + 1L);
         ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue9;
         byte[] recoveredValue10 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
         byte recoveredValue11 = recoveredValue10[recoveredValue7];
         int recoveredValue12 = (recoveredValue11 & 255);
         return (int)(recoveredValue12);
      }
      boolean recoveredValue13 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00AE_;
      if (!((recoveredValue13 ? 1 : 0) == 0)) {
         return (int)(-1);
      }
      long recoveredValue14 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
      ((com.spire.presentation.packages.sprguda)(this)).spr_u233C__u252D_((long)(recoveredValue14));
      int recoveredValue15 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      return (int)(recoveredValue15);
   }


      public final void writeBytes(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= recoveredValue1) {
            return;
         } else {
            int recoveredValue6 = recoveredValue3 + (1);
            char recoveredValue7 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue3));
            byte recoveredValue8 = (byte)(recoveredValue7);
            ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue8));
            int recoveredValue9 = (int)(recoveredValue6);
            int recoveredValue10 = (int)(recoveredValue6);
            recoveredValue3 = recoveredValue9;
            recoveredValue4 = recoveredValue10;
            continue looprecoveredValue5;
         }
      }
   }


      public final void spr_u215F__u215F_(long[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            int recoveredValue5 = recoveredValue1 + (1);
            long recoveredValue6 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprguda)(this)).writeLong((long)(recoveredValue6));
            int recoveredValue7 = (int)(recoveredValue5);
            int recoveredValue8 = (int)(recoveredValue5);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }


      public final void spr_u257A__u215F_(int[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            int recoveredValue5 = ((com.spire.presentation.packages.sprguda)(this)).readInt();
            int recoveredValue6 = recoveredValue1 + (1);
            arg0[recoveredValue4] = recoveredValue5;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(recoveredValue6);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }


      public final void writeLong(long arg0) {
      long recoveredValue0 = (arg0 >>> 56);
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (recoveredValue1 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue2));
      long recoveredValue3 = (arg0 >>> 48);
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (recoveredValue4 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue5));
      long recoveredValue6 = (arg0 >>> 40);
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (recoveredValue7 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue8));
      long recoveredValue9 = (arg0 >>> 32);
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (recoveredValue10 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue11));
      long recoveredValue12 = (arg0 >>> 24);
      int recoveredValue13 = (int)(recoveredValue12);
      int recoveredValue14 = (recoveredValue13 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue14));
      long recoveredValue15 = (arg0 >>> 16);
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = (recoveredValue16 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue17));
      long recoveredValue18 = (arg0 >>> 8);
      int recoveredValue19 = (int)(recoveredValue18);
      int recoveredValue20 = (recoveredValue19 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue20));
      int recoveredValue21 = (int)(arg0);
      int recoveredValue22 = (recoveredValue21 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue22));
      return;
   }


      public void spr_u222D__u00AE_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A9_;
      joinrecoveredValue1: {
if ((recoveredValue0 ? 1 : 0) == 0) {
         
         break joinrecoveredValue1;
      } else {
         tryExitrecoveredValue3: {
   try {
            java.io.RandomAccessFile recoveredValue4 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
            long recoveredValue5 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
            ((java.io.RandomAccessFile)(recoveredValue4)).seek((long)(recoveredValue5));
            java.io.RandomAccessFile recoveredValue6 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
            byte[] recoveredValue7 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
            int recoveredValue8 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
            ((java.io.RandomAccessFile)(recoveredValue6)).write((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue8));
            
            break tryExitrecoveredValue3;
         } catch (java.io.IOException recoveredValue10) {
            com.spire.presentation.packages.sprwdda recoveredValue14 = new com.spire.presentation.packages.sprwdda((java.lang.String)((com.spire.presentation.packages.sprdiaa.spr_u2156__u201C_((java.lang.String)(("\r\u000b\u000b\u0016\u0018\u0007\u0001\u001c\u0006"))))), (java.lang.Throwable)(recoveredValue10));
            throw recoveredValue14;
         }
         }
         ((com.spire.presentation.packages.sprguda)(this)).spr_u00A9_ = ((0 & 1) != 0);
         
         break joinrecoveredValue1;
      }
      }
      return;
   }


      public long spr_u258C__u2122_(java.nio.channels.WritableByteChannel arg0, long arg1, long arg2) {
      java.nio.channels.FileChannel recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u203B_;
      joinrecoveredValue1: {
if (recoveredValue0 != null) {
         
         break joinrecoveredValue1;
      } else {
         java.io.RandomAccessFile recoveredValue3 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
         java.nio.channels.FileChannel recoveredValue4 = ((java.io.RandomAccessFile)(recoveredValue3)).getChannel();
         ((com.spire.presentation.packages.sprguda)(this)).spr_u203B_ = recoveredValue4;
         
         break joinrecoveredValue1;
      }
      }
      long recoveredValue6 = arg2;
      long recoveredValue7 = (long)(arg1);
      long recoveredValue8 = (long)(recoveredValue6);
      long recoveredValue9 = (long)(arg2);
      looprecoveredValue10: while (true) {
         int recoveredValue11 = (recoveredValue9 > 0L ? 1 : recoveredValue9 == 0L ? 0 : -1);
         if (recoveredValue11 <= 0) {
            long recoveredValue12 = (arg2 - recoveredValue8);
            return (long)(recoveredValue12);
         } else {
            long recoveredValue13 = 0L;
            try {
               java.nio.channels.FileChannel recoveredValue14 = ((com.spire.presentation.packages.sprguda)(this)).spr_u203B_;
               long recoveredValue15 = ((java.nio.channels.FileChannel)(recoveredValue14)).transferTo((long)(recoveredValue7), (long)(recoveredValue8), (java.nio.channels.WritableByteChannel)(arg0));
               long recoveredValue16 = recoveredValue15;
               long recoveredValue17 = (recoveredValue8 - recoveredValue16);
               long recoveredValue18 = recoveredValue17;
               long recoveredValue19 = (recoveredValue7 + recoveredValue16);
               long recoveredValue20 = recoveredValue19;
               long recoveredValue21 = (long)(recoveredValue20);
               long recoveredValue22 = (long)(recoveredValue18);
               long recoveredValue23 = (long)(recoveredValue18);
               recoveredValue7 = recoveredValue21;
               recoveredValue8 = recoveredValue22;
               recoveredValue9 = recoveredValue23;
               continue looprecoveredValue10;
            } catch (java.io.IOException recoveredValue24) {
               com.spire.presentation.packages.sprwdda recoveredValue28 = new com.spire.presentation.packages.sprwdda((java.lang.String)((com.spire.presentation.packages.sprksz.spr_u2156__u201C_((java.lang.String)(("{C}^nOwTp"))))), (java.lang.Throwable)(recoveredValue24));
               throw recoveredValue28;
            }
         }
      }
   }


      public final void writeByte(int arg0) {
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(arg0));
      return;
   }


      public boolean spr_u2587__u2122_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00AE_;
      return recoveredValue0;
   }


   public sprguda(String s, String s1, int i) {
      this.spr_u2031_ = s;

      try {
         this.spr_u2018_ = new RandomAccessFile(s, s1);
      } catch (FileNotFoundException filenotfoundexception) {
         throw new spreeja(
            new StringBuilder()
               .insert(0, sprdiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u001a\u0004\u0016H\u001d\u0007\u0007H\u0015\u0007\u0006\u0006\u0017H5\u0001\u001f\rIH"))
               .append(s)
               .toString(),
            s,
            filenotfoundexception
         );
      }

      this.spr_u2122_ = s1.equals("r");
      this.spr_u2122__u06E9_/* $VF was: spr™۩ */(i);
   }

      public int spr_u2102__u00AC_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = ((com.spire.presentation.packages.sprguda)(this)).spr_u253F__u2122_((byte[])(arg0), (int)(0), (int)(recoveredValue0));
      return (int)(recoveredValue1);
   }


      public final void writeFloat(float arg0) {
      int recoveredValue0 = java.lang.Float.floatToIntBits((float)(arg0));
      ((com.spire.presentation.packages.sprguda)(this)).writeInt((int)(recoveredValue0));
      return;
   }


   @Override
   public void write(int i) {
      if (this.spr_u2019_ < this.spr_u2021_) {
         int k = (int)(this.spr_u2019_ - this.spr_u2020_);
         this.spr_u2046_[k] = (byte)i;
         this.spr_u00A9_ = true;
         this.spr_u2019_++;
      } else if (this.spr_u00A7_ != this.spr_u2046_.length) {
         int j = (int)(this.spr_u2019_ - this.spr_u2020_);
         this.spr_u2046_[j] = (byte)i;
         this.spr_u00A9_ = true;
         this.spr_u2019_++;
         this.spr_u00A7_++;
         this.spr_u2021_++;
      } else {
         this.spr_u233C__u252D_/* $VF was: spr⌼┭ */(this.spr_u2019_);
         this.write(i);
      }
   }

      public void spr_u233C__u252D_(long arg0) {
      ((com.spire.presentation.packages.sprguda)(this)).spr_u00AE_ = ((0 & 1) != 0);
      long recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
      int recoveredValue1 = (arg0 > recoveredValue0 ? 1 : arg0 == recoveredValue0 ? 0 : -1);
      if (recoveredValue1 < 0) {
         ((com.spire.presentation.packages.sprguda)(this)).spr_u251E__u2122_((long)(arg0));
         return;
      } else {
         long recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
         int recoveredValue3 = (arg0 > recoveredValue2 ? 1 : arg0 == recoveredValue2 ? 0 : -1);
         if (!(recoveredValue3 >= 0)) {
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = arg0;
            return;
         }
         ((com.spire.presentation.packages.sprguda)(this)).spr_u251E__u2122_((long)(arg0));
         return;
      }
   }


      public final java.lang.String readUTF() {
      try {
         java.lang.String recoveredValue0 = java.io.DataInputStream.readUTF((java.io.DataInput)(this));
         return (java.lang.String)(recoveredValue0);
      } catch (java.io.IOException recoveredValue1) {
         com.spire.presentation.packages.sprwdda recoveredValue5 = new com.spire.presentation.packages.sprwdda((java.lang.String)((com.spire.presentation.packages.sprksz.spr_u2156__u201C_((java.lang.String)(("{C}^nOwTp"))))), (java.lang.Throwable)(recoveredValue1));
         throw recoveredValue5;
      }
   }


      public final void writeChar(int arg0) {
      int recoveredValue0 = (arg0 >>> 8);
      int recoveredValue1 = (recoveredValue0 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue1));
      int recoveredValue2 = (arg0 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue2));
      return;
   }


      public final int readUnsignedShort() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue1 | recoveredValue3);
      if (!(recoveredValue4 >= 0)) {
         java.lang.RuntimeException recoveredValue6 = new java.lang.RuntimeException();
         throw recoveredValue6;
      }
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprguda)(this)).spr_u201D_;
      if (!((recoveredValue7 ? 1 : 0) == 0)) {
         int recoveredValue8 = (recoveredValue1 << 8);
         int recoveredValue9 = (recoveredValue8 + recoveredValue3);
         return (int)(recoveredValue9);
      }
      int recoveredValue10 = (recoveredValue3 << 8);
      int recoveredValue11 = (recoveredValue10 + recoveredValue1);
      return (int)(recoveredValue11);
   }


   @Override
   public void write(byte[] abyte) {
      this.spr_u2581__u2513_/* $VF was: spr▁┓ */(abyte, 0, abyte.length);
   }

      public void spr_u3004__u215F_(long arg0) {
      ((com.spire.presentation.packages.sprguda)(this)).spr_u00B6_ = arg0;
      return;
   }


      public void spr_u25A6__u215F_() {
      ((com.spire.presentation.packages.sprguda)(this)).spr_u203C_ = ((1 & 1) != 0);
      return;
   }


      public final void spr_u2046__u2122_(float[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            int recoveredValue5 = ((com.spire.presentation.packages.sprguda)(this)).readInt();
            float recoveredValue6 = java.lang.Float.intBitsToFloat((int)(recoveredValue5));
            int recoveredValue7 = recoveredValue1 + (1);
            arg0[recoveredValue4] = recoveredValue6;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(recoveredValue7);
            recoveredValue1 = recoveredValue8;
            recoveredValue2 = recoveredValue9;
            continue looprecoveredValue3;
         }
      }
   }


      public final java.lang.String readLine() {
      java.lang.StringBuffer recoveredValue1 = new java.lang.StringBuffer();
      java.lang.StringBuffer recoveredValue2 = recoveredValue1;
      int recoveredValue3 = -1;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(recoveredValue4);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 != 0) {
            if (recoveredValue5 != -1) {
               java.lang.String recoveredValue8 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
               return (java.lang.String)(recoveredValue8);
            } else {
               int recoveredValue9 = ((java.lang.StringBuffer)(recoveredValue2)).length();
               if (!(recoveredValue9 != 0)) {
                  return (java.lang.String)(null);
               }
               java.lang.String recoveredValue10 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
               return (java.lang.String)(recoveredValue10);
            }
         } else {
            int recoveredValue11 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
            int recoveredValue12 = recoveredValue11;
            switch ((int)(recoveredValue11)) {
               case -1: case 10: {
               int recoveredValue13 = (int)(1);
               looprecoveredValue14: while (true) {
                  if (0 != 0) {
                     int recoveredValue15 = (int)(recoveredValue13);
                     recoveredValue13 = recoveredValue15;
                     continue looprecoveredValue14;
                  } else {
                     int recoveredValue16 = recoveredValue13;
                     int recoveredValue17 = (int)(recoveredValue12);
                     int recoveredValue18 = (int)(recoveredValue16);
                     recoveredValue5 = recoveredValue17;
                     recoveredValue6 = recoveredValue18;
                     continue looprecoveredValue7;
                  }
               }
               }
               case 13: {
               int recoveredValue19 = 1;
               long recoveredValue20 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2543__u2122_();
               long recoveredValue21 = recoveredValue20;
               int recoveredValue22 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
               if (recoveredValue22 == 10) {
                  int recoveredValue23 = (int)(recoveredValue12);
                  int recoveredValue24 = (int)(recoveredValue19);
                  recoveredValue5 = recoveredValue23;
                  recoveredValue6 = recoveredValue24;
                  continue looprecoveredValue7;
               } else {
                  ((com.spire.presentation.packages.sprguda)(this)).spr_u233C__u252D_((long)(recoveredValue21));
                  int recoveredValue25 = (int)(recoveredValue12);
                  int recoveredValue26 = (int)(recoveredValue19);
                  recoveredValue5 = recoveredValue25;
                  recoveredValue6 = recoveredValue26;
                  continue looprecoveredValue7;
               }
               }
               default: {
               char recoveredValue27 = (char)(recoveredValue12);
               java.lang.StringBuffer recoveredValue28 = ((java.lang.StringBuffer)(recoveredValue2)).append((char)(recoveredValue27));
               int recoveredValue29 = (int)(recoveredValue12);
               int recoveredValue30 = (int)(recoveredValue6);
               recoveredValue5 = recoveredValue29;
               recoveredValue6 = recoveredValue30;
               continue looprecoveredValue7;
               }
            }
         }
      }
   }


      public int spr_u253F__u2122_(byte[] arg0, int arg1, int arg2) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00AE_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return (int)(-1);
      }
      long recoveredValue1 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
      long recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
      long recoveredValue3 = (recoveredValue1 - recoveredValue2);
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = recoveredValue4;
      if (!(recoveredValue4 >= 1)) {
         long recoveredValue6 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
         ((com.spire.presentation.packages.sprguda)(this)).spr_u233C__u252D_((long)(recoveredValue6));
         int recoveredValue7 = ((com.spire.presentation.packages.sprguda)(this)).spr_u253F__u2122_((byte[])(arg0), (int)(arg1), (int)(arg2));
         return (int)(recoveredValue7);
      }
      if (recoveredValue5 < arg2) {
         int recoveredValue8 = recoveredValue5;
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
         long recoveredValue10 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
         long recoveredValue11 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
         long recoveredValue12 = (recoveredValue10 - recoveredValue11);
         int recoveredValue13 = (int)(recoveredValue12);
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(recoveredValue13), (java.lang.Object)(arg0), (int)(arg1), (int)(recoveredValue8));
         long recoveredValue14 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
         long recoveredValue15 = (long)(recoveredValue8);
         long recoveredValue16 = (recoveredValue14 + recoveredValue15);
         ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue16;
         if (recoveredValue8 >= arg2) {
            return (int)(recoveredValue8);
         } else {
            int recoveredValue17 = (arg2 - recoveredValue8);
            int recoveredValue18 = recoveredValue17;
            byte[] recoveredValue19 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
            int recoveredValue20 = recoveredValue19.length;
            if (recoveredValue17 <= recoveredValue20) {
               long recoveredValue21 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
               ((com.spire.presentation.packages.sprguda)(this)).spr_u233C__u252D_((long)(recoveredValue21));
               boolean recoveredValue22 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00AE_;
               if ((recoveredValue22 ? 1 : 0) != 0) {
                  int recoveredValue23 = -1;
                  if (!(-1 <= 0)) {
                     long recoveredValue24 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
                     long recoveredValue25 = (long)(recoveredValue23);
                     long recoveredValue26 = (recoveredValue24 + recoveredValue25);
                     ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue26;
                     int recoveredValue27 = (recoveredValue8 + recoveredValue23);
                     return (int)(recoveredValue27);
                  }
                  return (int)(recoveredValue8);
               } else {
                  int recoveredValue28 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
                  if (recoveredValue18 <= recoveredValue28) {
                     int recoveredValue29 = recoveredValue18;
                     byte[] recoveredValue30 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
                     int recoveredValue31 = (arg1 + recoveredValue8);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue30), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue31), (int)(recoveredValue29));
                     if (!(recoveredValue29 <= 0)) {
                        long recoveredValue32 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
                        long recoveredValue33 = (long)(recoveredValue29);
                        long recoveredValue34 = (recoveredValue32 + recoveredValue33);
                        ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue34;
                        int recoveredValue35 = (recoveredValue8 + recoveredValue29);
                        return (int)(recoveredValue35);
                     }
                     return (int)(recoveredValue8);
                  } else {
                     int recoveredValue36 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
                     int recoveredValue37 = recoveredValue36;
                     byte[] recoveredValue38 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
                     int recoveredValue39 = (arg1 + recoveredValue8);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue38), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue39), (int)(recoveredValue37));
                     if (!(recoveredValue37 <= 0)) {
                        long recoveredValue40 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
                        long recoveredValue41 = (long)(recoveredValue37);
                        long recoveredValue42 = (recoveredValue40 + recoveredValue41);
                        ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue42;
                        int recoveredValue43 = (recoveredValue8 + recoveredValue37);
                        return (int)(recoveredValue43);
                     }
                     return (int)(recoveredValue8);
                  }
               }
            } else {
               long recoveredValue44 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
               int recoveredValue45 = (arg1 + recoveredValue8);
               int recoveredValue46 = (arg2 - recoveredValue8);
               int recoveredValue47 = ((com.spire.presentation.packages.sprguda)(this)).spr_u253B__u2122_((long)(recoveredValue44), (byte[])(arg0), (int)(recoveredValue45), (int)(recoveredValue46));
               int recoveredValue48 = recoveredValue47;
               if (!(recoveredValue47 <= 0)) {
                  long recoveredValue49 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
                  long recoveredValue50 = (long)(recoveredValue48);
                  long recoveredValue51 = (recoveredValue49 + recoveredValue50);
                  ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue51;
                  int recoveredValue52 = (recoveredValue8 + recoveredValue48);
                  return (int)(recoveredValue52);
               }
               return (int)(recoveredValue8);
            }
         }
      } else {
         int recoveredValue53 = arg2;
         byte[] recoveredValue54 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
         long recoveredValue55 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
         long recoveredValue56 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
         long recoveredValue57 = (recoveredValue55 - recoveredValue56);
         int recoveredValue58 = (int)(recoveredValue57);
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue54), (int)(recoveredValue58), (java.lang.Object)(arg0), (int)(arg1), (int)(recoveredValue53));
         long recoveredValue59 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
         long recoveredValue60 = (long)(recoveredValue53);
         long recoveredValue61 = (recoveredValue59 + recoveredValue60);
         ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue61;
         if (recoveredValue53 >= arg2) {
            return (int)(recoveredValue53);
         } else {
            int recoveredValue62 = (arg2 - recoveredValue53);
            int recoveredValue63 = recoveredValue62;
            byte[] recoveredValue64 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
            int recoveredValue65 = recoveredValue64.length;
            if (recoveredValue62 <= recoveredValue65) {
               long recoveredValue66 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
               ((com.spire.presentation.packages.sprguda)(this)).spr_u233C__u252D_((long)(recoveredValue66));
               boolean recoveredValue67 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00AE_;
               if ((recoveredValue67 ? 1 : 0) != 0) {
                  int recoveredValue68 = -1;
                  if (!(-1 <= 0)) {
                     long recoveredValue69 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
                     long recoveredValue70 = (long)(recoveredValue68);
                     long recoveredValue71 = (recoveredValue69 + recoveredValue70);
                     ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue71;
                     int recoveredValue72 = (recoveredValue53 + recoveredValue68);
                     return (int)(recoveredValue72);
                  }
                  return (int)(recoveredValue53);
               } else {
                  int recoveredValue73 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
                  if (recoveredValue63 <= recoveredValue73) {
                     int recoveredValue74 = recoveredValue63;
                     byte[] recoveredValue75 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
                     int recoveredValue76 = (arg1 + recoveredValue53);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue75), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue76), (int)(recoveredValue74));
                     if (!(recoveredValue74 <= 0)) {
                        long recoveredValue77 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
                        long recoveredValue78 = (long)(recoveredValue74);
                        long recoveredValue79 = (recoveredValue77 + recoveredValue78);
                        ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue79;
                        int recoveredValue80 = (recoveredValue53 + recoveredValue74);
                        return (int)(recoveredValue80);
                     }
                     return (int)(recoveredValue53);
                  } else {
                     int recoveredValue81 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
                     int recoveredValue82 = recoveredValue81;
                     byte[] recoveredValue83 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
                     int recoveredValue84 = (arg1 + recoveredValue53);
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue83), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue84), (int)(recoveredValue82));
                     if (!(recoveredValue82 <= 0)) {
                        long recoveredValue85 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
                        long recoveredValue86 = (long)(recoveredValue82);
                        long recoveredValue87 = (recoveredValue85 + recoveredValue86);
                        ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue87;
                        int recoveredValue88 = (recoveredValue53 + recoveredValue82);
                        return (int)(recoveredValue88);
                     }
                     return (int)(recoveredValue53);
                  }
               }
            } else {
               long recoveredValue89 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
               int recoveredValue90 = (arg1 + recoveredValue53);
               int recoveredValue91 = (arg2 - recoveredValue53);
               int recoveredValue92 = ((com.spire.presentation.packages.sprguda)(this)).spr_u253B__u2122_((long)(recoveredValue89), (byte[])(arg0), (int)(recoveredValue90), (int)(recoveredValue91));
               int recoveredValue93 = recoveredValue92;
               if (!(recoveredValue92 <= 0)) {
                  long recoveredValue94 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
                  long recoveredValue95 = (long)(recoveredValue93);
                  long recoveredValue96 = (recoveredValue94 + recoveredValue95);
                  ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue96;
                  int recoveredValue97 = (recoveredValue53 + recoveredValue93);
                  return (int)(recoveredValue97);
               }
               return (int)(recoveredValue53);
            }
         }
      }
   }


      public int spr_u3181__u2503_() {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
      int recoveredValue1 = recoveredValue0.length;
      return (int)(recoveredValue1);
   }


      public final float readFloat() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).readInt();
      float recoveredValue1 = java.lang.Float.intBitsToFloat((int)(recoveredValue0));
      return (float)(recoveredValue1);
   }


      public void write(byte[] arg0, int arg1, int arg2) {
      ((com.spire.presentation.packages.sprguda)(this)).spr_u2581__u2513_((byte[])(arg0), (int)(arg1), (int)(arg2));
      return;
   }


      public final void readFully(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      ((com.spire.presentation.packages.sprguda)(this)).readFully((byte[])(arg0), (int)(0), (int)(recoveredValue0));
      return;
   }


      public long spr_u2026__u21A0_() {
      long recoveredValue0 = 0L;
      long recoveredValue11;
      tryExitrecoveredValue1: {
try {
         java.io.RandomAccessFile recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
         long recoveredValue3 = ((java.io.RandomAccessFile)(recoveredValue2)).length();
         long recoveredValue4 = recoveredValue3;
         recoveredValue11 = (long)(recoveredValue4);
         break tryExitrecoveredValue1;
      } catch (java.io.IOException recoveredValue6) {
         com.spire.presentation.packages.sprwdda recoveredValue10 = new com.spire.presentation.packages.sprwdda((java.lang.String)((com.spire.presentation.packages.sprdiaa.spr_u2156__u201C_((java.lang.String)(("\r\u000b\u000b\u0016\u0018\u0007\u0001\u001c\u0006"))))), (java.lang.Throwable)(recoveredValue6));
         throw recoveredValue10;
      }
      }
      long recoveredValue12 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
      int recoveredValue13 = (recoveredValue11 > recoveredValue12 ? 1 : recoveredValue11 == recoveredValue12 ? 0 : -1);
      if (!(recoveredValue13 >= 0)) {
         long recoveredValue14 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
         return (long)(recoveredValue14);
      }
      return (long)(recoveredValue11);
   }


      public final int spr_u251A__u2122_(long arg0) {
      byte[] recoveredValue0 = new byte[4];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u253B__u2122_((long)(arg0), (byte[])(recoveredValue1), (int)(0), (int)(4));
      byte recoveredValue3 = recoveredValue1[0];
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = recoveredValue4;
      byte recoveredValue6 = recoveredValue1[1];
      int recoveredValue7 = (recoveredValue6 & 255);
      int recoveredValue8 = recoveredValue7;
      byte recoveredValue9 = recoveredValue1[2];
      int recoveredValue10 = (recoveredValue9 & 255);
      int recoveredValue11 = recoveredValue10;
      byte recoveredValue12 = recoveredValue1[3];
      int recoveredValue13 = (recoveredValue12 & 255);
      int recoveredValue14 = recoveredValue13;
      int recoveredValue15 = (recoveredValue5 | recoveredValue8);
      int recoveredValue16 = (recoveredValue15 | recoveredValue11);
      int recoveredValue17 = (recoveredValue16 | recoveredValue14);
      if (!(recoveredValue17 >= 0)) {
         java.lang.RuntimeException recoveredValue19 = new java.lang.RuntimeException();
         throw recoveredValue19;
      }
      boolean recoveredValue20 = ((com.spire.presentation.packages.sprguda)(this)).spr_u201D_;
      if (!((recoveredValue20 ? 1 : 0) == 0)) {
         int recoveredValue21 = (recoveredValue5 << 24);
         int recoveredValue22 = (recoveredValue8 << 16);
         int recoveredValue23 = (recoveredValue21 + recoveredValue22);
         int recoveredValue24 = (recoveredValue11 << 8);
         int recoveredValue25 = (recoveredValue23 + recoveredValue24);
         int recoveredValue26 = (recoveredValue25 + recoveredValue14);
         return (int)(recoveredValue26);
      }
      int recoveredValue27 = (recoveredValue14 << 24);
      int recoveredValue28 = (recoveredValue11 << 16);
      int recoveredValue29 = (recoveredValue27 + recoveredValue28);
      int recoveredValue30 = (recoveredValue8 << 8);
      int recoveredValue31 = (recoveredValue29 + recoveredValue30);
      int recoveredValue32 = (recoveredValue31 + recoveredValue5);
      return (int)(recoveredValue32);
   }


      public final void writeDouble(double arg0) {
      long recoveredValue0 = java.lang.Double.doubleToLongBits((double)(arg0));
      ((com.spire.presentation.packages.sprguda)(this)).writeLong((long)(recoveredValue0));
      return;
   }


      public void spr_u00B6__u2122_(int arg0) {
      if (!(arg0 >= 0)) {
         return;
      }
      if (arg0 != 0) {
         ((com.spire.presentation.packages.sprguda)(this)).spr_u201D_ = ((0 & 1) != 0);
         return;
      } else {
         ((com.spire.presentation.packages.sprguda)(this)).spr_u201D_ = ((1 & 1) != 0);
         return;
      }
   }


      public void spr_u2544__u2122_() {
      long recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
      long recoveredValue1 = (recoveredValue0 - 1L);
      ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = recoveredValue1;
      return;
   }


      public final long readLong() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u201D_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprguda)(this)).readInt();
         long recoveredValue2 = (long)(recoveredValue1);
         long recoveredValue3 = (recoveredValue2 << 32);
         int recoveredValue4 = ((com.spire.presentation.packages.sprguda)(this)).readInt();
         long recoveredValue5 = (long)(recoveredValue4);
         long recoveredValue6 = (recoveredValue5 & 4294967295L);
         long recoveredValue7 = (recoveredValue3 + recoveredValue6);
         return (long)(recoveredValue7);
      }
      int recoveredValue8 = ((com.spire.presentation.packages.sprguda)(this)).readInt();
      long recoveredValue9 = (long)(recoveredValue8);
      long recoveredValue10 = (recoveredValue9 & 4294967295L);
      int recoveredValue11 = ((com.spire.presentation.packages.sprguda)(this)).readInt();
      long recoveredValue12 = (long)(recoveredValue11);
      long recoveredValue13 = (recoveredValue12 << 32);
      long recoveredValue14 = (recoveredValue10 + recoveredValue13);
      return (long)(recoveredValue14);
   }


      public final void spr_u2156__u215F_(short[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            int recoveredValue5 = recoveredValue1 + (1);
            short recoveredValue6 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprguda)(this)).writeShort((int)(recoveredValue6));
            int recoveredValue7 = (int)(recoveredValue5);
            int recoveredValue8 = (int)(recoveredValue5);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }


      public final int readUnsignedByte() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue1 = recoveredValue0;
      if (!(recoveredValue0 >= 0)) {
         java.lang.RuntimeException recoveredValue3 = new java.lang.RuntimeException();
         throw recoveredValue3;
      }
      return (int)(recoveredValue1);
   }


      public final void spr_u233B__u2122_(double[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            int recoveredValue5 = recoveredValue1 + (1);
            double recoveredValue6 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprguda)(this)).writeDouble((double)(recoveredValue6));
            int recoveredValue7 = (int)(recoveredValue5);
            int recoveredValue8 = (int)(recoveredValue5);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }


      public int spr_u2586__u00AC_(byte[] arg0, int arg1, int arg2) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u253F__u2122_((byte[])(arg0), (int)(arg1), (int)(arg2));
      return (int)(recoveredValue0);
   }


      public void spr_u2532__u2122_(boolean arg0) {
      ((com.spire.presentation.packages.sprguda)(this)).spr_u2122_ = arg0;
      return;
   }


      public final short readShort() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (recoveredValue1 | recoveredValue3);
      if (!(recoveredValue4 >= 0)) {
         java.lang.RuntimeException recoveredValue6 = new java.lang.RuntimeException();
         throw recoveredValue6;
      }
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprguda)(this)).spr_u201D_;
      if (!((recoveredValue7 ? 1 : 0) == 0)) {
         int recoveredValue8 = (recoveredValue1 << 8);
         int recoveredValue9 = (recoveredValue8 + recoveredValue3);
         short recoveredValue10 = (short)(recoveredValue9);
         return (short)(recoveredValue10);
      }
      int recoveredValue11 = (recoveredValue3 << 8);
      int recoveredValue12 = (recoveredValue11 + recoveredValue1);
      short recoveredValue13 = (short)(recoveredValue12);
      return (short)(recoveredValue13);
   }


      public java.lang.String spr_u201C__u2122_(int arg0) {
      byte[] recoveredValue0 = new byte[arg0];
      byte[] recoveredValue1 = recoveredValue0;
      ((com.spire.presentation.packages.sprguda)(this)).readFully((byte[])(recoveredValue1));
      java.lang.String recoveredValue3 = new java.lang.String((byte[])(recoveredValue1));
      return (java.lang.String)(recoveredValue3);
   }


   public sprguda(String s, String s1) {
      this(s, s1, 8092);
      this.spr_u2031_ = s;
   }

      public final void spr_u2535__u215F_(short[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            short recoveredValue5 = ((com.spire.presentation.packages.sprguda)(this)).readShort();
            int recoveredValue6 = recoveredValue1 + (1);
            arg0[recoveredValue4] = recoveredValue5;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(recoveredValue6);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }


      public final void spr_u2585__u2122_(boolean[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            int recoveredValue5 = recoveredValue1 + (1);
            boolean recoveredValue6 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprguda)(this)).writeBoolean((boolean)(recoveredValue6));
            int recoveredValue7 = (int)(recoveredValue5);
            int recoveredValue8 = (int)(recoveredValue5);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }


      public final void readFully(byte[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            int recoveredValue5 = (arg2 - recoveredValue1);
            int recoveredValue6 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2586__u00AC_((byte[])(arg0), (int)(recoveredValue4), (int)(recoveredValue5));
            int recoveredValue7 = recoveredValue6;
            if (!(recoveredValue6 >= 0)) {
               java.lang.RuntimeException recoveredValue9 = new java.lang.RuntimeException();
               throw recoveredValue9;
            }
            int recoveredValue10 = (recoveredValue1 + recoveredValue7);
            int recoveredValue11 = recoveredValue10;
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = (int)(recoveredValue10);
            recoveredValue1 = recoveredValue12;
            recoveredValue2 = recoveredValue13;
            continue looprecoveredValue3;
         }
      }
   }


      public void spr_u215C__u2501_(long arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A9_;
      joinrecoveredValue1: {
if ((recoveredValue0 ? 1 : 0) == 0) {
         
         break joinrecoveredValue1;
      } else {
         ((com.spire.presentation.packages.sprguda)(this)).spr_u222D__u00AE_();
         
         break joinrecoveredValue1;
      }
      }
      tryExitrecoveredValue4: {
try {
         java.io.RandomAccessFile recoveredValue5 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
         ((java.io.RandomAccessFile)(recoveredValue5)).setLength((long)(arg0));
         
         break tryExitrecoveredValue4;
      } catch (java.io.IOException recoveredValue7) {
         com.spire.presentation.packages.sprwdda recoveredValue11 = new com.spire.presentation.packages.sprwdda((java.lang.String)((com.spire.presentation.packages.sprksz.spr_u2156__u201C_((java.lang.String)(("{C}^nOwTp"))))), (java.lang.Throwable)(recoveredValue7));
         throw recoveredValue11;
      }
      }
      long recoveredValue12 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
      int recoveredValue13 = (recoveredValue12 > arg0 ? 1 : recoveredValue12 == arg0 ? 0 : -1);
      joinrecoveredValue14: {
if (recoveredValue13 <= 0) {
         
         break joinrecoveredValue14;
      } else {
         ((com.spire.presentation.packages.sprguda)(this)).spr_u233C__u252D_((long)(arg0));
         
         break joinrecoveredValue14;
      }
      }
      return;
   }


      public final void spr_u2579__u215F_(char[] arg0, int arg1, int arg2) {
      int recoveredValue0 = arg1;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(arg1);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = recoveredValue1 + (1);
            char recoveredValue5 = arg0[recoveredValue1];
            byte recoveredValue6 = (byte)(recoveredValue5);
            ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue6));
            int recoveredValue7 = (int)(recoveredValue4);
            int recoveredValue8 = (int)(recoveredValue4);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }


      public final void spr_u253C__u215F_(char[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            int recoveredValue5 = recoveredValue1 + (1);
            char recoveredValue6 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprguda)(this)).writeChar((int)(recoveredValue6));
            int recoveredValue7 = (int)(recoveredValue5);
            int recoveredValue8 = (int)(recoveredValue5);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }


      public void spr_u253B__u21A1_(int arg0) {
      this.spr_u2122__u06E9_((int)(arg0));
      return;
   }


      public void spr_u251E__u2122_(long arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A9_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_ = arg0;
         ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = arg0;
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
         byte[] recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
         int recoveredValue3 = recoveredValue2.length;
         int recoveredValue4 = ((com.spire.presentation.packages.sprguda)(this)).spr_u253B__u2122_((long)(arg0), (byte[])(recoveredValue1), (int)(0), (int)(recoveredValue3));
         ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_ = recoveredValue4;
         int recoveredValue5 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
         if (recoveredValue5 > 0) {
            ((com.spire.presentation.packages.sprguda)(this)).spr_u00AE_ = ((0 & 1) != 0);
            long recoveredValue6 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
            int recoveredValue7 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
            long recoveredValue8 = (long)(recoveredValue7);
            long recoveredValue9 = (recoveredValue6 + recoveredValue8);
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_ = recoveredValue9;
            return;
         } else {
            ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_ = 0;
            ((com.spire.presentation.packages.sprguda)(this)).spr_u00AE_ = ((1 & 1) != 0);
            long recoveredValue10 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
            int recoveredValue11 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
            long recoveredValue12 = (long)(recoveredValue11);
            long recoveredValue13 = (recoveredValue10 + recoveredValue12);
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_ = recoveredValue13;
            return;
         }
      } else {
         ((com.spire.presentation.packages.sprguda)(this)).spr_u222D__u00AE_();
         ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_ = arg0;
         ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = arg0;
         byte[] recoveredValue14 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
         byte[] recoveredValue15 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
         int recoveredValue16 = recoveredValue15.length;
         int recoveredValue17 = ((com.spire.presentation.packages.sprguda)(this)).spr_u253B__u2122_((long)(arg0), (byte[])(recoveredValue14), (int)(0), (int)(recoveredValue16));
         ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_ = recoveredValue17;
         int recoveredValue18 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
         if (recoveredValue18 > 0) {
            ((com.spire.presentation.packages.sprguda)(this)).spr_u00AE_ = ((0 & 1) != 0);
            long recoveredValue19 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
            int recoveredValue20 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
            long recoveredValue21 = (long)(recoveredValue20);
            long recoveredValue22 = (recoveredValue19 + recoveredValue21);
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_ = recoveredValue22;
            return;
         } else {
            ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_ = 0;
            ((com.spire.presentation.packages.sprguda)(this)).spr_u00AE_ = ((1 & 1) != 0);
            long recoveredValue23 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
            int recoveredValue24 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
            long recoveredValue25 = (long)(recoveredValue24);
            long recoveredValue26 = (recoveredValue23 + recoveredValue25);
            ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_ = recoveredValue26;
            return;
         }
      }
   }


      public java.lang.String spr_u2528__u2502_() {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2031_;
      return (java.lang.String)(recoveredValue0);
   }


      public final void spr_u257D__u2122_(long[] arg0, int arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            long recoveredValue5 = ((com.spire.presentation.packages.sprguda)(this)).readLong();
            int recoveredValue6 = recoveredValue1 + (1);
            arg0[recoveredValue4] = recoveredValue5;
            int recoveredValue7 = (int)(recoveredValue6);
            int recoveredValue8 = (int)(recoveredValue6);
            recoveredValue1 = recoveredValue7;
            recoveredValue2 = recoveredValue8;
            continue looprecoveredValue3;
         }
      }
   }


      public final boolean readBoolean() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue1 = recoveredValue0;
      if (!(recoveredValue0 >= 0)) {
         java.lang.RuntimeException recoveredValue3 = new java.lang.RuntimeException();
         throw recoveredValue3;
      }
      if (!(recoveredValue1 == 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


      public java.lang.String toString() {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = "\u000e\u0003U";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprdiaa.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue1)).insert((int)(0), (java.lang.String)(recoveredValue3));
      long recoveredValue5 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_;
      java.lang.StringBuilder recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue4)).append((long)(recoveredValue5));
      java.lang.String recoveredValue7 = "2\u001b|H#";
      java.lang.String recoveredValue8 = com.spire.presentation.packages.sprksz.spr_u2156__u201C_((java.lang.String)(recoveredValue7));
      java.lang.StringBuilder recoveredValue9 = ((java.lang.StringBuilder)(recoveredValue6)).append((java.lang.String)(recoveredValue8));
      long recoveredValue10 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_;
      java.lang.StringBuilder recoveredValue11 = ((java.lang.StringBuilder)(recoveredValue9)).append((long)(recoveredValue10));
      java.lang.String recoveredValue12 = "DS\f\u0016U";
      java.lang.String recoveredValue13 = com.spire.presentation.packages.sprdiaa.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
      java.lang.StringBuilder recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue11)).append((java.lang.String)(recoveredValue13));
      long recoveredValue15 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_;
      java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue14)).append((long)(recoveredValue15));
      java.lang.String recoveredValue17 = "2\u001bzH#";
      java.lang.String recoveredValue18 = com.spire.presentation.packages.sprksz.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
      java.lang.StringBuilder recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue16)).append((java.lang.String)(recoveredValue18));
      int recoveredValue20 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_;
      java.lang.StringBuilder recoveredValue21 = ((java.lang.StringBuilder)(recoveredValue19)).append((int)(recoveredValue20));
      java.lang.String recoveredValue22 = "DS\n\u001fU";
      java.lang.String recoveredValue23 = com.spire.presentation.packages.sprdiaa.spr_u2156__u201C_((java.lang.String)(recoveredValue22));
      java.lang.StringBuilder recoveredValue24 = ((java.lang.StringBuilder)(recoveredValue21)).append((java.lang.String)(recoveredValue23));
      byte[] recoveredValue25 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_;
      int recoveredValue26 = recoveredValue25.length;
      java.lang.StringBuilder recoveredValue27 = ((java.lang.StringBuilder)(recoveredValue24)).append((int)(recoveredValue26));
      java.lang.String recoveredValue28 = "2\u001bl^\u007f_qUrB#";
      java.lang.String recoveredValue29 = com.spire.presentation.packages.sprksz.spr_u2156__u201C_((java.lang.String)(recoveredValue28));
      java.lang.StringBuilder recoveredValue30 = ((java.lang.StringBuilder)(recoveredValue27)).append((java.lang.String)(recoveredValue29));
      boolean recoveredValue31 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2122_;
      java.lang.StringBuilder recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue30)).append((boolean)(recoveredValue31));
      java.lang.String recoveredValue33 = "DS\n\u001eU";
      java.lang.String recoveredValue34 = com.spire.presentation.packages.sprdiaa.spr_u2156__u201C_((java.lang.String)(recoveredValue33));
      java.lang.StringBuilder recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue32)).append((java.lang.String)(recoveredValue34));
      boolean recoveredValue36 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A9_;
      java.lang.StringBuilder recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue35)).append((boolean)(recoveredValue36));
      java.lang.String recoveredValue38 = ((java.lang.StringBuilder)(recoveredValue37)).toString();
      return (java.lang.String)(recoveredValue38);
   }


      public final void writeBoolean(boolean arg0) {
      if ((arg0 ? 1 : 0) == 0) {
         ((com.spire.presentation.packages.sprguda)(this)).write((int)(0));
         return;
      } else {
         ((com.spire.presentation.packages.sprguda)(this)).write((int)(1));
         return;
      }
   }


      public final byte readByte() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_();
      int recoveredValue1 = recoveredValue0;
      if (!(recoveredValue0 >= 0)) {
         java.lang.RuntimeException recoveredValue3 = new java.lang.RuntimeException();
         throw recoveredValue3;
      }
      byte recoveredValue4 = (byte)(recoveredValue1);
      return (byte)(recoveredValue4);
   }


      public boolean spr_u21C6__u2509_() {
      java.io.RandomAccessFile recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
      if (!(recoveredValue0 != null)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


      public final void writeChars(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= recoveredValue1) {
            return;
         } else {
            char recoveredValue6 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue3));
            char recoveredValue7 = recoveredValue6;
            int recoveredValue8 = (recoveredValue7 >>> 8);
            int recoveredValue9 = (recoveredValue8 & 255);
            ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue9));
            int recoveredValue10 = recoveredValue3 + (1);
            int recoveredValue11 = (recoveredValue6 & 255);
            ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue11));
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(recoveredValue10);
            recoveredValue3 = recoveredValue12;
            recoveredValue4 = recoveredValue13;
            continue looprecoveredValue5;
         }
      }
   }


   public sprguda(File file1, String s) {
      this(file1.getPath(), s);
   }

      public final void writeShort(int arg0) {
      int recoveredValue0 = (arg0 >>> 8);
      int recoveredValue1 = (recoveredValue0 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue1));
      int recoveredValue2 = (arg0 & 255);
      ((com.spire.presentation.packages.sprguda)(this)).write((int)(recoveredValue2));
      return;
   }


      public void spr_u222C__uFEFF__u2014_() {
      java.io.RandomAccessFile recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
      if (!(recoveredValue0 != null)) {
         return;
      }
      ((com.spire.presentation.packages.sprguda)(this)).spr_u222D__u00AE_();
      long recoveredValue1 = 0L;
      try {
         java.io.RandomAccessFile recoveredValue2 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
         long recoveredValue3 = ((java.io.RandomAccessFile)(recoveredValue2)).length();
         long recoveredValue4 = recoveredValue3;
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2122_;
         joinrecoveredValue6: {
   if ((recoveredValue5 ? 1 : 0) != 0) {
            
            break joinrecoveredValue6;
         } else {
            long recoveredValue8 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00B6_;
            int recoveredValue9 = (recoveredValue8 > 0L ? 1 : recoveredValue8 == 0L ? 0 : -1);
            if (recoveredValue9 == 0) {
               
               break joinrecoveredValue6;
            } else {
               long recoveredValue11 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00B6_;
               int recoveredValue12 = (recoveredValue11 > recoveredValue4 ? 1 : recoveredValue11 == recoveredValue4 ? 0 : -1);
               if (recoveredValue12 == 0) {
                  
                  break joinrecoveredValue6;
               } else {
                  java.io.RandomAccessFile recoveredValue14 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
                  long recoveredValue15 = ((com.spire.presentation.packages.sprguda)(this)).spr_u00B6_;
                  ((java.io.RandomAccessFile)(recoveredValue14)).setLength((long)(recoveredValue15));
                  
                  break joinrecoveredValue6;
               }
            }
         }
         }
         java.io.RandomAccessFile recoveredValue17 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
         ((java.io.RandomAccessFile)(recoveredValue17)).close();
         ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_ = null;
         return;
      } catch (java.io.IOException recoveredValue18) {
         com.spire.presentation.packages.sprwdda recoveredValue22 = new com.spire.presentation.packages.sprwdda((java.lang.String)((com.spire.presentation.packages.sprksz.spr_u2156__u201C_((java.lang.String)(("{C}^nOwTp"))))), (java.lang.Throwable)(recoveredValue18));
         throw recoveredValue22;
      }
   }


   public sprguda(File file1, String s, int i) {
      this(file1.getPath(), s, i);
   }

      public boolean spr_u257C__u215F_() {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2122_;
      return recoveredValue0;
   }


      public final double readDouble() {
      long recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).readLong();
      double recoveredValue1 = java.lang.Double.longBitsToDouble((long)(recoveredValue0));
      return (double)(recoveredValue1);
   }


      public java.io.RandomAccessFile spr_u250C__u2122_() {
      java.io.RandomAccessFile recoveredValue0 = ((com.spire.presentation.packages.sprguda)(this)).spr_u2018_;
      return (java.io.RandomAccessFile)(recoveredValue0);
   }


      private void spr_u2122__u06E9_(int arg0) {
      ((com.spire.presentation.packages.sprguda)(this)).spr_u2020_ = 0L;
      ((com.spire.presentation.packages.sprguda)(this)).spr_u2021_ = 0L;
      ((com.spire.presentation.packages.sprguda)(this)).spr_u00A7_ = 0;
      ((com.spire.presentation.packages.sprguda)(this)).spr_u2019_ = 0L;
      byte[] recoveredValue0 = new byte[arg0];
      ((com.spire.presentation.packages.sprguda)(this)).spr_u2046_ = recoveredValue0;
      ((com.spire.presentation.packages.sprguda)(this)).spr_u00AE_ = ((0 & 1) != 0);
      return;
   }

}
