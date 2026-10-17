package com.spire.presentation.packages;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

public class sprpwfa extends CharsetDecoder implements sprqua {
   public static final boolean spr_u2031_ = !sprvcga.class.desiredAssertionStatus();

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

   @Override
   public int spr_u2541__u2018_/* $VF was: spr╁‘ */(byte[] abyte, int i, int j, char[] achar) {
      if (j > achar.length) {
         j = achar.length;
      }

      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = k;
         int j1 = i++;
         k++;
         achar[i1] = (char)(abyte[j1] & 0xFF);
      }

      return k;
   }

   private sprpwfa(java.nio.charset.Charset arg0) {
      super((java.nio.charset.Charset)(arg0), (float)(1.0F), (float)(1.0F));
   }

   public sprpwfa(java.nio.charset.Charset arg0, com.spire.presentation.packages.sprnbga arg1) {
      this((java.nio.charset.Charset)(arg0));
   }

   private java.nio.charset.CoderResult spr_u00B6__u2042__uFEFF__u2014_(java.nio.ByteBuffer arg0, java.nio.CharBuffer arg1) {
      int recoveredValue0 = ((java.nio.ByteBuffer)(arg0)).position();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (int)(recoveredValue1);
      java.nio.ByteBuffer recoveredValue3 = (java.nio.ByteBuffer)(arg0);
      looprecoveredValue4: while (true) {
         int recoveredValue19;
         java.nio.charset.CoderResult recoveredValue20;
         int recoveredValue21;
         tryExitrecoveredValue5: {
   tryExitrecoveredValue6: {
   tryExitrecoveredValue7: {
   try {
            boolean recoveredValue8 = ((java.nio.ByteBuffer)(recoveredValue3)).hasRemaining();
            if ((recoveredValue8 ? 1 : 0) == 0) {
               
               break tryExitrecoveredValue7;
            } else {
               byte recoveredValue10 = ((java.nio.ByteBuffer)(arg0)).get();
               byte recoveredValue11 = recoveredValue10;
               boolean recoveredValue12 = ((java.nio.CharBuffer)(arg1)).hasRemaining();
               if (!((recoveredValue12 ? 1 : 0) != 0)) {
                  java.nio.charset.CoderResult recoveredValue13 = java.nio.charset.CoderResult.OVERFLOW;
                  java.nio.charset.CoderResult recoveredValue14 = recoveredValue13;
                  recoveredValue19 = (int)(recoveredValue11);
   recoveredValue20 = (java.nio.charset.CoderResult)(recoveredValue14);
                  break tryExitrecoveredValue5;
               }
               recoveredValue21 = (int)(recoveredValue11);
               break tryExitrecoveredValue6;
            }
         } catch (java.lang.Throwable recoveredValue17) {
            java.nio.Buffer recoveredValue18 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue17;
         }
         }
         java.nio.charset.CoderResult recoveredValue28;
         tryExitrecoveredValue22: {
   try {
            java.nio.charset.CoderResult recoveredValue23 = java.nio.charset.CoderResult.UNDERFLOW;
            java.nio.charset.CoderResult recoveredValue24 = recoveredValue23;
            recoveredValue28 = (java.nio.charset.CoderResult)(recoveredValue24);
            break tryExitrecoveredValue22;
         } catch (java.lang.Throwable recoveredValue26) {
            java.nio.Buffer recoveredValue27 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue2));
            throw recoveredValue26;
         }
         }
         java.nio.Buffer recoveredValue29 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue28);
   
         }
         int recoveredValue30 = (int)(recoveredValue2);
         int recoveredValue40;
         tryExitrecoveredValue31: {
   try {
            int recoveredValue32 = recoveredValue2 + (1);
            recoveredValue30 = (int)(recoveredValue32);
            int recoveredValue33 = (recoveredValue21 & 255);
            char recoveredValue34 = (char)(recoveredValue33);
            java.nio.CharBuffer recoveredValue35 = ((java.nio.CharBuffer)(arg1)).put((char)(recoveredValue34));
            recoveredValue40 = (int)(recoveredValue32);
            break tryExitrecoveredValue31;
         } catch (java.lang.Throwable recoveredValue37) {
            int recoveredValue38 = recoveredValue30;
            java.nio.Buffer recoveredValue39 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue38));
            throw recoveredValue37;
         }
         }
         int recoveredValue41 = (int)(recoveredValue40);
         java.nio.ByteBuffer recoveredValue42 = (java.nio.ByteBuffer)(arg0);
         recoveredValue2 = recoveredValue41;
         recoveredValue3 = recoveredValue42;
         continue looprecoveredValue4;
   
         }
         java.nio.Buffer recoveredValue43 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue2));
         return (java.nio.charset.CoderResult)(recoveredValue20);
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
      boolean recoveredValue10 = com.spire.presentation.packages.sprpwfa.spr_u2031_;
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
         char[] recoveredValue16 = ((java.nio.CharBuffer)(arg1)).array();
         char[] recoveredValue17 = recoveredValue16;
         int recoveredValue18 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
         int recoveredValue19 = ((java.nio.CharBuffer)(arg1)).position();
         int recoveredValue20 = (recoveredValue18 + recoveredValue19);
         int recoveredValue21 = recoveredValue20;
         int recoveredValue22 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
         int recoveredValue23 = ((java.nio.CharBuffer)(arg1)).limit();
         int recoveredValue24 = (recoveredValue22 + recoveredValue23);
         int recoveredValue25 = recoveredValue24;
         boolean recoveredValue26 = com.spire.presentation.packages.sprpwfa.spr_u2031_;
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
               int recoveredValue53;
               java.nio.charset.CoderResult recoveredValue54;
               int recoveredValue55;
               tryExitrecoveredValue36: {
         tryExitrecoveredValue37: {
         tryExitrecoveredValue38: {
         try {
                  if (recoveredValue34 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue38;
                  } else {
                     byte recoveredValue40 = recoveredValue1[recoveredValue32];
                     byte recoveredValue41 = recoveredValue40;
                     if (!(recoveredValue33 < recoveredValue25)) {
                        java.nio.charset.CoderResult recoveredValue42 = java.nio.charset.CoderResult.OVERFLOW;
                        java.nio.charset.CoderResult recoveredValue43 = recoveredValue42;
                        recoveredValue53 = (int)(recoveredValue41);
         recoveredValue54 = (java.nio.charset.CoderResult)(recoveredValue43);
                        break tryExitrecoveredValue36;
                     }
                     recoveredValue55 = (int)(recoveredValue41);
                     break tryExitrecoveredValue37;
                  }
               } catch (java.lang.Throwable recoveredValue46) {
                  int recoveredValue47 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue48 = (recoveredValue32 - recoveredValue47);
                  java.nio.Buffer recoveredValue49 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue48));
                  int recoveredValue50 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue51 = (recoveredValue33 - recoveredValue50);
                  java.nio.Buffer recoveredValue52 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue51));
                  throw recoveredValue46;
               }
               }
               java.nio.charset.CoderResult recoveredValue67;
               tryExitrecoveredValue56: {
         try {
                  java.nio.charset.CoderResult recoveredValue57 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue58 = recoveredValue57;
                  recoveredValue67 = (java.nio.charset.CoderResult)(recoveredValue58);
                  break tryExitrecoveredValue56;
               } catch (java.lang.Throwable recoveredValue60) {
                  int recoveredValue61 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue62 = (recoveredValue32 - recoveredValue61);
                  java.nio.Buffer recoveredValue63 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue62));
                  int recoveredValue64 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue65 = (recoveredValue33 - recoveredValue64);
                  java.nio.Buffer recoveredValue66 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue65));
                  throw recoveredValue60;
               }
               }
               int recoveredValue68 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue69 = (recoveredValue32 - recoveredValue68);
               java.nio.Buffer recoveredValue70 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue69));
               int recoveredValue71 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue72 = (recoveredValue33 - recoveredValue71);
               java.nio.Buffer recoveredValue73 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue72));
               return (java.nio.charset.CoderResult)(recoveredValue67);
         
               }
               int recoveredValue74 = (int)(recoveredValue32);
               int recoveredValue75 = (int)(recoveredValue33);
               int recoveredValue91;
               int recoveredValue92;
               int recoveredValue93;
               tryExitrecoveredValue76: {
         try {
                  int recoveredValue77 = (recoveredValue55 & 255);
                  int recoveredValue78 = recoveredValue33 + (1);
                  recoveredValue75 = (int)(recoveredValue78);
                  char recoveredValue79 = (char)(recoveredValue77);
                  int recoveredValue80 = recoveredValue32 + (1);
                  recoveredValue74 = (int)(recoveredValue80);
                  recoveredValue17[recoveredValue33] = recoveredValue79;
                  recoveredValue91 = (int)(recoveredValue80);
         recoveredValue92 = (int)(recoveredValue78);
         recoveredValue93 = (int)(recoveredValue80);
                  break tryExitrecoveredValue76;
               } catch (java.lang.Throwable recoveredValue82) {
                  int recoveredValue83 = recoveredValue74;
                  int recoveredValue84 = recoveredValue75;
                  int recoveredValue85 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue86 = (recoveredValue83 - recoveredValue85);
                  java.nio.Buffer recoveredValue87 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue86));
                  int recoveredValue88 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue89 = (recoveredValue84 - recoveredValue88);
                  java.nio.Buffer recoveredValue90 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue89));
                  throw recoveredValue82;
               }
               }
               int recoveredValue94 = (int)(recoveredValue91);
               int recoveredValue95 = (int)(recoveredValue92);
               int recoveredValue96 = (int)(recoveredValue93);
               recoveredValue32 = recoveredValue94;
               recoveredValue33 = recoveredValue95;
               recoveredValue34 = recoveredValue96;
               continue looprecoveredValue35;
         
               }
               int recoveredValue97 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue98 = (recoveredValue32 - recoveredValue97);
               java.nio.Buffer recoveredValue99 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue98));
               int recoveredValue100 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue101 = (recoveredValue33 - recoveredValue100);
               java.nio.Buffer recoveredValue102 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue101));
               return (java.nio.charset.CoderResult)(recoveredValue54);
            }
         } else {
            if (!(recoveredValue21 <= recoveredValue25)) {
               java.lang.AssertionError recoveredValue104 = new java.lang.AssertionError();
               throw recoveredValue104;
            }
            int recoveredValue108;
            joinrecoveredValue105: {
      if (recoveredValue21 > recoveredValue25) {
               recoveredValue108 = (int)(recoveredValue25);
               break joinrecoveredValue105;
            } else {
               recoveredValue108 = (int)(recoveredValue21);
               break joinrecoveredValue105;
            }
            }
            int recoveredValue109 = recoveredValue108;
            int recoveredValue110 = (int)(recoveredValue15);
            int recoveredValue111 = (int)(recoveredValue109);
            int recoveredValue112 = (int)(recoveredValue15);
            looprecoveredValue113: while (true) {
               int recoveredValue131;
               java.nio.charset.CoderResult recoveredValue132;
               int recoveredValue133;
               tryExitrecoveredValue114: {
         tryExitrecoveredValue115: {
         tryExitrecoveredValue116: {
         try {
                  if (recoveredValue112 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue116;
                  } else {
                     byte recoveredValue118 = recoveredValue1[recoveredValue110];
                     byte recoveredValue119 = recoveredValue118;
                     if (!(recoveredValue111 < recoveredValue25)) {
                        java.nio.charset.CoderResult recoveredValue120 = java.nio.charset.CoderResult.OVERFLOW;
                        java.nio.charset.CoderResult recoveredValue121 = recoveredValue120;
                        recoveredValue131 = (int)(recoveredValue119);
         recoveredValue132 = (java.nio.charset.CoderResult)(recoveredValue121);
                        break tryExitrecoveredValue114;
                     }
                     recoveredValue133 = (int)(recoveredValue119);
                     break tryExitrecoveredValue115;
                  }
               } catch (java.lang.Throwable recoveredValue124) {
                  int recoveredValue125 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue126 = (recoveredValue110 - recoveredValue125);
                  java.nio.Buffer recoveredValue127 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue126));
                  int recoveredValue128 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue129 = (recoveredValue111 - recoveredValue128);
                  java.nio.Buffer recoveredValue130 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue129));
                  throw recoveredValue124;
               }
               }
               java.nio.charset.CoderResult recoveredValue145;
               tryExitrecoveredValue134: {
         try {
                  java.nio.charset.CoderResult recoveredValue135 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue136 = recoveredValue135;
                  recoveredValue145 = (java.nio.charset.CoderResult)(recoveredValue136);
                  break tryExitrecoveredValue134;
               } catch (java.lang.Throwable recoveredValue138) {
                  int recoveredValue139 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue140 = (recoveredValue110 - recoveredValue139);
                  java.nio.Buffer recoveredValue141 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue140));
                  int recoveredValue142 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue143 = (recoveredValue111 - recoveredValue142);
                  java.nio.Buffer recoveredValue144 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue143));
                  throw recoveredValue138;
               }
               }
               int recoveredValue146 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue147 = (recoveredValue110 - recoveredValue146);
               java.nio.Buffer recoveredValue148 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue147));
               int recoveredValue149 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue150 = (recoveredValue111 - recoveredValue149);
               java.nio.Buffer recoveredValue151 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue150));
               return (java.nio.charset.CoderResult)(recoveredValue145);
         
               }
               int recoveredValue152 = (int)(recoveredValue110);
               int recoveredValue153 = (int)(recoveredValue111);
               int recoveredValue169;
               int recoveredValue170;
               int recoveredValue171;
               tryExitrecoveredValue154: {
         try {
                  int recoveredValue155 = (recoveredValue133 & 255);
                  int recoveredValue156 = recoveredValue111 + (1);
                  recoveredValue153 = (int)(recoveredValue156);
                  char recoveredValue157 = (char)(recoveredValue155);
                  int recoveredValue158 = recoveredValue110 + (1);
                  recoveredValue152 = (int)(recoveredValue158);
                  recoveredValue17[recoveredValue111] = recoveredValue157;
                  recoveredValue169 = (int)(recoveredValue158);
         recoveredValue170 = (int)(recoveredValue156);
         recoveredValue171 = (int)(recoveredValue158);
                  break tryExitrecoveredValue154;
               } catch (java.lang.Throwable recoveredValue160) {
                  int recoveredValue161 = recoveredValue152;
                  int recoveredValue162 = recoveredValue153;
                  int recoveredValue163 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue164 = (recoveredValue161 - recoveredValue163);
                  java.nio.Buffer recoveredValue165 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue164));
                  int recoveredValue166 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue167 = (recoveredValue162 - recoveredValue166);
                  java.nio.Buffer recoveredValue168 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue167));
                  throw recoveredValue160;
               }
               }
               int recoveredValue172 = (int)(recoveredValue169);
               int recoveredValue173 = (int)(recoveredValue170);
               int recoveredValue174 = (int)(recoveredValue171);
               recoveredValue110 = recoveredValue172;
               recoveredValue111 = recoveredValue173;
               recoveredValue112 = recoveredValue174;
               continue looprecoveredValue113;
         
               }
               int recoveredValue175 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue176 = (recoveredValue110 - recoveredValue175);
               java.nio.Buffer recoveredValue177 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue176));
               int recoveredValue178 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue179 = (recoveredValue111 - recoveredValue178);
               java.nio.Buffer recoveredValue180 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue179));
               return (java.nio.charset.CoderResult)(recoveredValue132);
            }
         }
      } else {
         if (!(recoveredValue5 <= recoveredValue9)) {
            java.lang.AssertionError recoveredValue182 = new java.lang.AssertionError();
            throw recoveredValue182;
         }
         int recoveredValue186;
         joinrecoveredValue183: {
   if (recoveredValue5 > recoveredValue9) {
            recoveredValue186 = (int)(recoveredValue9);
            break joinrecoveredValue183;
         } else {
            recoveredValue186 = (int)(recoveredValue5);
            break joinrecoveredValue183;
         }
         }
         int recoveredValue187 = recoveredValue186;
         char[] recoveredValue188 = ((java.nio.CharBuffer)(arg1)).array();
         char[] recoveredValue189 = recoveredValue188;
         int recoveredValue190 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
         int recoveredValue191 = ((java.nio.CharBuffer)(arg1)).position();
         int recoveredValue192 = (recoveredValue190 + recoveredValue191);
         int recoveredValue193 = recoveredValue192;
         int recoveredValue194 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
         int recoveredValue195 = ((java.nio.CharBuffer)(arg1)).limit();
         int recoveredValue196 = (recoveredValue194 + recoveredValue195);
         int recoveredValue197 = recoveredValue196;
         boolean recoveredValue198 = com.spire.presentation.packages.sprpwfa.spr_u2031_;
         if ((recoveredValue198 ? 1 : 0) != 0) {
            int recoveredValue202;
            joinrecoveredValue199: {
      if (recoveredValue193 > recoveredValue197) {
               recoveredValue202 = (int)(recoveredValue197);
               break joinrecoveredValue199;
            } else {
               recoveredValue202 = (int)(recoveredValue193);
               break joinrecoveredValue199;
            }
            }
            int recoveredValue203 = recoveredValue202;
            int recoveredValue204 = (int)(recoveredValue187);
            int recoveredValue205 = (int)(recoveredValue203);
            int recoveredValue206 = (int)(recoveredValue187);
            looprecoveredValue207: while (true) {
               int recoveredValue225;
               java.nio.charset.CoderResult recoveredValue226;
               int recoveredValue227;
               tryExitrecoveredValue208: {
         tryExitrecoveredValue209: {
         tryExitrecoveredValue210: {
         try {
                  if (recoveredValue206 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue210;
                  } else {
                     byte recoveredValue212 = recoveredValue1[recoveredValue204];
                     byte recoveredValue213 = recoveredValue212;
                     if (!(recoveredValue205 < recoveredValue197)) {
                        java.nio.charset.CoderResult recoveredValue214 = java.nio.charset.CoderResult.OVERFLOW;
                        java.nio.charset.CoderResult recoveredValue215 = recoveredValue214;
                        recoveredValue225 = (int)(recoveredValue213);
         recoveredValue226 = (java.nio.charset.CoderResult)(recoveredValue215);
                        break tryExitrecoveredValue208;
                     }
                     recoveredValue227 = (int)(recoveredValue213);
                     break tryExitrecoveredValue209;
                  }
               } catch (java.lang.Throwable recoveredValue218) {
                  int recoveredValue219 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue220 = (recoveredValue204 - recoveredValue219);
                  java.nio.Buffer recoveredValue221 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue220));
                  int recoveredValue222 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue223 = (recoveredValue205 - recoveredValue222);
                  java.nio.Buffer recoveredValue224 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue223));
                  throw recoveredValue218;
               }
               }
               java.nio.charset.CoderResult recoveredValue239;
               tryExitrecoveredValue228: {
         try {
                  java.nio.charset.CoderResult recoveredValue229 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue230 = recoveredValue229;
                  recoveredValue239 = (java.nio.charset.CoderResult)(recoveredValue230);
                  break tryExitrecoveredValue228;
               } catch (java.lang.Throwable recoveredValue232) {
                  int recoveredValue233 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue234 = (recoveredValue204 - recoveredValue233);
                  java.nio.Buffer recoveredValue235 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue234));
                  int recoveredValue236 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue237 = (recoveredValue205 - recoveredValue236);
                  java.nio.Buffer recoveredValue238 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue237));
                  throw recoveredValue232;
               }
               }
               int recoveredValue240 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue241 = (recoveredValue204 - recoveredValue240);
               java.nio.Buffer recoveredValue242 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue241));
               int recoveredValue243 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue244 = (recoveredValue205 - recoveredValue243);
               java.nio.Buffer recoveredValue245 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue244));
               return (java.nio.charset.CoderResult)(recoveredValue239);
         
               }
               int recoveredValue246 = (int)(recoveredValue204);
               int recoveredValue247 = (int)(recoveredValue205);
               int recoveredValue263;
               int recoveredValue264;
               int recoveredValue265;
               tryExitrecoveredValue248: {
         try {
                  int recoveredValue249 = (recoveredValue227 & 255);
                  int recoveredValue250 = recoveredValue205 + (1);
                  recoveredValue247 = (int)(recoveredValue250);
                  char recoveredValue251 = (char)(recoveredValue249);
                  int recoveredValue252 = recoveredValue204 + (1);
                  recoveredValue246 = (int)(recoveredValue252);
                  recoveredValue189[recoveredValue205] = recoveredValue251;
                  recoveredValue263 = (int)(recoveredValue252);
         recoveredValue264 = (int)(recoveredValue250);
         recoveredValue265 = (int)(recoveredValue252);
                  break tryExitrecoveredValue248;
               } catch (java.lang.Throwable recoveredValue254) {
                  int recoveredValue255 = recoveredValue246;
                  int recoveredValue256 = recoveredValue247;
                  int recoveredValue257 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue258 = (recoveredValue255 - recoveredValue257);
                  java.nio.Buffer recoveredValue259 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue258));
                  int recoveredValue260 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue261 = (recoveredValue256 - recoveredValue260);
                  java.nio.Buffer recoveredValue262 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue261));
                  throw recoveredValue254;
               }
               }
               int recoveredValue266 = (int)(recoveredValue263);
               int recoveredValue267 = (int)(recoveredValue264);
               int recoveredValue268 = (int)(recoveredValue265);
               recoveredValue204 = recoveredValue266;
               recoveredValue205 = recoveredValue267;
               recoveredValue206 = recoveredValue268;
               continue looprecoveredValue207;
         
               }
               int recoveredValue269 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue270 = (recoveredValue204 - recoveredValue269);
               java.nio.Buffer recoveredValue271 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue270));
               int recoveredValue272 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue273 = (recoveredValue205 - recoveredValue272);
               java.nio.Buffer recoveredValue274 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue273));
               return (java.nio.charset.CoderResult)(recoveredValue226);
            }
         } else {
            if (!(recoveredValue193 <= recoveredValue197)) {
               java.lang.AssertionError recoveredValue276 = new java.lang.AssertionError();
               throw recoveredValue276;
            }
            int recoveredValue280;
            joinrecoveredValue277: {
      if (recoveredValue193 > recoveredValue197) {
               recoveredValue280 = (int)(recoveredValue197);
               break joinrecoveredValue277;
            } else {
               recoveredValue280 = (int)(recoveredValue193);
               break joinrecoveredValue277;
            }
            }
            int recoveredValue281 = recoveredValue280;
            int recoveredValue282 = (int)(recoveredValue187);
            int recoveredValue283 = (int)(recoveredValue281);
            int recoveredValue284 = (int)(recoveredValue187);
            looprecoveredValue285: while (true) {
               int recoveredValue303;
               java.nio.charset.CoderResult recoveredValue304;
               int recoveredValue305;
               tryExitrecoveredValue286: {
         tryExitrecoveredValue287: {
         tryExitrecoveredValue288: {
         try {
                  if (recoveredValue284 >= recoveredValue9) {
                     
                     break tryExitrecoveredValue288;
                  } else {
                     byte recoveredValue290 = recoveredValue1[recoveredValue282];
                     byte recoveredValue291 = recoveredValue290;
                     if (!(recoveredValue283 < recoveredValue197)) {
                        java.nio.charset.CoderResult recoveredValue292 = java.nio.charset.CoderResult.OVERFLOW;
                        java.nio.charset.CoderResult recoveredValue293 = recoveredValue292;
                        recoveredValue303 = (int)(recoveredValue291);
         recoveredValue304 = (java.nio.charset.CoderResult)(recoveredValue293);
                        break tryExitrecoveredValue286;
                     }
                     recoveredValue305 = (int)(recoveredValue291);
                     break tryExitrecoveredValue287;
                  }
               } catch (java.lang.Throwable recoveredValue296) {
                  int recoveredValue297 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue298 = (recoveredValue282 - recoveredValue297);
                  java.nio.Buffer recoveredValue299 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue298));
                  int recoveredValue300 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue301 = (recoveredValue283 - recoveredValue300);
                  java.nio.Buffer recoveredValue302 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue301));
                  throw recoveredValue296;
               }
               }
               java.nio.charset.CoderResult recoveredValue317;
               tryExitrecoveredValue306: {
         try {
                  java.nio.charset.CoderResult recoveredValue307 = java.nio.charset.CoderResult.UNDERFLOW;
                  java.nio.charset.CoderResult recoveredValue308 = recoveredValue307;
                  recoveredValue317 = (java.nio.charset.CoderResult)(recoveredValue308);
                  break tryExitrecoveredValue306;
               } catch (java.lang.Throwable recoveredValue310) {
                  int recoveredValue311 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue312 = (recoveredValue282 - recoveredValue311);
                  java.nio.Buffer recoveredValue313 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue312));
                  int recoveredValue314 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue315 = (recoveredValue283 - recoveredValue314);
                  java.nio.Buffer recoveredValue316 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue315));
                  throw recoveredValue310;
               }
               }
               int recoveredValue318 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue319 = (recoveredValue282 - recoveredValue318);
               java.nio.Buffer recoveredValue320 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue319));
               int recoveredValue321 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue322 = (recoveredValue283 - recoveredValue321);
               java.nio.Buffer recoveredValue323 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue322));
               return (java.nio.charset.CoderResult)(recoveredValue317);
         
               }
               int recoveredValue324 = (int)(recoveredValue282);
               int recoveredValue325 = (int)(recoveredValue283);
               int recoveredValue341;
               int recoveredValue342;
               int recoveredValue343;
               tryExitrecoveredValue326: {
         try {
                  int recoveredValue327 = (recoveredValue305 & 255);
                  int recoveredValue328 = recoveredValue283 + (1);
                  recoveredValue325 = (int)(recoveredValue328);
                  char recoveredValue329 = (char)(recoveredValue327);
                  int recoveredValue330 = recoveredValue282 + (1);
                  recoveredValue324 = (int)(recoveredValue330);
                  recoveredValue189[recoveredValue283] = recoveredValue329;
                  recoveredValue341 = (int)(recoveredValue330);
         recoveredValue342 = (int)(recoveredValue328);
         recoveredValue343 = (int)(recoveredValue330);
                  break tryExitrecoveredValue326;
               } catch (java.lang.Throwable recoveredValue332) {
                  int recoveredValue333 = recoveredValue324;
                  int recoveredValue334 = recoveredValue325;
                  int recoveredValue335 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
                  int recoveredValue336 = (recoveredValue333 - recoveredValue335);
                  java.nio.Buffer recoveredValue337 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue336));
                  int recoveredValue338 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
                  int recoveredValue339 = (recoveredValue334 - recoveredValue338);
                  java.nio.Buffer recoveredValue340 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue339));
                  throw recoveredValue332;
               }
               }
               int recoveredValue344 = (int)(recoveredValue341);
               int recoveredValue345 = (int)(recoveredValue342);
               int recoveredValue346 = (int)(recoveredValue343);
               recoveredValue282 = recoveredValue344;
               recoveredValue283 = recoveredValue345;
               recoveredValue284 = recoveredValue346;
               continue looprecoveredValue285;
         
               }
               int recoveredValue347 = ((java.nio.ByteBuffer)(arg0)).arrayOffset();
               int recoveredValue348 = (recoveredValue282 - recoveredValue347);
               java.nio.Buffer recoveredValue349 = ((java.nio.ByteBuffer)(arg0)).position((int)(recoveredValue348));
               int recoveredValue350 = ((java.nio.CharBuffer)(arg1)).arrayOffset();
               int recoveredValue351 = (recoveredValue283 - recoveredValue350);
               java.nio.Buffer recoveredValue352 = ((java.nio.CharBuffer)(arg1)).position((int)(recoveredValue351));
               return (java.nio.charset.CoderResult)(recoveredValue304);
            }
         }
      }
   }
}
