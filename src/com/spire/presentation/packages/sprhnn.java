package com.spire.presentation.packages;

@sprtea
public class sprhnn {
   private sprbyo spr_u201D_;
   private sprexo spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 2 ^ 1;
      int k1 = 3 << 3 ^ 4;
      int l1 = (3 ^ 5) << 4 ^ 3;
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

   public static com.spire.presentation.packages.sprxln spr_u258D__u2508_(com.spire.presentation.packages.sprexo arg0, boolean arg1) {
      com.spire.presentation.packages.sprhnn recoveredValue1 = new com.spire.presentation.packages.sprhnn((com.spire.presentation.packages.sprexo)(arg0));
      com.spire.presentation.packages.sprxln recoveredValue2 = recoveredValue1.spr_u2534__u2509_((boolean)(arg1));
      return (com.spire.presentation.packages.sprxln)(recoveredValue2);
   }

   public static sprxln spr_u2030__u250A_/* $VF was: spr‰┊ */(sprexo sprexo) {
      return spr_u258D__u2508_/* $VF was: spr▍┈ */(sprexo, true);
   }

   private sprhnn(com.spire.presentation.packages.sprexo arg0) {
      super();
      this.spr_u2031_ = arg0;
   }

   private com.spire.presentation.packages.sprxln spr_u2534__u2509_(boolean arg0) {
      int recoveredValue3;
      joinrecoveredValue0: {
if ((arg0 ? 1 : 0) == 0) {
         recoveredValue3 = (int)(1);
         break joinrecoveredValue0;
      } else {
         recoveredValue3 = (int)(-1);
         break joinrecoveredValue0;
      }
      }
      int recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprxln recoveredValue6 = new com.spire.presentation.packages.sprxln();
      com.spire.presentation.packages.sprxln recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprlsn recoveredValue9 = new com.spire.presentation.packages.sprlsn();
      com.spire.presentation.packages.sprlsn recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprexo recoveredValue11 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
      com.spire.presentation.packages.sprato recoveredValue12 = ((com.spire.presentation.packages.sprexo)(recoveredValue11)).spr_u2593__u00A7_();
      com.spire.presentation.packages.sprbyo recoveredValue13 = ((com.spire.presentation.packages.sprato)(recoveredValue12)).spr_u2534_((int)(0));
      ((com.spire.presentation.packages.sprhnn)(this)).spr_u201D_ = recoveredValue13;
      com.spire.presentation.packages.sprbyo recoveredValue14 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u201D_;
      ((com.spire.presentation.packages.sprbyo)(recoveredValue14)).spr_u2503__u251C_((boolean)(((1 & 1) != 0)));
      com.spire.presentation.packages.sprbyo recoveredValue15 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u201D_;
      com.spire.presentation.packages.sprbyo recoveredValue16 = recoveredValue15;
      float[] recoveredValue18;
      com.spire.presentation.packages.sprbyo recoveredValue19;
      int recoveredValue20;
      float recoveredValue21;
      com.spire.presentation.packages.sprbyo recoveredValue22;
      int recoveredValue23;
      int recoveredValue24;
      float recoveredValue25;
      com.spire.presentation.packages.sprfqn recoveredValue26 = new com.spire.presentation.packages.sprfqn((switch (0) { default -> {
         recoveredValue18 = new float[2];
         recoveredValue19 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u201D_;
         recoveredValue20 = ((com.spire.presentation.packages.sprbyo)(recoveredValue19)).spr_u2546__uFEFF__u2014_();
         recoveredValue21 = (float)(recoveredValue20);
         recoveredValue18[0] = recoveredValue21;
         recoveredValue22 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u201D_;
         recoveredValue23 = ((com.spire.presentation.packages.sprbyo)(recoveredValue22)).spr_u3181_();
         recoveredValue24 = (recoveredValue4 * recoveredValue23);
         recoveredValue25 = (float)(recoveredValue24);
         recoveredValue18[1] = recoveredValue25;
         yield (float[])(recoveredValue18);
      } }));
      int recoveredValue27 = ((com.spire.presentation.packages.sprlsn)(recoveredValue10)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue26));
      int recoveredValue28 = 1;
      com.spire.presentation.packages.sprlsn recoveredValue29 = (com.spire.presentation.packages.sprlsn)(recoveredValue10);
      com.spire.presentation.packages.sprbyo recoveredValue30 = (com.spire.presentation.packages.sprbyo)(recoveredValue16);
      int recoveredValue31 = (int)(recoveredValue28);
      int recoveredValue32 = (int)(recoveredValue28);
      looprecoveredValue33: while (true) {
         com.spire.presentation.packages.sprexo recoveredValue34 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
         com.spire.presentation.packages.sprato recoveredValue35 = ((com.spire.presentation.packages.sprexo)(recoveredValue34)).spr_u2593__u00A7_();
         int recoveredValue36 = ((com.spire.presentation.packages.sprato)(recoveredValue35)).spr_u2593__u00AC_();
         if (recoveredValue32 > recoveredValue36) {
            com.spire.presentation.packages.sprbyo recoveredValue37 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u201D_;
            joinrecoveredValue38: {
      if (recoveredValue37 == null) {
               
               break joinrecoveredValue38;
            } else {
               int recoveredValue40 = ((com.spire.presentation.packages.sprlsn)(recoveredValue29)).spr_u2593__u00AC_();
               if (recoveredValue40 <= 0) {
                  
                  break joinrecoveredValue38;
               } else {
                  float[] recoveredValue43;
                  com.spire.presentation.packages.sprbyo recoveredValue44;
                  int recoveredValue45;
                  float recoveredValue46;
                  com.spire.presentation.packages.sprbyo recoveredValue47;
                  int recoveredValue48;
                  int recoveredValue49;
                  float recoveredValue50;
                  com.spire.presentation.packages.sprfqn recoveredValue51 = new com.spire.presentation.packages.sprfqn((switch (0) { default -> {
                     recoveredValue43 = new float[2];
                     recoveredValue44 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u201D_;
                     recoveredValue45 = ((com.spire.presentation.packages.sprbyo)(recoveredValue44)).spr_u2546__uFEFF__u2014_();
                     recoveredValue46 = (float)(recoveredValue45);
                     recoveredValue43[0] = recoveredValue46;
                     recoveredValue47 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u201D_;
                     recoveredValue48 = ((com.spire.presentation.packages.sprbyo)(recoveredValue47)).spr_u3181_();
                     recoveredValue49 = (recoveredValue4 * recoveredValue48);
                     recoveredValue50 = (float)(recoveredValue49);
                     recoveredValue43[1] = recoveredValue50;
                     yield (float[])(recoveredValue43);
                  } }));
                  int recoveredValue52 = ((com.spire.presentation.packages.sprlsn)(recoveredValue29)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue51));
                  
                  break joinrecoveredValue38;
               }
            }
            }
            int recoveredValue54 = ((com.spire.presentation.packages.sprlsn)(recoveredValue29)).spr_u2593__u00AC_();
            joinrecoveredValue55: {
      if (recoveredValue54 <= 0) {
               
               break joinrecoveredValue55;
            } else {
               com.spire.presentation.packages.sprlsn recoveredValue57 = com.spire.presentation.packages.sprhnn.spr_u222D__u2509_((com.spire.presentation.packages.sprlsn)(recoveredValue29), (com.spire.presentation.packages.sprxln)(recoveredValue7));
               
               break joinrecoveredValue55;
            }
            }
            return (com.spire.presentation.packages.sprxln)(recoveredValue7);
         } else {
            com.spire.presentation.packages.sprexo recoveredValue59 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
            com.spire.presentation.packages.sprato recoveredValue60 = ((com.spire.presentation.packages.sprexo)(recoveredValue59)).spr_u2593__u00A7_();
            int recoveredValue61 = ((com.spire.presentation.packages.sprato)(recoveredValue60)).spr_u2593__u00AC_();
            com.spire.presentation.packages.sprbyo recoveredValue78;
            joinrecoveredValue62: {
      if (recoveredValue31 >= recoveredValue61) {
               com.spire.presentation.packages.sprexo recoveredValue63 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
               com.spire.presentation.packages.sprato recoveredValue64 = ((com.spire.presentation.packages.sprexo)(recoveredValue63)).spr_u2593__u00A7_();
               com.spire.presentation.packages.sprbyo recoveredValue65 = ((com.spire.presentation.packages.sprato)(recoveredValue64)).spr_u2534_((int)(recoveredValue31));
               com.spire.presentation.packages.sprbyo recoveredValue66 = this.spr_u215E__u2508_((com.spire.presentation.packages.sprbyo)(recoveredValue65));
               recoveredValue78 = (com.spire.presentation.packages.sprbyo)(recoveredValue66);
               break joinrecoveredValue62;
            } else {
               boolean recoveredValue68 = ((com.spire.presentation.packages.sprbyo)(recoveredValue30)).spr_u2536__u2524_();
               if ((recoveredValue68 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprexo recoveredValue69 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprato recoveredValue70 = ((com.spire.presentation.packages.sprexo)(recoveredValue69)).spr_u2593__u00A7_();
                  com.spire.presentation.packages.sprbyo recoveredValue71 = ((com.spire.presentation.packages.sprato)(recoveredValue70)).spr_u2534_((int)(recoveredValue31));
                  recoveredValue78 = (com.spire.presentation.packages.sprbyo)(recoveredValue71);
                  break joinrecoveredValue62;
               } else {
                  com.spire.presentation.packages.sprexo recoveredValue73 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprato recoveredValue74 = ((com.spire.presentation.packages.sprexo)(recoveredValue73)).spr_u2593__u00A7_();
                  com.spire.presentation.packages.sprbyo recoveredValue75 = ((com.spire.presentation.packages.sprato)(recoveredValue74)).spr_u2534_((int)(recoveredValue31));
                  com.spire.presentation.packages.sprbyo recoveredValue76 = this.spr_u215E__u2508_((com.spire.presentation.packages.sprbyo)(recoveredValue75));
                  recoveredValue78 = (com.spire.presentation.packages.sprbyo)(recoveredValue76);
                  break joinrecoveredValue62;
               }
            }
            }
            com.spire.presentation.packages.sprbyo recoveredValue79 = recoveredValue78;
            boolean recoveredValue80 = ((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u233C__u2524_();
            com.spire.presentation.packages.sprbyo recoveredValue207;
            int recoveredValue208;
            com.spire.presentation.packages.sprbyo recoveredValue209;
            com.spire.presentation.packages.sprbyo recoveredValue210;
            joinrecoveredValue81: {
      if ((recoveredValue80 ? 1 : 0) != 0) {
               float[] recoveredValue83;
               int recoveredValue84;
               float recoveredValue85;
               int recoveredValue86;
               int recoveredValue87;
               float recoveredValue88;
               com.spire.presentation.packages.sprfqn recoveredValue89 = new com.spire.presentation.packages.sprfqn((switch (0) { default -> {
                  recoveredValue83 = new float[2];
                  recoveredValue84 = ((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u2546__uFEFF__u2014_();
                  recoveredValue85 = (float)(recoveredValue84);
                  recoveredValue83[0] = recoveredValue85;
                  recoveredValue86 = ((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u3181_();
                  recoveredValue87 = (recoveredValue4 * recoveredValue86);
                  recoveredValue88 = (float)(recoveredValue87);
                  recoveredValue83[1] = recoveredValue88;
                  yield (float[])(recoveredValue83);
               } }));
               int recoveredValue90 = ((com.spire.presentation.packages.sprlsn)(recoveredValue29)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue89));
               recoveredValue207 = (com.spire.presentation.packages.sprbyo)(recoveredValue30);
      recoveredValue208 = (int)(recoveredValue31);
      recoveredValue209 = (com.spire.presentation.packages.sprbyo)(recoveredValue79);
      recoveredValue210 = (com.spire.presentation.packages.sprbyo)(recoveredValue30);
               break joinrecoveredValue81;
            } else {
               boolean recoveredValue92 = ((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u2545__u2524_();
               if ((recoveredValue92 ? 1 : 0) == 0) {
                  int recoveredValue93 = (recoveredValue31 + 1);
                  com.spire.presentation.packages.sprexo recoveredValue94 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprato recoveredValue95 = ((com.spire.presentation.packages.sprexo)(recoveredValue94)).spr_u2593__u00A7_();
                  int recoveredValue96 = ((com.spire.presentation.packages.sprato)(recoveredValue95)).spr_u2593__u00AC_();
                  com.spire.presentation.packages.sprbyo recoveredValue116;
                  joinrecoveredValue97: {
            if (recoveredValue93 >= recoveredValue96) {
                     com.spire.presentation.packages.sprexo recoveredValue98 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
                     com.spire.presentation.packages.sprato recoveredValue99 = ((com.spire.presentation.packages.sprexo)(recoveredValue98)).spr_u2593__u00A7_();
                     int recoveredValue100 = (recoveredValue31 + 1);
                     com.spire.presentation.packages.sprbyo recoveredValue101 = ((com.spire.presentation.packages.sprato)(recoveredValue99)).spr_u2534_((int)(recoveredValue100));
                     com.spire.presentation.packages.sprbyo recoveredValue102 = this.spr_u215E__u2508_((com.spire.presentation.packages.sprbyo)(recoveredValue101));
                     recoveredValue116 = (com.spire.presentation.packages.sprbyo)(recoveredValue102);
                     break joinrecoveredValue97;
                  } else {
                     boolean recoveredValue104 = ((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u2536__u2524_();
                     if ((recoveredValue104 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprexo recoveredValue105 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprato recoveredValue106 = ((com.spire.presentation.packages.sprexo)(recoveredValue105)).spr_u2593__u00A7_();
                        int recoveredValue107 = (recoveredValue31 + 1);
                        com.spire.presentation.packages.sprbyo recoveredValue108 = ((com.spire.presentation.packages.sprato)(recoveredValue106)).spr_u2534_((int)(recoveredValue107));
                        recoveredValue116 = (com.spire.presentation.packages.sprbyo)(recoveredValue108);
                        break joinrecoveredValue97;
                     } else {
                        com.spire.presentation.packages.sprexo recoveredValue110 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprato recoveredValue111 = ((com.spire.presentation.packages.sprexo)(recoveredValue110)).spr_u2593__u00A7_();
                        int recoveredValue112 = (recoveredValue31 + 1);
                        com.spire.presentation.packages.sprbyo recoveredValue113 = ((com.spire.presentation.packages.sprato)(recoveredValue111)).spr_u2534_((int)(recoveredValue112));
                        com.spire.presentation.packages.sprbyo recoveredValue114 = this.spr_u215E__u2508_((com.spire.presentation.packages.sprbyo)(recoveredValue113));
                        recoveredValue116 = (com.spire.presentation.packages.sprbyo)(recoveredValue114);
                        break joinrecoveredValue97;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprbyo recoveredValue117 = recoveredValue116;
                  boolean recoveredValue118 = ((com.spire.presentation.packages.sprbyo)(recoveredValue117)).spr_u233C__u2524_();
                  if ((recoveredValue118 ? 1 : 0) == 0) {
                     int recoveredValue119 = ((com.spire.presentation.packages.sprbyo)(recoveredValue117)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue120 = ((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u2546__uFEFF__u2014_();
                     int recoveredValue121 = (recoveredValue119 - recoveredValue120);
                     float recoveredValue122 = (float)(recoveredValue121);
                     float recoveredValue123 = (recoveredValue122 / 2.0F);
                     double recoveredValue124 = (double)(recoveredValue123);
                     int recoveredValue125 = com.spire.presentation.packages.spryxp.spr_u2156__u2523_((double)(recoveredValue124));
                     int recoveredValue126 = recoveredValue125;
                     int recoveredValue127 = ((com.spire.presentation.packages.sprbyo)(recoveredValue117)).spr_u3181_();
                     int recoveredValue128 = ((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u3181_();
                     int recoveredValue129 = (recoveredValue127 - recoveredValue128);
                     float recoveredValue130 = (float)(recoveredValue129);
                     float recoveredValue131 = (recoveredValue130 / 2.0F);
                     double recoveredValue132 = (double)(recoveredValue131);
                     int recoveredValue133 = com.spire.presentation.packages.spryxp.spr_u2156__u2523_((double)(recoveredValue132));
                     int recoveredValue134 = recoveredValue133;
                     com.spire.presentation.packages.sprbyo recoveredValue140 = new com.spire.presentation.packages.sprbyo((int)(recoveredValue126), (int)(recoveredValue134), (int)((((((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u2546__uFEFF__u2014_()) + recoveredValue126))), (int)((((((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u3181_()) + recoveredValue134))), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.sprbyo recoveredValue141 = recoveredValue140;
                     com.spire.presentation.packages.sprxnn recoveredValue164 = new com.spire.presentation.packages.sprxnn((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((float)((((com.spire.presentation.packages.sprbyo)(recoveredValue30)).spr_u2546__uFEFF__u2014_())))), (float)(((float)(((recoveredValue4 * (((com.spire.presentation.packages.sprbyo)(recoveredValue30)).spr_u3181_()))))))))), (com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((float)((((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u2546__uFEFF__u2014_())))), (float)(((float)(((recoveredValue4 * (((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u3181_()))))))))), (com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((float)((((com.spire.presentation.packages.sprbyo)(recoveredValue141)).spr_u2546__uFEFF__u2014_())))), (float)(((float)(((recoveredValue4 * (((com.spire.presentation.packages.sprbyo)(recoveredValue141)).spr_u3181_()))))))))));
                     int recoveredValue165 = ((com.spire.presentation.packages.sprlsn)(recoveredValue29)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue164));
                     com.spire.presentation.packages.sprbyo recoveredValue166 = recoveredValue79;
                     com.spire.presentation.packages.sprbyo recoveredValue167 = recoveredValue141;
                     recoveredValue207 = (com.spire.presentation.packages.sprbyo)(recoveredValue166);
      recoveredValue208 = (int)(recoveredValue31);
      recoveredValue209 = (com.spire.presentation.packages.sprbyo)(recoveredValue167);
      recoveredValue210 = (com.spire.presentation.packages.sprbyo)(recoveredValue166);
                     break joinrecoveredValue81;
                  } else {
                     com.spire.presentation.packages.sprxnn recoveredValue191 = new com.spire.presentation.packages.sprxnn((com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((float)((((com.spire.presentation.packages.sprbyo)(recoveredValue30)).spr_u2546__uFEFF__u2014_())))), (float)(((float)(((recoveredValue4 * (((com.spire.presentation.packages.sprbyo)(recoveredValue30)).spr_u3181_()))))))))), (com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((float)((((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u2546__uFEFF__u2014_())))), (float)(((float)(((recoveredValue4 * (((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u3181_()))))))))), (com.spire.presentation.packages.sprsuja)((new com.spire.presentation.packages.sprsuja((float)(((float)((((com.spire.presentation.packages.sprbyo)(recoveredValue117)).spr_u2546__uFEFF__u2014_())))), (float)(((float)(((recoveredValue4 * (((com.spire.presentation.packages.sprbyo)(recoveredValue117)).spr_u3181_()))))))))));
                     int recoveredValue192 = ((com.spire.presentation.packages.sprlsn)(recoveredValue29)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue191));
                     int recoveredValue193 = recoveredValue31 + (1);
                     com.spire.presentation.packages.sprbyo recoveredValue194 = recoveredValue79;
                     com.spire.presentation.packages.sprbyo recoveredValue195 = recoveredValue117;
                     recoveredValue207 = (com.spire.presentation.packages.sprbyo)(recoveredValue194);
      recoveredValue208 = (int)(recoveredValue193);
      recoveredValue209 = (com.spire.presentation.packages.sprbyo)(recoveredValue195);
      recoveredValue210 = (com.spire.presentation.packages.sprbyo)(recoveredValue194);
                     break joinrecoveredValue81;
                  }
               } else {
                  float[] recoveredValue198;
                  int recoveredValue199;
                  float recoveredValue200;
                  int recoveredValue201;
                  int recoveredValue202;
                  float recoveredValue203;
                  com.spire.presentation.packages.sprfqn recoveredValue204 = new com.spire.presentation.packages.sprfqn((switch (0) { default -> {
                     recoveredValue198 = new float[2];
                     recoveredValue199 = ((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u2546__uFEFF__u2014_();
                     recoveredValue200 = (float)(recoveredValue199);
                     recoveredValue198[0] = recoveredValue200;
                     recoveredValue201 = ((com.spire.presentation.packages.sprbyo)(recoveredValue79)).spr_u3181_();
                     recoveredValue202 = (recoveredValue4 * recoveredValue201);
                     recoveredValue203 = (float)(recoveredValue202);
                     recoveredValue198[1] = recoveredValue203;
                     yield (float[])(recoveredValue198);
                  } }));
                  int recoveredValue205 = ((com.spire.presentation.packages.sprlsn)(recoveredValue29)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue204));
                  recoveredValue207 = (com.spire.presentation.packages.sprbyo)(recoveredValue30);
      recoveredValue208 = (int)(recoveredValue31);
      recoveredValue209 = (com.spire.presentation.packages.sprbyo)(recoveredValue79);
      recoveredValue210 = (com.spire.presentation.packages.sprbyo)(recoveredValue30);
                  break joinrecoveredValue81;
               }
            }
            }
            boolean recoveredValue211 = ((com.spire.presentation.packages.sprbyo)(recoveredValue210)).spr_u2536__u2524_();
            com.spire.presentation.packages.sprlsn recoveredValue225;
            com.spire.presentation.packages.sprbyo recoveredValue226;
            joinrecoveredValue212: {
      if ((recoveredValue211 ? 1 : 0) == 0) {
               recoveredValue225 = (com.spire.presentation.packages.sprlsn)(recoveredValue29);
      recoveredValue226 = (com.spire.presentation.packages.sprbyo)(recoveredValue209);
               break joinrecoveredValue212;
            } else {
               com.spire.presentation.packages.sprlsn recoveredValue214 = com.spire.presentation.packages.sprhnn.spr_u222D__u2509_((com.spire.presentation.packages.sprlsn)(recoveredValue29), (com.spire.presentation.packages.sprxln)(recoveredValue7));
               com.spire.presentation.packages.sprlsn recoveredValue215 = recoveredValue214;
               com.spire.presentation.packages.sprexo recoveredValue216 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
               com.spire.presentation.packages.sprato recoveredValue217 = ((com.spire.presentation.packages.sprexo)(recoveredValue216)).spr_u2593__u00A7_();
               int recoveredValue218 = ((com.spire.presentation.packages.sprato)(recoveredValue217)).spr_u2593__u00AC_();
               if (recoveredValue208 >= recoveredValue218) {
                  recoveredValue225 = (com.spire.presentation.packages.sprlsn)(recoveredValue215);
      recoveredValue226 = (com.spire.presentation.packages.sprbyo)(recoveredValue209);
                  break joinrecoveredValue212;
               } else {
                  com.spire.presentation.packages.sprexo recoveredValue220 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprato recoveredValue221 = ((com.spire.presentation.packages.sprexo)(recoveredValue220)).spr_u2593__u00A7_();
                  com.spire.presentation.packages.sprbyo recoveredValue222 = ((com.spire.presentation.packages.sprato)(recoveredValue221)).spr_u2534_((int)(recoveredValue208));
                  com.spire.presentation.packages.sprbyo recoveredValue223 = recoveredValue222;
                  recoveredValue225 = (com.spire.presentation.packages.sprlsn)(recoveredValue215);
      recoveredValue226 = (com.spire.presentation.packages.sprbyo)(recoveredValue223);
                  break joinrecoveredValue212;
               }
            }
            }
            int recoveredValue227 = recoveredValue208 + (1);
            com.spire.presentation.packages.sprbyo recoveredValue228 = recoveredValue226;
            com.spire.presentation.packages.sprlsn recoveredValue229 = (com.spire.presentation.packages.sprlsn)(recoveredValue225);
            com.spire.presentation.packages.sprbyo recoveredValue230 = (com.spire.presentation.packages.sprbyo)(recoveredValue228);
            int recoveredValue231 = (int)(recoveredValue227);
            int recoveredValue232 = (int)(recoveredValue227);
            recoveredValue29 = recoveredValue229;
            recoveredValue30 = recoveredValue230;
            recoveredValue31 = recoveredValue231;
            recoveredValue32 = recoveredValue232;
            continue looprecoveredValue33;
         }
      }
   }

   private com.spire.presentation.packages.sprbyo spr_u215E__u2508_(com.spire.presentation.packages.sprbyo arg0) {
      com.spire.presentation.packages.sprbyo recoveredValue0 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u201D_;
      com.spire.presentation.packages.sprbyo recoveredValue1 = recoveredValue0;
      if (arg0 == null) {
         return (com.spire.presentation.packages.sprbyo)(recoveredValue1);
      } else {
         ((com.spire.presentation.packages.sprhnn)(this)).spr_u201D_ = arg0;
         com.spire.presentation.packages.sprbyo recoveredValue2 = ((com.spire.presentation.packages.sprhnn)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprbyo)(recoveredValue2)).spr_u2503__u251C_((boolean)(((1 & 1) != 0)));
         return (com.spire.presentation.packages.sprbyo)(recoveredValue1);
      }
   }

   private static com.spire.presentation.packages.sprlsn spr_u222D__u2509_(com.spire.presentation.packages.sprlsn arg0, com.spire.presentation.packages.sprxln arg1) {
      ((com.spire.presentation.packages.sprlsn)(arg0)).spr_u2476__u2509_((boolean)(((1 & 1) != 0)));
      int recoveredValue0 = ((com.spire.presentation.packages.sprxln)(arg1)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(arg0));
      com.spire.presentation.packages.sprlsn recoveredValue2 = new com.spire.presentation.packages.sprlsn();
      return (com.spire.presentation.packages.sprlsn)(recoveredValue2);
   }
}
