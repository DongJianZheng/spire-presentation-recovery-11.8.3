package com.spire.presentation.packages;

import com.spire.presentation.drawing.GradientStopData;
import java.math.BigInteger;

public class sprdzk {
   private sprkik spr_u201D_;
   private boolean spr_u2031_;

   public int spr_u2502_/* $VF was: spr│ */() {
      int i = this.spr_u201D_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().bitLength();
      return this.spr_u2031_ ? (i + 7) / 8 : (i + 7) / 8 - 1;
   }

   public BigInteger spr_u2247__uFE3C_/* $VF was: spr≇︼ */(BigInteger biginteger) {
      if (this.spr_u201D_ instanceof sprkhk) {
         sprkhk sprkhk = (sprkhk)this.spr_u201D_;
         sprkhk sprkhkx = (sprkhk)this.spr_u201D_;
         BigInteger biginteger1 = ((sprkhk)this.spr_u201D_).spr_u2523__u2046_/* $VF was: spr┣⁆ */();
         BigInteger biginteger2 = sprkhk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
         BigInteger biginteger3 = sprkhkx.spr_u2327__uFE3B_/* $VF was: spr⌧︻ */();
         BigInteger biginteger4 = sprkhk.spr_u2023__uFE3B_/* $VF was: spr‣︻ */();
         BigInteger biginteger5 = sprkhkx.spr_u2542__u2046_/* $VF was: spr╂⁆ */();
         BigInteger biginteger6 = biginteger.remainder(biginteger1).modPow(biginteger3, biginteger1);
         BigInteger biginteger7 = biginteger.remainder(biginteger2).modPow(biginteger4, biginteger2);
         return biginteger6.subtract(biginteger7).multiply(biginteger5).mod(biginteger1).multiply(biginteger2).add(biginteger7);
      } else {
         return biginteger.modPow(this.spr_u201D_.spr_u2555__uFE3B_/* $VF was: spr╕︻ */(), this.spr_u201D_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */());
      }
   }

