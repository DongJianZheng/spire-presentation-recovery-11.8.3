package com.spire.presentation.packages;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;

public abstract class sprbyfa extends CharsetEncoder {
   private String[] spr_u203C_;
   private final sprewfa spr_u201D_ = new sprewfa();
   private short[] spr_u2031_;

   public byte[] spr_u2022__u203B__uFEFF__u2014_/* $VF was: spr•※﻿— */(char i, char j) {
      return null;
   }

   public sprbyfa(Charset charset, short[] ashort, String[] astring, float f, float f1) {
      super(charset, f, f1);
      this.spr_u2031_ = ashort;
      this.spr_u203C_ = astring;
   }

   public sprbyfa(Charset charset, short[] ashort, String[] astring, byte[] abyte) {
      super(charset, 2.0F, 2.0F, abyte);
      this.spr_u2031_ = ashort;
      this.spr_u203C_ = astring;
   }

   public int spr_u2584__u2042__uFEFF__u2014_/* $VF was: spr▄⁂﻿— */(char i) {
      return i < 128 ? (byte)i : -1;
   }

   @Override
   public java.nio.charset.CoderResult encodeLoop(java.nio.CharBuffer arg0, java.nio.ByteBuffer arg1) {
      boolean recoveredValue0 = ((java.nio.CharBuffer)(arg0)).hasArray();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.nio.charset.CoderResult recoveredValue1 = this.spr_u2505__u203B__uFEFF__u2014_((java.nio.CharBuffer)(arg0), (java.nio.ByteBuffer)(arg1));
         return (java.nio.charset.CoderResult)(recoveredValue1);
      } else {
         boolean recoveredValue2 = ((java.nio.ByteBuffer)(arg1)).hasArray();
         if ((recoveredValue2 ? 1 : 0) == 0) {
            java.nio.charset.CoderResult recoveredValue3 = this.spr_u2505__u203B__uFEFF__u2014_((java.nio.CharBuffer)(arg0), (java.nio.ByteBuffer)(arg1));
            return (java.nio.charset.CoderResult)(recoveredValue3);
         } else {
            java.nio.charset.CoderResult recoveredValue4 = this.spr_u2444__u2042__uFEFF__u2014_((java.nio.CharBuffer)(arg0), (java.nio.ByteBuffer)(arg1));
            return (java.nio.charset.CoderResult)(recoveredValue4);
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 3;
      int k1 = 5 << 4 ^ 1 << 1;
      int l1 = 4 << 4 ^ 3 << 2 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprbyfa(Charset charset, short[] ashort, String[] astring, byte[] abyte, float f, float f1) {
      super(charset, f, f1, abyte);
      this.spr_u2031_ = ashort;
      this.spr_u203C_ = astring;
   }

   @Override
   public boolean canEncode(char i) {
      return this.spr_u2584__u2042__uFEFF__u2014_/* $VF was: spr▄⁂﻿— */((char)i) != -1 || this.spr_u3181__u2042__uFEFF__u2014_/* $VF was: sprㆁ⁂﻿— */((char)i) != 0;
   }

   public int spr_u3181__u2042__uFEFF__u2014_/* $VF was: sprㆁ⁂﻿— */(char i) {
      int j = this.spr_u2031_[(i & 0xFF00) >> 8] << 8;
      return this.spr_u203C_[j >> 12].charAt((j & 4095) + (i & 0xFF));
   }

   public sprbyfa(Charset charset, short[] ashort, String[] astring) {
      super(charset, 2.0F, 2.0F);
      this.spr_u2031_ = ashort;
      this.spr_u203C_ = astring;
   }

   private java.nio.charset.CoderResult spr_u2505__u203B__uFEFF__u2014_(java.nio.CharBuffer arg0, java.nio.ByteBuffer arg1) {
      int recoveredValue0 = ((java.nio.CharBuffer)(arg0)).position();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (int)(recoveredValue1);
      java.nio.CharBuffer recoveredValue3 = (java.nio.CharBuffer)(arg0);
      looprecoveredValue4: while (true) {
         int recoveredValue25;
         int recoveredValue26;
         java.nio.charset.CoderResult recoveredValue27;
         int recoveredValue28;
         int recoveredValue29;
         int recoveredValue30;
         tryExitrecoveredValue5: {
   tryExitrecoveredValue6: {
   tryExitrecoveredValue7: {
   tryExitrecoveredValue8: {
   try {
            boolean recoveredValue9 = ((java.nio.CharBuffer)(recoveredValue3)).hasRemaining();
            if ((recoveredValue9 ? 1 : 0) == 0) {
               
               break tryExitrecoveredValue8;
            } else {
               char recoveredValue11 = ((java.nio.CharBuffer)(arg0)).get();
               char recoveredValue12 = recoveredValue11;
               boolean recoveredValue13 = com.spire.presentation.packages.sprdgga.spr_u2515__u203B__uFEFF__u2014_((int)(recoveredValue11));
               if ((recoveredValue13 ? 1 : 0) == 0) {
                  recoveredValue30 = (int)(recoveredValue12);
                  break tryExitrecoveredValue7;
               } else {
                  com.spire.presentation.packages.sprewfa recoveredValue15 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u201D_;
                  int recoveredValue16 = ((com.spire.presentation.packages.sprewfa)(recoveredValue15)).spr_u322F__u20E0__u2042__uFEFF__u2014_((char)(recoveredValue12), (java.nio.CharBuffer)(arg0));
                  int recoveredValue17 = recoveredValue16;
                  if (!(recoveredValue16 >= 0)) {
                     com.spire.presentation.packages.sprewfa recoveredValue18 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u201D_;
                     java.nio.charset.CoderResult recoveredValue19 = ((com.spire.presentation.packages.sprewfa)(recoveredValue18)).spr_u232D__u203B__uFEFF__u2014_();
                     java.nio.charset.CoderResult recoveredValue20 = recoveredValue19;
                     recoveredValue25 = (int)(recoveredValue12);
   recoveredValue26 = (int)(recoveredValue17);
   recoveredValue27 = (java.nio.charset.CoderResult)(recoveredValue20);
                     break tryExitrecoveredValue5;
                  }
                  recoveredValue28 = (int)(recoveredValue12);
   recoveredValue29 = (int)(recoveredValue17);
                  break tryExitrecoveredValue6;
               }
            }
         } catch (java.lang.Throwable recoveredValue23) {
            java.nio.Buffer recoveredValue24 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue23;
         }
         }
         java.nio.charset.CoderResult recoveredValue37;
         tryExitrecoveredValue31: {
   try {
            java.nio.charset.CoderResult recoveredValue32 = java.nio.charset.CoderResult.UNDERFLOW;
            java.nio.charset.CoderResult recoveredValue33 = recoveredValue32;
            recoveredValue37 = (java.nio.charset.CoderResult)(recoveredValue33);
            break tryExitrecoveredValue31;
         } catch (java.lang.Throwable recoveredValue35) {
            java.nio.Buffer recoveredValue36 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue35;
         }
         }
         java.nio.Buffer recoveredValue38 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue37);
   
         }
         java.nio.charset.CoderResult recoveredValue47;
         tryExitrecoveredValue39: {
   tryExitrecoveredValue40: {
   try {
            if (!(recoveredValue30 < 65534)) {
               java.nio.charset.CoderResult recoveredValue41 = java.nio.charset.CoderResult.unmappableForLength((int)(1));
               java.nio.charset.CoderResult recoveredValue42 = recoveredValue41;
               recoveredValue47 = (java.nio.charset.CoderResult)(recoveredValue42);
               break tryExitrecoveredValue39;
            }
            
            break tryExitrecoveredValue40;
         } catch (java.lang.Throwable recoveredValue45) {
            java.nio.Buffer recoveredValue46 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue45;
         }
         }
         int recoveredValue61;
         java.nio.charset.CoderResult recoveredValue62;
         int recoveredValue63;
         int recoveredValue64;
         tryExitrecoveredValue48: {
   tryExitrecoveredValue49: {
   tryExitrecoveredValue50: {
   try {
            int recoveredValue51 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u2584__u2042__uFEFF__u2014_((char)((char)(recoveredValue30)));
            int recoveredValue52 = recoveredValue51;
            if (recoveredValue51 == -1) {
               recoveredValue64 = (int)(recoveredValue52);
               break tryExitrecoveredValue50;
            } else {
               int recoveredValue54 = ((java.nio.ByteBuffer)(arg1)).remaining();
               if (!(recoveredValue54 >= 1)) {
                  java.nio.charset.CoderResult recoveredValue55 = java.nio.charset.CoderResult.OVERFLOW;
                  java.nio.charset.CoderResult recoveredValue56 = recoveredValue55;
                  recoveredValue61 = (int)(recoveredValue52);
   recoveredValue62 = (java.nio.charset.CoderResult)(recoveredValue56);
                  break tryExitrecoveredValue48;
               }
               recoveredValue63 = (int)(recoveredValue52);
               break tryExitrecoveredValue49;
            }
         } catch (java.lang.Throwable recoveredValue59) {
            java.nio.Buffer recoveredValue60 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue59;
         }
         }
         int recoveredValue79;
         java.nio.charset.CoderResult recoveredValue80;
         int recoveredValue81;
         int recoveredValue82;
         tryExitrecoveredValue65: {
   tryExitrecoveredValue66: {
   tryExitrecoveredValue67: {
   try {
            int recoveredValue68 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u3181__u2042__uFEFF__u2014_((char)((char)(recoveredValue30)));
            int recoveredValue69 = recoveredValue68;
            if (recoveredValue68 == 0) {
               recoveredValue82 = (int)(recoveredValue69);
               break tryExitrecoveredValue67;
            } else {
               if (recoveredValue30 == 0) {
                  recoveredValue82 = (int)(recoveredValue69);
                  break tryExitrecoveredValue67;
               } else {
                  int recoveredValue72 = ((java.nio.ByteBuffer)(arg1)).remaining();
                  if (!(recoveredValue72 >= 2)) {
                     java.nio.charset.CoderResult recoveredValue73 = java.nio.charset.CoderResult.OVERFLOW;
                     java.nio.charset.CoderResult recoveredValue74 = recoveredValue73;
                     recoveredValue79 = (int)(recoveredValue69);
   recoveredValue80 = (java.nio.charset.CoderResult)(recoveredValue74);
                     break tryExitrecoveredValue65;
                  }
                  recoveredValue81 = (int)(recoveredValue69);
                  break tryExitrecoveredValue66;
               }
            }
         } catch (java.lang.Throwable recoveredValue77) {
            java.nio.Buffer recoveredValue78 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue77;
         }
         }
         java.nio.charset.CoderResult recoveredValue89;
         tryExitrecoveredValue83: {
   try {
            java.nio.charset.CoderResult recoveredValue84 = java.nio.charset.CoderResult.unmappableForLength((int)(1));
            java.nio.charset.CoderResult recoveredValue85 = recoveredValue84;
            recoveredValue89 = (java.nio.charset.CoderResult)(recoveredValue85);
            break tryExitrecoveredValue83;
         } catch (java.lang.Throwable recoveredValue87) {
            java.nio.Buffer recoveredValue88 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue87;
         }
         }
         java.nio.Buffer recoveredValue90 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue89);
   
         }
         int recoveredValue91 = (int)(recoveredValue2);
         int recoveredValue104;
         tryExitrecoveredValue92: {
   try {
            int recoveredValue93 = recoveredValue2 + (1);
            recoveredValue91 = (int)(recoveredValue93);
            int recoveredValue94 = (recoveredValue81 & 65280);
            int recoveredValue95 = (recoveredValue94 >> 8);
            byte recoveredValue96 = (byte)(recoveredValue95);
            java.nio.ByteBuffer recoveredValue97 = ((java.nio.ByteBuffer)(arg1)).put((byte)(recoveredValue96));
            byte recoveredValue98 = (byte)(recoveredValue81);
            java.nio.ByteBuffer recoveredValue99 = ((java.nio.ByteBuffer)(arg1)).put((byte)(recoveredValue98));
            recoveredValue104 = (int)(recoveredValue93);
            break tryExitrecoveredValue92;
         } catch (java.lang.Throwable recoveredValue101) {
            int recoveredValue102 = recoveredValue91;
            java.nio.Buffer recoveredValue103 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue102));
            throw recoveredValue101;
         }
         }
         int recoveredValue105 = (int)(recoveredValue104);
         java.nio.CharBuffer recoveredValue106 = (java.nio.CharBuffer)(arg0);
         recoveredValue2 = recoveredValue105;
         recoveredValue3 = recoveredValue106;
         continue looprecoveredValue4;
   
         }
         java.nio.Buffer recoveredValue107 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue80);
   
   
         }
         int recoveredValue108 = (int)(recoveredValue2);
         int recoveredValue117;
         tryExitrecoveredValue109: {
   try {
            int recoveredValue110 = recoveredValue2 + (1);
            recoveredValue108 = (int)(recoveredValue110);
            byte recoveredValue111 = (byte)(recoveredValue63);
            java.nio.ByteBuffer recoveredValue112 = ((java.nio.ByteBuffer)(arg1)).put((byte)(recoveredValue111));
            recoveredValue117 = (int)(recoveredValue110);
            break tryExitrecoveredValue109;
         } catch (java.lang.Throwable recoveredValue114) {
            int recoveredValue115 = recoveredValue108;
            java.nio.Buffer recoveredValue116 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue115));
            throw recoveredValue114;
         }
         }
         int recoveredValue118 = (int)(recoveredValue117);
         java.nio.CharBuffer recoveredValue119 = (java.nio.CharBuffer)(arg0);
         recoveredValue2 = recoveredValue118;
         recoveredValue3 = recoveredValue119;
         continue looprecoveredValue4;
   
         }
         java.nio.Buffer recoveredValue120 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue62);
   
   
         }
         java.nio.Buffer recoveredValue121 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue47);
   
   
         }
         int recoveredValue137;
         byte[] recoveredValue138;
         java.nio.charset.CoderResult recoveredValue139;
         int recoveredValue140;
         byte[] recoveredValue141;
         tryExitrecoveredValue122: {
   tryExitrecoveredValue123: {
   try {
            char recoveredValue124 = com.spire.presentation.packages.sprdgga.spr_u250D__u2042__uFEFF__u2014_((int)(recoveredValue29));
            char recoveredValue125 = recoveredValue124;
            byte[] recoveredValue126 = new byte[2];
            byte[] recoveredValue127 = recoveredValue126;
            byte[] recoveredValue128 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u2022__u203B__uFEFF__u2014_((char)((char)(recoveredValue28)), (char)(recoveredValue125));
            byte[] recoveredValue129 = recoveredValue128;
            if (!(recoveredValue128 != null)) {
               com.spire.presentation.packages.sprewfa recoveredValue130 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u201D_;
               java.nio.charset.CoderResult recoveredValue131 = ((com.spire.presentation.packages.sprewfa)(recoveredValue130)).spr_u2541__u2042__uFEFF__u2014_();
               java.nio.charset.CoderResult recoveredValue132 = recoveredValue131;
               recoveredValue137 = (int)(recoveredValue125);
   recoveredValue138 = (byte[])(recoveredValue129);
   recoveredValue139 = (java.nio.charset.CoderResult)(recoveredValue132);
               break tryExitrecoveredValue122;
            }
            recoveredValue140 = (int)(recoveredValue125);
   recoveredValue141 = (byte[])(recoveredValue129);
            break tryExitrecoveredValue123;
         } catch (java.lang.Throwable recoveredValue135) {
            java.nio.Buffer recoveredValue136 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue135;
         }
         }
         java.nio.charset.CoderResult recoveredValue151;
         tryExitrecoveredValue142: {
   tryExitrecoveredValue143: {
   try {
            int recoveredValue144 = ((java.nio.ByteBuffer)(arg1)).remaining();
            if (!(recoveredValue144 >= 2)) {
               java.nio.charset.CoderResult recoveredValue145 = java.nio.charset.CoderResult.OVERFLOW;
               java.nio.charset.CoderResult recoveredValue146 = recoveredValue145;
               recoveredValue151 = (java.nio.charset.CoderResult)(recoveredValue146);
               break tryExitrecoveredValue142;
            }
            
            break tryExitrecoveredValue143;
         } catch (java.lang.Throwable recoveredValue149) {
            java.nio.Buffer recoveredValue150 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue149;
         }
         }
         int recoveredValue152 = (int)(recoveredValue2);
         int recoveredValue163;
         tryExitrecoveredValue153: {
   try {
            int recoveredValue154 = recoveredValue2 + (2);
            recoveredValue152 = (int)(recoveredValue154);
            byte recoveredValue155 = recoveredValue141[0];
            java.nio.ByteBuffer recoveredValue156 = ((java.nio.ByteBuffer)(arg1)).put((byte)(recoveredValue155));
            byte recoveredValue157 = recoveredValue141[1];
            java.nio.ByteBuffer recoveredValue158 = ((java.nio.ByteBuffer)(arg1)).put((byte)(recoveredValue157));
            recoveredValue163 = (int)(recoveredValue154);
            break tryExitrecoveredValue153;
         } catch (java.lang.Throwable recoveredValue160) {
            int recoveredValue161 = recoveredValue152;
            java.nio.Buffer recoveredValue162 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue161));
            throw recoveredValue160;
         }
         }
         int recoveredValue164 = (int)(recoveredValue163);
         java.nio.CharBuffer recoveredValue165 = (java.nio.CharBuffer)(arg0);
         recoveredValue2 = recoveredValue164;
         recoveredValue3 = recoveredValue165;
         continue looprecoveredValue4;
   
         }
         java.nio.Buffer recoveredValue166 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue151);
   
   
         }
         java.nio.Buffer recoveredValue167 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue139);
   
   
         }
         java.nio.Buffer recoveredValue168 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue27);
      }
   }

   private java.nio.charset.CoderResult spr_u2444__u2042__uFEFF__u2014_(java.nio.CharBuffer arg0, java.nio.ByteBuffer arg1) {
      char[] recoveredValue0 = ((java.nio.CharBuffer)(arg0)).array();
      char[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
      int recoveredValue3 = ((java.nio.CharBuffer)(arg0)).position();
      int recoveredValue4 = (recoveredValue2 + recoveredValue3);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
      int recoveredValue7 = ((java.nio.CharBuffer)(arg0)).limit();
      int recoveredValue8 = (recoveredValue6 + recoveredValue7);
      int recoveredValue9 = recoveredValue8;
      byte[] recoveredValue10 = ((java.nio.ByteBuffer)(arg1)).array();
      byte[] recoveredValue11 = recoveredValue10;
      int recoveredValue12 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
      int recoveredValue13 = ((java.nio.ByteBuffer)(arg1)).position();
      int recoveredValue14 = (recoveredValue12 + recoveredValue13);
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
      int recoveredValue17 = ((java.nio.ByteBuffer)(arg1)).limit();
      int recoveredValue18 = (recoveredValue16 + recoveredValue17);
      int recoveredValue19 = recoveredValue18;
      int recoveredValue20 = (int)(recoveredValue5);
      int recoveredValue21 = (int)(recoveredValue15);
      int recoveredValue22 = (int)(recoveredValue5);
      looprecoveredValue23: while (true) {
         int recoveredValue47;
         java.nio.charset.CoderResult recoveredValue48;
         int recoveredValue49;
         int recoveredValue50;
         tryExitrecoveredValue24: {
   tryExitrecoveredValue25: {
   tryExitrecoveredValue26: {
   tryExitrecoveredValue27: {
   try {
            if (recoveredValue22 >= recoveredValue9) {
               
               break tryExitrecoveredValue27;
            } else {
               char recoveredValue29 = recoveredValue1[recoveredValue20];
               char recoveredValue30 = recoveredValue29;
               boolean recoveredValue31 = com.spire.presentation.packages.sprdgga.spr_u2515__u203B__uFEFF__u2014_((int)(recoveredValue29));
               if ((recoveredValue31 ? 1 : 0) == 0) {
                  recoveredValue50 = (int)(recoveredValue30);
                  break tryExitrecoveredValue26;
               } else {
                  com.spire.presentation.packages.sprewfa recoveredValue33 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u201D_;
                  int recoveredValue34 = ((com.spire.presentation.packages.sprewfa)(recoveredValue33)).spr_u2510__u2042__uFEFF__u2014_((char)(recoveredValue30), (char[])(recoveredValue1), (int)(recoveredValue20), (int)(recoveredValue9));
                  if (!(recoveredValue34 >= 0)) {
                     com.spire.presentation.packages.sprewfa recoveredValue35 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u201D_;
                     java.nio.charset.CoderResult recoveredValue36 = ((com.spire.presentation.packages.sprewfa)(recoveredValue35)).spr_u232D__u203B__uFEFF__u2014_();
                     java.nio.charset.CoderResult recoveredValue37 = recoveredValue36;
                     recoveredValue47 = (int)(recoveredValue30);
   recoveredValue48 = (java.nio.charset.CoderResult)(recoveredValue37);
                     break tryExitrecoveredValue24;
                  }
                  recoveredValue49 = (int)(recoveredValue30);
                  break tryExitrecoveredValue25;
               }
            }
         } catch (java.lang.Throwable recoveredValue40) {
            int recoveredValue41 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue42 = (recoveredValue20 - recoveredValue41);
            java.nio.Buffer recoveredValue43 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue42));
            int recoveredValue44 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue45 = (recoveredValue21 - recoveredValue44);
            java.nio.Buffer recoveredValue46 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue45));
            throw recoveredValue40;
         }
         }
         java.nio.charset.CoderResult recoveredValue62;
         tryExitrecoveredValue51: {
   try {
            java.nio.charset.CoderResult recoveredValue52 = java.nio.charset.CoderResult.UNDERFLOW;
            java.nio.charset.CoderResult recoveredValue53 = recoveredValue52;
            recoveredValue62 = (java.nio.charset.CoderResult)(recoveredValue53);
            break tryExitrecoveredValue51;
         } catch (java.lang.Throwable recoveredValue55) {
            int recoveredValue56 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue57 = (recoveredValue20 - recoveredValue56);
            java.nio.Buffer recoveredValue58 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue57));
            int recoveredValue59 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue60 = (recoveredValue21 - recoveredValue59);
            java.nio.Buffer recoveredValue61 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue60));
            throw recoveredValue55;
         }
         }
         int recoveredValue63 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
         int recoveredValue64 = (recoveredValue20 - recoveredValue63);
         java.nio.Buffer recoveredValue65 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue64));
         int recoveredValue66 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue67 = (recoveredValue21 - recoveredValue66);
         java.nio.Buffer recoveredValue68 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue67));
         return (java.nio.charset.CoderResult)(recoveredValue62);
   
         }
         java.nio.charset.CoderResult recoveredValue82;
         tryExitrecoveredValue69: {
   tryExitrecoveredValue70: {
   try {
            if (!(recoveredValue50 < 65534)) {
               java.nio.charset.CoderResult recoveredValue71 = java.nio.charset.CoderResult.unmappableForLength((int)(1));
               java.nio.charset.CoderResult recoveredValue72 = recoveredValue71;
               recoveredValue82 = (java.nio.charset.CoderResult)(recoveredValue72);
               break tryExitrecoveredValue69;
            }
            
            break tryExitrecoveredValue70;
         } catch (java.lang.Throwable recoveredValue75) {
            int recoveredValue76 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue77 = (recoveredValue20 - recoveredValue76);
            java.nio.Buffer recoveredValue78 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue77));
            int recoveredValue79 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue80 = (recoveredValue21 - recoveredValue79);
            java.nio.Buffer recoveredValue81 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue80));
            throw recoveredValue75;
         }
         }
         int recoveredValue101;
         java.nio.charset.CoderResult recoveredValue102;
         int recoveredValue103;
         int recoveredValue104;
         tryExitrecoveredValue83: {
   tryExitrecoveredValue84: {
   tryExitrecoveredValue85: {
   try {
            int recoveredValue86 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u2584__u2042__uFEFF__u2014_((char)((char)(recoveredValue50)));
            int recoveredValue87 = recoveredValue86;
            if (recoveredValue86 == -1) {
               recoveredValue104 = (int)(recoveredValue87);
               break tryExitrecoveredValue85;
            } else {
               int recoveredValue89 = (recoveredValue19 - recoveredValue21);
               if (!(recoveredValue89 >= 1)) {
                  java.nio.charset.CoderResult recoveredValue90 = java.nio.charset.CoderResult.OVERFLOW;
                  java.nio.charset.CoderResult recoveredValue91 = recoveredValue90;
                  recoveredValue101 = (int)(recoveredValue87);
   recoveredValue102 = (java.nio.charset.CoderResult)(recoveredValue91);
                  break tryExitrecoveredValue83;
               }
               recoveredValue103 = (int)(recoveredValue87);
               break tryExitrecoveredValue84;
            }
         } catch (java.lang.Throwable recoveredValue94) {
            int recoveredValue95 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue96 = (recoveredValue20 - recoveredValue95);
            java.nio.Buffer recoveredValue97 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue96));
            int recoveredValue98 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue99 = (recoveredValue21 - recoveredValue98);
            java.nio.Buffer recoveredValue100 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue99));
            throw recoveredValue94;
         }
         }
         int recoveredValue124;
         java.nio.charset.CoderResult recoveredValue125;
         int recoveredValue126;
         int recoveredValue127;
         tryExitrecoveredValue105: {
   tryExitrecoveredValue106: {
   tryExitrecoveredValue107: {
   try {
            int recoveredValue108 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u3181__u2042__uFEFF__u2014_((char)((char)(recoveredValue50)));
            int recoveredValue109 = recoveredValue108;
            if (recoveredValue108 == 0) {
               recoveredValue127 = (int)(recoveredValue109);
               break tryExitrecoveredValue107;
            } else {
               if (recoveredValue50 == 0) {
                  recoveredValue127 = (int)(recoveredValue109);
                  break tryExitrecoveredValue107;
               } else {
                  int recoveredValue112 = (recoveredValue19 - recoveredValue21);
                  if (!(recoveredValue112 >= 2)) {
                     java.nio.charset.CoderResult recoveredValue113 = java.nio.charset.CoderResult.OVERFLOW;
                     java.nio.charset.CoderResult recoveredValue114 = recoveredValue113;
                     recoveredValue124 = (int)(recoveredValue109);
   recoveredValue125 = (java.nio.charset.CoderResult)(recoveredValue114);
                     break tryExitrecoveredValue105;
                  }
                  recoveredValue126 = (int)(recoveredValue109);
                  break tryExitrecoveredValue106;
               }
            }
         } catch (java.lang.Throwable recoveredValue117) {
            int recoveredValue118 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue119 = (recoveredValue20 - recoveredValue118);
            java.nio.Buffer recoveredValue120 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue119));
            int recoveredValue121 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue122 = (recoveredValue21 - recoveredValue121);
            java.nio.Buffer recoveredValue123 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue122));
            throw recoveredValue117;
         }
         }
         java.nio.charset.CoderResult recoveredValue139;
         tryExitrecoveredValue128: {
   try {
            java.nio.charset.CoderResult recoveredValue129 = java.nio.charset.CoderResult.unmappableForLength((int)(1));
            java.nio.charset.CoderResult recoveredValue130 = recoveredValue129;
            recoveredValue139 = (java.nio.charset.CoderResult)(recoveredValue130);
            break tryExitrecoveredValue128;
         } catch (java.lang.Throwable recoveredValue132) {
            int recoveredValue133 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue134 = (recoveredValue20 - recoveredValue133);
            java.nio.Buffer recoveredValue135 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue134));
            int recoveredValue136 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue137 = (recoveredValue21 - recoveredValue136);
            java.nio.Buffer recoveredValue138 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue137));
            throw recoveredValue132;
         }
         }
         int recoveredValue140 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
         int recoveredValue141 = (recoveredValue20 - recoveredValue140);
         java.nio.Buffer recoveredValue142 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue141));
         int recoveredValue143 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue144 = (recoveredValue21 - recoveredValue143);
         java.nio.Buffer recoveredValue145 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue144));
         return (java.nio.charset.CoderResult)(recoveredValue139);
   
         }
         int recoveredValue146 = (int)(recoveredValue20);
         int recoveredValue147 = (int)(recoveredValue21);
         int recoveredValue167;
         int recoveredValue168;
         int recoveredValue169;
         tryExitrecoveredValue148: {
   try {
            int recoveredValue149 = (recoveredValue126 & 65280);
            int recoveredValue150 = recoveredValue21 + (1);
            recoveredValue147 = (int)(recoveredValue150);
            int recoveredValue151 = (recoveredValue149 >> 8);
            byte recoveredValue152 = (byte)(recoveredValue151);
            recoveredValue11[recoveredValue21] = recoveredValue152;
            int recoveredValue153 = (recoveredValue126 & 255);
            int recoveredValue154 = recoveredValue150 + (1);
            recoveredValue147 = (int)(recoveredValue154);
            byte recoveredValue155 = (byte)(recoveredValue153);
            int recoveredValue156 = recoveredValue20 + (1);
            recoveredValue146 = (int)(recoveredValue156);
            recoveredValue11[recoveredValue150] = recoveredValue155;
            recoveredValue167 = (int)(recoveredValue156);
   recoveredValue168 = (int)(recoveredValue154);
   recoveredValue169 = (int)(recoveredValue156);
            break tryExitrecoveredValue148;
         } catch (java.lang.Throwable recoveredValue158) {
            int recoveredValue159 = recoveredValue146;
            int recoveredValue160 = recoveredValue147;
            int recoveredValue161 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue162 = (recoveredValue159 - recoveredValue161);
            java.nio.Buffer recoveredValue163 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue162));
            int recoveredValue164 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue165 = (recoveredValue160 - recoveredValue164);
            java.nio.Buffer recoveredValue166 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue165));
            throw recoveredValue158;
         }
         }
         int recoveredValue170 = (int)(recoveredValue167);
         int recoveredValue171 = (int)(recoveredValue168);
         int recoveredValue172 = (int)(recoveredValue169);
         recoveredValue20 = recoveredValue170;
         recoveredValue21 = recoveredValue171;
         recoveredValue22 = recoveredValue172;
         continue looprecoveredValue23;
   
         }
         int recoveredValue173 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
         int recoveredValue174 = (recoveredValue20 - recoveredValue173);
         java.nio.Buffer recoveredValue175 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue174));
         int recoveredValue176 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue177 = (recoveredValue21 - recoveredValue176);
         java.nio.Buffer recoveredValue178 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue177));
         return (java.nio.charset.CoderResult)(recoveredValue125);
   
   
         }
         int recoveredValue179 = (int)(recoveredValue20);
         int recoveredValue180 = (int)(recoveredValue21);
         int recoveredValue195;
         int recoveredValue196;
         int recoveredValue197;
         tryExitrecoveredValue181: {
   try {
            byte recoveredValue182 = (byte)(recoveredValue103);
            int recoveredValue183 = recoveredValue21 + (1);
            recoveredValue180 = (int)(recoveredValue183);
            int recoveredValue184 = recoveredValue20 + (1);
            recoveredValue179 = (int)(recoveredValue184);
            recoveredValue11[recoveredValue21] = recoveredValue182;
            recoveredValue195 = (int)(recoveredValue184);
   recoveredValue196 = (int)(recoveredValue183);
   recoveredValue197 = (int)(recoveredValue184);
            break tryExitrecoveredValue181;
         } catch (java.lang.Throwable recoveredValue186) {
            int recoveredValue187 = recoveredValue179;
            int recoveredValue188 = recoveredValue180;
            int recoveredValue189 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue190 = (recoveredValue187 - recoveredValue189);
            java.nio.Buffer recoveredValue191 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue190));
            int recoveredValue192 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue193 = (recoveredValue188 - recoveredValue192);
            java.nio.Buffer recoveredValue194 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue193));
            throw recoveredValue186;
         }
         }
         int recoveredValue198 = (int)(recoveredValue195);
         int recoveredValue199 = (int)(recoveredValue196);
         int recoveredValue200 = (int)(recoveredValue197);
         recoveredValue20 = recoveredValue198;
         recoveredValue21 = recoveredValue199;
         recoveredValue22 = recoveredValue200;
         continue looprecoveredValue23;
   
         }
         int recoveredValue201 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
         int recoveredValue202 = (recoveredValue20 - recoveredValue201);
         java.nio.Buffer recoveredValue203 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue202));
         int recoveredValue204 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue205 = (recoveredValue21 - recoveredValue204);
         java.nio.Buffer recoveredValue206 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue205));
         return (java.nio.charset.CoderResult)(recoveredValue102);
   
   
         }
         int recoveredValue207 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
         int recoveredValue208 = (recoveredValue20 - recoveredValue207);
         java.nio.Buffer recoveredValue209 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue208));
         int recoveredValue210 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue211 = (recoveredValue21 - recoveredValue210);
         java.nio.Buffer recoveredValue212 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue211));
         return (java.nio.charset.CoderResult)(recoveredValue82);
   
   
         }
         java.nio.charset.CoderResult recoveredValue227;
         tryExitrecoveredValue213: {
   tryExitrecoveredValue214: {
   try {
            int recoveredValue215 = (recoveredValue9 - recoveredValue20);
            if (!(recoveredValue215 >= 2)) {
               java.nio.charset.CoderResult recoveredValue216 = java.nio.charset.CoderResult.UNDERFLOW;
               java.nio.charset.CoderResult recoveredValue217 = recoveredValue216;
               recoveredValue227 = (java.nio.charset.CoderResult)(recoveredValue217);
               break tryExitrecoveredValue213;
            }
            
            break tryExitrecoveredValue214;
         } catch (java.lang.Throwable recoveredValue220) {
            int recoveredValue221 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue222 = (recoveredValue20 - recoveredValue221);
            java.nio.Buffer recoveredValue223 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue222));
            int recoveredValue224 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue225 = (recoveredValue21 - recoveredValue224);
            java.nio.Buffer recoveredValue226 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue225));
            throw recoveredValue220;
         }
         }
         int recoveredValue249;
         byte[] recoveredValue250;
         java.nio.charset.CoderResult recoveredValue251;
         int recoveredValue252;
         byte[] recoveredValue253;
         tryExitrecoveredValue228: {
   tryExitrecoveredValue229: {
   try {
            int recoveredValue230 = (recoveredValue20 + 1);
            char recoveredValue231 = recoveredValue1[recoveredValue230];
            char recoveredValue232 = recoveredValue231;
            byte[] recoveredValue233 = new byte[2];
            byte[] recoveredValue234 = recoveredValue233;
            byte[] recoveredValue235 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u2022__u203B__uFEFF__u2014_((char)((char)(recoveredValue49)), (char)(recoveredValue232));
            byte[] recoveredValue236 = recoveredValue235;
            if (!(recoveredValue235 != null)) {
               com.spire.presentation.packages.sprewfa recoveredValue237 = ((com.spire.presentation.packages.sprbyfa)(this)).spr_u201D_;
               java.nio.charset.CoderResult recoveredValue238 = ((com.spire.presentation.packages.sprewfa)(recoveredValue237)).spr_u2541__u2042__uFEFF__u2014_();
               java.nio.charset.CoderResult recoveredValue239 = recoveredValue238;
               recoveredValue249 = (int)(recoveredValue232);
   recoveredValue250 = (byte[])(recoveredValue236);
   recoveredValue251 = (java.nio.charset.CoderResult)(recoveredValue239);
               break tryExitrecoveredValue228;
            }
            recoveredValue252 = (int)(recoveredValue232);
   recoveredValue253 = (byte[])(recoveredValue236);
            break tryExitrecoveredValue229;
         } catch (java.lang.Throwable recoveredValue242) {
            int recoveredValue243 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue244 = (recoveredValue20 - recoveredValue243);
            java.nio.Buffer recoveredValue245 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue244));
            int recoveredValue246 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue247 = (recoveredValue21 - recoveredValue246);
            java.nio.Buffer recoveredValue248 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue247));
            throw recoveredValue242;
         }
         }
         java.nio.charset.CoderResult recoveredValue268;
         tryExitrecoveredValue254: {
   tryExitrecoveredValue255: {
   try {
            int recoveredValue256 = (recoveredValue19 - recoveredValue21);
            if (!(recoveredValue256 >= 2)) {
               java.nio.charset.CoderResult recoveredValue257 = java.nio.charset.CoderResult.OVERFLOW;
               java.nio.charset.CoderResult recoveredValue258 = recoveredValue257;
               recoveredValue268 = (java.nio.charset.CoderResult)(recoveredValue258);
               break tryExitrecoveredValue254;
            }
            
            break tryExitrecoveredValue255;
         } catch (java.lang.Throwable recoveredValue261) {
            int recoveredValue262 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue263 = (recoveredValue20 - recoveredValue262);
            java.nio.Buffer recoveredValue264 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue263));
            int recoveredValue265 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue266 = (recoveredValue21 - recoveredValue265);
            java.nio.Buffer recoveredValue267 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue266));
            throw recoveredValue261;
         }
         }
         int recoveredValue269 = (int)(recoveredValue20);
         int recoveredValue270 = (int)(recoveredValue21);
         int recoveredValue287;
         int recoveredValue288;
         int recoveredValue289;
         tryExitrecoveredValue271: {
   try {
            int recoveredValue272 = recoveredValue21 + (1);
            recoveredValue270 = (int)(recoveredValue272);
            byte recoveredValue273 = recoveredValue253[0];
            recoveredValue11[recoveredValue21] = recoveredValue273;
            int recoveredValue274 = recoveredValue272 + (1);
            recoveredValue270 = (int)(recoveredValue274);
            byte recoveredValue275 = recoveredValue253[1];
            int recoveredValue276 = recoveredValue20 + (2);
            recoveredValue269 = (int)(recoveredValue276);
            recoveredValue11[recoveredValue272] = recoveredValue275;
            recoveredValue287 = (int)(recoveredValue276);
   recoveredValue288 = (int)(recoveredValue274);
   recoveredValue289 = (int)(recoveredValue276);
            break tryExitrecoveredValue271;
         } catch (java.lang.Throwable recoveredValue278) {
            int recoveredValue279 = recoveredValue269;
            int recoveredValue280 = recoveredValue270;
            int recoveredValue281 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
            int recoveredValue282 = (recoveredValue279 - recoveredValue281);
            java.nio.Buffer recoveredValue283 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue282));
            int recoveredValue284 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
            int recoveredValue285 = (recoveredValue280 - recoveredValue284);
            java.nio.Buffer recoveredValue286 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue285));
            throw recoveredValue278;
         }
         }
         int recoveredValue290 = (int)(recoveredValue287);
         int recoveredValue291 = (int)(recoveredValue288);
         int recoveredValue292 = (int)(recoveredValue289);
         recoveredValue20 = recoveredValue290;
         recoveredValue21 = recoveredValue291;
         recoveredValue22 = recoveredValue292;
         continue looprecoveredValue23;
   
         }
         int recoveredValue293 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
         int recoveredValue294 = (recoveredValue20 - recoveredValue293);
         java.nio.Buffer recoveredValue295 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue294));
         int recoveredValue296 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue297 = (recoveredValue21 - recoveredValue296);
         java.nio.Buffer recoveredValue298 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue297));
         return (java.nio.charset.CoderResult)(recoveredValue268);
   
   
         }
         int recoveredValue299 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
         int recoveredValue300 = (recoveredValue20 - recoveredValue299);
         java.nio.Buffer recoveredValue301 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue300));
         int recoveredValue302 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue303 = (recoveredValue21 - recoveredValue302);
         java.nio.Buffer recoveredValue304 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue303));
         return (java.nio.charset.CoderResult)(recoveredValue251);
   
   
         }
         int recoveredValue305 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
         int recoveredValue306 = (recoveredValue20 - recoveredValue305);
         java.nio.Buffer recoveredValue307 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue306));
         int recoveredValue308 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue309 = (recoveredValue21 - recoveredValue308);
         java.nio.Buffer recoveredValue310 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue309));
         return (java.nio.charset.CoderResult)(recoveredValue227);
   
   
         }
         int recoveredValue311 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
         int recoveredValue312 = (recoveredValue20 - recoveredValue311);
         java.nio.Buffer recoveredValue313 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue312));
         int recoveredValue314 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue315 = (recoveredValue21 - recoveredValue314);
         java.nio.Buffer recoveredValue316 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue315));
         return (java.nio.charset.CoderResult)(recoveredValue48);
      }
   }
}
