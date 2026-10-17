package com.spire.presentation.packages;


import com.spire.presentation.packages.sprniia;
import com.spire.presentation.packages.sprqwe;
import com.spire.presentation.packages.sprtwg;
public class sprrdf {
   public short[] spr_u201D_;
   private short[][] spr_u2031_;

   public short[] spr_u251E__u2046_/* $VF was: spr┞⁆ */(short[][] ashort, short[] ashort1) throws RuntimeException {
      if (ashort[0].length != ashort1.length) {
         throw new RuntimeException(
            sprtwg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "-\u0013\f\u0012\t\u0016\f\u000f\u0003\u0007\u0014\u000f\u000f\b@\u000f\u0013F\u000e\t\u0014F\u0010\t\u0013\u0015\t\u0004\f\u0003A"
            )
         );
      }

      short short1 = 0;
      short[] ashort3 = new short[ashort.length];
      short short2 = 1;
      short[] ashort2 = ashort3;

      int i;
      int j;
      for (int k = i = 0; k < ashort.length; k = ++i) {
         for (int l = j = 0; l < ashort1.length; l = j) {
            short1 = sprqwe.spr_u2545__u2046_/* $VF was: spr╅⁆ */(ashort[i][j], ashort1[j]);
            short2 = sprqwe.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort2[i], short1);
            j++;
            ashort2[i] = short2;
         }
      }

      return ashort2;
   }

   public short[][] spr_u201D__u2042_/* $VF was: spr”⁂ */(short[][] ashort) {
      try {
         this.spr_u2031_ = new short[ashort.length][2 * ashort.length];
         if (ashort.length != ashort[0].length) {
            throw new RuntimeException(
               sprtwg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "2\b\u0003@\u000b\u0001\u0012\u0012\u000f\u0018F\t\u0015@\b\u000f\u0012@\u000f\u000e\u0010\u0005\u0014\u0014\u000f\u0002\n\u0005H@6\f\u0003\u0001\u0015\u0005F\u0003\u000e\u000f\t\u0013\u0003@\u0007\u000e\t\u0014\u000e\u0005\u0014@\t\u000e\u0003A"
               )
            );
         }

         int i;
         for (int j3 = i = 0; j3 < ashort.length; j3 = i) {
            int j;
            for (int i1 = j = 0; i1 < ashort.length; i1 = j) {
               short[] ashort2 = this.spr_u2031_[i];
               short[] ashort7 = ashort[i];
               int k3 = j;
               short short2 = ashort7[j];
               j++;
               ashort2[k3] = short2;
            }

            for (int j1 = j = ashort.length; j1 < 2 * ashort.length; j1 = j) {
               this.spr_u2031_[i][j++] = 0;
            }

            short[] ashort3 = this.spr_u2031_[i];
            int k2 = i + this.spr_u2031_.length;
            i++;
            ashort3[k2] = 1;
         }

         this.spr_u222D__u2042_/* $VF was: spr∭⁂ */(true);

         for (int k1 = i = 0; k1 < this.spr_u2031_.length; k1 = ++i) {
            short short1 = sprqwe.spr_u233B__u2042_/* $VF was: spr⌻⁂ */(this.spr_u2031_[i][i]);

            int k;
            for (int l1 = k = i; l1 < 2 * this.spr_u2031_.length; l1 = k) {
               short[] ashort4 = this.spr_u2031_[i];
               short[] ashort6 = this.spr_u2031_[i];
               int l2 = k;
               short short3 = sprqwe.spr_u2545__u2046_/* $VF was: spr╅⁆ */(ashort6[k], short1);
               k++;
               ashort4[l2] = short3;
            }
         }

         this.spr_u21A1__u2042_/* $VF was: spr↡⁂ */();
         short[][] ashort1 = new short[this.spr_u2031_.length][this.spr_u2031_.length];

         int l;
         for (int i2 = i = 0; i2 < this.spr_u2031_.length; i2 = ++i) {
            for (int j2 = l = this.spr_u2031_.length; j2 < 2 * this.spr_u2031_.length; j2 = l) {
               short[] ashort5 = ashort1[i];
               int i3 = l - this.spr_u2031_.length;
               short short4 = this.spr_u2031_[i][l];
               l++;
               ashort5[i3] = short4;
            }
         }

         return ashort1;
      } catch (RuntimeException runtimeexception) {
         return (short[][])null;
      }
   }

   public short[] spr_u2514__u2046_/* $VF was: spr└⁆ */(short[] ashort, short[] ashort1) {
      if (ashort.length != ashort1.length) {
         throw new RuntimeException(
            sprniia.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0013H\u0012M\u0016H\u000fG\u0007P\u000fK\b\u0004\u000fWFJ\tPFT\tW\u0015M\u0004H\u0003\u0005")
         );
      }

      short[] ashort3 = new short[ashort.length];
      short short1 = 1;
      short[] ashort2 = ashort3;

      int i;
      for (int j = i = 0; j < ashort2.length; j = i) {
         short1 = ashort[i];
         int k = i;
         short1 = sprqwe.spr_u2585__u2046_/* $VF was: spr▅⁆ */(short1, ashort1[i]);
         i++;
         ashort2[k] = short1;
      }

      return ashort2;
   }

   public short[][] spr_u3028__u2020_/* $VF was: spr〨† */(short i, short[][] ashort) {
      short[][] ashort1 = new short[ashort.length][ashort[0].length];

      int j;
      int k;
      for (int i1 = j = 0; i1 < ashort.length; i1 = ++j) {
         for (int l = k = 0; l < ashort[0].length; l = k) {
            short[] ashort2 = ashort1[j];
            short[] ashort3 = ashort[j];
            int j1 = k;
            short short1 = sprqwe.spr_u2545__u2046_/* $VF was: spr╅⁆ */((short)i, ashort3[k]);
            k++;
            ashort2[j1] = short1;
         }
      }

      return ashort1;
   }

   public short[][] spr_u2026__u2046_/* $VF was: spr…⁆ */(short[][] ashort, short[][] ashort1) {
      if (ashort.length == ashort1.length && ashort[0].length == ashort1[0].length) {
         short[][] ashort2 = new short[ashort.length][ashort.length];

         int i;
         int j;
         for (int i1 = i = 0; i1 < ashort.length; i1 = ++i) {
            for (int k = j = 0; k < ashort1.length; k = j) {
               short[] ashort3 = ashort2[i];
               short short2 = ashort[i][j];
               short[] ashort4 = ashort1[i];
               int l = j;
               short short1 = sprqwe.spr_u2585__u2046_/* $VF was: spr▅⁆ */(short2, ashort4[j]);
               j++;
               ashort3[l] = short1;
            }
         }

         return ashort2;
      } else {
         throw new RuntimeException(
            sprtwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0002\u0004\u000f\u0014\u000f\u000f\b@\u000f\u0013F\u000e\t\u0014F\u0010\t\u0013\u0015\t\u0004\f\u0003A")
         );
      }
   }

   public short[] spr_u201D__u2046_/* $VF was: spr”⁆ */(short i, short[] ashort) {
      short[] ashort2 = new short[ashort.length];
      short short1 = 1;
      short[] ashort1 = ashort2;

      int j;
      for (int k = j = 0; k < ashort1.length; k = j) {
         int l = j;
         short1 = sprqwe.spr_u2545__u2046_/* $VF was: spr╅⁆ */((short)i, ashort[j]);
         j++;
         ashort1[l] = short1;
      }

      return ashort1;
   }

   public short[][] spr_u2243__u2042_/* $VF was: spr≃⁂ */(short[] ashort, short[] ashort1) {
      if (ashort.length != ashort1.length) {
         throw new RuntimeException(
            sprniia.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0013H\u0012M\u0016H\u000fG\u0007P\u000fK\b\u0004\u000fWFJ\tPFT\tW\u0015M\u0004H\u0003\u0005")
         );
      }

      short[][] ashort2 = new short[ashort.length][ashort1.length];

      int i;
      int j;
      for (int l = i = 0; l < ashort.length; l = ++i) {
         for (int k = j = 0; k < ashort1.length; k = j) {
            short[] ashort3 = ashort2[i];
            short short1 = ashort[i];
            int i1 = j;
            short1 = sprqwe.spr_u2545__u2046_/* $VF was: spr╅⁆ */(short1, ashort1[j]);
            j++;
            ashort3[i1] = short1;
         }
      }

      return ashort2;
   }

   public short[][] spr_u250F__u2046_/* $VF was: spr┏⁆ */(short[][] ashort, short[][] ashort1) throws RuntimeException {
      if (ashort[0].length != ashort1.length) {
         throw new RuntimeException(
            sprniia.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0013H\u0012M\u0016H\u000fG\u0007P\u000fK\b\u0004\u000fWFJ\tPFT\tW\u0015M\u0004H\u0003\u0005")
         );
      }

      short short1 = 0;
      this.spr_u2031_ = new short[ashort.length][ashort1[0].length];

      int i;
      int j;
      for (int j1 = i = 0; j1 < ashort.length; j1 = ++i) {
         int k;
         for (int l = j = 0; l < ashort1.length; l = ++j) {
            for (int i1 = k = 0; i1 < ashort1[0].length; i1 = k) {
               short1 = sprqwe.spr_u2545__u2046_/* $VF was: spr╅⁆ */(ashort[i][j], ashort1[j][k]);
               short[] ashort2 = this.spr_u2031_[i];
               short[] ashort3 = this.spr_u2031_[i];
               int k1 = k;
               short short2 = sprqwe.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort3[k], short1);
               k++;
               ashort2[k1] = short2;
            }
         }
      }

      return this.spr_u2031_;
   }

   public short[] spr_u2578__u2046_/* $VF was: spr╸⁆ */(short[][] ashort, short[] ashort1) {
      if (ashort.length != ashort1.length) {
         return null;
      }

      try {
         this.spr_u2031_ = new short[ashort.length][ashort.length + 1];
         short[] ashort4 = new short[ashort.length];
         boolean flag = true;
         this.spr_u201D_ = ashort4;

         int i;
         int j;
         for (int k1 = i = 0; k1 < ashort.length; k1 = ++i) {
            for (int k = j = 0; k < ashort[0].length; k = j) {
               short[] ashort2 = this.spr_u2031_[i];
               short[] ashort5 = ashort[i];
               int i1 = j;
               short short1 = ashort5[j];
               j++;
               ashort2[i1] = short1;
            }
         }

         for (int l = i = 0; l < ashort1.length; l = i) {
            short[] ashort3 = this.spr_u2031_[i];
            int j1 = ashort1.length;
            short short2 = sprqwe.spr_u2585__u2046_/* $VF was: spr▅⁆ */(ashort1[i], this.spr_u2031_[i][ashort1.length]);
            i++;
            ashort3[j1] = short2;
         }

         this.spr_u222D__u2042_/* $VF was: spr∭⁂ */(false);
         this.spr_u2556__u2046_/* $VF was: spr╖⁆ */();
         return this.spr_u201D_;
      } catch (RuntimeException runtimeexception) {
         return null;
      }
   }

   private void spr_u222D__u2042_(boolean arg0) throws java.lang.RuntimeException {
      int recoveredValue0 = 0;
      if ((arg0 ? 1 : 0) == 0) {
         short[][] recoveredValue1 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
         int recoveredValue2 = recoveredValue1.length;
         int recoveredValue3 = (recoveredValue2 + 1);
         int recoveredValue4 = recoveredValue3;
         int recoveredValue5 = 0;
         int recoveredValue6 = (int)(recoveredValue0);
         int recoveredValue7 = (int)(recoveredValue5);
         int recoveredValue8 = (int)(0);
         looprecoveredValue9: while (true) {
            short[][] recoveredValue10 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
            int recoveredValue11 = recoveredValue10.length;
            int recoveredValue12 = (recoveredValue11 - 1);
            if (recoveredValue8 >= recoveredValue12) {
               return;
            } else {
               int recoveredValue13 = (recoveredValue7 + 1);
               int recoveredValue14 = recoveredValue13;
               int recoveredValue15 = (int)(recoveredValue6);
               int recoveredValue16 = (int)(recoveredValue14);
               int recoveredValue17 = (int)(recoveredValue13);
               looprecoveredValue18: while (true) {
                  short[][] recoveredValue19 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                  int recoveredValue20 = recoveredValue19.length;
                  if (recoveredValue17 >= recoveredValue20) {
                     int recoveredValue21 = recoveredValue7 + (1);
                     int recoveredValue22 = (int)(recoveredValue15);
                     int recoveredValue23 = (int)(recoveredValue21);
                     int recoveredValue24 = (int)(recoveredValue21);
                     recoveredValue6 = recoveredValue22;
                     recoveredValue7 = recoveredValue23;
                     recoveredValue8 = recoveredValue24;
                     continue looprecoveredValue9;
                  } else {
                     short[][] recoveredValue25 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                     short[] recoveredValue26 = recoveredValue25[recoveredValue16];
                     short recoveredValue27 = recoveredValue26[recoveredValue7];
                     short recoveredValue28 = recoveredValue27;
                     short[][] recoveredValue29 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                     short[] recoveredValue30 = recoveredValue29[recoveredValue7];
                     short recoveredValue31 = recoveredValue30[recoveredValue7];
                     short recoveredValue32 = com.spire.presentation.packages.sprqwe.spr_u233B__u2042_((short)(recoveredValue31));
                     short recoveredValue33 = recoveredValue32;
                     if (!(recoveredValue32 != 0)) {
                        java.lang.IllegalStateException recoveredValue37 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprtwg.spr_u2156__u201C_((java.lang.String)(("-\u0007\u0014\u0014\t\u001e@\b\u000f\u0012@\u000f\u000e\u0010\u0005\u0014\u0014\u000f\u0002\n\u0005G@1\u0005F\b\u0007\u0016\u0003@\u0012\u000fF\u0003\u000e\u000f\t\u0013\u0003@\u0007\u000e\t\u0014\u000e\u0005\u0014@\t\u000e\u0003A"))))));
                        throw recoveredValue37;
                     }
                     int recoveredValue38 = recoveredValue7;
                     int recoveredValue39 = (int)(recoveredValue15);
                     int recoveredValue40 = (int)(recoveredValue38);
                     int recoveredValue41 = (int)(recoveredValue7);
                     looprecoveredValue42: while (true) {
                        if (recoveredValue41 >= recoveredValue4) {
                           int recoveredValue43 = recoveredValue16 + (1);
                           int recoveredValue44 = (int)(recoveredValue39);
                           int recoveredValue45 = (int)(recoveredValue43);
                           int recoveredValue46 = (int)(recoveredValue43);
                           recoveredValue15 = recoveredValue44;
                           recoveredValue16 = recoveredValue45;
                           recoveredValue17 = recoveredValue46;
                           continue looprecoveredValue18;
                        } else {
                           short[][] recoveredValue47 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                           short[] recoveredValue48 = recoveredValue47[recoveredValue7];
                           short recoveredValue49 = recoveredValue48[recoveredValue40];
                           short recoveredValue50 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)(recoveredValue49), (short)(recoveredValue33));
                           short recoveredValue51 = recoveredValue50;
                           short recoveredValue52 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)(recoveredValue28), (short)(recoveredValue51));
                           short recoveredValue53 = recoveredValue52;
                           short[][] recoveredValue54 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                           short[] recoveredValue55 = recoveredValue54[recoveredValue16];
                           short[][] recoveredValue56 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                           short[] recoveredValue57 = recoveredValue56[recoveredValue16];
                           short recoveredValue58 = recoveredValue57[recoveredValue40];
                           short recoveredValue59 = com.spire.presentation.packages.sprqwe.spr_u2585__u2046_((short)(recoveredValue58), (short)(recoveredValue53));
                           int recoveredValue60 = recoveredValue40 + (1);
                           recoveredValue55[recoveredValue40] = recoveredValue59;
                           int recoveredValue61 = (int)(recoveredValue53);
                           int recoveredValue62 = (int)(recoveredValue60);
                           int recoveredValue63 = (int)(recoveredValue60);
                           recoveredValue39 = recoveredValue61;
                           recoveredValue40 = recoveredValue62;
                           recoveredValue41 = recoveredValue63;
                           continue looprecoveredValue42;
                        }
                     }
                  }
               }
            }
         }
      } else {
         short[][] recoveredValue64 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
         int recoveredValue65 = recoveredValue64.length;
         int recoveredValue66 = (2 * recoveredValue65);
         int recoveredValue67 = recoveredValue66;
         int recoveredValue68 = 0;
         int recoveredValue69 = (int)(recoveredValue0);
         int recoveredValue70 = (int)(recoveredValue68);
         int recoveredValue71 = (int)(0);
         looprecoveredValue72: while (true) {
            short[][] recoveredValue73 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
            int recoveredValue74 = recoveredValue73.length;
            int recoveredValue75 = (recoveredValue74 - 1);
            if (recoveredValue71 >= recoveredValue75) {
               return;
            } else {
               int recoveredValue76 = (recoveredValue70 + 1);
               int recoveredValue77 = recoveredValue76;
               int recoveredValue78 = (int)(recoveredValue69);
               int recoveredValue79 = (int)(recoveredValue77);
               int recoveredValue80 = (int)(recoveredValue76);
               looprecoveredValue81: while (true) {
                  short[][] recoveredValue82 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                  int recoveredValue83 = recoveredValue82.length;
                  if (recoveredValue80 >= recoveredValue83) {
                     int recoveredValue84 = recoveredValue70 + (1);
                     int recoveredValue85 = (int)(recoveredValue78);
                     int recoveredValue86 = (int)(recoveredValue84);
                     int recoveredValue87 = (int)(recoveredValue84);
                     recoveredValue69 = recoveredValue85;
                     recoveredValue70 = recoveredValue86;
                     recoveredValue71 = recoveredValue87;
                     continue looprecoveredValue72;
                  } else {
                     short[][] recoveredValue88 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                     short[] recoveredValue89 = recoveredValue88[recoveredValue79];
                     short recoveredValue90 = recoveredValue89[recoveredValue70];
                     short recoveredValue91 = recoveredValue90;
                     short[][] recoveredValue92 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                     short[] recoveredValue93 = recoveredValue92[recoveredValue70];
                     short recoveredValue94 = recoveredValue93[recoveredValue70];
                     short recoveredValue95 = com.spire.presentation.packages.sprqwe.spr_u233B__u2042_((short)(recoveredValue94));
                     short recoveredValue96 = recoveredValue95;
                     if (!(recoveredValue95 != 0)) {
                        java.lang.IllegalStateException recoveredValue100 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprtwg.spr_u2156__u201C_((java.lang.String)(("-\u0007\u0014\u0014\t\u001e@\b\u000f\u0012@\u000f\u000e\u0010\u0005\u0014\u0014\u000f\u0002\n\u0005G@1\u0005F\b\u0007\u0016\u0003@\u0012\u000fF\u0003\u000e\u000f\t\u0013\u0003@\u0007\u000e\t\u0014\u000e\u0005\u0014@\t\u000e\u0003A"))))));
                        throw recoveredValue100;
                     }
                     int recoveredValue101 = recoveredValue70;
                     int recoveredValue102 = (int)(recoveredValue78);
                     int recoveredValue103 = (int)(recoveredValue101);
                     int recoveredValue104 = (int)(recoveredValue70);
                     looprecoveredValue105: while (true) {
                        if (recoveredValue104 >= recoveredValue67) {
                           int recoveredValue106 = recoveredValue79 + (1);
                           int recoveredValue107 = (int)(recoveredValue102);
                           int recoveredValue108 = (int)(recoveredValue106);
                           int recoveredValue109 = (int)(recoveredValue106);
                           recoveredValue78 = recoveredValue107;
                           recoveredValue79 = recoveredValue108;
                           recoveredValue80 = recoveredValue109;
                           continue looprecoveredValue81;
                        } else {
                           short[][] recoveredValue110 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                           short[] recoveredValue111 = recoveredValue110[recoveredValue70];
                           short recoveredValue112 = recoveredValue111[recoveredValue103];
                           short recoveredValue113 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)(recoveredValue112), (short)(recoveredValue96));
                           short recoveredValue114 = recoveredValue113;
                           short recoveredValue115 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)(recoveredValue91), (short)(recoveredValue114));
                           short recoveredValue116 = recoveredValue115;
                           short[][] recoveredValue117 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                           short[] recoveredValue118 = recoveredValue117[recoveredValue79];
                           short[][] recoveredValue119 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                           short[] recoveredValue120 = recoveredValue119[recoveredValue79];
                           short recoveredValue121 = recoveredValue120[recoveredValue103];
                           short recoveredValue122 = com.spire.presentation.packages.sprqwe.spr_u2585__u2046_((short)(recoveredValue121), (short)(recoveredValue116));
                           int recoveredValue123 = recoveredValue103 + (1);
                           recoveredValue118[recoveredValue103] = recoveredValue122;
                           int recoveredValue124 = (int)(recoveredValue116);
                           int recoveredValue125 = (int)(recoveredValue123);
                           int recoveredValue126 = (int)(recoveredValue123);
                           recoveredValue102 = recoveredValue124;
                           recoveredValue103 = recoveredValue125;
                           recoveredValue104 = recoveredValue126;
                           continue looprecoveredValue105;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u21A1__u2042_() throws java.lang.RuntimeException {
      int recoveredValue0 = 0;
      short[][] recoveredValue1 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
      int recoveredValue2 = recoveredValue1.length;
      int recoveredValue3 = (recoveredValue2 - 1);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue0);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(recoveredValue3);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 <= 0) {
            return;
         } else {
            int recoveredValue9 = (recoveredValue6 - 1);
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue5);
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(recoveredValue9);
            looprecoveredValue14: while (true) {
               if (recoveredValue13 < 0) {
                  int recoveredValue15 = recoveredValue6 + (-1);
                  int recoveredValue16 = (int)(recoveredValue11);
                  int recoveredValue17 = (int)(recoveredValue15);
                  int recoveredValue18 = (int)(recoveredValue15);
                  recoveredValue5 = recoveredValue16;
                  recoveredValue6 = recoveredValue17;
                  recoveredValue7 = recoveredValue18;
                  continue looprecoveredValue8;
               } else {
                  short[][] recoveredValue19 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                  short[] recoveredValue20 = recoveredValue19[recoveredValue12];
                  short recoveredValue21 = recoveredValue20[recoveredValue6];
                  short recoveredValue22 = recoveredValue21;
                  short[][] recoveredValue23 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                  short[] recoveredValue24 = recoveredValue23[recoveredValue6];
                  short recoveredValue25 = recoveredValue24[recoveredValue6];
                  short recoveredValue26 = com.spire.presentation.packages.sprqwe.spr_u233B__u2042_((short)(recoveredValue25));
                  short recoveredValue27 = recoveredValue26;
                  if (!(recoveredValue26 != 0)) {
                     java.lang.RuntimeException recoveredValue31 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprniia.spr_u2156__u201C_((java.lang.String)(("2L\u0003\u0004\u000bE\u0012V\u000f\\FM\u0015\u0004\bK\u0012\u0004\u000fJ\u0010A\u0014P\u000fF\nA"))))));
                     throw recoveredValue31;
                  }
                  int recoveredValue32 = recoveredValue6;
                  int recoveredValue33 = (int)(recoveredValue11);
                  int recoveredValue34 = (int)(recoveredValue32);
                  int recoveredValue35 = (int)(recoveredValue6);
                  looprecoveredValue36: while (true) {
                     short[][] recoveredValue37 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                     int recoveredValue38 = recoveredValue37.length;
                     int recoveredValue39 = (2 * recoveredValue38);
                     if (recoveredValue35 >= recoveredValue39) {
                        int recoveredValue40 = recoveredValue12 + (-1);
                        int recoveredValue41 = (int)(recoveredValue33);
                        int recoveredValue42 = (int)(recoveredValue40);
                        int recoveredValue43 = (int)(recoveredValue40);
                        recoveredValue11 = recoveredValue41;
                        recoveredValue12 = recoveredValue42;
                        recoveredValue13 = recoveredValue43;
                        continue looprecoveredValue14;
                     } else {
                        short[][] recoveredValue44 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                        short[] recoveredValue45 = recoveredValue44[recoveredValue6];
                        short recoveredValue46 = recoveredValue45[recoveredValue34];
                        short recoveredValue47 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)(recoveredValue46), (short)(recoveredValue27));
                        short recoveredValue48 = recoveredValue47;
                        short recoveredValue49 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)(recoveredValue22), (short)(recoveredValue48));
                        short recoveredValue50 = recoveredValue49;
                        short[][] recoveredValue51 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                        short[] recoveredValue52 = recoveredValue51[recoveredValue12];
                        short[][] recoveredValue53 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                        short[] recoveredValue54 = recoveredValue53[recoveredValue12];
                        short recoveredValue55 = recoveredValue54[recoveredValue34];
                        short recoveredValue56 = com.spire.presentation.packages.sprqwe.spr_u2585__u2046_((short)(recoveredValue55), (short)(recoveredValue50));
                        int recoveredValue57 = recoveredValue34 + (1);
                        recoveredValue52[recoveredValue34] = recoveredValue56;
                        int recoveredValue58 = (int)(recoveredValue50);
                        int recoveredValue59 = (int)(recoveredValue57);
                        int recoveredValue60 = (int)(recoveredValue57);
                        recoveredValue33 = recoveredValue58;
                        recoveredValue34 = recoveredValue59;
                        recoveredValue35 = recoveredValue60;
                        continue looprecoveredValue36;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2556__u2046_() throws java.lang.IllegalStateException {
      short[][] recoveredValue0 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
      short[][] recoveredValue1 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
      int recoveredValue2 = recoveredValue1.length;
      int recoveredValue3 = (recoveredValue2 - 1);
      short[] recoveredValue4 = recoveredValue0[recoveredValue3];
      short[][] recoveredValue5 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
      int recoveredValue6 = recoveredValue5.length;
      int recoveredValue7 = (recoveredValue6 - 1);
      short recoveredValue8 = recoveredValue4[recoveredValue7];
      short recoveredValue9 = com.spire.presentation.packages.sprqwe.spr_u233B__u2042_((short)(recoveredValue8));
      short recoveredValue10 = recoveredValue9;
      if (!(recoveredValue9 != 0)) {
         java.lang.IllegalStateException recoveredValue14 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprtwg.spr_u2156__u201C_((java.lang.String)(("4\u000e\u0005F\u0005\u0017\u0015\u0007\u0014\u000f\u000f\b@\u0015\u0019\u0015\u0014\u0003\rF\t\u0015@\b\u000f\u0012@\u0015\u000f\n\u0016\u0007\u0002\n\u0005"))))));
         throw recoveredValue14;
      }
      short[] recoveredValue15 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u201D_;
      short[][] recoveredValue16 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
      int recoveredValue17 = recoveredValue16.length;
      int recoveredValue18 = (recoveredValue17 - 1);
      short[][] recoveredValue19 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
      short[][] recoveredValue20 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
      int recoveredValue21 = recoveredValue20.length;
      int recoveredValue22 = (recoveredValue21 - 1);
      short[] recoveredValue23 = recoveredValue19[recoveredValue22];
      short[][] recoveredValue24 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
      int recoveredValue25 = recoveredValue24.length;
      short recoveredValue26 = recoveredValue23[recoveredValue25];
      short recoveredValue27 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)(recoveredValue26), (short)(recoveredValue10));
      recoveredValue15[recoveredValue18] = recoveredValue27;
      short[][] recoveredValue28 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
      int recoveredValue29 = recoveredValue28.length;
      int recoveredValue30 = (recoveredValue29 - 2);
      int recoveredValue31 = recoveredValue30;
      int recoveredValue32 = (int)(recoveredValue10);
      int recoveredValue33 = (int)(recoveredValue31);
      int recoveredValue34 = (int)(recoveredValue30);
      looprecoveredValue35: while (true) {
         if (recoveredValue34 < 0) {
            return;
         } else {
            short[][] recoveredValue36 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
            short[] recoveredValue37 = recoveredValue36[recoveredValue33];
            short[][] recoveredValue38 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
            int recoveredValue39 = recoveredValue38.length;
            short recoveredValue40 = recoveredValue37[recoveredValue39];
            short recoveredValue41 = recoveredValue40;
            short[][] recoveredValue42 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
            int recoveredValue43 = recoveredValue42.length;
            int recoveredValue44 = (recoveredValue43 - 1);
            int recoveredValue45 = recoveredValue44;
            int recoveredValue46 = (int)(recoveredValue41);
            int recoveredValue47 = (int)(recoveredValue32);
            int recoveredValue48 = (int)(recoveredValue45);
            int recoveredValue49 = (int)(recoveredValue44);
            looprecoveredValue50: while (true) {
               if (recoveredValue49 <= recoveredValue33) {
                  short[][] recoveredValue51 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                  short[] recoveredValue52 = recoveredValue51[recoveredValue33];
                  short recoveredValue53 = recoveredValue52[recoveredValue33];
                  short recoveredValue54 = com.spire.presentation.packages.sprqwe.spr_u233B__u2042_((short)(recoveredValue53));
                  short recoveredValue55 = recoveredValue54;
                  if (!(recoveredValue54 != 0)) {
                     java.lang.IllegalStateException recoveredValue59 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprniia.spr_u2156__u201C_((java.lang.String)(("(K\u0012\u0004\u0015K\nR\u0007F\nAFA\u0017Q\u0007P\u000fK\b\u0004\u0015]\u0015P\u0003I"))))));
                     throw recoveredValue59;
                  }
                  short[] recoveredValue60 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u201D_;
                  short recoveredValue61 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)((short)(recoveredValue46)), (short)(recoveredValue55));
                  int recoveredValue62 = recoveredValue33 + (-1);
                  recoveredValue60[recoveredValue33] = recoveredValue61;
                  int recoveredValue63 = (int)(recoveredValue55);
                  int recoveredValue64 = (int)(recoveredValue62);
                  int recoveredValue65 = (int)(recoveredValue62);
                  recoveredValue32 = recoveredValue63;
                  recoveredValue33 = recoveredValue64;
                  recoveredValue34 = recoveredValue65;
                  continue looprecoveredValue35;
               } else {
                  short[][] recoveredValue66 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u2031_;
                  short[] recoveredValue67 = recoveredValue66[recoveredValue33];
                  short recoveredValue68 = recoveredValue67[recoveredValue48];
                  short[] recoveredValue69 = ((com.spire.presentation.packages.sprrdf)(this)).spr_u201D_;
                  short recoveredValue70 = recoveredValue69[recoveredValue48];
                  short recoveredValue71 = com.spire.presentation.packages.sprqwe.spr_u2545__u2046_((short)(recoveredValue68), (short)(recoveredValue70));
                  short recoveredValue72 = recoveredValue71;
                  int recoveredValue73 = recoveredValue48 + (-1);
                  short recoveredValue74 = com.spire.presentation.packages.sprqwe.spr_u2585__u2046_((short)((short)(recoveredValue46)), (short)(recoveredValue72));
                  short recoveredValue75 = recoveredValue74;
                  int recoveredValue76 = (int)(recoveredValue75);
                  int recoveredValue77 = (int)(recoveredValue72);
                  int recoveredValue78 = (int)(recoveredValue73);
                  int recoveredValue79 = (int)(recoveredValue73);
                  recoveredValue46 = recoveredValue76;
                  recoveredValue47 = recoveredValue77;
                  recoveredValue48 = recoveredValue78;
                  recoveredValue49 = recoveredValue79;
                  continue looprecoveredValue50;
               }
            }
         }
      }
   }
}
