package com.spire.presentation.packages;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;

public class sprxgga extends CharsetEncoder implements sprcpa {
   public static final boolean spr_u2031_ = !sprjdga.class.desiredAssertionStatus();

   private final spryxfa spr_u203C_ ;
   private byte spr_u201D_ ;

   @Override
   public boolean canEncode(char i) {
      return i < 128;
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

   @Override
   public boolean isLegalReplacement(byte[] abyte) {
      return abyte.length == 1 && abyte[0] >= 0 || super.isLegalReplacement(abyte);
   }

   @Override
   public int spr_u2528__u2019_/* $VF was: spr┨’ */(char[] achar, int i, int j, byte[] abyte) {
      int k = 0;
      int l = i + Math.min(j, abyte.length);
      int i1 = i;

      while (i1 < l) {
         char c0;
         char c1 = c0 = achar[i];
         i++;
         if (c1 < 128) {
            int j1 = k;
            byte b0 = (byte)c0;
            k++;
            abyte[j1] = b0;
            i1 = i;
         } else {
            if (Character.isHighSurrogate(c0) && i < l && Character.isLowSurrogate(achar[i])) {
               if (j > abyte.length) {
                  j--;
                  l++;
               }

               i++;
            }

            abyte[k++] = this.spr_u201D_;
            i1 = i;
         }
      }

      return k;
   }

   @Override
   public void implReplaceWith(byte[] abyte) {
      this.spr_u201D_ = abyte[0];
   }


   public sprxgga(java.nio.charset.Charset arg0, com.spire.presentation.packages.sprjhga arg1) {
      this((java.nio.charset.Charset)(arg0));
      return;
   }

   private sprxgga(java.nio.charset.Charset arg0) {
      super((java.nio.charset.Charset)(arg0), (float)(1.0F), (float)(1.0F));
      com.spire.presentation.packages.spryxfa recoveredValue1 = new com.spire.presentation.packages.spryxfa();
      this.spr_u203C_ = recoveredValue1;
      this.spr_u201D_ = (byte)(63);
      return;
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
      boolean recoveredValue10 = com.spire.presentation.packages.sprxgga.spr_u2031_;
      if ((recoveredValue10 ? 1 : 0) != 0) {
         int recoveredValue14;
         joinrecoveredValue11: {
   if (recoveredValue5 > recoveredValue9) {
            recoveredValue14 = (int)(recoveredValue9);
            break joinrecoveredValue11;
         } else {
            recoveredValue14 = (int)(recoveredValue5);
            break joinrecoveredValue11;
         }
         }
         int recoveredValue15 = recoveredValue14;
         byte[] recoveredValue16 = ((java.nio.ByteBuffer)(arg1)).array();
         byte[] recoveredValue17 = recoveredValue16;
         int recoveredValue18 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue19 = ((java.nio.ByteBuffer)(arg1)).position();
         int recoveredValue20 = (recoveredValue18 + recoveredValue19);
         int recoveredValue21 = recoveredValue20;
         int recoveredValue22 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue23 = ((java.nio.ByteBuffer)(arg1)).limit();
         int recoveredValue24 = (recoveredValue22 + recoveredValue23);
         int recoveredValue25 = recoveredValue24;
         boolean recoveredValue26 = com.spire.presentation.packages.sprxgga.spr_u2031_;
         if ((recoveredValue26 ? 1 : 0) != 0) {
            int recoveredValue30;
            joinrecoveredValue27: {
      if (recoveredValue21 > recoveredValue25) {
               recoveredValue30 = (int)(recoveredValue25);
               break joinrecoveredValue27;
            } else {
               recoveredValue30 = (int)(recoveredValue21);
               break joinrecoveredValue27;
            }
            }
            int recoveredValue31 = recoveredValue30;
            int recoveredValue32 = (int)(recoveredValue15);
            int recoveredValue33 = (int)(recoveredValue31);
            int recoveredValue34 = (int)(recoveredValue15);
            looprecoveredValue35: while (true) {
               int recoveredValue55;
               java.nio.charset.CoderResult recoveredValue56;
               int recoveredValue57;
               int recoveredValue58;
               tryExitrecoveredValue36: {
         tryExitrecoveredValue37: {
         tryExitrecoveredValue38: {
         tryExitrecoveredValue39: {
         try {
                  if (recoveredValue34 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue39;
                  } else {
                     char recoveredValue41 = recoveredValue1[recoveredValue32];
                     char recoveredValue42 = recoveredValue41;
                     if (recoveredValue41 >= 128) {
                        recoveredValue58 = (int)(recoveredValue42);
                        break tryExitrecoveredValue38;
                     } else {
                        if (!(recoveredValue33 < recoveredValue25)) {
                           java.nio.charset.CoderResult recoveredValue44 = java.nio.charset.CoderResult.OVERFLOW;
                           java.nio.charset.CoderResult recoveredValue45 = recoveredValue44;
                           recoveredValue55 = (int)(recoveredValue42);
         recoveredValue56 = (java.nio.charset.CoderResult)(recoveredValue45);
                           break tryExitrecoveredValue36;
                        }
                        recoveredValue57 = (int)(recoveredValue42);
                        break tryExitrecoveredValue37;
                     }
                  }
               } catch (java.lang.Throwable recoveredValue48) {
                  int recoveredValue49 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue50 = (recoveredValue32 - recoveredValue49);
                  java.nio.Buffer recoveredValue51 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue50));
                  int recoveredValue52 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue53 = (recoveredValue33 - recoveredValue52);
                  java.nio.Buffer recoveredValue54 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue53));
                  throw recoveredValue48;
               }
               }
               java.nio.charset.CoderResult recoveredValue70;
               tryExitrecoveredValue59: {
         try {
                  java.nio.charset.CoderResult recoveredValue60 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue61 = recoveredValue60;
                  recoveredValue70 = (java.nio.charset.CoderResult)(recoveredValue61);
                  break tryExitrecoveredValue59;
               } catch (java.lang.Throwable recoveredValue63) {
                  int recoveredValue64 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue65 = (recoveredValue32 - recoveredValue64);
                  java.nio.Buffer recoveredValue66 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue65));
                  int recoveredValue67 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue68 = (recoveredValue33 - recoveredValue67);
                  java.nio.Buffer recoveredValue69 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue68));
                  throw recoveredValue63;
               }
               }
               int recoveredValue71 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue72 = (recoveredValue32 - recoveredValue71);
               java.nio.Buffer recoveredValue73 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue72));
               int recoveredValue74 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue75 = (recoveredValue33 - recoveredValue74);
               java.nio.Buffer recoveredValue76 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue75));
               return (java.nio.charset.CoderResult)(recoveredValue70);
         
               }
               java.nio.charset.CoderResult recoveredValue93;
               tryExitrecoveredValue77: {
         tryExitrecoveredValue78: {
         try {
                  com.spire.presentation.packages.spryxfa recoveredValue79 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                  int recoveredValue80 = ((com.spire.presentation.packages.spryxfa)(recoveredValue79)).spr_u2510__u2042__uFEFF__u2014_((char)((char)(recoveredValue58)), (char[])(recoveredValue1), (int)(recoveredValue32), (int)(recoveredValue9));
                  if (!(recoveredValue80 >= 0)) {
                     com.spire.presentation.packages.spryxfa recoveredValue81 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                     java.nio.charset.CoderResult recoveredValue82 = ((com.spire.presentation.packages.spryxfa)(recoveredValue81)).spr_u232D__u203B__uFEFF__u2014_();
                     java.nio.charset.CoderResult recoveredValue83 = recoveredValue82;
                     recoveredValue93 = (java.nio.charset.CoderResult)(recoveredValue83);
                     break tryExitrecoveredValue77;
                  }
                  
                  break tryExitrecoveredValue78;
               } catch (java.lang.Throwable recoveredValue86) {
                  int recoveredValue87 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue88 = (recoveredValue32 - recoveredValue87);
                  java.nio.Buffer recoveredValue89 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue88));
                  int recoveredValue90 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue91 = (recoveredValue33 - recoveredValue90);
                  java.nio.Buffer recoveredValue92 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue91));
                  throw recoveredValue86;
               }
               }
               java.nio.charset.CoderResult recoveredValue106;
               tryExitrecoveredValue94: {
         try {
                  com.spire.presentation.packages.spryxfa recoveredValue95 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                  java.nio.charset.CoderResult recoveredValue96 = ((com.spire.presentation.packages.spryxfa)(recoveredValue95)).spr_u2541__u2042__uFEFF__u2014_();
                  java.nio.charset.CoderResult recoveredValue97 = recoveredValue96;
                  recoveredValue106 = (java.nio.charset.CoderResult)(recoveredValue97);
                  break tryExitrecoveredValue94;
               } catch (java.lang.Throwable recoveredValue99) {
                  int recoveredValue100 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue101 = (recoveredValue32 - recoveredValue100);
                  java.nio.Buffer recoveredValue102 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue101));
                  int recoveredValue103 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue104 = (recoveredValue33 - recoveredValue103);
                  java.nio.Buffer recoveredValue105 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue104));
                  throw recoveredValue99;
               }
               }
               int recoveredValue107 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue108 = (recoveredValue32 - recoveredValue107);
               java.nio.Buffer recoveredValue109 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue108));
               int recoveredValue110 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue111 = (recoveredValue33 - recoveredValue110);
               java.nio.Buffer recoveredValue112 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue111));
               return (java.nio.charset.CoderResult)(recoveredValue106);
         
               }
               int recoveredValue113 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue114 = (recoveredValue32 - recoveredValue113);
               java.nio.Buffer recoveredValue115 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue114));
               int recoveredValue116 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue117 = (recoveredValue33 - recoveredValue116);
               java.nio.Buffer recoveredValue118 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue117));
               return (java.nio.charset.CoderResult)(recoveredValue93);
         
         
               }
               int recoveredValue119 = (int)(recoveredValue32);
               int recoveredValue120 = (int)(recoveredValue33);
               int recoveredValue135;
               int recoveredValue136;
               int recoveredValue137;
               tryExitrecoveredValue121: {
         try {
                  byte recoveredValue122 = (byte)(recoveredValue57);
                  int recoveredValue123 = recoveredValue32 + (1);
                  recoveredValue119 = (int)(recoveredValue123);
                  recoveredValue17[recoveredValue33] = recoveredValue122;
                  int recoveredValue124 = recoveredValue33 + (1);
                  recoveredValue120 = (int)(recoveredValue124);
                  recoveredValue135 = (int)(recoveredValue123);
         recoveredValue136 = (int)(recoveredValue124);
         recoveredValue137 = (int)(recoveredValue123);
                  break tryExitrecoveredValue121;
               } catch (java.lang.Throwable recoveredValue126) {
                  int recoveredValue127 = recoveredValue119;
                  int recoveredValue128 = recoveredValue120;
                  int recoveredValue129 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue130 = (recoveredValue127 - recoveredValue129);
                  java.nio.Buffer recoveredValue131 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue130));
                  int recoveredValue132 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue133 = (recoveredValue128 - recoveredValue132);
                  java.nio.Buffer recoveredValue134 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue133));
                  throw recoveredValue126;
               }
               }
               int recoveredValue138 = (int)(recoveredValue135);
               int recoveredValue139 = (int)(recoveredValue136);
               int recoveredValue140 = (int)(recoveredValue137);
               recoveredValue32 = recoveredValue138;
               recoveredValue33 = recoveredValue139;
               recoveredValue34 = recoveredValue140;
               continue looprecoveredValue35;
         
               }
               int recoveredValue141 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue142 = (recoveredValue32 - recoveredValue141);
               java.nio.Buffer recoveredValue143 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue142));
               int recoveredValue144 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue145 = (recoveredValue33 - recoveredValue144);
               java.nio.Buffer recoveredValue146 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue145));
               return (java.nio.charset.CoderResult)(recoveredValue56);
            }
         } else {
            if (!(recoveredValue21 <= recoveredValue25)) {
               java.lang.AssertionError recoveredValue148 = new java.lang.AssertionError();
               throw recoveredValue148;
            }
            int recoveredValue152;
            joinrecoveredValue149: {
      if (recoveredValue21 > recoveredValue25) {
               recoveredValue152 = (int)(recoveredValue25);
               break joinrecoveredValue149;
            } else {
               recoveredValue152 = (int)(recoveredValue21);
               break joinrecoveredValue149;
            }
            }
            int recoveredValue153 = recoveredValue152;
            int recoveredValue154 = (int)(recoveredValue15);
            int recoveredValue155 = (int)(recoveredValue153);
            int recoveredValue156 = (int)(recoveredValue15);
            looprecoveredValue157: while (true) {
               int recoveredValue177;
               java.nio.charset.CoderResult recoveredValue178;
               int recoveredValue179;
               int recoveredValue180;
               tryExitrecoveredValue158: {
         tryExitrecoveredValue159: {
         tryExitrecoveredValue160: {
         tryExitrecoveredValue161: {
         try {
                  if (recoveredValue156 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue161;
                  } else {
                     char recoveredValue163 = recoveredValue1[recoveredValue154];
                     char recoveredValue164 = recoveredValue163;
                     if (recoveredValue163 >= 128) {
                        recoveredValue180 = (int)(recoveredValue164);
                        break tryExitrecoveredValue160;
                     } else {
                        if (!(recoveredValue155 < recoveredValue25)) {
                           java.nio.charset.CoderResult recoveredValue166 = java.nio.charset.CoderResult.OVERFLOW;
                           java.nio.charset.CoderResult recoveredValue167 = recoveredValue166;
                           recoveredValue177 = (int)(recoveredValue164);
         recoveredValue178 = (java.nio.charset.CoderResult)(recoveredValue167);
                           break tryExitrecoveredValue158;
                        }
                        recoveredValue179 = (int)(recoveredValue164);
                        break tryExitrecoveredValue159;
                     }
                  }
               } catch (java.lang.Throwable recoveredValue170) {
                  int recoveredValue171 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue172 = (recoveredValue154 - recoveredValue171);
                  java.nio.Buffer recoveredValue173 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue172));
                  int recoveredValue174 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue175 = (recoveredValue155 - recoveredValue174);
                  java.nio.Buffer recoveredValue176 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue175));
                  throw recoveredValue170;
               }
               }
               java.nio.charset.CoderResult recoveredValue192;
               tryExitrecoveredValue181: {
         try {
                  java.nio.charset.CoderResult recoveredValue182 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue183 = recoveredValue182;
                  recoveredValue192 = (java.nio.charset.CoderResult)(recoveredValue183);
                  break tryExitrecoveredValue181;
               } catch (java.lang.Throwable recoveredValue185) {
                  int recoveredValue186 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue187 = (recoveredValue154 - recoveredValue186);
                  java.nio.Buffer recoveredValue188 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue187));
                  int recoveredValue189 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue190 = (recoveredValue155 - recoveredValue189);
                  java.nio.Buffer recoveredValue191 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue190));
                  throw recoveredValue185;
               }
               }
               int recoveredValue193 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue194 = (recoveredValue154 - recoveredValue193);
               java.nio.Buffer recoveredValue195 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue194));
               int recoveredValue196 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue197 = (recoveredValue155 - recoveredValue196);
               java.nio.Buffer recoveredValue198 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue197));
               return (java.nio.charset.CoderResult)(recoveredValue192);
         
               }
               java.nio.charset.CoderResult recoveredValue215;
               tryExitrecoveredValue199: {
         tryExitrecoveredValue200: {
         try {
                  com.spire.presentation.packages.spryxfa recoveredValue201 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                  int recoveredValue202 = ((com.spire.presentation.packages.spryxfa)(recoveredValue201)).spr_u2510__u2042__uFEFF__u2014_((char)((char)(recoveredValue180)), (char[])(recoveredValue1), (int)(recoveredValue154), (int)(recoveredValue9));
                  if (!(recoveredValue202 >= 0)) {
                     com.spire.presentation.packages.spryxfa recoveredValue203 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                     java.nio.charset.CoderResult recoveredValue204 = ((com.spire.presentation.packages.spryxfa)(recoveredValue203)).spr_u232D__u203B__uFEFF__u2014_();
                     java.nio.charset.CoderResult recoveredValue205 = recoveredValue204;
                     recoveredValue215 = (java.nio.charset.CoderResult)(recoveredValue205);
                     break tryExitrecoveredValue199;
                  }
                  
                  break tryExitrecoveredValue200;
               } catch (java.lang.Throwable recoveredValue208) {
                  int recoveredValue209 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue210 = (recoveredValue154 - recoveredValue209);
                  java.nio.Buffer recoveredValue211 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue210));
                  int recoveredValue212 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue213 = (recoveredValue155 - recoveredValue212);
                  java.nio.Buffer recoveredValue214 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue213));
                  throw recoveredValue208;
               }
               }
               java.nio.charset.CoderResult recoveredValue228;
               tryExitrecoveredValue216: {
         try {
                  com.spire.presentation.packages.spryxfa recoveredValue217 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                  java.nio.charset.CoderResult recoveredValue218 = ((com.spire.presentation.packages.spryxfa)(recoveredValue217)).spr_u2541__u2042__uFEFF__u2014_();
                  java.nio.charset.CoderResult recoveredValue219 = recoveredValue218;
                  recoveredValue228 = (java.nio.charset.CoderResult)(recoveredValue219);
                  break tryExitrecoveredValue216;
               } catch (java.lang.Throwable recoveredValue221) {
                  int recoveredValue222 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue223 = (recoveredValue154 - recoveredValue222);
                  java.nio.Buffer recoveredValue224 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue223));
                  int recoveredValue225 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue226 = (recoveredValue155 - recoveredValue225);
                  java.nio.Buffer recoveredValue227 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue226));
                  throw recoveredValue221;
               }
               }
               int recoveredValue229 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue230 = (recoveredValue154 - recoveredValue229);
               java.nio.Buffer recoveredValue231 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue230));
               int recoveredValue232 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue233 = (recoveredValue155 - recoveredValue232);
               java.nio.Buffer recoveredValue234 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue233));
               return (java.nio.charset.CoderResult)(recoveredValue228);
         
               }
               int recoveredValue235 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue236 = (recoveredValue154 - recoveredValue235);
               java.nio.Buffer recoveredValue237 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue236));
               int recoveredValue238 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue239 = (recoveredValue155 - recoveredValue238);
               java.nio.Buffer recoveredValue240 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue239));
               return (java.nio.charset.CoderResult)(recoveredValue215);
         
         
               }
               int recoveredValue241 = (int)(recoveredValue154);
               int recoveredValue242 = (int)(recoveredValue155);
               int recoveredValue257;
               int recoveredValue258;
               int recoveredValue259;
               tryExitrecoveredValue243: {
         try {
                  byte recoveredValue244 = (byte)(recoveredValue179);
                  int recoveredValue245 = recoveredValue154 + (1);
                  recoveredValue241 = (int)(recoveredValue245);
                  recoveredValue17[recoveredValue155] = recoveredValue244;
                  int recoveredValue246 = recoveredValue155 + (1);
                  recoveredValue242 = (int)(recoveredValue246);
                  recoveredValue257 = (int)(recoveredValue245);
         recoveredValue258 = (int)(recoveredValue246);
         recoveredValue259 = (int)(recoveredValue245);
                  break tryExitrecoveredValue243;
               } catch (java.lang.Throwable recoveredValue248) {
                  int recoveredValue249 = recoveredValue241;
                  int recoveredValue250 = recoveredValue242;
                  int recoveredValue251 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue252 = (recoveredValue249 - recoveredValue251);
                  java.nio.Buffer recoveredValue253 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue252));
                  int recoveredValue254 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue255 = (recoveredValue250 - recoveredValue254);
                  java.nio.Buffer recoveredValue256 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue255));
                  throw recoveredValue248;
               }
               }
               int recoveredValue260 = (int)(recoveredValue257);
               int recoveredValue261 = (int)(recoveredValue258);
               int recoveredValue262 = (int)(recoveredValue259);
               recoveredValue154 = recoveredValue260;
               recoveredValue155 = recoveredValue261;
               recoveredValue156 = recoveredValue262;
               continue looprecoveredValue157;
         
               }
               int recoveredValue263 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue264 = (recoveredValue154 - recoveredValue263);
               java.nio.Buffer recoveredValue265 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue264));
               int recoveredValue266 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue267 = (recoveredValue155 - recoveredValue266);
               java.nio.Buffer recoveredValue268 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue267));
               return (java.nio.charset.CoderResult)(recoveredValue178);
            }
         }
      } else {
         if (!(recoveredValue5 <= recoveredValue9)) {
            java.lang.AssertionError recoveredValue270 = new java.lang.AssertionError();
            throw recoveredValue270;
         }
         int recoveredValue274;
         joinrecoveredValue271: {
   if (recoveredValue5 > recoveredValue9) {
            recoveredValue274 = (int)(recoveredValue9);
            break joinrecoveredValue271;
         } else {
            recoveredValue274 = (int)(recoveredValue5);
            break joinrecoveredValue271;
         }
         }
         int recoveredValue275 = recoveredValue274;
         byte[] recoveredValue276 = ((java.nio.ByteBuffer)(arg1)).array();
         byte[] recoveredValue277 = recoveredValue276;
         int recoveredValue278 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue279 = ((java.nio.ByteBuffer)(arg1)).position();
         int recoveredValue280 = (recoveredValue278 + recoveredValue279);
         int recoveredValue281 = recoveredValue280;
         int recoveredValue282 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
         int recoveredValue283 = ((java.nio.ByteBuffer)(arg1)).limit();
         int recoveredValue284 = (recoveredValue282 + recoveredValue283);
         int recoveredValue285 = recoveredValue284;
         boolean recoveredValue286 = com.spire.presentation.packages.sprxgga.spr_u2031_;
         if ((recoveredValue286 ? 1 : 0) != 0) {
            int recoveredValue290;
            joinrecoveredValue287: {
      if (recoveredValue281 > recoveredValue285) {
               recoveredValue290 = (int)(recoveredValue285);
               break joinrecoveredValue287;
            } else {
               recoveredValue290 = (int)(recoveredValue281);
               break joinrecoveredValue287;
            }
            }
            int recoveredValue291 = recoveredValue290;
            int recoveredValue292 = (int)(recoveredValue275);
            int recoveredValue293 = (int)(recoveredValue291);
            int recoveredValue294 = (int)(recoveredValue275);
            looprecoveredValue295: while (true) {
               int recoveredValue315;
               java.nio.charset.CoderResult recoveredValue316;
               int recoveredValue317;
               int recoveredValue318;
               tryExitrecoveredValue296: {
         tryExitrecoveredValue297: {
         tryExitrecoveredValue298: {
         tryExitrecoveredValue299: {
         try {
                  if (recoveredValue294 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue299;
                  } else {
                     char recoveredValue301 = recoveredValue1[recoveredValue292];
                     char recoveredValue302 = recoveredValue301;
                     if (recoveredValue301 >= 128) {
                        recoveredValue318 = (int)(recoveredValue302);
                        break tryExitrecoveredValue298;
                     } else {
                        if (!(recoveredValue293 < recoveredValue285)) {
                           java.nio.charset.CoderResult recoveredValue304 = java.nio.charset.CoderResult.OVERFLOW;
                           java.nio.charset.CoderResult recoveredValue305 = recoveredValue304;
                           recoveredValue315 = (int)(recoveredValue302);
         recoveredValue316 = (java.nio.charset.CoderResult)(recoveredValue305);
                           break tryExitrecoveredValue296;
                        }
                        recoveredValue317 = (int)(recoveredValue302);
                        break tryExitrecoveredValue297;
                     }
                  }
               } catch (java.lang.Throwable recoveredValue308) {
                  int recoveredValue309 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue310 = (recoveredValue292 - recoveredValue309);
                  java.nio.Buffer recoveredValue311 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue310));
                  int recoveredValue312 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue313 = (recoveredValue293 - recoveredValue312);
                  java.nio.Buffer recoveredValue314 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue313));
                  throw recoveredValue308;
               }
               }
               java.nio.charset.CoderResult recoveredValue330;
               tryExitrecoveredValue319: {
         try {
                  java.nio.charset.CoderResult recoveredValue320 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue321 = recoveredValue320;
                  recoveredValue330 = (java.nio.charset.CoderResult)(recoveredValue321);
                  break tryExitrecoveredValue319;
               } catch (java.lang.Throwable recoveredValue323) {
                  int recoveredValue324 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue325 = (recoveredValue292 - recoveredValue324);
                  java.nio.Buffer recoveredValue326 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue325));
                  int recoveredValue327 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue328 = (recoveredValue293 - recoveredValue327);
                  java.nio.Buffer recoveredValue329 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue328));
                  throw recoveredValue323;
               }
               }
               int recoveredValue331 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue332 = (recoveredValue292 - recoveredValue331);
               java.nio.Buffer recoveredValue333 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue332));
               int recoveredValue334 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue335 = (recoveredValue293 - recoveredValue334);
               java.nio.Buffer recoveredValue336 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue335));
               return (java.nio.charset.CoderResult)(recoveredValue330);
         
               }
               java.nio.charset.CoderResult recoveredValue353;
               tryExitrecoveredValue337: {
         tryExitrecoveredValue338: {
         try {
                  com.spire.presentation.packages.spryxfa recoveredValue339 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                  int recoveredValue340 = ((com.spire.presentation.packages.spryxfa)(recoveredValue339)).spr_u2510__u2042__uFEFF__u2014_((char)((char)(recoveredValue318)), (char[])(recoveredValue1), (int)(recoveredValue292), (int)(recoveredValue9));
                  if (!(recoveredValue340 >= 0)) {
                     com.spire.presentation.packages.spryxfa recoveredValue341 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                     java.nio.charset.CoderResult recoveredValue342 = ((com.spire.presentation.packages.spryxfa)(recoveredValue341)).spr_u232D__u203B__uFEFF__u2014_();
                     java.nio.charset.CoderResult recoveredValue343 = recoveredValue342;
                     recoveredValue353 = (java.nio.charset.CoderResult)(recoveredValue343);
                     break tryExitrecoveredValue337;
                  }
                  
                  break tryExitrecoveredValue338;
               } catch (java.lang.Throwable recoveredValue346) {
                  int recoveredValue347 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue348 = (recoveredValue292 - recoveredValue347);
                  java.nio.Buffer recoveredValue349 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue348));
                  int recoveredValue350 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue351 = (recoveredValue293 - recoveredValue350);
                  java.nio.Buffer recoveredValue352 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue351));
                  throw recoveredValue346;
               }
               }
               java.nio.charset.CoderResult recoveredValue366;
               tryExitrecoveredValue354: {
         try {
                  com.spire.presentation.packages.spryxfa recoveredValue355 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                  java.nio.charset.CoderResult recoveredValue356 = ((com.spire.presentation.packages.spryxfa)(recoveredValue355)).spr_u2541__u2042__uFEFF__u2014_();
                  java.nio.charset.CoderResult recoveredValue357 = recoveredValue356;
                  recoveredValue366 = (java.nio.charset.CoderResult)(recoveredValue357);
                  break tryExitrecoveredValue354;
               } catch (java.lang.Throwable recoveredValue359) {
                  int recoveredValue360 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue361 = (recoveredValue292 - recoveredValue360);
                  java.nio.Buffer recoveredValue362 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue361));
                  int recoveredValue363 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue364 = (recoveredValue293 - recoveredValue363);
                  java.nio.Buffer recoveredValue365 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue364));
                  throw recoveredValue359;
               }
               }
               int recoveredValue367 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue368 = (recoveredValue292 - recoveredValue367);
               java.nio.Buffer recoveredValue369 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue368));
               int recoveredValue370 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue371 = (recoveredValue293 - recoveredValue370);
               java.nio.Buffer recoveredValue372 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue371));
               return (java.nio.charset.CoderResult)(recoveredValue366);
         
               }
               int recoveredValue373 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue374 = (recoveredValue292 - recoveredValue373);
               java.nio.Buffer recoveredValue375 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue374));
               int recoveredValue376 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue377 = (recoveredValue293 - recoveredValue376);
               java.nio.Buffer recoveredValue378 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue377));
               return (java.nio.charset.CoderResult)(recoveredValue353);
         
         
               }
               int recoveredValue379 = (int)(recoveredValue292);
               int recoveredValue380 = (int)(recoveredValue293);
               int recoveredValue395;
               int recoveredValue396;
               int recoveredValue397;
               tryExitrecoveredValue381: {
         try {
                  byte recoveredValue382 = (byte)(recoveredValue317);
                  int recoveredValue383 = recoveredValue292 + (1);
                  recoveredValue379 = (int)(recoveredValue383);
                  recoveredValue277[recoveredValue293] = recoveredValue382;
                  int recoveredValue384 = recoveredValue293 + (1);
                  recoveredValue380 = (int)(recoveredValue384);
                  recoveredValue395 = (int)(recoveredValue383);
         recoveredValue396 = (int)(recoveredValue384);
         recoveredValue397 = (int)(recoveredValue383);
                  break tryExitrecoveredValue381;
               } catch (java.lang.Throwable recoveredValue386) {
                  int recoveredValue387 = recoveredValue379;
                  int recoveredValue388 = recoveredValue380;
                  int recoveredValue389 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue390 = (recoveredValue387 - recoveredValue389);
                  java.nio.Buffer recoveredValue391 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue390));
                  int recoveredValue392 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue393 = (recoveredValue388 - recoveredValue392);
                  java.nio.Buffer recoveredValue394 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue393));
                  throw recoveredValue386;
               }
               }
               int recoveredValue398 = (int)(recoveredValue395);
               int recoveredValue399 = (int)(recoveredValue396);
               int recoveredValue400 = (int)(recoveredValue397);
               recoveredValue292 = recoveredValue398;
               recoveredValue293 = recoveredValue399;
               recoveredValue294 = recoveredValue400;
               continue looprecoveredValue295;
         
               }
               int recoveredValue401 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue402 = (recoveredValue292 - recoveredValue401);
               java.nio.Buffer recoveredValue403 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue402));
               int recoveredValue404 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue405 = (recoveredValue293 - recoveredValue404);
               java.nio.Buffer recoveredValue406 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue405));
               return (java.nio.charset.CoderResult)(recoveredValue316);
            }
         } else {
            if (!(recoveredValue281 <= recoveredValue285)) {
               java.lang.AssertionError recoveredValue408 = new java.lang.AssertionError();
               throw recoveredValue408;
            }
            int recoveredValue412;
            joinrecoveredValue409: {
      if (recoveredValue281 > recoveredValue285) {
               recoveredValue412 = (int)(recoveredValue285);
               break joinrecoveredValue409;
            } else {
               recoveredValue412 = (int)(recoveredValue281);
               break joinrecoveredValue409;
            }
            }
            int recoveredValue413 = recoveredValue412;
            int recoveredValue414 = (int)(recoveredValue275);
            int recoveredValue415 = (int)(recoveredValue413);
            int recoveredValue416 = (int)(recoveredValue275);
            looprecoveredValue417: while (true) {
               int recoveredValue437;
               java.nio.charset.CoderResult recoveredValue438;
               int recoveredValue439;
               int recoveredValue440;
               tryExitrecoveredValue418: {
         tryExitrecoveredValue419: {
         tryExitrecoveredValue420: {
         tryExitrecoveredValue421: {
         try {
                  if (recoveredValue416 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue421;
                  } else {
                     char recoveredValue423 = recoveredValue1[recoveredValue414];
                     char recoveredValue424 = recoveredValue423;
                     if (recoveredValue423 >= 128) {
                        recoveredValue440 = (int)(recoveredValue424);
                        break tryExitrecoveredValue420;
                     } else {
                        if (!(recoveredValue415 < recoveredValue285)) {
                           java.nio.charset.CoderResult recoveredValue426 = java.nio.charset.CoderResult.OVERFLOW;
                           java.nio.charset.CoderResult recoveredValue427 = recoveredValue426;
                           recoveredValue437 = (int)(recoveredValue424);
         recoveredValue438 = (java.nio.charset.CoderResult)(recoveredValue427);
                           break tryExitrecoveredValue418;
                        }
                        recoveredValue439 = (int)(recoveredValue424);
                        break tryExitrecoveredValue419;
                     }
                  }
               } catch (java.lang.Throwable recoveredValue430) {
                  int recoveredValue431 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue432 = (recoveredValue414 - recoveredValue431);
                  java.nio.Buffer recoveredValue433 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue432));
                  int recoveredValue434 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue435 = (recoveredValue415 - recoveredValue434);
                  java.nio.Buffer recoveredValue436 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue435));
                  throw recoveredValue430;
               }
               }
               java.nio.charset.CoderResult recoveredValue452;
               tryExitrecoveredValue441: {
         try {
                  java.nio.charset.CoderResult recoveredValue442 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue443 = recoveredValue442;
                  recoveredValue452 = (java.nio.charset.CoderResult)(recoveredValue443);
                  break tryExitrecoveredValue441;
               } catch (java.lang.Throwable recoveredValue445) {
                  int recoveredValue446 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue447 = (recoveredValue414 - recoveredValue446);
                  java.nio.Buffer recoveredValue448 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue447));
                  int recoveredValue449 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue450 = (recoveredValue415 - recoveredValue449);
                  java.nio.Buffer recoveredValue451 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue450));
                  throw recoveredValue445;
               }
               }
               int recoveredValue453 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue454 = (recoveredValue414 - recoveredValue453);
               java.nio.Buffer recoveredValue455 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue454));
               int recoveredValue456 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue457 = (recoveredValue415 - recoveredValue456);
               java.nio.Buffer recoveredValue458 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue457));
               return (java.nio.charset.CoderResult)(recoveredValue452);
         
               }
               java.nio.charset.CoderResult recoveredValue475;
               tryExitrecoveredValue459: {
         tryExitrecoveredValue460: {
         try {
                  com.spire.presentation.packages.spryxfa recoveredValue461 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                  int recoveredValue462 = ((com.spire.presentation.packages.spryxfa)(recoveredValue461)).spr_u2510__u2042__uFEFF__u2014_((char)((char)(recoveredValue440)), (char[])(recoveredValue1), (int)(recoveredValue414), (int)(recoveredValue9));
                  if (!(recoveredValue462 >= 0)) {
                     com.spire.presentation.packages.spryxfa recoveredValue463 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                     java.nio.charset.CoderResult recoveredValue464 = ((com.spire.presentation.packages.spryxfa)(recoveredValue463)).spr_u232D__u203B__uFEFF__u2014_();
                     java.nio.charset.CoderResult recoveredValue465 = recoveredValue464;
                     recoveredValue475 = (java.nio.charset.CoderResult)(recoveredValue465);
                     break tryExitrecoveredValue459;
                  }
                  
                  break tryExitrecoveredValue460;
               } catch (java.lang.Throwable recoveredValue468) {
                  int recoveredValue469 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue470 = (recoveredValue414 - recoveredValue469);
                  java.nio.Buffer recoveredValue471 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue470));
                  int recoveredValue472 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue473 = (recoveredValue415 - recoveredValue472);
                  java.nio.Buffer recoveredValue474 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue473));
                  throw recoveredValue468;
               }
               }
               java.nio.charset.CoderResult recoveredValue488;
               tryExitrecoveredValue476: {
         try {
                  com.spire.presentation.packages.spryxfa recoveredValue477 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
                  java.nio.charset.CoderResult recoveredValue478 = ((com.spire.presentation.packages.spryxfa)(recoveredValue477)).spr_u2541__u2042__uFEFF__u2014_();
                  java.nio.charset.CoderResult recoveredValue479 = recoveredValue478;
                  recoveredValue488 = (java.nio.charset.CoderResult)(recoveredValue479);
                  break tryExitrecoveredValue476;
               } catch (java.lang.Throwable recoveredValue481) {
                  int recoveredValue482 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue483 = (recoveredValue414 - recoveredValue482);
                  java.nio.Buffer recoveredValue484 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue483));
                  int recoveredValue485 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue486 = (recoveredValue415 - recoveredValue485);
                  java.nio.Buffer recoveredValue487 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue486));
                  throw recoveredValue481;
               }
               }
               int recoveredValue489 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue490 = (recoveredValue414 - recoveredValue489);
               java.nio.Buffer recoveredValue491 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue490));
               int recoveredValue492 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue493 = (recoveredValue415 - recoveredValue492);
               java.nio.Buffer recoveredValue494 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue493));
               return (java.nio.charset.CoderResult)(recoveredValue488);
         
               }
               int recoveredValue495 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue496 = (recoveredValue414 - recoveredValue495);
               java.nio.Buffer recoveredValue497 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue496));
               int recoveredValue498 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue499 = (recoveredValue415 - recoveredValue498);
               java.nio.Buffer recoveredValue500 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue499));
               return (java.nio.charset.CoderResult)(recoveredValue475);
         
         
               }
               int recoveredValue501 = (int)(recoveredValue414);
               int recoveredValue502 = (int)(recoveredValue415);
               int recoveredValue517;
               int recoveredValue518;
               int recoveredValue519;
               tryExitrecoveredValue503: {
         try {
                  byte recoveredValue504 = (byte)(recoveredValue439);
                  int recoveredValue505 = recoveredValue414 + (1);
                  recoveredValue501 = (int)(recoveredValue505);
                  recoveredValue277[recoveredValue415] = recoveredValue504;
                  int recoveredValue506 = recoveredValue415 + (1);
                  recoveredValue502 = (int)(recoveredValue506);
                  recoveredValue517 = (int)(recoveredValue505);
         recoveredValue518 = (int)(recoveredValue506);
         recoveredValue519 = (int)(recoveredValue505);
                  break tryExitrecoveredValue503;
               } catch (java.lang.Throwable recoveredValue508) {
                  int recoveredValue509 = recoveredValue501;
                  int recoveredValue510 = recoveredValue502;
                  int recoveredValue511 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
                  int recoveredValue512 = (recoveredValue509 - recoveredValue511);
                  java.nio.Buffer recoveredValue513 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue512));
                  int recoveredValue514 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
                  int recoveredValue515 = (recoveredValue510 - recoveredValue514);
                  java.nio.Buffer recoveredValue516 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue515));
                  throw recoveredValue508;
               }
               }
               int recoveredValue520 = (int)(recoveredValue517);
               int recoveredValue521 = (int)(recoveredValue518);
               int recoveredValue522 = (int)(recoveredValue519);
               recoveredValue414 = recoveredValue520;
               recoveredValue415 = recoveredValue521;
               recoveredValue416 = recoveredValue522;
               continue looprecoveredValue417;
         
               }
               int recoveredValue523 = ((java.nio.CharBuffer)(arg0)).arrayOffset();
               int recoveredValue524 = (recoveredValue414 - recoveredValue523);
               java.nio.Buffer recoveredValue525 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue524));
               int recoveredValue526 = ((java.nio.ByteBuffer)(arg1)).arrayOffset();
               int recoveredValue527 = (recoveredValue415 - recoveredValue526);
               java.nio.Buffer recoveredValue528 = ((java.nio.ByteBuffer)(arg1)).position((int)(recoveredValue527));
               return (java.nio.charset.CoderResult)(recoveredValue438);
            }
         }
      }
   }

   private java.nio.charset.CoderResult spr_u2505__u203B__uFEFF__u2014_(java.nio.CharBuffer arg0, java.nio.ByteBuffer arg1) {
      int recoveredValue0 = ((java.nio.CharBuffer)(arg0)).position();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (int)(recoveredValue1);
      java.nio.CharBuffer recoveredValue3 = (java.nio.CharBuffer)(arg0);
      looprecoveredValue4: while (true) {
         int recoveredValue21;
         java.nio.charset.CoderResult recoveredValue22;
         int recoveredValue23;
         int recoveredValue24;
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
               if (recoveredValue11 >= 128) {
                  recoveredValue24 = (int)(recoveredValue12);
                  break tryExitrecoveredValue7;
               } else {
                  boolean recoveredValue14 = ((java.nio.ByteBuffer)(arg1)).hasRemaining();
                  if (!((recoveredValue14 ? 1 : 0) != 0)) {
                     java.nio.charset.CoderResult recoveredValue15 = java.nio.charset.CoderResult.OVERFLOW;
                     java.nio.charset.CoderResult recoveredValue16 = recoveredValue15;
                     recoveredValue21 = (int)(recoveredValue12);
   recoveredValue22 = (java.nio.charset.CoderResult)(recoveredValue16);
                     break tryExitrecoveredValue5;
                  }
                  recoveredValue23 = (int)(recoveredValue12);
                  break tryExitrecoveredValue6;
               }
            }
         } catch (java.lang.Throwable recoveredValue19) {
            java.nio.Buffer recoveredValue20 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue19;
         }
         }
         java.nio.charset.CoderResult recoveredValue31;
         tryExitrecoveredValue25: {
   try {
            java.nio.charset.CoderResult recoveredValue26 = java.nio.charset.CoderResult.UNDERFLOW;
            java.nio.charset.CoderResult recoveredValue27 = recoveredValue26;
            recoveredValue31 = (java.nio.charset.CoderResult)(recoveredValue27);
            break tryExitrecoveredValue25;
         } catch (java.lang.Throwable recoveredValue29) {
            java.nio.Buffer recoveredValue30 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue29;
         }
         }
         java.nio.Buffer recoveredValue32 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue31);
   
         }
         java.nio.charset.CoderResult recoveredValue44;
         tryExitrecoveredValue33: {
   tryExitrecoveredValue34: {
   try {
            com.spire.presentation.packages.spryxfa recoveredValue35 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
            int recoveredValue36 = ((com.spire.presentation.packages.spryxfa)(recoveredValue35)).spr_u322F__u20E0__u2042__uFEFF__u2014_((char)((char)(recoveredValue24)), (java.nio.CharBuffer)(arg0));
            if (!(recoveredValue36 >= 0)) {
               com.spire.presentation.packages.spryxfa recoveredValue37 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
               java.nio.charset.CoderResult recoveredValue38 = ((com.spire.presentation.packages.spryxfa)(recoveredValue37)).spr_u232D__u203B__uFEFF__u2014_();
               java.nio.charset.CoderResult recoveredValue39 = recoveredValue38;
               recoveredValue44 = (java.nio.charset.CoderResult)(recoveredValue39);
               break tryExitrecoveredValue33;
            }
            
            break tryExitrecoveredValue34;
         } catch (java.lang.Throwable recoveredValue42) {
            java.nio.Buffer recoveredValue43 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue42;
         }
         }
         java.nio.charset.CoderResult recoveredValue52;
         tryExitrecoveredValue45: {
   try {
            com.spire.presentation.packages.spryxfa recoveredValue46 = ((com.spire.presentation.packages.sprxgga)(this)).spr_u203C_;
            java.nio.charset.CoderResult recoveredValue47 = ((com.spire.presentation.packages.spryxfa)(recoveredValue46)).spr_u2541__u2042__uFEFF__u2014_();
            java.nio.charset.CoderResult recoveredValue48 = recoveredValue47;
            recoveredValue52 = (java.nio.charset.CoderResult)(recoveredValue48);
            break tryExitrecoveredValue45;
         } catch (java.lang.Throwable recoveredValue50) {
            java.nio.Buffer recoveredValue51 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue50;
         }
         }
         java.nio.Buffer recoveredValue53 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue52);
   
         }
         java.nio.Buffer recoveredValue54 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue44);
   
   
         }
         int recoveredValue55 = (int)(recoveredValue2);
         int recoveredValue64;
         tryExitrecoveredValue56: {
   try {
            int recoveredValue57 = recoveredValue2 + (1);
            recoveredValue55 = (int)(recoveredValue57);
            byte recoveredValue58 = (byte)(recoveredValue23);
            java.nio.ByteBuffer recoveredValue59 = ((java.nio.ByteBuffer)(arg1)).put((byte)(recoveredValue58));
            recoveredValue64 = (int)(recoveredValue57);
            break tryExitrecoveredValue56;
         } catch (java.lang.Throwable recoveredValue61) {
            int recoveredValue62 = recoveredValue55;
            java.nio.Buffer recoveredValue63 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue62));
            throw recoveredValue61;
         }
         }
         int recoveredValue65 = (int)(recoveredValue64);
         java.nio.CharBuffer recoveredValue66 = (java.nio.CharBuffer)(arg0);
         recoveredValue2 = recoveredValue65;
         recoveredValue3 = recoveredValue66;
         continue looprecoveredValue4;
   
         }
         java.nio.Buffer recoveredValue67 = ((java.nio.CharBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue22);
      }
   }
}
