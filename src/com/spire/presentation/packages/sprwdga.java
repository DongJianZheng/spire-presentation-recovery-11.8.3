package com.spire.presentation.packages;

import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;

public class sprwdga {
   private ByteBuffer spr_u2018_;
   private int spr_u2020_;
   private sprtfga spr_u2026_;
   private Object spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public static com.spire.presentation.packages.sprwdga spr_u2526__u2042__uFEFF__u2014_(java.lang.Object arg0, int arg1, int arg2) {
      com.spire.presentation.packages.sprwdga recoveredValue1 = new com.spire.presentation.packages.sprwdga((java.lang.Object)(arg0), (int)(arg1), (int)(arg2));
      return (com.spire.presentation.packages.sprwdga)(recoveredValue1);
   }

   public static sprtfga spr_u251E__u2042__uFEFF__u2014_/* $VF was: spr┞⁂﻿— */(Class<?> oclass) {
      return sprtfga.spr_u2554__u2042__uFEFF__u2014_/* $VF was: spr╔⁂﻿— */(oclass);
   }

   public ByteBuffer spr_u2507__u2042__uFEFF__u2014_/* $VF was: spr┇⁂﻿— */() {
      return this.spr_u2018_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 2;
      int l1 = 1 << 3 ^ 3 ^ 5;
      int i2 = 4 << 4 ^ (2 ^ 5) << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public int spr_u2509__u203B__uFEFF__u2014_/* $VF was: spr┉※﻿— */() {
      return this.spr_u2020_ * this.spr_u2031_;
   }

   public static Class<?> spr_u233E__u2022_/* $VF was: spr⌾• */(Object object) {
      Class oclass;
      if (!(oclass = object.getClass()).isArray()) {
         throw new sprquha(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fw*p#a`x5f45\"p`t.5!g2t9;"));
      } else {
         return oclass.getComponentType();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2535__u2042__uFEFF__u2014_/* $VF was: spr┵⁂﻿— */() {
      ((Buffer)this.spr_u2018_).position(0);
      switch (sprfxfa.spr_u2031_[this.spr_u2026_.ordinal()]) {
         case 1:

            boolean[] aboolean = (boolean[])this.spr_u203C_;

            int j;
            for (int k7 = j = this.spr_u2020_; k7 <= this.spr_u201D_; k7 = ++j) {
               aboolean[j] = this.spr_u2018_.get() != 0;
            }
            break;
         case 2:
            Boolean[] aboolean1 = (Boolean[])this.spr_u203C_;

            int k;
            for (int j7 = k = this.spr_u2020_; j7 <= this.spr_u201D_; j7 = k) {
               int i11 = k;
               Boolean obool = this.spr_u2018_.get() != 0;
               k++;
               aboolean1[i11] = obool;
            }
            break;
         case 3:
            byte[] abyte = (byte[])this.spr_u203C_;

            int l;
            for (int i7 = l = this.spr_u2020_; i7 <= this.spr_u201D_; i7 = l) {
               int l10 = l;
               byte b0 = this.spr_u2018_.get();
               l++;
               abyte[l10] = b0;
            }
            break;
         case 4:
            Byte[] abyte1 = (Byte[])this.spr_u203C_;

            int i1;
            for (int l6 = i1 = this.spr_u2020_; l6 <= this.spr_u201D_; l6 = i1) {
               int k10 = i1;
               Byte obyte = this.spr_u2018_.get();
               i1++;
               abyte1[k10] = obyte;
            }
            break;
         case 5:
            ShortBuffer shortbuffer = this.spr_u2018_.asShortBuffer();
            short[] ashort = (short[])this.spr_u203C_;

            int j1;
            for (int k6 = j1 = this.spr_u2020_; k6 <= this.spr_u201D_; k6 = j1) {
               int j10 = j1;
               short short1 = shortbuffer.get();
               j1++;
               ashort[j10] = short1;
            }
            break;
         case 6:
            ShortBuffer shortbuffer1 = this.spr_u2018_.asShortBuffer();
            Short[] ashort1 = (Short[])this.spr_u203C_;

            int k1;
            for (int j6 = k1 = this.spr_u2020_; j6 <= this.spr_u201D_; j6 = k1) {
               int i10 = k1;
               Short oshort = shortbuffer1.get();
               k1++;
               ashort1[i10] = oshort;
            }
            break;
         case 7:
            CharBuffer charbuffer = this.spr_u2018_.asCharBuffer();
            char[] achar = (char[])this.spr_u203C_;

            int l1;
            for (int i6 = l1 = this.spr_u2020_; i6 <= this.spr_u201D_; i6 = l1) {
               int l9 = l1;
               char c0 = charbuffer.get();
               l1++;
               achar[l9] = c0;
            }
            break;
         case 8:
            CharBuffer charbuffer1 = this.spr_u2018_.asCharBuffer();
            Character[] acharacter = (Character[])this.spr_u203C_;

            int i2;
            for (int l5 = i2 = this.spr_u2020_; l5 <= this.spr_u201D_; l5 = i2) {
               int k9 = i2;
               Character character = charbuffer1.get();
               i2++;
               acharacter[k9] = character;
            }
            break;
         case 9:
            IntBuffer intbuffer = this.spr_u2018_.asIntBuffer();
            int[] aint = (int[])this.spr_u203C_;

            int j2;
            for (int k5 = j2 = this.spr_u2020_; k5 <= this.spr_u201D_; k5 = j2) {
               int j9 = j2;
               int k11 = intbuffer.get();
               j2++;
               aint[j9] = k11;
            }
            break;
         case 10:
            IntBuffer intbuffer1 = this.spr_u2018_.asIntBuffer();
            Integer[] ainteger = (Integer[])this.spr_u203C_;

            int k2;
            for (int j5 = k2 = this.spr_u2020_; j5 <= this.spr_u201D_; j5 = k2) {
               int i9 = k2;
               Integer integer = intbuffer1.get();
               k2++;
               ainteger[i9] = integer;
            }
            break;
         case 11:
            FloatBuffer floatbuffer = this.spr_u2018_.asFloatBuffer();
            float[] afloat = (float[])this.spr_u203C_;

            int l2;
            for (int i5 = l2 = this.spr_u2020_; i5 <= this.spr_u201D_; i5 = l2) {
               int l8 = l2;
               float f1 = floatbuffer.get();
               l2++;
               afloat[l8] = f1;
            }
            break;
         case 12:
            FloatBuffer floatbuffer1 = this.spr_u2018_.asFloatBuffer();
            Float[] afloat1 = (Float[])this.spr_u203C_;

            int i3;
            for (int l4 = i3 = this.spr_u2020_; l4 <= this.spr_u201D_; l4 = i3) {
               int k8 = i3;
               Float f = floatbuffer1.get();
               i3++;
               afloat1[k8] = f;
            }
            break;
         case 13:
            LongBuffer longbuffer = this.spr_u2018_.asLongBuffer();
            long[] along = (long[])this.spr_u203C_;

            int j3;
            for (int k4 = j3 = this.spr_u2020_; k4 <= this.spr_u201D_; k4 = j3) {
               int j8 = j3;
               long j11 = longbuffer.get();
               j3++;
               along[j8] = j11;
            }
            break;
         case 14:
            LongBuffer longbuffer1 = this.spr_u2018_.asLongBuffer();
            Long[] along1 = (Long[])this.spr_u203C_;

            int k3;
            for (int j4 = k3 = this.spr_u2020_; j4 <= this.spr_u201D_; j4 = k3) {
               int i8 = k3;
               Long olong = longbuffer1.get();
               k3++;
               along1[i8] = olong;
            }
            break;
         case 15:
            DoubleBuffer doublebuffer = this.spr_u2018_.asDoubleBuffer();
            double[] adouble = (double[])this.spr_u203C_;

            int l3;
            for (int i4 = l3 = this.spr_u2020_; i4 <= this.spr_u201D_; i4 = l3) {
               int l7 = l3;
               double d0 = doublebuffer.get();
               l3++;
               adouble[l7] = d0;
            }
            break;
         case 16:
            DoubleBuffer doublebuffer1 = this.spr_u2018_.asDoubleBuffer();
            Double[] adouble1 = (Double[])this.spr_u203C_;

            int i;
            for (int l11 = i = this.spr_u2020_; l11 <= this.spr_u201D_; l11 = i) {
               int i12 = i;
               Double d1 = doublebuffer1.get();
               i++;
               adouble1[i12] = d1;
            }
            break;
         default:
            throw new sprquha(
               spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "<A\u0019F\u0010WSN\u0006P\u0007\u0003\u0011FSB\u001d\u0003\u0012Q\u0001B\n\u0003\u001cESS\u0001J\u001eJ\u0007J\u0005F]"
               )
            );
      }
   }

   public static com.spire.presentation.packages.sprwdga spr_u2546__u2042__uFEFF__u2014_(java.lang.Object arg0, int arg1, int arg2, com.spire.presentation.packages.sprtfga arg3, int arg4) {
      com.spire.presentation.packages.sprwdga recoveredValue1 = new com.spire.presentation.packages.sprwdga((java.lang.Object)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprtfga)(arg3), (int)(arg4));
      return (com.spire.presentation.packages.sprwdga)(recoveredValue1);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int spr_u250C__u2042__uFEFF__u2014_/* $VF was: spr┌⁂﻿— */(sprtfga sprtfga) {
      switch (sprfxfa.spr_u2031_[sprtfga.ordinal()]) {
         case 1:
         case 2:
         case 3:
         case 4:

            return 1;
         case 5:
         case 6:
         case 7:
         case 8:
            return 2;
         case 9:
         case 10:
         case 11:
         case 12:
            return 4;
         case 13:
         case 14:
         case 15:
         case 16:
            return 8;
         default:
            throw new sprquha(
               spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "<A\u0019F\u0010WSN\u0006P\u0007\u0003\u0011FSB\u001d\u0003\u0012Q\u0001B\n\u0003\u001cESS\u0001J\u001eJ\u0007J\u0005F]"
               )
            );
      }
   }

   public int spr_u3181__u2503_/* $VF was: sprㆁ┃ */() {
      return (this.spr_u201D_ - this.spr_u2020_ + 1) * this.spr_u2031_;
   }

   public static void spr_u222C__u203B__uFEFF__u2014_/* $VF was: spr∬※﻿— */(Object object, int i, int j, int k) {
      if (i > Array.getLength(object) * k - j) {
         throw new sprquha(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fs&f%a`z25#z5{457p2p`z5a`z&5\"z5{$f"));
      }
   }


   private sprwdga(java.lang.Object arg0, int arg1, int arg2, com.spire.presentation.packages.sprtfga arg3) {
      int recoveredValue0 = com.spire.presentation.packages.sprwdga.spr_u250C__u2042__uFEFF__u2014_((com.spire.presentation.packages.sprtfga)(arg3));
      this((java.lang.Object)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprtfga)(arg3), (int)(recoveredValue0));
      return;
   }

   private sprwdga(java.lang.Object arg0, int arg1, int arg2, com.spire.presentation.packages.sprtfga arg3, int arg4) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2026_ = arg3;
      this.spr_u2031_ = arg4;
      com.spire.presentation.packages.sprwdga.spr_u222C__u203B__uFEFF__u2014_((java.lang.Object)(arg0), (int)(arg1), (int)(arg2), (int)(arg4));
      int recoveredValue0 = (arg1 / arg4);
      this.spr_u2020_ = recoveredValue0;
      int recoveredValue1 = (arg1 + arg2);
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = (recoveredValue2 / arg4);
      this.spr_u201D_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u3181__u2503_();
      java.nio.ByteBuffer recoveredValue5 = java.nio.ByteBuffer.allocate((int)(recoveredValue4));
      this.spr_u2018_ = recoveredValue5;
      java.nio.ByteBuffer recoveredValue6 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
      java.nio.ByteOrder recoveredValue7 = java.nio.ByteOrder.LITTLE_ENDIAN;
      java.nio.ByteBuffer recoveredValue8 = ((java.nio.ByteBuffer)(recoveredValue6)).order((java.nio.ByteOrder)(recoveredValue7));
      this.spr_u2026__u203B__uFEFF__u2014_((java.lang.Object)(arg0), (com.spire.presentation.packages.sprtfga)(arg3));
      return;
   }

   private sprwdga(java.lang.Object arg0, int arg1, int arg2) {
      java.lang.Class recoveredValue0 = com.spire.presentation.packages.sprwdga.spr_u233E__u2022_((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprtfga recoveredValue1 = com.spire.presentation.packages.sprwdga.spr_u251E__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue0));
      this((java.lang.Object)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprtfga)(recoveredValue1));
      return;
   }

   private void spr_u2026__u203B__uFEFF__u2014_(java.lang.Object arg0, com.spire.presentation.packages.sprtfga arg1) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprfxfa.spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprtfga)(arg1)).ordinal();
      int recoveredValue2 = recoveredValue0[recoveredValue1];
      switch (recoveredValue2) {
         case 1: {
         java.lang.Object recoveredValue3 = (java.lang.Object)(arg0);
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               java.lang.Object recoveredValue5 = (java.lang.Object)(recoveredValue3);
               recoveredValue3 = recoveredValue5;
               continue looprecoveredValue4;
            } else {
               boolean[] recoveredValue6 = (boolean[])((java.lang.Object)(recoveredValue3));
               boolean[] recoveredValue7 = (boolean[])((java.lang.Object)(recoveredValue6));
               boolean[] recoveredValue8 = recoveredValue7;
               int recoveredValue9 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
               int recoveredValue10 = recoveredValue9;
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue9);
               looprecoveredValue13: while (true) {
                  int recoveredValue14 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
                  if (recoveredValue12 > recoveredValue14) {
                     return;
                  } else {
                     java.nio.ByteBuffer recoveredValue15 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
                     boolean recoveredValue16 = recoveredValue8[recoveredValue11];
                     if ((recoveredValue16 ? 1 : 0) == 0) {
                        byte recoveredValue17 = (byte)(0);
                        int recoveredValue18 = recoveredValue11 + (1);
                        java.nio.ByteBuffer recoveredValue19 = ((java.nio.ByteBuffer)(recoveredValue15)).put((byte)(recoveredValue17));
                        int recoveredValue20 = (int)(recoveredValue18);
                        int recoveredValue21 = (int)(recoveredValue18);
                        recoveredValue11 = recoveredValue20;
                        recoveredValue12 = recoveredValue21;
                        continue looprecoveredValue13;
                     } else {
                        byte recoveredValue22 = (byte)(1);
                        int recoveredValue23 = recoveredValue11 + (1);
                        java.nio.ByteBuffer recoveredValue24 = ((java.nio.ByteBuffer)(recoveredValue15)).put((byte)(recoveredValue22));
                        int recoveredValue25 = (int)(recoveredValue23);
                        int recoveredValue26 = (int)(recoveredValue23);
                        recoveredValue11 = recoveredValue25;
                        recoveredValue12 = recoveredValue26;
                        continue looprecoveredValue13;
                     }
                  }
               }
            }
         }
         }
         case 2: {
         java.lang.Boolean[] recoveredValue27 = (java.lang.Boolean[])((java.lang.Object)(arg0));
         java.lang.Boolean[] recoveredValue28 = (java.lang.Boolean[])((java.lang.Object)(recoveredValue27));
         java.lang.Boolean[] recoveredValue29 = recoveredValue28;
         int recoveredValue30 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue31 = recoveredValue30;
         int recoveredValue32 = (int)(recoveredValue31);
         int recoveredValue33 = (int)(recoveredValue30);
         looprecoveredValue34: while (true) {
            int recoveredValue35 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue33 > recoveredValue35) {
               return;
            } else {
               java.nio.ByteBuffer recoveredValue36 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
               java.lang.Boolean recoveredValue37 = recoveredValue29[recoveredValue32];
               boolean recoveredValue38 = ((java.lang.Boolean)(recoveredValue37)).booleanValue();
               if ((recoveredValue38 ? 1 : 0) == 0) {
                  byte recoveredValue39 = (byte)(0);
                  int recoveredValue40 = recoveredValue32 + (1);
                  java.nio.ByteBuffer recoveredValue41 = ((java.nio.ByteBuffer)(recoveredValue36)).put((byte)(recoveredValue39));
                  int recoveredValue42 = (int)(recoveredValue40);
                  int recoveredValue43 = (int)(recoveredValue40);
                  recoveredValue32 = recoveredValue42;
                  recoveredValue33 = recoveredValue43;
                  continue looprecoveredValue34;
               } else {
                  byte recoveredValue44 = (byte)(1);
                  int recoveredValue45 = recoveredValue32 + (1);
                  java.nio.ByteBuffer recoveredValue46 = ((java.nio.ByteBuffer)(recoveredValue36)).put((byte)(recoveredValue44));
                  int recoveredValue47 = (int)(recoveredValue45);
                  int recoveredValue48 = (int)(recoveredValue45);
                  recoveredValue32 = recoveredValue47;
                  recoveredValue33 = recoveredValue48;
                  continue looprecoveredValue34;
               }
            }
         }
         }
         case 3: {
         byte[] recoveredValue49 = (byte[])((java.lang.Object)(arg0));
         byte[] recoveredValue50 = (byte[])((java.lang.Object)(recoveredValue49));
         byte[] recoveredValue51 = recoveredValue50;
         int recoveredValue52 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue53 = recoveredValue52;
         int recoveredValue54 = (int)(recoveredValue53);
         int recoveredValue55 = (int)(recoveredValue52);
         looprecoveredValue56: while (true) {
            int recoveredValue57 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue55 > recoveredValue57) {
               return;
            } else {
               java.nio.ByteBuffer recoveredValue58 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
               int recoveredValue59 = recoveredValue54 + (1);
               byte recoveredValue60 = recoveredValue51[recoveredValue54];
               java.nio.ByteBuffer recoveredValue61 = ((java.nio.ByteBuffer)(recoveredValue58)).put((byte)(recoveredValue60));
               int recoveredValue62 = (int)(recoveredValue59);
               int recoveredValue63 = (int)(recoveredValue59);
               recoveredValue54 = recoveredValue62;
               recoveredValue55 = recoveredValue63;
               continue looprecoveredValue56;
            }
         }
         }
         case 4: {
         java.lang.Byte[] recoveredValue64 = (java.lang.Byte[])((java.lang.Object)(arg0));
         java.lang.Byte[] recoveredValue65 = (java.lang.Byte[])((java.lang.Object)(recoveredValue64));
         java.lang.Byte[] recoveredValue66 = recoveredValue65;
         int recoveredValue67 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue68 = recoveredValue67;
         int recoveredValue69 = (int)(recoveredValue68);
         int recoveredValue70 = (int)(recoveredValue67);
         looprecoveredValue71: while (true) {
            int recoveredValue72 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue70 > recoveredValue72) {
               return;
            } else {
               java.nio.ByteBuffer recoveredValue73 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
               int recoveredValue74 = recoveredValue69 + (1);
               java.lang.Byte recoveredValue75 = recoveredValue66[recoveredValue69];
               byte recoveredValue76 = ((java.lang.Byte)(recoveredValue75)).byteValue();
               java.nio.ByteBuffer recoveredValue77 = ((java.nio.ByteBuffer)(recoveredValue73)).put((byte)(recoveredValue76));
               int recoveredValue78 = (int)(recoveredValue74);
               int recoveredValue79 = (int)(recoveredValue74);
               recoveredValue69 = recoveredValue78;
               recoveredValue70 = recoveredValue79;
               continue looprecoveredValue71;
            }
         }
         }
         case 5: {
         java.nio.ByteBuffer recoveredValue80 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.ShortBuffer recoveredValue81 = ((java.nio.ByteBuffer)(recoveredValue80)).asShortBuffer();
         java.nio.ShortBuffer recoveredValue82 = recoveredValue81;
         short[] recoveredValue83 = (short[])((java.lang.Object)(arg0));
         short[] recoveredValue84 = (short[])((java.lang.Object)(recoveredValue83));
         short[] recoveredValue85 = recoveredValue84;
         int recoveredValue86 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue87 = recoveredValue86;
         int recoveredValue88 = (int)(recoveredValue87);
         int recoveredValue89 = (int)(recoveredValue86);
         looprecoveredValue90: while (true) {
            int recoveredValue91 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue89 > recoveredValue91) {
               return;
            } else {
               int recoveredValue92 = recoveredValue88 + (1);
               short recoveredValue93 = recoveredValue85[recoveredValue88];
               java.nio.ShortBuffer recoveredValue94 = ((java.nio.ShortBuffer)(recoveredValue82)).put((short)(recoveredValue93));
               int recoveredValue95 = (int)(recoveredValue92);
               int recoveredValue96 = (int)(recoveredValue92);
               recoveredValue88 = recoveredValue95;
               recoveredValue89 = recoveredValue96;
               continue looprecoveredValue90;
            }
         }
         }
         case 6: {
         java.nio.ByteBuffer recoveredValue97 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.ShortBuffer recoveredValue98 = ((java.nio.ByteBuffer)(recoveredValue97)).asShortBuffer();
         java.nio.ShortBuffer recoveredValue99 = recoveredValue98;
         java.lang.Short[] recoveredValue100 = (java.lang.Short[])((java.lang.Object)(arg0));
         java.lang.Short[] recoveredValue101 = (java.lang.Short[])((java.lang.Object)(recoveredValue100));
         java.lang.Short[] recoveredValue102 = recoveredValue101;
         int recoveredValue103 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue104 = recoveredValue103;
         int recoveredValue105 = (int)(recoveredValue104);
         int recoveredValue106 = (int)(recoveredValue103);
         looprecoveredValue107: while (true) {
            int recoveredValue108 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue106 > recoveredValue108) {
               return;
            } else {
               int recoveredValue109 = recoveredValue105 + (1);
               java.lang.Short recoveredValue110 = recoveredValue102[recoveredValue105];
               short recoveredValue111 = ((java.lang.Short)(recoveredValue110)).shortValue();
               java.nio.ShortBuffer recoveredValue112 = ((java.nio.ShortBuffer)(recoveredValue99)).put((short)(recoveredValue111));
               int recoveredValue113 = (int)(recoveredValue109);
               int recoveredValue114 = (int)(recoveredValue109);
               recoveredValue105 = recoveredValue113;
               recoveredValue106 = recoveredValue114;
               continue looprecoveredValue107;
            }
         }
         }
         case 7: {
         java.nio.ByteBuffer recoveredValue115 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.CharBuffer recoveredValue116 = ((java.nio.ByteBuffer)(recoveredValue115)).asCharBuffer();
         java.nio.CharBuffer recoveredValue117 = recoveredValue116;
         char[] recoveredValue118 = (char[])((java.lang.Object)(arg0));
         char[] recoveredValue119 = (char[])((java.lang.Object)(recoveredValue118));
         char[] recoveredValue120 = recoveredValue119;
         int recoveredValue121 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue122 = recoveredValue121;
         int recoveredValue123 = (int)(recoveredValue122);
         int recoveredValue124 = (int)(recoveredValue121);
         looprecoveredValue125: while (true) {
            int recoveredValue126 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue124 > recoveredValue126) {
               return;
            } else {
               int recoveredValue127 = recoveredValue123 + (1);
               char recoveredValue128 = recoveredValue120[recoveredValue123];
               java.nio.CharBuffer recoveredValue129 = ((java.nio.CharBuffer)(recoveredValue117)).put((char)(recoveredValue128));
               int recoveredValue130 = (int)(recoveredValue127);
               int recoveredValue131 = (int)(recoveredValue127);
               recoveredValue123 = recoveredValue130;
               recoveredValue124 = recoveredValue131;
               continue looprecoveredValue125;
            }
         }
         }
         case 8: {
         java.nio.ByteBuffer recoveredValue132 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.CharBuffer recoveredValue133 = ((java.nio.ByteBuffer)(recoveredValue132)).asCharBuffer();
         java.nio.CharBuffer recoveredValue134 = recoveredValue133;
         java.lang.Character[] recoveredValue135 = (java.lang.Character[])((java.lang.Object)(arg0));
         java.lang.Character[] recoveredValue136 = (java.lang.Character[])((java.lang.Object)(recoveredValue135));
         java.lang.Character[] recoveredValue137 = recoveredValue136;
         int recoveredValue138 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue139 = recoveredValue138;
         int recoveredValue140 = (int)(recoveredValue139);
         int recoveredValue141 = (int)(recoveredValue138);
         looprecoveredValue142: while (true) {
            int recoveredValue143 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue141 > recoveredValue143) {
               return;
            } else {
               int recoveredValue144 = recoveredValue140 + (1);
               java.lang.Character recoveredValue145 = recoveredValue137[recoveredValue140];
               char recoveredValue146 = ((java.lang.Character)(recoveredValue145)).charValue();
               java.nio.CharBuffer recoveredValue147 = ((java.nio.CharBuffer)(recoveredValue134)).put((char)(recoveredValue146));
               int recoveredValue148 = (int)(recoveredValue144);
               int recoveredValue149 = (int)(recoveredValue144);
               recoveredValue140 = recoveredValue148;
               recoveredValue141 = recoveredValue149;
               continue looprecoveredValue142;
            }
         }
         }
         case 9: {
         java.nio.ByteBuffer recoveredValue150 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.IntBuffer recoveredValue151 = ((java.nio.ByteBuffer)(recoveredValue150)).asIntBuffer();
         java.nio.IntBuffer recoveredValue152 = recoveredValue151;
         int[] recoveredValue153 = (int[])((java.lang.Object)(arg0));
         int[] recoveredValue154 = (int[])((java.lang.Object)(recoveredValue153));
         int[] recoveredValue155 = recoveredValue154;
         int recoveredValue156 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue157 = recoveredValue156;
         int recoveredValue158 = (int)(recoveredValue157);
         int recoveredValue159 = (int)(recoveredValue156);
         looprecoveredValue160: while (true) {
            int recoveredValue161 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue159 > recoveredValue161) {
               return;
            } else {
               int recoveredValue162 = recoveredValue158 + (1);
               int recoveredValue163 = recoveredValue155[recoveredValue158];
               java.nio.IntBuffer recoveredValue164 = ((java.nio.IntBuffer)(recoveredValue152)).put((int)(recoveredValue163));
               int recoveredValue165 = (int)(recoveredValue162);
               int recoveredValue166 = (int)(recoveredValue162);
               recoveredValue158 = recoveredValue165;
               recoveredValue159 = recoveredValue166;
               continue looprecoveredValue160;
            }
         }
         }
         case 10: {
         java.nio.ByteBuffer recoveredValue167 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.IntBuffer recoveredValue168 = ((java.nio.ByteBuffer)(recoveredValue167)).asIntBuffer();
         java.nio.IntBuffer recoveredValue169 = recoveredValue168;
         java.lang.Integer[] recoveredValue170 = (java.lang.Integer[])((java.lang.Object)(arg0));
         java.lang.Integer[] recoveredValue171 = (java.lang.Integer[])((java.lang.Object)(recoveredValue170));
         java.lang.Integer[] recoveredValue172 = recoveredValue171;
         int recoveredValue173 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue174 = recoveredValue173;
         int recoveredValue175 = (int)(recoveredValue174);
         int recoveredValue176 = (int)(recoveredValue173);
         looprecoveredValue177: while (true) {
            int recoveredValue178 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue176 > recoveredValue178) {
               return;
            } else {
               int recoveredValue179 = recoveredValue175 + (1);
               java.lang.Integer recoveredValue180 = recoveredValue172[recoveredValue175];
               int recoveredValue181 = ((java.lang.Integer)(recoveredValue180)).intValue();
               java.nio.IntBuffer recoveredValue182 = ((java.nio.IntBuffer)(recoveredValue169)).put((int)(recoveredValue181));
               int recoveredValue183 = (int)(recoveredValue179);
               int recoveredValue184 = (int)(recoveredValue179);
               recoveredValue175 = recoveredValue183;
               recoveredValue176 = recoveredValue184;
               continue looprecoveredValue177;
            }
         }
         }
         case 11: {
         java.nio.ByteBuffer recoveredValue185 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.FloatBuffer recoveredValue186 = ((java.nio.ByteBuffer)(recoveredValue185)).asFloatBuffer();
         java.nio.FloatBuffer recoveredValue187 = recoveredValue186;
         float[] recoveredValue188 = (float[])((java.lang.Object)(arg0));
         float[] recoveredValue189 = (float[])((java.lang.Object)(recoveredValue188));
         float[] recoveredValue190 = recoveredValue189;
         int recoveredValue191 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue192 = recoveredValue191;
         int recoveredValue193 = (int)(recoveredValue192);
         int recoveredValue194 = (int)(recoveredValue191);
         looprecoveredValue195: while (true) {
            int recoveredValue196 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue194 > recoveredValue196) {
               return;
            } else {
               int recoveredValue197 = recoveredValue193 + (1);
               float recoveredValue198 = recoveredValue190[recoveredValue193];
               java.nio.FloatBuffer recoveredValue199 = ((java.nio.FloatBuffer)(recoveredValue187)).put((float)(recoveredValue198));
               int recoveredValue200 = (int)(recoveredValue197);
               int recoveredValue201 = (int)(recoveredValue197);
               recoveredValue193 = recoveredValue200;
               recoveredValue194 = recoveredValue201;
               continue looprecoveredValue195;
            }
         }
         }
         case 12: {
         java.nio.ByteBuffer recoveredValue202 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.FloatBuffer recoveredValue203 = ((java.nio.ByteBuffer)(recoveredValue202)).asFloatBuffer();
         java.nio.FloatBuffer recoveredValue204 = recoveredValue203;
         java.lang.Float[] recoveredValue205 = (java.lang.Float[])((java.lang.Object)(arg0));
         java.lang.Float[] recoveredValue206 = (java.lang.Float[])((java.lang.Object)(recoveredValue205));
         java.lang.Float[] recoveredValue207 = recoveredValue206;
         int recoveredValue208 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue209 = recoveredValue208;
         int recoveredValue210 = (int)(recoveredValue209);
         int recoveredValue211 = (int)(recoveredValue208);
         looprecoveredValue212: while (true) {
            int recoveredValue213 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue211 > recoveredValue213) {
               return;
            } else {
               int recoveredValue214 = recoveredValue210 + (1);
               java.lang.Float recoveredValue215 = recoveredValue207[recoveredValue210];
               float recoveredValue216 = ((java.lang.Float)(recoveredValue215)).floatValue();
               java.nio.FloatBuffer recoveredValue217 = ((java.nio.FloatBuffer)(recoveredValue204)).put((float)(recoveredValue216));
               int recoveredValue218 = (int)(recoveredValue214);
               int recoveredValue219 = (int)(recoveredValue214);
               recoveredValue210 = recoveredValue218;
               recoveredValue211 = recoveredValue219;
               continue looprecoveredValue212;
            }
         }
         }
         case 13: {
         java.nio.ByteBuffer recoveredValue220 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.LongBuffer recoveredValue221 = ((java.nio.ByteBuffer)(recoveredValue220)).asLongBuffer();
         java.nio.LongBuffer recoveredValue222 = recoveredValue221;
         long[] recoveredValue223 = (long[])((java.lang.Object)(arg0));
         long[] recoveredValue224 = (long[])((java.lang.Object)(recoveredValue223));
         long[] recoveredValue225 = recoveredValue224;
         int recoveredValue226 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue227 = recoveredValue226;
         int recoveredValue228 = (int)(recoveredValue227);
         int recoveredValue229 = (int)(recoveredValue226);
         looprecoveredValue230: while (true) {
            int recoveredValue231 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue229 > recoveredValue231) {
               return;
            } else {
               int recoveredValue232 = recoveredValue228 + (1);
               long recoveredValue233 = recoveredValue225[recoveredValue228];
               java.nio.LongBuffer recoveredValue234 = ((java.nio.LongBuffer)(recoveredValue222)).put((long)(recoveredValue233));
               int recoveredValue235 = (int)(recoveredValue232);
               int recoveredValue236 = (int)(recoveredValue232);
               recoveredValue228 = recoveredValue235;
               recoveredValue229 = recoveredValue236;
               continue looprecoveredValue230;
            }
         }
         }
         case 14: {
         java.nio.ByteBuffer recoveredValue237 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.LongBuffer recoveredValue238 = ((java.nio.ByteBuffer)(recoveredValue237)).asLongBuffer();
         java.nio.LongBuffer recoveredValue239 = recoveredValue238;
         java.lang.Long[] recoveredValue240 = (java.lang.Long[])((java.lang.Object)(arg0));
         java.lang.Long[] recoveredValue241 = (java.lang.Long[])((java.lang.Object)(recoveredValue240));
         java.lang.Long[] recoveredValue242 = recoveredValue241;
         int recoveredValue243 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue244 = recoveredValue243;
         int recoveredValue245 = (int)(recoveredValue244);
         int recoveredValue246 = (int)(recoveredValue243);
         looprecoveredValue247: while (true) {
            int recoveredValue248 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue246 > recoveredValue248) {
               return;
            } else {
               int recoveredValue249 = recoveredValue245 + (1);
               java.lang.Long recoveredValue250 = recoveredValue242[recoveredValue245];
               long recoveredValue251 = ((java.lang.Long)(recoveredValue250)).longValue();
               java.nio.LongBuffer recoveredValue252 = ((java.nio.LongBuffer)(recoveredValue239)).put((long)(recoveredValue251));
               int recoveredValue253 = (int)(recoveredValue249);
               int recoveredValue254 = (int)(recoveredValue249);
               recoveredValue245 = recoveredValue253;
               recoveredValue246 = recoveredValue254;
               continue looprecoveredValue247;
            }
         }
         }
         case 15: {
         java.nio.ByteBuffer recoveredValue255 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.DoubleBuffer recoveredValue256 = ((java.nio.ByteBuffer)(recoveredValue255)).asDoubleBuffer();
         java.nio.DoubleBuffer recoveredValue257 = recoveredValue256;
         double[] recoveredValue258 = (double[])((java.lang.Object)(arg0));
         double[] recoveredValue259 = (double[])((java.lang.Object)(recoveredValue258));
         double[] recoveredValue260 = recoveredValue259;
         int recoveredValue261 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue262 = recoveredValue261;
         int recoveredValue263 = (int)(recoveredValue262);
         int recoveredValue264 = (int)(recoveredValue261);
         looprecoveredValue265: while (true) {
            int recoveredValue266 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue264 > recoveredValue266) {
               return;
            } else {
               int recoveredValue267 = recoveredValue263 + (1);
               double recoveredValue268 = recoveredValue260[recoveredValue263];
               java.nio.DoubleBuffer recoveredValue269 = ((java.nio.DoubleBuffer)(recoveredValue257)).put((double)(recoveredValue268));
               int recoveredValue270 = (int)(recoveredValue267);
               int recoveredValue271 = (int)(recoveredValue267);
               recoveredValue263 = recoveredValue270;
               recoveredValue264 = recoveredValue271;
               continue looprecoveredValue265;
            }
         }
         }
         case 16: {
         java.nio.ByteBuffer recoveredValue272 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2018_;
         java.nio.DoubleBuffer recoveredValue273 = ((java.nio.ByteBuffer)(recoveredValue272)).asDoubleBuffer();
         java.nio.DoubleBuffer recoveredValue274 = recoveredValue273;
         java.lang.Double[] recoveredValue275 = (java.lang.Double[])((java.lang.Object)(arg0));
         java.lang.Double[] recoveredValue276 = (java.lang.Double[])((java.lang.Object)(recoveredValue275));
         java.lang.Double[] recoveredValue277 = recoveredValue276;
         int recoveredValue278 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u2020_;
         int recoveredValue279 = recoveredValue278;
         int recoveredValue280 = (int)(recoveredValue279);
         int recoveredValue281 = (int)(recoveredValue278);
         looprecoveredValue282: while (true) {
            int recoveredValue283 = ((com.spire.presentation.packages.sprwdga)(this)).spr_u201D_;
            if (recoveredValue281 > recoveredValue283) {
               return;
            } else {
               int recoveredValue284 = recoveredValue280 + (1);
               java.lang.Double recoveredValue285 = recoveredValue277[recoveredValue280];
               double recoveredValue286 = ((java.lang.Double)(recoveredValue285)).doubleValue();
               java.nio.DoubleBuffer recoveredValue287 = ((java.nio.DoubleBuffer)(recoveredValue274)).put((double)(recoveredValue286));
               int recoveredValue288 = (int)(recoveredValue284);
               int recoveredValue289 = (int)(recoveredValue284);
               recoveredValue280 = recoveredValue288;
               recoveredValue281 = recoveredValue289;
               continue looprecoveredValue282;
            }
         }
         }
         default: {
         com.spire.presentation.packages.sprquha recoveredValue293 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprhtc.spr_u2156__u201C_((java.lang.String)(("Z\"\u007f%v45-`3a`w%5!{`t2g!l`z&50g)x)a)c%;"))))));
         throw recoveredValue293;
         }
      }
   }
}