   public byte[] spr_u322E__u20DE__uFE3C_/* $VF was: spr㈮⃞︼ */(BigInteger biginteger) {
      byte[] abyte = biginteger.toByteArray();
      if (this.spr_u2031_) {
         if (abyte[0] == 0 && abyte.length > this.spr_u2502_/* $VF was: spr│ */()) {
            byte[] abyte6 = new byte[abyte.length - 1];
            boolean flag2 = true;
            byte[] abyte3 = abyte6;
            System.arraycopy(abyte, 1, abyte3, 0, abyte3.length);
            return abyte3;
         } else if (abyte.length < this.spr_u2502_/* $VF was: spr│ */()) {
            byte[] abyte5 = new byte[this.spr_u2502_/* $VF was: spr│ */()];
            boolean flag1 = true;
            byte[] abyte2 = abyte5;
            System.arraycopy(abyte, 0, abyte2, abyte2.length - abyte.length, abyte.length);
            return abyte2;
         } else {
            return abyte;
         }
      } else {
         byte[] abyte1;
         byte[] abyte4;
         if (abyte[0] == 0) {
            abyte4 = new byte[abyte.length - 1];
            boolean flag3 = true;
            abyte1 = abyte4;
            System.arraycopy(abyte, 1, abyte1, 0, abyte1.length);
            abyte4 = abyte;
         } else {
            abyte4 = new byte[abyte.length];
            boolean flag = true;
            abyte1 = abyte4;
            System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);
            abyte4 = abyte;
         }

         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte4, (byte)0);
         return abyte1;
      }
   }

   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprbgk);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprkik recoveredValue1 = (com.spire.presentation.packages.sprkik)((java.lang.Object)(arg1));
         ((com.spire.presentation.packages.sprdzk)(this)).spr_u201D_ = recoveredValue1;
         ((com.spire.presentation.packages.sprdzk)(this)).spr_u2031_ = arg0;
         com.spire.presentation.packages.sprfdl recoveredValue11 = new com.spire.presentation.packages.sprfdl((java.lang.String)(("RSA")), (int)((com.spire.presentation.packages.sprrkl.spr_u2446__u246B_((java.math.BigInteger)((((com.spire.presentation.packages.sprkik)((((com.spire.presentation.packages.sprdzk)(this)).spr_u201D_))).spr_u2542__uFE3B_()))))), (java.lang.Object)((((com.spire.presentation.packages.sprdzk)(this)).spr_u201D_)), (com.spire.presentation.packages.spriil)((this.spr_u251F__u2449_((boolean)((((com.spire.presentation.packages.sprkik)((((com.spire.presentation.packages.sprdzk)(this)).spr_u201D_))).spr_uFEFF__u2014__u2046_())), (boolean)(arg0)))));
         com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue11));
         return;
      } else {
         com.spire.presentation.packages.sprbgk recoveredValue12 = (com.spire.presentation.packages.sprbgk)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprbgk recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprbj recoveredValue14 = ((com.spire.presentation.packages.sprbgk)(recoveredValue13)).spr_u25D1_();
         com.spire.presentation.packages.sprkik recoveredValue15 = (com.spire.presentation.packages.sprkik)((java.lang.Object)(recoveredValue14));
         ((com.spire.presentation.packages.sprdzk)(this)).spr_u201D_ = recoveredValue15;
         ((com.spire.presentation.packages.sprdzk)(this)).spr_u2031_ = arg0;
         com.spire.presentation.packages.sprfdl recoveredValue25 = new com.spire.presentation.packages.sprfdl((java.lang.String)(("RSA")), (int)((com.spire.presentation.packages.sprrkl.spr_u2446__u246B_((java.math.BigInteger)((((com.spire.presentation.packages.sprkik)((((com.spire.presentation.packages.sprdzk)(this)).spr_u201D_))).spr_u2542__uFE3B_()))))), (java.lang.Object)((((com.spire.presentation.packages.sprdzk)(this)).spr_u201D_)), (com.spire.presentation.packages.spriil)((this.spr_u251F__u2449_((boolean)((((com.spire.presentation.packages.sprkik)((((com.spire.presentation.packages.sprdzk)(this)).spr_u201D_))).spr_uFEFF__u2014__u2046_())), (boolean)(arg0)))));
         com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue25));
         return;
      }
   }

   public BigInteger spr_u2592__uFE3B_/* $VF was: spr▒︻ */(byte[] abyte, int i, int j) {
      if (j > this.spr_u2507_/* $VF was: spr┇ */() + 1) {
         throw new sprddl(GradientStopData.spr_u2156__u201C_/* $VF was: spr⅖“ */("4N-U)\u0000)O2\u00001A/G8\u0000;O/\u0000\u000fs\u001c\u0000>I-H8Rs"));
      }

      if (j == this.spr_u2507_/* $VF was: spr┇ */() + 1 && !this.spr_u2031_) {
         throw new sprddl(sprmye.spr_u2156__u201C_/* $VF was: spr⅖“ */("9! :$o$ ?o<.\"(5o6 \"o\u0002\u001c\u0011o3& '5=~"));
      }

      byte[] abyte1;
      if (i == 0 && j == abyte.length) {
         abyte1 = abyte;
      } else {
         byte[] abyte2 = new byte[j];
         boolean flag = true;
         abyte1 = abyte2;
         System.arraycopy(abyte, i, abyte1, 0, j);
      }

      BigInteger biginteger;
      if ((biginteger = new BigInteger(1, abyte1)).compareTo(this.spr_u201D_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()) >= 0) {
         throw new sprddl(GradientStopData.spr_u2156__u201C_/* $VF was: spr⅖“ */("4N-U)\u0000)O2\u00001A/G8\u0000;O/\u0000\u000fs\u001c\u0000>I-H8Rs"));
      } else {
         return biginteger;
      }
   }

   public int spr_u2507_/* $VF was: spr┇ */() {
      int i = this.spr_u201D_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().bitLength();
      return this.spr_u2031_ ? (i + 7) / 8 - 1 : (i + 7) / 8;
   }

   private com.spire.presentation.packages.spriil spr_u251F__u2449_(boolean arg0, boolean arg1) {
      if ((arg0 ? 1 : 0) == 0) {
         int recoveredValue0 = 0;
         if ((arg0 ? 1 : 0) != 0) {
            int recoveredValue1 = 0;
            if ((arg0 ? 1 : 0) != 0) {
               int recoveredValue2 = 0;
               if (!(recoveredValue0 == 0)) {
                  com.spire.presentation.packages.spriil recoveredValue3 = com.spire.presentation.packages.spriil.spr_u2026_;
                  return (com.spire.presentation.packages.spriil)(recoveredValue3);
               }
               if (!(recoveredValue1 == 0)) {
                  com.spire.presentation.packages.spriil recoveredValue4 = com.spire.presentation.packages.spriil.spr_u201D_;
                  return (com.spire.presentation.packages.spriil)(recoveredValue4);
               }
               if (!(recoveredValue2 == 0)) {
                  com.spire.presentation.packages.spriil recoveredValue5 = com.spire.presentation.packages.spriil.spr_u00AE_;
                  return (com.spire.presentation.packages.spriil)(recoveredValue5);
               }
               com.spire.presentation.packages.spriil recoveredValue6 = com.spire.presentation.packages.spriil.spr_u2019_;
               return (com.spire.presentation.packages.spriil)(recoveredValue6);
            } else {
               if ((arg1 ? 1 : 0) != 0) {
                  int recoveredValue7 = 0;
                  if (!(recoveredValue0 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue8 = com.spire.presentation.packages.spriil.spr_u2026_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue8);
                  }
                  if (!(recoveredValue1 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue9 = com.spire.presentation.packages.spriil.spr_u201D_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue9);
                  }
                  if (!(recoveredValue7 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue10 = com.spire.presentation.packages.spriil.spr_u00AE_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue10);
                  }
                  com.spire.presentation.packages.spriil recoveredValue11 = com.spire.presentation.packages.spriil.spr_u2019_;
                  return (com.spire.presentation.packages.spriil)(recoveredValue11);
               } else {
                  int recoveredValue12 = 1;
                  if (!(recoveredValue0 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue13 = com.spire.presentation.packages.spriil.spr_u2026_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue13);
                  }
                  if (!(recoveredValue1 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue14 = com.spire.presentation.packages.spriil.spr_u201D_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue14);
                  }
                  if (!(recoveredValue12 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue15 = com.spire.presentation.packages.spriil.spr_u00AE_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue15);
                  }
                  com.spire.presentation.packages.spriil recoveredValue16 = com.spire.presentation.packages.spriil.spr_u2019_;
                  return (com.spire.presentation.packages.spriil)(recoveredValue16);
               }
            }
         } else {
            if ((arg1 ? 1 : 0) == 0) {
               int recoveredValue17 = 0;
               if ((arg0 ? 1 : 0) != 0) {
                  int recoveredValue18 = 0;
                  if (!(recoveredValue0 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue19 = com.spire.presentation.packages.spriil.spr_u2026_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue19);
                  }
                  if (!(recoveredValue17 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue20 = com.spire.presentation.packages.spriil.spr_u201D_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue20);
                  }
                  if (!(recoveredValue18 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue21 = com.spire.presentation.packages.spriil.spr_u00AE_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue21);
                  }
                  com.spire.presentation.packages.spriil recoveredValue22 = com.spire.presentation.packages.spriil.spr_u2019_;
                  return (com.spire.presentation.packages.spriil)(recoveredValue22);
               } else {
                  if ((arg1 ? 1 : 0) != 0) {
                     int recoveredValue23 = 0;
                     if (!(recoveredValue0 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue24 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue24);
                     }
                     if (!(recoveredValue17 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue25 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue25);
                     }
                     if (!(recoveredValue23 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue26 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue26);
                     }
                     com.spire.presentation.packages.spriil recoveredValue27 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue27);
                  } else {
                     int recoveredValue28 = 1;
                     if (!(recoveredValue0 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue29 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue29);
                     }
                     if (!(recoveredValue17 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue30 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue30);
                     }
                     if (!(recoveredValue28 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue31 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue31);
                     }
                     com.spire.presentation.packages.spriil recoveredValue32 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue32);
                  }
               }
            } else {
               int recoveredValue33 = 1;
               if ((arg0 ? 1 : 0) != 0) {
                  int recoveredValue34 = 0;
                  if (!(recoveredValue0 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue35 = com.spire.presentation.packages.spriil.spr_u2026_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue35);
                  }
                  if (!(recoveredValue33 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue36 = com.spire.presentation.packages.spriil.spr_u201D_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue36);
                  }
                  if (!(recoveredValue34 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue37 = com.spire.presentation.packages.spriil.spr_u00AE_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue37);
                  }
                  com.spire.presentation.packages.spriil recoveredValue38 = com.spire.presentation.packages.spriil.spr_u2019_;
                  return (com.spire.presentation.packages.spriil)(recoveredValue38);
               } else {
                  if ((arg1 ? 1 : 0) != 0) {
                     int recoveredValue39 = 0;
                     if (!(recoveredValue0 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue40 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue40);
                     }
                     if (!(recoveredValue33 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue41 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue41);
                     }
                     if (!(recoveredValue39 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue42 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue42);
                     }
                     com.spire.presentation.packages.spriil recoveredValue43 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue43);
                  } else {
                     int recoveredValue44 = 1;
                     if (!(recoveredValue0 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue45 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue45);
                     }
                     if (!(recoveredValue33 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue46 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue46);
                     }
                     if (!(recoveredValue44 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue47 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue47);
                     }
                     com.spire.presentation.packages.spriil recoveredValue48 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue48);
                  }
               }
            }
         }
      } else {
         if ((arg1 ? 1 : 0) == 0) {
            int recoveredValue49 = 0;
            if ((arg0 ? 1 : 0) != 0) {
               int recoveredValue50 = 0;
               if ((arg0 ? 1 : 0) != 0) {
                  int recoveredValue51 = 0;
                  if (!(recoveredValue49 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue52 = com.spire.presentation.packages.spriil.spr_u2026_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue52);
                  }
                  if (!(recoveredValue50 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue53 = com.spire.presentation.packages.spriil.spr_u201D_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue53);
                  }
                  if (!(recoveredValue51 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue54 = com.spire.presentation.packages.spriil.spr_u00AE_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue54);
                  }
                  com.spire.presentation.packages.spriil recoveredValue55 = com.spire.presentation.packages.spriil.spr_u2019_;
                  return (com.spire.presentation.packages.spriil)(recoveredValue55);
               } else {
                  if ((arg1 ? 1 : 0) != 0) {
                     int recoveredValue56 = 0;
                     if (!(recoveredValue49 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue57 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue57);
                     }
                     if (!(recoveredValue50 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue58 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue58);
                     }
                     if (!(recoveredValue56 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue59 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue59);
                     }
                     com.spire.presentation.packages.spriil recoveredValue60 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue60);
                  } else {
                     int recoveredValue61 = 1;
                     if (!(recoveredValue49 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue62 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue62);
                     }
                     if (!(recoveredValue50 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue63 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue63);
                     }
                     if (!(recoveredValue61 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue64 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue64);
                     }
                     com.spire.presentation.packages.spriil recoveredValue65 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue65);
                  }
               }
            } else {
               if ((arg1 ? 1 : 0) == 0) {
                  int recoveredValue66 = 0;
                  if ((arg0 ? 1 : 0) != 0) {
                     int recoveredValue67 = 0;
                     if (!(recoveredValue49 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue68 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue68);
                     }
                     if (!(recoveredValue66 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue69 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue69);
                     }
                     if (!(recoveredValue67 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue70 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue70);
                     }
                     com.spire.presentation.packages.spriil recoveredValue71 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue71);
                  } else {
                     if ((arg1 ? 1 : 0) != 0) {
                        int recoveredValue72 = 0;
                        if (!(recoveredValue49 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue73 = com.spire.presentation.packages.spriil.spr_u2026_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue73);
                        }
                        if (!(recoveredValue66 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue74 = com.spire.presentation.packages.spriil.spr_u201D_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue74);
                        }
                        if (!(recoveredValue72 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue75 = com.spire.presentation.packages.spriil.spr_u00AE_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue75);
                        }
                        com.spire.presentation.packages.spriil recoveredValue76 = com.spire.presentation.packages.spriil.spr_u2019_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue76);
                     } else {
                        int recoveredValue77 = 1;
                        if (!(recoveredValue49 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue78 = com.spire.presentation.packages.spriil.spr_u2026_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue78);
                        }
                        if (!(recoveredValue66 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue79 = com.spire.presentation.packages.spriil.spr_u201D_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue79);
                        }
                        if (!(recoveredValue77 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue80 = com.spire.presentation.packages.spriil.spr_u00AE_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue80);
                        }
                        com.spire.presentation.packages.spriil recoveredValue81 = com.spire.presentation.packages.spriil.spr_u2019_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue81);
                     }
                  }
               } else {
                  int recoveredValue82 = 1;
                  if ((arg0 ? 1 : 0) != 0) {
                     int recoveredValue83 = 0;
                     if (!(recoveredValue49 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue84 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue84);
                     }
                     if (!(recoveredValue82 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue85 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue85);
                     }
                     if (!(recoveredValue83 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue86 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue86);
                     }
                     com.spire.presentation.packages.spriil recoveredValue87 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue87);
                  } else {
                     if ((arg1 ? 1 : 0) != 0) {
                        int recoveredValue88 = 0;
                        if (!(recoveredValue49 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue89 = com.spire.presentation.packages.spriil.spr_u2026_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue89);
                        }
                        if (!(recoveredValue82 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue90 = com.spire.presentation.packages.spriil.spr_u201D_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue90);
                        }
                        if (!(recoveredValue88 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue91 = com.spire.presentation.packages.spriil.spr_u00AE_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue91);
                        }
                        com.spire.presentation.packages.spriil recoveredValue92 = com.spire.presentation.packages.spriil.spr_u2019_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue92);
                     } else {
                        int recoveredValue93 = 1;
                        if (!(recoveredValue49 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue94 = com.spire.presentation.packages.spriil.spr_u2026_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue94);
                        }
                        if (!(recoveredValue82 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue95 = com.spire.presentation.packages.spriil.spr_u201D_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue95);
                        }
                        if (!(recoveredValue93 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue96 = com.spire.presentation.packages.spriil.spr_u00AE_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue96);
                        }
                        com.spire.presentation.packages.spriil recoveredValue97 = com.spire.presentation.packages.spriil.spr_u2019_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue97);
                     }
                  }
               }
            }
         } else {
            int recoveredValue98 = 1;
            if ((arg0 ? 1 : 0) != 0) {
               int recoveredValue99 = 0;
               if ((arg0 ? 1 : 0) != 0) {
                  int recoveredValue100 = 0;
                  if (!(recoveredValue98 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue101 = com.spire.presentation.packages.spriil.spr_u2026_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue101);
                  }
                  if (!(recoveredValue99 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue102 = com.spire.presentation.packages.spriil.spr_u201D_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue102);
                  }
                  if (!(recoveredValue100 == 0)) {
                     com.spire.presentation.packages.spriil recoveredValue103 = com.spire.presentation.packages.spriil.spr_u00AE_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue103);
                  }
                  com.spire.presentation.packages.spriil recoveredValue104 = com.spire.presentation.packages.spriil.spr_u2019_;
                  return (com.spire.presentation.packages.spriil)(recoveredValue104);
               } else {
                  if ((arg1 ? 1 : 0) != 0) {
                     int recoveredValue105 = 0;
                     if (!(recoveredValue98 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue106 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue106);
                     }
                     if (!(recoveredValue99 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue107 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue107);
                     }
                     if (!(recoveredValue105 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue108 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue108);
                     }
                     com.spire.presentation.packages.spriil recoveredValue109 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue109);
                  } else {
                     int recoveredValue110 = 1;
                     if (!(recoveredValue98 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue111 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue111);
                     }
                     if (!(recoveredValue99 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue112 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue112);
                     }
                     if (!(recoveredValue110 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue113 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue113);
                     }
                     com.spire.presentation.packages.spriil recoveredValue114 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue114);
                  }
               }
            } else {
               if ((arg1 ? 1 : 0) == 0) {
                  int recoveredValue115 = 0;
                  if ((arg0 ? 1 : 0) != 0) {
                     int recoveredValue116 = 0;
                     if (!(recoveredValue98 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue117 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue117);
                     }
                     if (!(recoveredValue115 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue118 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue118);
                     }
                     if (!(recoveredValue116 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue119 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue119);
                     }
                     com.spire.presentation.packages.spriil recoveredValue120 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue120);
                  } else {
                     if ((arg1 ? 1 : 0) != 0) {
                        int recoveredValue121 = 0;
                        if (!(recoveredValue98 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue122 = com.spire.presentation.packages.spriil.spr_u2026_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue122);
                        }
                        if (!(recoveredValue115 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue123 = com.spire.presentation.packages.spriil.spr_u201D_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue123);
                        }
                        if (!(recoveredValue121 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue124 = com.spire.presentation.packages.spriil.spr_u00AE_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue124);
                        }
                        com.spire.presentation.packages.spriil recoveredValue125 = com.spire.presentation.packages.spriil.spr_u2019_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue125);
                     } else {
                        int recoveredValue126 = 1;
                        if (!(recoveredValue98 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue127 = com.spire.presentation.packages.spriil.spr_u2026_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue127);
                        }
                        if (!(recoveredValue115 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue128 = com.spire.presentation.packages.spriil.spr_u201D_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue128);
                        }
                        if (!(recoveredValue126 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue129 = com.spire.presentation.packages.spriil.spr_u00AE_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue129);
                        }
                        com.spire.presentation.packages.spriil recoveredValue130 = com.spire.presentation.packages.spriil.spr_u2019_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue130);
                     }
                  }
               } else {
                  int recoveredValue131 = 1;
                  if ((arg0 ? 1 : 0) != 0) {
                     int recoveredValue132 = 0;
                     if (!(recoveredValue98 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue133 = com.spire.presentation.packages.spriil.spr_u2026_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue133);
                     }
                     if (!(recoveredValue131 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue134 = com.spire.presentation.packages.spriil.spr_u201D_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue134);
                     }
                     if (!(recoveredValue132 == 0)) {
                        com.spire.presentation.packages.spriil recoveredValue135 = com.spire.presentation.packages.spriil.spr_u00AE_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue135);
                     }
                     com.spire.presentation.packages.spriil recoveredValue136 = com.spire.presentation.packages.spriil.spr_u2019_;
                     return (com.spire.presentation.packages.spriil)(recoveredValue136);
                  } else {
                     if ((arg1 ? 1 : 0) != 0) {
                        int recoveredValue137 = 0;
                        if (!(recoveredValue98 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue138 = com.spire.presentation.packages.spriil.spr_u2026_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue138);
                        }
                        if (!(recoveredValue131 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue139 = com.spire.presentation.packages.spriil.spr_u201D_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue139);
                        }
                        if (!(recoveredValue137 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue140 = com.spire.presentation.packages.spriil.spr_u00AE_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue140);
                        }
                        com.spire.presentation.packages.spriil recoveredValue141 = com.spire.presentation.packages.spriil.spr_u2019_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue141);
                     } else {
                        int recoveredValue142 = 1;
                        if (!(recoveredValue98 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue143 = com.spire.presentation.packages.spriil.spr_u2026_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue143);
                        }
                        if (!(recoveredValue131 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue144 = com.spire.presentation.packages.spriil.spr_u201D_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue144);
                        }
                        if (!(recoveredValue142 == 0)) {
                           com.spire.presentation.packages.spriil recoveredValue145 = com.spire.presentation.packages.spriil.spr_u00AE_;
                           return (com.spire.presentation.packages.spriil)(recoveredValue145);
                        }
                        com.spire.presentation.packages.spriil recoveredValue146 = com.spire.presentation.packages.spriil.spr_u2019_;
                        return (com.spire.presentation.packages.spriil)(recoveredValue146);
                     }
                  }
               }
            }
         }
      }
   }
}
