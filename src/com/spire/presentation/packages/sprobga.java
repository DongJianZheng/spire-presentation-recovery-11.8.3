package com.spire.presentation.packages;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

public abstract class sprobga extends CharsetDecoder {
   public static final boolean spr_u201D_ = !sprobga.class.desiredAssertionStatus();

   public int spr_u00B6_;
   private short[] spr_u201C_;
   private String[] spr_u2018_;
   public static final char spr_u2020_ = '�';
   public char spr_u2026_;
   public int spr_u203C_;
   public char spr_u2031_;

   public char spr_u2529__u2042__uFEFF__u2014_/* $VF was: spr┩⁂﻿— */(int i) {
      return i >= 0 ? (char)i : '�';
   }

   public sprobga(Charset charset, short[] ashort, String[] astring, int i, int j) {
      super(charset, 0.5F, 1.0F);
      this.spr_u201C_ = ashort;
      this.spr_u2018_ = astring;
      this.spr_u00B6_ = i;
      this.spr_u203C_ = j;
   }

   @Override
   public java.nio.charset.CoderResult decodeLoop(java.nio.ByteBuffer arg0, java.nio.CharBuffer arg1) {
      boolean recoveredValue0 = ((java.nio.ByteBuffer)(arg0)).hasArray();
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.nio.charset.CoderResult recoveredValue1 = this.spr_u00B6__u2042__uFEFF__u2014_((java.nio.ByteBuffer)(arg0), (java.nio.CharBuffer)(arg1));
         return (java.nio.charset.CoderResult)(recoveredValue1);
      } else {
         boolean recoveredValue2 = ((java.nio.CharBuffer)(arg1)).hasArray();
         if ((recoveredValue2 ? 1 : 0) == 0) {
            java.nio.charset.CoderResult recoveredValue3 = this.spr_u00B6__u2042__uFEFF__u2014_((java.nio.ByteBuffer)(arg0), (java.nio.CharBuffer)(arg1));
            return (java.nio.charset.CoderResult)(recoveredValue3);
         } else {
            java.nio.charset.CoderResult recoveredValue4 = this.spr_u244A__u2042__uFEFF__u2014_((java.nio.ByteBuffer)(arg0), (java.nio.CharBuffer)(arg1));
            return (java.nio.charset.CoderResult)(recoveredValue4);
         }
      }
   }

   public char spr_u203C__u203B__uFEFF__u2014_/* $VF was: spr‼※﻿— */(int i, int j) {
      if (i >= 0 && i <= this.spr_u201C_.length && j >= this.spr_u00B6_ && j <= this.spr_u203C_) {
         int k = (this.spr_u201C_[i] & 15) * (this.spr_u203C_ - this.spr_u00B6_ + 1) + (j - this.spr_u00B6_);
         return this.spr_u2018_[this.spr_u201C_[i] >> 4].charAt(k);
      } else {
         return '�';
      }
   }

   private java.nio.charset.CoderResult spr_u00B6__u2042__uFEFF__u2014_(java.nio.ByteBuffer arg0, java.nio.CharBuffer arg1) {
      int recoveredValue0 = ((java.nio.ByteBuffer)(arg0)).position();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue1);
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(recoveredValue3);
      looprecoveredValue7: while (true) {
         int recoveredValue28;
         int recoveredValue29;
         int recoveredValue30;
         int recoveredValue31;
         java.nio.charset.CoderResult recoveredValue32;
         int recoveredValue33;
         int recoveredValue34;
         int recoveredValue35;
         int recoveredValue36;
         int recoveredValue37;
         int recoveredValue38;
         int recoveredValue39;
         int recoveredValue40;
         tryExitrecoveredValue8: {
   tryExitrecoveredValue9: {
   tryExitrecoveredValue10: {
   tryExitrecoveredValue11: {
   try {
            boolean recoveredValue12 = ((java.nio.ByteBuffer)(arg0)).hasRemaining();
            if ((recoveredValue12 ? 1 : 0) == 0) {
               
               break tryExitrecoveredValue11;
            } else {
               byte recoveredValue14 = ((java.nio.ByteBuffer)(arg0)).get();
               byte recoveredValue15 = recoveredValue14;
               int recoveredValue16 = 1;
               int recoveredValue17 = 1;
               ((com.spire.presentation.packages.sprobga)(this)).spr_u2026_ = (char)(0);
               ((com.spire.presentation.packages.sprobga)(this)).spr_u2031_ = (char)(0);
               char recoveredValue18 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2529__u2042__uFEFF__u2014_((int)(recoveredValue15));
               char recoveredValue19 = recoveredValue18;
               if (recoveredValue18 != 65533) {
                  recoveredValue37 = (int)(recoveredValue16);
   recoveredValue38 = (int)(recoveredValue17);
   recoveredValue39 = (int)(recoveredValue15);
   recoveredValue40 = (int)(recoveredValue19);
                  break tryExitrecoveredValue10;
               } else {
                  int recoveredValue21 = ((java.nio.ByteBuffer)(arg0)).remaining();
                  if (!(recoveredValue21 >= 1)) {
                     java.nio.charset.CoderResult recoveredValue22 = java.nio.charset.CoderResult.UNDERFLOW;
                     java.nio.charset.CoderResult recoveredValue23 = recoveredValue22;
                     recoveredValue28 = (int)(recoveredValue16);
   recoveredValue29 = (int)(recoveredValue17);
   recoveredValue30 = (int)(recoveredValue15);
   recoveredValue31 = (int)(recoveredValue19);
   recoveredValue32 = (java.nio.charset.CoderResult)(recoveredValue23);
                     break tryExitrecoveredValue8;
                  }
                  recoveredValue33 = (int)(recoveredValue16);
   recoveredValue34 = (int)(recoveredValue17);
   recoveredValue35 = (int)(recoveredValue15);
   recoveredValue36 = (int)(recoveredValue19);
                  break tryExitrecoveredValue9;
               }
            }
         } catch (java.lang.Throwable recoveredValue26) {
            java.nio.Buffer recoveredValue27 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
            throw recoveredValue26;
         }
         }
         java.nio.charset.CoderResult recoveredValue47;
         tryExitrecoveredValue41: {
   try {
            java.nio.charset.CoderResult recoveredValue42 = java.nio.charset.CoderResult.UNDERFLOW;
            java.nio.charset.CoderResult recoveredValue43 = recoveredValue42;
            recoveredValue47 = (java.nio.charset.CoderResult)(recoveredValue43);
            break tryExitrecoveredValue41;
         } catch (java.lang.Throwable recoveredValue45) {
            java.nio.Buffer recoveredValue46 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
            throw recoveredValue45;
         }
         }
         java.nio.Buffer recoveredValue48 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
         return (java.nio.charset.CoderResult)(recoveredValue47);
   
         }
         java.nio.charset.CoderResult recoveredValue58;
         tryExitrecoveredValue49: {
   tryExitrecoveredValue50: {
   try {
            int recoveredValue51 = ((java.nio.CharBuffer)(arg1)).remaining();
            if (!(recoveredValue51 >= recoveredValue38)) {
               java.nio.charset.CoderResult recoveredValue52 = java.nio.charset.CoderResult.OVERFLOW;
               java.nio.charset.CoderResult recoveredValue53 = recoveredValue52;
               recoveredValue58 = (java.nio.charset.CoderResult)(recoveredValue53);
               break tryExitrecoveredValue49;
            }
            
            break tryExitrecoveredValue50;
         } catch (java.lang.Throwable recoveredValue56) {
            java.nio.Buffer recoveredValue57 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
            throw recoveredValue56;
         }
         }
         int recoveredValue59 = (recoveredValue4 + recoveredValue37);
         int recoveredValue60 = recoveredValue59;
         if (recoveredValue38 != 2) {
            tryExitrecoveredValue61: {
      try {
               java.nio.CharBuffer recoveredValue62 = ((java.nio.CharBuffer)(arg1)).put((char)((char)(recoveredValue40)));
               
               break tryExitrecoveredValue61;
            } catch (java.lang.Throwable recoveredValue64) {
               java.nio.Buffer recoveredValue65 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue60));
               throw recoveredValue64;
            }
            }
            int recoveredValue66 = (int)(recoveredValue60);
            int recoveredValue67 = (int)(recoveredValue37);
            int recoveredValue68 = (int)(recoveredValue38);
            recoveredValue4 = recoveredValue66;
            recoveredValue5 = recoveredValue67;
            recoveredValue6 = recoveredValue68;
            continue looprecoveredValue7;
         } else {
            tryExitrecoveredValue69: {
      try {
               char recoveredValue70 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2031_;
               java.nio.CharBuffer recoveredValue71 = ((java.nio.CharBuffer)(arg1)).put((char)(recoveredValue70));
               char recoveredValue72 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2026_;
               java.nio.CharBuffer recoveredValue73 = ((java.nio.CharBuffer)(arg1)).put((char)(recoveredValue72));
               
               break tryExitrecoveredValue69;
            } catch (java.lang.Throwable recoveredValue75) {
               java.nio.Buffer recoveredValue76 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue60));
               throw recoveredValue75;
            }
            }
            int recoveredValue77 = (int)(recoveredValue60);
            int recoveredValue78 = (int)(recoveredValue37);
            int recoveredValue79 = (int)(recoveredValue38);
            recoveredValue4 = recoveredValue77;
            recoveredValue5 = recoveredValue78;
            recoveredValue6 = recoveredValue79;
            continue looprecoveredValue7;
         }
   
         }
         java.nio.Buffer recoveredValue80 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
         return (java.nio.charset.CoderResult)(recoveredValue58);
   
   
         }
         int recoveredValue97;
         int recoveredValue98;
         int recoveredValue99;
         int recoveredValue100;
         java.nio.charset.CoderResult recoveredValue101;
         int recoveredValue102;
         int recoveredValue103;
         int recoveredValue104;
         int recoveredValue105;
         tryExitrecoveredValue81: {
   tryExitrecoveredValue82: {
   try {
            int recoveredValue83 = (recoveredValue35 & 255);
            int recoveredValue84 = recoveredValue83;
            byte recoveredValue85 = ((java.nio.ByteBuffer)(arg0)).get();
            int recoveredValue86 = (recoveredValue85 & 255);
            int recoveredValue87 = recoveredValue86;
            int recoveredValue88 = 2;
            char recoveredValue89 = ((com.spire.presentation.packages.sprobga)(this)).spr_u203C__u203B__uFEFF__u2014_((int)(recoveredValue84), (int)(recoveredValue87));
            char recoveredValue90 = recoveredValue89;
            if (!(recoveredValue89 != 65533)) {
               java.nio.charset.CoderResult recoveredValue91 = java.nio.charset.CoderResult.unmappableForLength((int)(2));
               java.nio.charset.CoderResult recoveredValue92 = recoveredValue91;
               recoveredValue97 = (int)(recoveredValue88);
   recoveredValue98 = (int)(recoveredValue84);
   recoveredValue99 = (int)(recoveredValue90);
   recoveredValue100 = (int)(recoveredValue87);
   recoveredValue101 = (java.nio.charset.CoderResult)(recoveredValue92);
               break tryExitrecoveredValue81;
            }
            recoveredValue102 = (int)(recoveredValue88);
   recoveredValue103 = (int)(recoveredValue84);
   recoveredValue104 = (int)(recoveredValue90);
   recoveredValue105 = (int)(recoveredValue87);
            break tryExitrecoveredValue82;
         } catch (java.lang.Throwable recoveredValue95) {
            java.nio.Buffer recoveredValue96 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
            throw recoveredValue95;
         }
         }
         tryExitrecoveredValue106: {
   tryExitrecoveredValue107: {
   try {
            char recoveredValue108 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2031_;
            if (recoveredValue108 <= 0) {
               
               break tryExitrecoveredValue107;
            } else {
               
               break tryExitrecoveredValue106;
            }
         } catch (java.lang.Throwable recoveredValue111) {
            java.nio.Buffer recoveredValue112 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
            throw recoveredValue111;
         }
         }
         int recoveredValue113 = 1;
         java.nio.charset.CoderResult recoveredValue123;
         tryExitrecoveredValue114: {
   tryExitrecoveredValue115: {
   try {
            int recoveredValue116 = ((java.nio.CharBuffer)(arg1)).remaining();
            if (!(recoveredValue116 >= recoveredValue113)) {
               java.nio.charset.CoderResult recoveredValue117 = java.nio.charset.CoderResult.OVERFLOW;
               java.nio.charset.CoderResult recoveredValue118 = recoveredValue117;
               recoveredValue123 = (java.nio.charset.CoderResult)(recoveredValue118);
               break tryExitrecoveredValue114;
            }
            
            break tryExitrecoveredValue115;
         } catch (java.lang.Throwable recoveredValue121) {
            java.nio.Buffer recoveredValue122 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
            throw recoveredValue121;
         }
         }
         int recoveredValue124 = (recoveredValue4 + recoveredValue102);
         int recoveredValue125 = recoveredValue124;
         if (recoveredValue113 != 2) {
            tryExitrecoveredValue126: {
      try {
               java.nio.CharBuffer recoveredValue127 = ((java.nio.CharBuffer)(arg1)).put((char)((char)(recoveredValue104)));
               
               break tryExitrecoveredValue126;
            } catch (java.lang.Throwable recoveredValue129) {
               java.nio.Buffer recoveredValue130 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue125));
               throw recoveredValue129;
            }
            }
            int recoveredValue131 = (int)(recoveredValue125);
            int recoveredValue132 = (int)(recoveredValue102);
            int recoveredValue133 = (int)(recoveredValue113);
            recoveredValue4 = recoveredValue131;
            recoveredValue5 = recoveredValue132;
            recoveredValue6 = recoveredValue133;
            continue looprecoveredValue7;
         } else {
            tryExitrecoveredValue134: {
      try {
               char recoveredValue135 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2031_;
               java.nio.CharBuffer recoveredValue136 = ((java.nio.CharBuffer)(arg1)).put((char)(recoveredValue135));
               char recoveredValue137 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2026_;
               java.nio.CharBuffer recoveredValue138 = ((java.nio.CharBuffer)(arg1)).put((char)(recoveredValue137));
               
               break tryExitrecoveredValue134;
            } catch (java.lang.Throwable recoveredValue140) {
               java.nio.Buffer recoveredValue141 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue125));
               throw recoveredValue140;
            }
            }
            int recoveredValue142 = (int)(recoveredValue125);
            int recoveredValue143 = (int)(recoveredValue102);
            int recoveredValue144 = (int)(recoveredValue113);
            recoveredValue4 = recoveredValue142;
            recoveredValue5 = recoveredValue143;
            recoveredValue6 = recoveredValue144;
            continue looprecoveredValue7;
         }
   
         }
         java.nio.Buffer recoveredValue145 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
         return (java.nio.charset.CoderResult)(recoveredValue123);
   
   
         }
         int recoveredValue146 = 2;
         java.nio.charset.CoderResult recoveredValue156;
         tryExitrecoveredValue147: {
   tryExitrecoveredValue148: {
   try {
            int recoveredValue149 = ((java.nio.CharBuffer)(arg1)).remaining();
            if (!(recoveredValue149 >= recoveredValue146)) {
               java.nio.charset.CoderResult recoveredValue150 = java.nio.charset.CoderResult.OVERFLOW;
               java.nio.charset.CoderResult recoveredValue151 = recoveredValue150;
               recoveredValue156 = (java.nio.charset.CoderResult)(recoveredValue151);
               break tryExitrecoveredValue147;
            }
            
            break tryExitrecoveredValue148;
         } catch (java.lang.Throwable recoveredValue154) {
            java.nio.Buffer recoveredValue155 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
            throw recoveredValue154;
         }
         }
         int recoveredValue157 = (recoveredValue4 + recoveredValue102);
         int recoveredValue158 = recoveredValue157;
         if (recoveredValue146 != 2) {
            tryExitrecoveredValue159: {
      try {
               java.nio.CharBuffer recoveredValue160 = ((java.nio.CharBuffer)(arg1)).put((char)((char)(recoveredValue104)));
               
               break tryExitrecoveredValue159;
            } catch (java.lang.Throwable recoveredValue162) {
               java.nio.Buffer recoveredValue163 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue158));
               throw recoveredValue162;
            }
            }
            int recoveredValue164 = (int)(recoveredValue158);
            int recoveredValue165 = (int)(recoveredValue102);
            int recoveredValue166 = (int)(recoveredValue146);
            recoveredValue4 = recoveredValue164;
            recoveredValue5 = recoveredValue165;
            recoveredValue6 = recoveredValue166;
            continue looprecoveredValue7;
         } else {
            tryExitrecoveredValue167: {
      try {
               char recoveredValue168 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2031_;
               java.nio.CharBuffer recoveredValue169 = ((java.nio.CharBuffer)(arg1)).put((char)(recoveredValue168));
               char recoveredValue170 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2026_;
               java.nio.CharBuffer recoveredValue171 = ((java.nio.CharBuffer)(arg1)).put((char)(recoveredValue170));
               
               break tryExitrecoveredValue167;
            } catch (java.lang.Throwable recoveredValue173) {
               java.nio.Buffer recoveredValue174 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue158));
               throw recoveredValue173;
            }
            }
            int recoveredValue175 = (int)(recoveredValue158);
            int recoveredValue176 = (int)(recoveredValue102);
            int recoveredValue177 = (int)(recoveredValue146);
            recoveredValue4 = recoveredValue175;
            recoveredValue5 = recoveredValue176;
            recoveredValue6 = recoveredValue177;
            continue looprecoveredValue7;
         }
   
         }
         java.nio.Buffer recoveredValue178 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
         return (java.nio.charset.CoderResult)(recoveredValue156);
   
   
   
         }
         java.nio.Buffer recoveredValue179 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
         return (java.nio.charset.CoderResult)(recoveredValue101);
   
   
         }
         java.nio.Buffer recoveredValue180 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue4));
         return (java.nio.charset.CoderResult)(recoveredValue32);
      }
   }

   private java.nio.charset.CoderResult spr_u244A__u2042__uFEFF__u2014_(java.nio.ByteBuffer arg0, java.nio.CharBuffer arg1) {
      byte[] recoveredValue0 = ((java.nio.ByteBuffer)(arg0)).array();
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
      int recoveredValue3 = ((java.nio.ByteBuffer)(arg0)).position();
      int recoveredValue4 = (recoveredValue2 + recoveredValue3);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
      int recoveredValue7 = ((java.nio.ByteBuffer)(arg0)).limit();
      int recoveredValue8 = (recoveredValue6 + recoveredValue7);
      int recoveredValue9 = recoveredValue8;
      boolean recoveredValue10 = com.spire.presentation.packages.sprobga.spr_u201D_;
      joinrecoveredValue11: {
if ((recoveredValue10 ? 1 : 0) != 0) {
         
         break joinrecoveredValue11;
      } else {
         if (!(recoveredValue5 <= recoveredValue9)) {
            java.lang.AssertionError recoveredValue14 = new java.lang.AssertionError();
            throw recoveredValue14;
         }
         
         break joinrecoveredValue11;
      }
      }
      int recoveredValue19;
      joinrecoveredValue16: {
if (recoveredValue5 > recoveredValue9) {
         recoveredValue19 = (int)(recoveredValue9);
         break joinrecoveredValue16;
      } else {
         recoveredValue19 = (int)(recoveredValue5);
         break joinrecoveredValue16;
      }
      }
      int recoveredValue20 = recoveredValue19;
      char[] recoveredValue21 = ((java.nio.CharBuffer)(arg1)).array();
      char[] recoveredValue22 = recoveredValue21;
      int recoveredValue23 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
      int recoveredValue24 = ((java.nio.CharBuffer)(arg1)).position();
      int recoveredValue25 = (recoveredValue23 + recoveredValue24);
      int recoveredValue26 = recoveredValue25;
      int recoveredValue27 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
      int recoveredValue28 = ((java.nio.CharBuffer)(arg1)).limit();
      int recoveredValue29 = (recoveredValue27 + recoveredValue28);
      int recoveredValue30 = recoveredValue29;
      boolean recoveredValue31 = com.spire.presentation.packages.sprobga.spr_u201D_;
      joinrecoveredValue32: {
if ((recoveredValue31 ? 1 : 0) != 0) {
         
         break joinrecoveredValue32;
      } else {
         if (!(recoveredValue26 <= recoveredValue30)) {
            java.lang.AssertionError recoveredValue35 = new java.lang.AssertionError();
            throw recoveredValue35;
         }
         
         break joinrecoveredValue32;
      }
      }
      int recoveredValue40;
      joinrecoveredValue37: {
if (recoveredValue26 > recoveredValue30) {
         recoveredValue40 = (int)(recoveredValue30);
         break joinrecoveredValue37;
      } else {
         recoveredValue40 = (int)(recoveredValue26);
         break joinrecoveredValue37;
      }
      }
      int recoveredValue41 = recoveredValue40;
      int recoveredValue43 = (int)(recoveredValue20);
      int recoveredValue44 = (int)(recoveredValue41);
      int recoveredValue45 = (int)(recoveredValue20);
      int recoveredValue311;
      int recoveredValue312;
      loopExitrecoveredValue42: {
looprecoveredValue46: while (true) {
         int recoveredValue73;
         int recoveredValue74;
         int recoveredValue75;
         int recoveredValue76;
         java.nio.charset.CoderResult recoveredValue77;
         int recoveredValue78;
         int recoveredValue79;
         int recoveredValue80;
         int recoveredValue81;
         int recoveredValue82;
         int recoveredValue83;
         int recoveredValue84;
         int recoveredValue85;
         tryExitrecoveredValue47: {
   tryExitrecoveredValue48: {
   tryExitrecoveredValue49: {
   tryExitrecoveredValue50: {
   try {
            if (recoveredValue45 >= recoveredValue9) {
               
               break tryExitrecoveredValue50;
            } else {
               byte recoveredValue52 = recoveredValue1[recoveredValue43];
               byte recoveredValue53 = recoveredValue52;
               int recoveredValue54 = 1;
               int recoveredValue55 = 1;
               ((com.spire.presentation.packages.sprobga)(this)).spr_u2026_ = (char)(0);
               ((com.spire.presentation.packages.sprobga)(this)).spr_u2031_ = (char)(0);
               char recoveredValue56 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2529__u2042__uFEFF__u2014_((int)(recoveredValue53));
               char recoveredValue57 = recoveredValue56;
               if (recoveredValue56 != 65533) {
                  recoveredValue82 = (int)(recoveredValue53);
   recoveredValue83 = (int)(recoveredValue54);
   recoveredValue84 = (int)(recoveredValue55);
   recoveredValue85 = (int)(recoveredValue57);
                  break tryExitrecoveredValue49;
               } else {
                  int recoveredValue59 = (recoveredValue53 & 255);
                  int recoveredValue60 = recoveredValue59;
                  int recoveredValue61 = (recoveredValue9 - recoveredValue43);
                  if (!(recoveredValue61 >= 2)) {
                     java.nio.charset.CoderResult recoveredValue62 = java.nio.charset.CoderResult.UNDERFLOW;
                     java.nio.charset.CoderResult recoveredValue63 = recoveredValue62;
                     recoveredValue73 = (int)(recoveredValue60);
   recoveredValue74 = (int)(recoveredValue54);
   recoveredValue75 = (int)(recoveredValue55);
   recoveredValue76 = (int)(recoveredValue57);
   recoveredValue77 = (java.nio.charset.CoderResult)(recoveredValue63);
                     break tryExitrecoveredValue47;
                  }
                  recoveredValue78 = (int)(recoveredValue60);
   recoveredValue79 = (int)(recoveredValue54);
   recoveredValue80 = (int)(recoveredValue55);
   recoveredValue81 = (int)(recoveredValue57);
                  break tryExitrecoveredValue48;
               }
            }
         } catch (java.lang.Throwable recoveredValue66) {
            int recoveredValue67 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
            int recoveredValue68 = (recoveredValue43 - recoveredValue67);
            java.nio.Buffer recoveredValue69 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue68));
            int recoveredValue70 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
            int recoveredValue71 = (recoveredValue44 - recoveredValue70);
            java.nio.Buffer recoveredValue72 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue71));
            throw recoveredValue66;
         }
         }
         recoveredValue311 = (int)(recoveredValue43);
recoveredValue312 = (int)(recoveredValue44);
         break loopExitrecoveredValue42;
   
         }
         int recoveredValue87 = (recoveredValue30 - recoveredValue44);
         if (!(recoveredValue87 >= recoveredValue84)) {
            java.nio.charset.CoderResult recoveredValue99;
            tryExitrecoveredValue88: {
      try {
               java.nio.charset.CoderResult recoveredValue89 = java.nio.charset.CoderResult.OVERFLOW;
               java.nio.charset.CoderResult recoveredValue90 = recoveredValue89;
               recoveredValue99 = (java.nio.charset.CoderResult)(recoveredValue90);
               break tryExitrecoveredValue88;
            } catch (java.lang.Throwable recoveredValue92) {
               int recoveredValue93 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue94 = (recoveredValue43 - recoveredValue93);
               java.nio.Buffer recoveredValue95 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue94));
               int recoveredValue96 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue97 = (recoveredValue44 - recoveredValue96);
               java.nio.Buffer recoveredValue98 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue97));
               throw recoveredValue92;
            }
            }
            int recoveredValue100 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
            int recoveredValue101 = (recoveredValue43 - recoveredValue100);
            java.nio.Buffer recoveredValue102 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue101));
            int recoveredValue103 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
            int recoveredValue104 = (recoveredValue44 - recoveredValue103);
            java.nio.Buffer recoveredValue105 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue104));
            return (java.nio.charset.CoderResult)(recoveredValue99);
         }
         int recoveredValue138;
         joinrecoveredValue106: {
   if (recoveredValue84 != 2) {
            int recoveredValue107 = (int)(recoveredValue44);
            int recoveredValue119;
            tryExitrecoveredValue108: {
      try {
               int recoveredValue109 = recoveredValue44 + (1);
               recoveredValue107 = (int)(recoveredValue109);
               recoveredValue22[recoveredValue44] = (char)(recoveredValue85);
               recoveredValue119 = (int)(recoveredValue109);
               break tryExitrecoveredValue108;
            } catch (java.lang.Throwable recoveredValue111) {
               int recoveredValue112 = recoveredValue107;
               int recoveredValue113 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue114 = (recoveredValue43 - recoveredValue113);
               java.nio.Buffer recoveredValue115 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue114));
               int recoveredValue116 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue117 = (recoveredValue112 - recoveredValue116);
               java.nio.Buffer recoveredValue118 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue117));
               throw recoveredValue111;
            }
            }
            recoveredValue138 = (int)(recoveredValue119);
            break joinrecoveredValue106;
         } else {
            int recoveredValue121 = (int)(recoveredValue44);
            int recoveredValue136;
            tryExitrecoveredValue122: {
      try {
               char recoveredValue123 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2031_;
               int recoveredValue124 = recoveredValue44 + (1);
               recoveredValue121 = (int)(recoveredValue124);
               recoveredValue22[recoveredValue44] = recoveredValue123;
               char recoveredValue125 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2026_;
               int recoveredValue126 = recoveredValue124 + (1);
               recoveredValue121 = (int)(recoveredValue126);
               recoveredValue22[recoveredValue124] = recoveredValue125;
               recoveredValue136 = (int)(recoveredValue126);
               break tryExitrecoveredValue122;
            } catch (java.lang.Throwable recoveredValue128) {
               int recoveredValue129 = recoveredValue121;
               int recoveredValue130 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue131 = (recoveredValue43 - recoveredValue130);
               java.nio.Buffer recoveredValue132 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue131));
               int recoveredValue133 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue134 = (recoveredValue129 - recoveredValue133);
               java.nio.Buffer recoveredValue135 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue134));
               throw recoveredValue128;
            }
            }
            recoveredValue138 = (int)(recoveredValue136);
            break joinrecoveredValue106;
         }
         }
         int recoveredValue139 = (recoveredValue43 + recoveredValue83);
         int recoveredValue140 = recoveredValue139;
         int recoveredValue141 = (int)(recoveredValue140);
         int recoveredValue142 = (int)(recoveredValue138);
         int recoveredValue143 = (int)(recoveredValue139);
         recoveredValue43 = recoveredValue141;
         recoveredValue44 = recoveredValue142;
         recoveredValue45 = recoveredValue143;
         continue looprecoveredValue46;
   
         }
         int recoveredValue164;
         int recoveredValue165;
         int recoveredValue166;
         java.nio.charset.CoderResult recoveredValue167;
         int recoveredValue168;
         int recoveredValue169;
         int recoveredValue170;
         tryExitrecoveredValue144: {
   tryExitrecoveredValue145: {
   try {
            int recoveredValue146 = (recoveredValue43 + 1);
            byte recoveredValue147 = recoveredValue1[recoveredValue146];
            int recoveredValue148 = (recoveredValue147 & 255);
            int recoveredValue149 = recoveredValue148;
            char recoveredValue150 = ((com.spire.presentation.packages.sprobga)(this)).spr_u203C__u203B__uFEFF__u2014_((int)(recoveredValue78), (int)(recoveredValue149));
            char recoveredValue151 = recoveredValue150;
            int recoveredValue152 = 2;
            if (!(recoveredValue151 != 65533)) {
               java.nio.charset.CoderResult recoveredValue153 = java.nio.charset.CoderResult.unmappableForLength((int)(recoveredValue152));
               java.nio.charset.CoderResult recoveredValue154 = recoveredValue153;
               recoveredValue164 = (int)(recoveredValue149);
   recoveredValue165 = (int)(recoveredValue152);
   recoveredValue166 = (int)(recoveredValue151);
   recoveredValue167 = (java.nio.charset.CoderResult)(recoveredValue154);
               break tryExitrecoveredValue144;
            }
            recoveredValue168 = (int)(recoveredValue149);
   recoveredValue169 = (int)(recoveredValue152);
   recoveredValue170 = (int)(recoveredValue151);
            break tryExitrecoveredValue145;
         } catch (java.lang.Throwable recoveredValue157) {
            int recoveredValue158 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
            int recoveredValue159 = (recoveredValue43 - recoveredValue158);
            java.nio.Buffer recoveredValue160 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue159));
            int recoveredValue161 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
            int recoveredValue162 = (recoveredValue44 - recoveredValue161);
            java.nio.Buffer recoveredValue163 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue162));
            throw recoveredValue157;
         }
         }
         tryExitrecoveredValue171: {
   tryExitrecoveredValue172: {
   try {
            char recoveredValue173 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2031_;
            if (recoveredValue173 <= 0) {
               
               break tryExitrecoveredValue172;
            } else {
               
               break tryExitrecoveredValue171;
            }
         } catch (java.lang.Throwable recoveredValue176) {
            int recoveredValue177 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
            int recoveredValue178 = (recoveredValue43 - recoveredValue177);
            java.nio.Buffer recoveredValue179 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue178));
            int recoveredValue180 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
            int recoveredValue181 = (recoveredValue44 - recoveredValue180);
            java.nio.Buffer recoveredValue182 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue181));
            throw recoveredValue176;
         }
         }
         int recoveredValue183 = 1;
         int recoveredValue184 = (recoveredValue30 - recoveredValue44);
         if (!(recoveredValue184 >= recoveredValue183)) {
            java.nio.charset.CoderResult recoveredValue196;
            tryExitrecoveredValue185: {
      try {
               java.nio.charset.CoderResult recoveredValue186 = java.nio.charset.CoderResult.OVERFLOW;
               java.nio.charset.CoderResult recoveredValue187 = recoveredValue186;
               recoveredValue196 = (java.nio.charset.CoderResult)(recoveredValue187);
               break tryExitrecoveredValue185;
            } catch (java.lang.Throwable recoveredValue189) {
               int recoveredValue190 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue191 = (recoveredValue43 - recoveredValue190);
               java.nio.Buffer recoveredValue192 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue191));
               int recoveredValue193 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue194 = (recoveredValue44 - recoveredValue193);
               java.nio.Buffer recoveredValue195 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue194));
               throw recoveredValue189;
            }
            }
            int recoveredValue197 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
            int recoveredValue198 = (recoveredValue43 - recoveredValue197);
            java.nio.Buffer recoveredValue199 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue198));
            int recoveredValue200 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
            int recoveredValue201 = (recoveredValue44 - recoveredValue200);
            java.nio.Buffer recoveredValue202 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue201));
            return (java.nio.charset.CoderResult)(recoveredValue196);
         }
         int recoveredValue235;
         joinrecoveredValue203: {
   if (recoveredValue183 != 2) {
            int recoveredValue204 = (int)(recoveredValue44);
            int recoveredValue216;
            tryExitrecoveredValue205: {
      try {
               int recoveredValue206 = recoveredValue44 + (1);
               recoveredValue204 = (int)(recoveredValue206);
               recoveredValue22[recoveredValue44] = (char)(recoveredValue170);
               recoveredValue216 = (int)(recoveredValue206);
               break tryExitrecoveredValue205;
            } catch (java.lang.Throwable recoveredValue208) {
               int recoveredValue209 = recoveredValue204;
               int recoveredValue210 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue211 = (recoveredValue43 - recoveredValue210);
               java.nio.Buffer recoveredValue212 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue211));
               int recoveredValue213 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue214 = (recoveredValue209 - recoveredValue213);
               java.nio.Buffer recoveredValue215 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue214));
               throw recoveredValue208;
            }
            }
            recoveredValue235 = (int)(recoveredValue216);
            break joinrecoveredValue203;
         } else {
            int recoveredValue218 = (int)(recoveredValue44);
            int recoveredValue233;
            tryExitrecoveredValue219: {
      try {
               char recoveredValue220 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2031_;
               int recoveredValue221 = recoveredValue44 + (1);
               recoveredValue218 = (int)(recoveredValue221);
               recoveredValue22[recoveredValue44] = recoveredValue220;
               char recoveredValue222 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2026_;
               int recoveredValue223 = recoveredValue221 + (1);
               recoveredValue218 = (int)(recoveredValue223);
               recoveredValue22[recoveredValue221] = recoveredValue222;
               recoveredValue233 = (int)(recoveredValue223);
               break tryExitrecoveredValue219;
            } catch (java.lang.Throwable recoveredValue225) {
               int recoveredValue226 = recoveredValue218;
               int recoveredValue227 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue228 = (recoveredValue43 - recoveredValue227);
               java.nio.Buffer recoveredValue229 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue228));
               int recoveredValue230 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue231 = (recoveredValue226 - recoveredValue230);
               java.nio.Buffer recoveredValue232 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue231));
               throw recoveredValue225;
            }
            }
            recoveredValue235 = (int)(recoveredValue233);
            break joinrecoveredValue203;
         }
         }
         int recoveredValue236 = (recoveredValue43 + recoveredValue169);
         int recoveredValue237 = recoveredValue236;
         int recoveredValue238 = (int)(recoveredValue237);
         int recoveredValue239 = (int)(recoveredValue235);
         int recoveredValue240 = (int)(recoveredValue236);
         recoveredValue43 = recoveredValue238;
         recoveredValue44 = recoveredValue239;
         recoveredValue45 = recoveredValue240;
         continue looprecoveredValue46;
   
         }
         int recoveredValue241 = 2;
         int recoveredValue242 = (recoveredValue30 - recoveredValue44);
         if (!(recoveredValue242 >= recoveredValue241)) {
            java.nio.charset.CoderResult recoveredValue254;
            tryExitrecoveredValue243: {
      try {
               java.nio.charset.CoderResult recoveredValue244 = java.nio.charset.CoderResult.OVERFLOW;
               java.nio.charset.CoderResult recoveredValue245 = recoveredValue244;
               recoveredValue254 = (java.nio.charset.CoderResult)(recoveredValue245);
               break tryExitrecoveredValue243;
            } catch (java.lang.Throwable recoveredValue247) {
               int recoveredValue248 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue249 = (recoveredValue43 - recoveredValue248);
               java.nio.Buffer recoveredValue250 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue249));
               int recoveredValue251 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue252 = (recoveredValue44 - recoveredValue251);
               java.nio.Buffer recoveredValue253 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue252));
               throw recoveredValue247;
            }
            }
            int recoveredValue255 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
            int recoveredValue256 = (recoveredValue43 - recoveredValue255);
            java.nio.Buffer recoveredValue257 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue256));
            int recoveredValue258 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
            int recoveredValue259 = (recoveredValue44 - recoveredValue258);
            java.nio.Buffer recoveredValue260 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue259));
            return (java.nio.charset.CoderResult)(recoveredValue254);
         }
         int recoveredValue293;
         joinrecoveredValue261: {
   if (recoveredValue241 != 2) {
            int recoveredValue262 = (int)(recoveredValue44);
            int recoveredValue274;
            tryExitrecoveredValue263: {
      try {
               int recoveredValue264 = recoveredValue44 + (1);
               recoveredValue262 = (int)(recoveredValue264);
               recoveredValue22[recoveredValue44] = (char)(recoveredValue170);
               recoveredValue274 = (int)(recoveredValue264);
               break tryExitrecoveredValue263;
            } catch (java.lang.Throwable recoveredValue266) {
               int recoveredValue267 = recoveredValue262;
               int recoveredValue268 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue269 = (recoveredValue43 - recoveredValue268);
               java.nio.Buffer recoveredValue270 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue269));
               int recoveredValue271 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue272 = (recoveredValue267 - recoveredValue271);
               java.nio.Buffer recoveredValue273 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue272));
               throw recoveredValue266;
            }
            }
            recoveredValue293 = (int)(recoveredValue274);
            break joinrecoveredValue261;
         } else {
            int recoveredValue276 = (int)(recoveredValue44);
            int recoveredValue291;
            tryExitrecoveredValue277: {
      try {
               char recoveredValue278 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2031_;
               int recoveredValue279 = recoveredValue44 + (1);
               recoveredValue276 = (int)(recoveredValue279);
               recoveredValue22[recoveredValue44] = recoveredValue278;
               char recoveredValue280 = ((com.spire.presentation.packages.sprobga)(this)).spr_u2026_;
               int recoveredValue281 = recoveredValue279 + (1);
               recoveredValue276 = (int)(recoveredValue281);
               recoveredValue22[recoveredValue279] = recoveredValue280;
               recoveredValue291 = (int)(recoveredValue281);
               break tryExitrecoveredValue277;
            } catch (java.lang.Throwable recoveredValue283) {
               int recoveredValue284 = recoveredValue276;
               int recoveredValue285 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue286 = (recoveredValue43 - recoveredValue285);
               java.nio.Buffer recoveredValue287 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue286));
               int recoveredValue288 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue289 = (recoveredValue284 - recoveredValue288);
               java.nio.Buffer recoveredValue290 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue289));
               throw recoveredValue283;
            }
            }
            recoveredValue293 = (int)(recoveredValue291);
            break joinrecoveredValue261;
         }
         }
         int recoveredValue294 = (recoveredValue43 + recoveredValue169);
         int recoveredValue295 = recoveredValue294;
         int recoveredValue296 = (int)(recoveredValue295);
         int recoveredValue297 = (int)(recoveredValue293);
         int recoveredValue298 = (int)(recoveredValue294);
         recoveredValue43 = recoveredValue296;
         recoveredValue44 = recoveredValue297;
         recoveredValue45 = recoveredValue298;
         continue looprecoveredValue46;
   
   
         }
         int recoveredValue299 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
         int recoveredValue300 = (recoveredValue43 - recoveredValue299);
         java.nio.Buffer recoveredValue301 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue300));
         int recoveredValue302 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
         int recoveredValue303 = (recoveredValue44 - recoveredValue302);
         java.nio.Buffer recoveredValue304 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue303));
         return (java.nio.charset.CoderResult)(recoveredValue167);
   
   
         }
         int recoveredValue305 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
         int recoveredValue306 = (recoveredValue43 - recoveredValue305);
         java.nio.Buffer recoveredValue307 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue306));
         int recoveredValue308 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
         int recoveredValue309 = (recoveredValue44 - recoveredValue308);
         java.nio.Buffer recoveredValue310 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue309));
         return (java.nio.charset.CoderResult)(recoveredValue77);
      }
      }
      java.nio.charset.CoderResult recoveredValue324;
      tryExitrecoveredValue313: {
try {
         java.nio.charset.CoderResult recoveredValue314 = java.nio.charset.CoderResult.UNDERFLOW;
         java.nio.charset.CoderResult recoveredValue315 = recoveredValue314;
         recoveredValue324 = (java.nio.charset.CoderResult)(recoveredValue315);
         break tryExitrecoveredValue313;
      } catch (java.lang.Throwable recoveredValue317) {
         int recoveredValue318 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
         int recoveredValue319 = (recoveredValue311 - recoveredValue318);
         java.nio.Buffer recoveredValue320 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue319));
         int recoveredValue321 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
         int recoveredValue322 = (recoveredValue312 - recoveredValue321);
         java.nio.Buffer recoveredValue323 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue322));
         throw recoveredValue317;
      }
      }
      int recoveredValue325 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
      int recoveredValue326 = (recoveredValue311 - recoveredValue325);
      java.nio.Buffer recoveredValue327 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue326));
      int recoveredValue328 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
      int recoveredValue329 = (recoveredValue312 - recoveredValue328);
      java.nio.Buffer recoveredValue330 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue329));
      return (java.nio.charset.CoderResult)(recoveredValue324);
   }
}
