package com.spire.presentation.packages;

public class sprcafa extends sprjefa {
   private byte spr_u00A9_;
   private static final int spr_u2019_ = 1000;
   private boolean spr_u00B6_;
   private int spr_u201C_;
   private final long[][] spr_u2018_;
   private int[] spr_u2020_;
   private int[] spr_u2026_;
   private int spr_u203C_;
   private int spr_u2031_;

   @Override
   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      int[] aint1 = new int[this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2153__u00B6__uFEFF__u2014_/* $VF was: spr⅓¶﻿— */()];
      boolean flag2 = true;
      this.spr_u2020_ = aint1;
      boolean flag = (this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */().spr_u00B6_ & 255) == 0;
      sprbgfa sprbgfa = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */();

      int i;
      for (int l = i = 0; l < sprbgfa.spr_u201C_.length; l = i) {
         int j = sprbgfa.spr_u201C_[i];
         sprgffa sprgffa = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[j];
         byte b0 = flag ? sprgffa.spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */() : sprgffa.spr_u251B__u2026__uFEFF__u2014_/* $VF was: spr┛…﻿— */();
         if (!flag) {
            this.spr_u00A9_ = b0;
            if (this.spr_u2026_ == null) {
               int[] aint = new int[1000];
               boolean flag1 = true;
               this.spr_u2026_ = aint;
            }
         }

         if (this.spr_u2018_[b0 & 0xFF] == null) {
            int k = b0 & 255;
            long[] along1 = new long[257];
            flag2 = true;
            this.spr_u2018_[k] = along1;
         }

         long[] along = this.spr_u2018_[b0 & 0xFF];
         i++;
         sprsmfa.spr_u2589__u201D__uFEFF__u2014_/* $VF was: spr▉”﻿— */(along, 0, 257);
      }

      if (sprbgfa.spr_u215C__u00A7__uFEFF__u2014_/* $VF was: spr⅜§﻿— */() == 0) {
         this.spr_u203C_ = flag ? 0 : 1;
      } else {
         this.spr_u203C_ = flag ? 2 : 3;
      }
   }

   @Override
   public com.spire.presentation.packages.spridfa[] spr_u2522__u00B6__uFEFF__u2014_() {
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      this.spr_u2514__u00B6__uFEFF__u2014_();
      int recoveredValue3 = com.spire.presentation.packages.sprnafa.spr_u2022_;
      boolean[] recoveredValue4 = new boolean[recoveredValue3];
      boolean[] recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprpjfa recoveredValue6 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
      com.spire.presentation.packages.sprbgfa recoveredValue7 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue6)).spr_u257F__u2026__uFEFF__u2014_();
      com.spire.presentation.packages.sprbgfa recoveredValue8 = recoveredValue7;
      byte recoveredValue9 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue7)).spr_u00B6_;
      int recoveredValue10 = (recoveredValue9 & 255);
      if (recoveredValue10 != 0) {
         int recoveredValue11 = 0;
         int recoveredValue12 = 0;
         int recoveredValue13 = (int)(recoveredValue12);
         int recoveredValue14 = (int)(0);
         looprecoveredValue15: while (true) {
            int[] recoveredValue16 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue8)).spr_u201C_;
            int recoveredValue17 = recoveredValue16.length;
            if (recoveredValue14 >= recoveredValue17) {
               ((com.spire.presentation.packages.sprcafa)(this)).spr_u00B6_ = ((0 & 1) != 0);
               com.spire.presentation.packages.spridfa[] recoveredValue18 = new com.spire.presentation.packages.spridfa[0];
               java.lang.Object[] recoveredValue19 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue18));
               com.spire.presentation.packages.spridfa[] recoveredValue20 = (com.spire.presentation.packages.spridfa[])((java.lang.Object)(recoveredValue19));
               return (com.spire.presentation.packages.spridfa[])(recoveredValue20);
            } else {
               com.spire.presentation.packages.sprpjfa recoveredValue21 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
               com.spire.presentation.packages.sprsafa recoveredValue22 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue21)).spr_u2546__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprgffa[] recoveredValue23 = ((com.spire.presentation.packages.sprsafa)(recoveredValue22)).spr_u2026__u2026__uFEFF__u2014_();
               int[] recoveredValue24 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue8)).spr_u201C_;
               int recoveredValue25 = recoveredValue24[recoveredValue13];
               com.spire.presentation.packages.sprgffa recoveredValue26 = recoveredValue23[recoveredValue25];
               com.spire.presentation.packages.sprgffa recoveredValue27 = recoveredValue26;
               java.lang.Object recoveredValue28 = null;
               byte recoveredValue29 = ((com.spire.presentation.packages.sprgffa)(recoveredValue27)).spr_u251B__u2026__uFEFF__u2014_();
               byte recoveredValue30 = recoveredValue29;
               int recoveredValue31 = (recoveredValue29 & 255);
               boolean recoveredValue32 = recoveredValue5[recoveredValue31];
               if ((recoveredValue32 ? 1 : 0) == 0) {
                  if (recoveredValue11 == 0) {
                     long[][] recoveredValue33 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2018_;
                     long[] recoveredValue34 = recoveredValue33[recoveredValue30];
                     com.spire.presentation.packages.spridfa recoveredValue35 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u251A__u00A7__uFEFF__u2014_((long[])(recoveredValue34));
                     com.spire.presentation.packages.spridfa recoveredValue36 = recoveredValue35;
                     ((com.spire.presentation.packages.spridfa)(recoveredValue36)).spr_u2513__u2026__uFEFF__u2014_((byte)((byte)(1)));
                     ((com.spire.presentation.packages.spridfa)(recoveredValue36)).spr_u2243__u2026__uFEFF__u2014_((byte)(recoveredValue30));
                     ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue36));
                     int recoveredValue37 = (recoveredValue30 & 255);
                     recoveredValue5[recoveredValue37] = ((1 & 1) != 0);
                     int recoveredValue38 = recoveredValue13 + (1);
                     int recoveredValue39 = (int)(recoveredValue38);
                     int recoveredValue40 = (int)(recoveredValue38);
                     recoveredValue13 = recoveredValue39;
                     recoveredValue14 = recoveredValue40;
                     continue looprecoveredValue15;
                  } else {
                     int recoveredValue41 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue8)).spr_u215C__u00A7__uFEFF__u2014_();
                     if (recoveredValue41 == 0) {
                        byte recoveredValue42 = ((com.spire.presentation.packages.sprgffa)(recoveredValue27)).spr_u224C__u2026__uFEFF__u2014_();
                        byte recoveredValue43 = recoveredValue42;
                        int recoveredValue44 = (recoveredValue43 & 255);
                        boolean recoveredValue45 = recoveredValue5[recoveredValue44];
                        if ((recoveredValue45 ? 1 : 0) == 0) {
                           long[][] recoveredValue46 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2018_;
                           int recoveredValue47 = (recoveredValue43 & 255);
                           long[] recoveredValue48 = recoveredValue46[recoveredValue47];
                           com.spire.presentation.packages.spridfa recoveredValue49 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u251A__u00A7__uFEFF__u2014_((long[])(recoveredValue48));
                           com.spire.presentation.packages.spridfa recoveredValue50 = recoveredValue49;
                           ((com.spire.presentation.packages.spridfa)(recoveredValue50)).spr_u2513__u2026__uFEFF__u2014_((byte)((byte)(0)));
                           ((com.spire.presentation.packages.spridfa)(recoveredValue50)).spr_u2243__u2026__uFEFF__u2014_((byte)(recoveredValue43));
                           ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue50));
                           int recoveredValue51 = (recoveredValue43 & 255);
                           recoveredValue5[recoveredValue51] = ((1 & 1) != 0);
                           int recoveredValue52 = recoveredValue13 + (1);
                           int recoveredValue53 = (int)(recoveredValue52);
                           int recoveredValue54 = (int)(recoveredValue52);
                           recoveredValue13 = recoveredValue53;
                           recoveredValue14 = recoveredValue54;
                           continue looprecoveredValue15;
                        } else {
                           int recoveredValue55 = recoveredValue13 + (1);
                           int recoveredValue56 = (int)(recoveredValue55);
                           int recoveredValue57 = (int)(recoveredValue55);
                           recoveredValue13 = recoveredValue56;
                           recoveredValue14 = recoveredValue57;
                           continue looprecoveredValue15;
                        }
                     } else {
                        int recoveredValue58 = recoveredValue13 + (1);
                        int recoveredValue59 = (int)(recoveredValue58);
                        int recoveredValue60 = (int)(recoveredValue58);
                        recoveredValue13 = recoveredValue59;
                        recoveredValue14 = recoveredValue60;
                        continue looprecoveredValue15;
                     }
                  }
               } else {
                  int recoveredValue61 = recoveredValue13 + (1);
                  int recoveredValue62 = (int)(recoveredValue61);
                  int recoveredValue63 = (int)(recoveredValue61);
                  recoveredValue13 = recoveredValue62;
                  recoveredValue14 = recoveredValue63;
                  continue looprecoveredValue15;
               }
            }
         }
      } else {
         int recoveredValue64 = 1;
         int recoveredValue65 = 0;
         int recoveredValue66 = (int)(recoveredValue65);
         int recoveredValue67 = (int)(0);
         looprecoveredValue68: while (true) {
            int[] recoveredValue69 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue8)).spr_u201C_;
            int recoveredValue70 = recoveredValue69.length;
            if (recoveredValue67 >= recoveredValue70) {
               ((com.spire.presentation.packages.sprcafa)(this)).spr_u00B6_ = ((0 & 1) != 0);
               com.spire.presentation.packages.spridfa[] recoveredValue71 = new com.spire.presentation.packages.spridfa[0];
               java.lang.Object[] recoveredValue72 = ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).toArray((java.lang.Object[])(recoveredValue71));
               com.spire.presentation.packages.spridfa[] recoveredValue73 = (com.spire.presentation.packages.spridfa[])((java.lang.Object)(recoveredValue72));
               return (com.spire.presentation.packages.spridfa[])(recoveredValue73);
            } else {
               com.spire.presentation.packages.sprpjfa recoveredValue74 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
               com.spire.presentation.packages.sprsafa recoveredValue75 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue74)).spr_u2546__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprgffa[] recoveredValue76 = ((com.spire.presentation.packages.sprsafa)(recoveredValue75)).spr_u2026__u2026__uFEFF__u2014_();
               int[] recoveredValue77 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue8)).spr_u201C_;
               int recoveredValue78 = recoveredValue77[recoveredValue66];
               com.spire.presentation.packages.sprgffa recoveredValue79 = recoveredValue76[recoveredValue78];
               com.spire.presentation.packages.sprgffa recoveredValue80 = recoveredValue79;
               java.lang.Object recoveredValue81 = null;
               byte recoveredValue82 = ((com.spire.presentation.packages.sprgffa)(recoveredValue80)).spr_u251B__u2026__uFEFF__u2014_();
               byte recoveredValue83 = recoveredValue82;
               int recoveredValue84 = (recoveredValue82 & 255);
               boolean recoveredValue85 = recoveredValue5[recoveredValue84];
               if ((recoveredValue85 ? 1 : 0) == 0) {
                  if (recoveredValue64 == 0) {
                     long[][] recoveredValue86 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2018_;
                     long[] recoveredValue87 = recoveredValue86[recoveredValue83];
                     com.spire.presentation.packages.spridfa recoveredValue88 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u251A__u00A7__uFEFF__u2014_((long[])(recoveredValue87));
                     com.spire.presentation.packages.spridfa recoveredValue89 = recoveredValue88;
                     ((com.spire.presentation.packages.spridfa)(recoveredValue89)).spr_u2513__u2026__uFEFF__u2014_((byte)((byte)(1)));
                     ((com.spire.presentation.packages.spridfa)(recoveredValue89)).spr_u2243__u2026__uFEFF__u2014_((byte)(recoveredValue83));
                     ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue89));
                     int recoveredValue90 = (recoveredValue83 & 255);
                     recoveredValue5[recoveredValue90] = ((1 & 1) != 0);
                     int recoveredValue91 = recoveredValue66 + (1);
                     int recoveredValue92 = (int)(recoveredValue91);
                     int recoveredValue93 = (int)(recoveredValue91);
                     recoveredValue66 = recoveredValue92;
                     recoveredValue67 = recoveredValue93;
                     continue looprecoveredValue68;
                  } else {
                     int recoveredValue94 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue8)).spr_u215C__u00A7__uFEFF__u2014_();
                     if (recoveredValue94 == 0) {
                        byte recoveredValue95 = ((com.spire.presentation.packages.sprgffa)(recoveredValue80)).spr_u224C__u2026__uFEFF__u2014_();
                        byte recoveredValue96 = recoveredValue95;
                        int recoveredValue97 = (recoveredValue96 & 255);
                        boolean recoveredValue98 = recoveredValue5[recoveredValue97];
                        if ((recoveredValue98 ? 1 : 0) == 0) {
                           long[][] recoveredValue99 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2018_;
                           int recoveredValue100 = (recoveredValue96 & 255);
                           long[] recoveredValue101 = recoveredValue99[recoveredValue100];
                           com.spire.presentation.packages.spridfa recoveredValue102 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u251A__u00A7__uFEFF__u2014_((long[])(recoveredValue101));
                           com.spire.presentation.packages.spridfa recoveredValue103 = recoveredValue102;
                           ((com.spire.presentation.packages.spridfa)(recoveredValue103)).spr_u2513__u2026__uFEFF__u2014_((byte)((byte)(0)));
                           ((com.spire.presentation.packages.spridfa)(recoveredValue103)).spr_u2243__u2026__uFEFF__u2014_((byte)(recoveredValue96));
                           ((com.spire.presentation.packages.sprvrx)(recoveredValue2)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue103));
                           int recoveredValue104 = (recoveredValue96 & 255);
                           recoveredValue5[recoveredValue104] = ((1 & 1) != 0);
                           int recoveredValue105 = recoveredValue66 + (1);
                           int recoveredValue106 = (int)(recoveredValue105);
                           int recoveredValue107 = (int)(recoveredValue105);
                           recoveredValue66 = recoveredValue106;
                           recoveredValue67 = recoveredValue107;
                           continue looprecoveredValue68;
                        } else {
                           int recoveredValue108 = recoveredValue66 + (1);
                           int recoveredValue109 = (int)(recoveredValue108);
                           int recoveredValue110 = (int)(recoveredValue108);
                           recoveredValue66 = recoveredValue109;
                           recoveredValue67 = recoveredValue110;
                           continue looprecoveredValue68;
                        }
                     } else {
                        int recoveredValue111 = recoveredValue66 + (1);
                        int recoveredValue112 = (int)(recoveredValue111);
                        int recoveredValue113 = (int)(recoveredValue111);
                        recoveredValue66 = recoveredValue112;
                        recoveredValue67 = recoveredValue113;
                        continue looprecoveredValue68;
                     }
                  }
               } else {
                  int recoveredValue114 = recoveredValue66 + (1);
                  int recoveredValue115 = (int)(recoveredValue114);
                  int recoveredValue116 = (int)(recoveredValue114);
                  recoveredValue66 = recoveredValue115;
                  recoveredValue67 = recoveredValue116;
                  continue looprecoveredValue68;
               }
            }
         }
      }
   }

   @Override
   public void spr_u2527__u00A7__uFEFF__u2014_/* $VF was: spr┧§﻿— */(sprucfa[] asprucfa) {
      this.spr_u00B6_ = true;
      this.spr_u2509__u00A7__uFEFF__u2014_/* $VF was: spr┉§﻿— */(asprucfa);
   }

   public void spr_u2153__u00A7__uFEFF__u2014_/* $VF was: spr⅓§﻿— */(sprucfa[] asprucfa) {
      int i;
      for (int k1 = i = 0; k1 < this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2153__u00B6__uFEFF__u2014_/* $VF was: spr⅓¶﻿— */(); k1 = ++i) {
         int j;
         int k = (
               j = asprucfa[i].spr_u2534__u00AE_/* $VF was: spr┴® */()[0]
                  >> this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */().spr_u252C__u00B6__uFEFF__u2014_/* $VF was: spr┬¶﻿— */()
            )
            - this.spr_u2020_[this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */().spr_uFE34__u00B6__uFEFF__u2014_/* $VF was: spr︴¶﻿— */()[i]];
         this.spr_u2020_[this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */().spr_uFE34__u00B6__uFEFF__u2014_/* $VF was: spr︴¶﻿— */()[i]] = j;
         j = k;
         if (k < 0) {
            j--;
            k = -k;
         }

         int l = 0;

         for (int j1 = k; j1 != 0; k = j1) {
            j1 = k >> 1;
            l++;
         }

         if (l > spr_u201D_ + 1) {
            throw new sprcqq(sprjre.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t~/?/|??(p.y"));
         }

         int i1 = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */().spr_uFE34__u00B6__uFEFF__u2014_/* $VF was: spr︴¶﻿— */()[i];
         this.spr_u222F__u00B6__uFEFF__u2014_/* $VF was: spr∯¶﻿— */(
            true, this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[i1].spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */(), l
         );
         if (l != 0) {
            this.spr_u2507__u00B6__uFEFF__u2014_/* $VF was: spr┇¶﻿— */(j, l);
         }
      }
   }

   @Override
   public void spr_u2536__u00B6__uFEFF__u2014_/* $VF was: spr┶¶﻿— */() {
      this.spr_u00B6_ = true;
      boolean flag = (this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */().spr_u00B6_ & 255) == 0;
      sprbgfa sprbgfa = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */();

      int i;
      for (int k = i = 0; k < sprbgfa.spr_u201C_.length; k = i) {
         int j = sprbgfa.spr_u201C_[i];
         sprgffa sprgffa = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()[j];
         byte b0 = flag ? sprgffa.spr_u224C__u2026__uFEFF__u2014_/* $VF was: spr≌…﻿— */() : sprgffa.spr_u251B__u2026__uFEFF__u2014_/* $VF was: spr┛…﻿— */();
         this.spr_u00A9_ = b0;
         if (this.spr_u2018_[b0 & 0xFF] == null) {
            int l = b0 & 255;
            long[] along1 = new long[257];
            boolean flag2 = true;
            this.spr_u2018_[l] = along1;
         }

         long[] along = this.spr_u2018_[b0 & 0xFF];
         int i1 = b0 & 255;
         i++;
         sprsmfa.spr_u2589__u201D__uFEFF__u2014_/* $VF was: spr▉”﻿— */(along, 0, this.spr_u2018_[i1].length);
      }

      if (sprbgfa.spr_u215C__u00A7__uFEFF__u2014_/* $VF was: spr⅜§﻿— */() == 0) {
         this.spr_u203C_ = flag ? 0 : 1;
      } else {
         this.spr_u203C_ = flag ? 2 : 3;
         if (!flag) {
            int[] aint = new int[1000];
            boolean flag1 = true;
            this.spr_u2026_ = aint;
         }
      }
   }

   public sprcafa(sprpjfa sprpjfa) {
      super(sprpjfa);
      long[][] along = new long[4][];
      boolean flag = true;
      this.spr_u2018_ = along;
      int[] aint = new int[sprnafa.spr_u2019_ + 1];
      flag = true;
      this.spr_u2020_ = aint;
   }

   public void spr_u2523__u00A7__uFEFF__u2014_(com.spire.presentation.packages.sprucfa[] arg0) {
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprpjfa recoveredValue1 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
      com.spire.presentation.packages.sprbgfa recoveredValue2 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue1)).spr_u257F__u2026__uFEFF__u2014_();
      byte recoveredValue3 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue2)).spr_u00B6_;
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (int)(recoveredValue0);
      int recoveredValue7 = (int)(recoveredValue5);
      int recoveredValue8 = (int)(recoveredValue4);
      looprecoveredValue9: while (true) {
         com.spire.presentation.packages.sprpjfa recoveredValue10 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
         com.spire.presentation.packages.sprbgfa recoveredValue11 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue10)).spr_u257F__u2026__uFEFF__u2014_();
         byte recoveredValue12 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue11)).spr_u203C_;
         int recoveredValue13 = (recoveredValue12 & 255);
         if (recoveredValue8 > recoveredValue13) {
            if (recoveredValue6 <= 0) {
               return;
            } else {
               int recoveredValue14 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2031_;
               int recoveredValue15 = (recoveredValue14 + 1);
               ((com.spire.presentation.packages.sprcafa)(this)).spr_u2031_ = recoveredValue15;
               int recoveredValue16 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2031_;
               if (recoveredValue16 != 32767) {
                  return;
               } else {
                  this.spr_u2514__u00B6__uFEFF__u2014_();
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprucfa recoveredValue17 = arg0[0];
            short[] recoveredValue18 = ((com.spire.presentation.packages.sprucfa)(recoveredValue17)).spr_u2534__u00AE_();
            int[] recoveredValue19 = com.spire.presentation.packages.spriffa.spr_u201D_;
            int recoveredValue20 = recoveredValue19[recoveredValue7];
            short recoveredValue21 = recoveredValue18[recoveredValue20];
            short recoveredValue22 = recoveredValue21;
            if (recoveredValue21 != 0) {
               if (recoveredValue22 >= 0) {
                  com.spire.presentation.packages.sprpjfa recoveredValue23 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                  com.spire.presentation.packages.sprbgfa recoveredValue24 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue23)).spr_u257F__u2026__uFEFF__u2014_();
                  int recoveredValue25 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue24)).spr_u252C__u00B6__uFEFF__u2014_();
                  int recoveredValue26 = (recoveredValue22 >> recoveredValue25);
                  int recoveredValue27 = recoveredValue26;
                  int recoveredValue28 = recoveredValue26;
                  if (recoveredValue27 != 0) {
                     int recoveredValue29 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2031_;
                     if (recoveredValue29 <= 0) {
                        int recoveredValue30 = (int)(recoveredValue6);
                        int recoveredValue31 = (int)(recoveredValue6);
                        looprecoveredValue32: while (true) {
                           if (recoveredValue31 <= 15) {
                              int recoveredValue33 = 1;
                              int recoveredValue34 = (int)(recoveredValue27);
                              int recoveredValue35 = (int)(recoveredValue33);
                              int recoveredValue36 = (int)(recoveredValue27);
                              looprecoveredValue37: while (true) {
                                 int recoveredValue38 = (recoveredValue36 >> 1);
                                 int recoveredValue39 = recoveredValue38;
                                 if (recoveredValue38 == 0) {
                                    int recoveredValue40 = com.spire.presentation.packages.sprjefa.spr_u201D_;
                                    if (!(recoveredValue35 <= recoveredValue40)) {
                                       com.spire.presentation.packages.sprcqq recoveredValue44 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprigf.spr_u2156__u201C_((java.lang.String)(("]\\{\u001d{^k\u001d|Rz["))))));
                                       throw recoveredValue44;
                                    }
                                    byte recoveredValue45 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u00A9_;
                                    int recoveredValue46 = (recoveredValue30 << 4);
                                    int recoveredValue47 = (recoveredValue46 + recoveredValue35);
                                    this.spr_u222F__u00B6__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (byte)(recoveredValue45), (int)(recoveredValue47));
                                    this.spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue28), (int)(recoveredValue35));
                                    int recoveredValue48 = 0;
                                    int recoveredValue49 = recoveredValue7 + (1);
                                    int recoveredValue50 = (int)(recoveredValue48);
                                    int recoveredValue51 = (int)(recoveredValue49);
                                    int recoveredValue52 = (int)(recoveredValue49);
                                    recoveredValue6 = recoveredValue50;
                                    recoveredValue7 = recoveredValue51;
                                    recoveredValue8 = recoveredValue52;
                                    continue looprecoveredValue9;
                                 } else {
                                    int recoveredValue53 = recoveredValue35 + (1);
                                    int recoveredValue54 = (int)(recoveredValue39);
                                    int recoveredValue55 = (int)(recoveredValue53);
                                    int recoveredValue56 = (int)(recoveredValue39);
                                    recoveredValue34 = recoveredValue54;
                                    recoveredValue35 = recoveredValue55;
                                    recoveredValue36 = recoveredValue56;
                                    continue looprecoveredValue37;
                                 }
                              }
                           } else {
                              int recoveredValue57 = recoveredValue30 + (-16);
                              byte recoveredValue58 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u00A9_;
                              this.spr_u222F__u00B6__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (byte)(recoveredValue58), (int)(240));
                              int recoveredValue59 = (int)(recoveredValue57);
                              int recoveredValue60 = (int)(recoveredValue57);
                              recoveredValue30 = recoveredValue59;
                              recoveredValue31 = recoveredValue60;
                              continue looprecoveredValue32;
                           }
                        }
                     } else {
                        this.spr_u2514__u00B6__uFEFF__u2014_();
                        int recoveredValue61 = (int)(recoveredValue6);
                        int recoveredValue62 = (int)(recoveredValue6);
                        looprecoveredValue63: while (true) {
                           if (recoveredValue62 <= 15) {
                              int recoveredValue64 = 1;
                              int recoveredValue65 = (int)(recoveredValue27);
                              int recoveredValue66 = (int)(recoveredValue64);
                              int recoveredValue67 = (int)(recoveredValue27);
                              looprecoveredValue68: while (true) {
                                 int recoveredValue69 = (recoveredValue67 >> 1);
                                 int recoveredValue70 = recoveredValue69;
                                 if (recoveredValue69 == 0) {
                                    int recoveredValue71 = com.spire.presentation.packages.sprjefa.spr_u201D_;
                                    if (!(recoveredValue66 <= recoveredValue71)) {
                                       com.spire.presentation.packages.sprcqq recoveredValue75 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprigf.spr_u2156__u201C_((java.lang.String)(("]\\{\u001d{^k\u001d|Rz["))))));
                                       throw recoveredValue75;
                                    }
                                    byte recoveredValue76 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u00A9_;
                                    int recoveredValue77 = (recoveredValue61 << 4);
                                    int recoveredValue78 = (recoveredValue77 + recoveredValue66);
                                    this.spr_u222F__u00B6__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (byte)(recoveredValue76), (int)(recoveredValue78));
                                    this.spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue28), (int)(recoveredValue66));
                                    int recoveredValue79 = 0;
                                    int recoveredValue80 = recoveredValue7 + (1);
                                    int recoveredValue81 = (int)(recoveredValue79);
                                    int recoveredValue82 = (int)(recoveredValue80);
                                    int recoveredValue83 = (int)(recoveredValue80);
                                    recoveredValue6 = recoveredValue81;
                                    recoveredValue7 = recoveredValue82;
                                    recoveredValue8 = recoveredValue83;
                                    continue looprecoveredValue9;
                                 } else {
                                    int recoveredValue84 = recoveredValue66 + (1);
                                    int recoveredValue85 = (int)(recoveredValue70);
                                    int recoveredValue86 = (int)(recoveredValue84);
                                    int recoveredValue87 = (int)(recoveredValue70);
                                    recoveredValue65 = recoveredValue85;
                                    recoveredValue66 = recoveredValue86;
                                    recoveredValue67 = recoveredValue87;
                                    continue looprecoveredValue68;
                                 }
                              }
                           } else {
                              int recoveredValue88 = recoveredValue61 + (-16);
                              byte recoveredValue89 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u00A9_;
                              this.spr_u222F__u00B6__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (byte)(recoveredValue89), (int)(240));
                              int recoveredValue90 = (int)(recoveredValue88);
                              int recoveredValue91 = (int)(recoveredValue88);
                              recoveredValue61 = recoveredValue90;
                              recoveredValue62 = recoveredValue91;
                              continue looprecoveredValue63;
                           }
                        }
                     }
                  } else {
                     int recoveredValue92 = recoveredValue6 + (1);
                     int recoveredValue93 = recoveredValue7 + (1);
                     int recoveredValue94 = (int)(recoveredValue92);
                     int recoveredValue95 = (int)(recoveredValue93);
                     int recoveredValue96 = (int)(recoveredValue93);
                     recoveredValue6 = recoveredValue94;
                     recoveredValue7 = recoveredValue95;
                     recoveredValue8 = recoveredValue96;
                     continue looprecoveredValue9;
                  }
               } else {
                  int recoveredValue97 = -(recoveredValue22);
                  int recoveredValue98 = recoveredValue97;
                  com.spire.presentation.packages.sprpjfa recoveredValue99 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
                  com.spire.presentation.packages.sprbgfa recoveredValue100 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue99)).spr_u257F__u2026__uFEFF__u2014_();
                  int recoveredValue101 = ((com.spire.presentation.packages.sprbgfa)(recoveredValue100)).spr_u252C__u00B6__uFEFF__u2014_();
                  int recoveredValue102 = (recoveredValue97 >> recoveredValue101);
                  int recoveredValue103 = recoveredValue102;
                  int recoveredValue104 = (recoveredValue102 ^ -1);
                  int recoveredValue105 = recoveredValue104;
                  if (recoveredValue103 != 0) {
                     int recoveredValue106 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2031_;
                     if (recoveredValue106 <= 0) {
                        int recoveredValue107 = (int)(recoveredValue6);
                        int recoveredValue108 = (int)(recoveredValue6);
                        looprecoveredValue109: while (true) {
                           if (recoveredValue108 <= 15) {
                              int recoveredValue110 = 1;
                              int recoveredValue111 = (int)(recoveredValue103);
                              int recoveredValue112 = (int)(recoveredValue110);
                              int recoveredValue113 = (int)(recoveredValue103);
                              looprecoveredValue114: while (true) {
                                 int recoveredValue115 = (recoveredValue113 >> 1);
                                 int recoveredValue116 = recoveredValue115;
                                 if (recoveredValue115 == 0) {
                                    int recoveredValue117 = com.spire.presentation.packages.sprjefa.spr_u201D_;
                                    if (!(recoveredValue112 <= recoveredValue117)) {
                                       com.spire.presentation.packages.sprcqq recoveredValue121 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprigf.spr_u2156__u201C_((java.lang.String)(("]\\{\u001d{^k\u001d|Rz["))))));
                                       throw recoveredValue121;
                                    }
                                    byte recoveredValue122 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u00A9_;
                                    int recoveredValue123 = (recoveredValue107 << 4);
                                    int recoveredValue124 = (recoveredValue123 + recoveredValue112);
                                    this.spr_u222F__u00B6__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (byte)(recoveredValue122), (int)(recoveredValue124));
                                    this.spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue105), (int)(recoveredValue112));
                                    int recoveredValue125 = 0;
                                    int recoveredValue126 = recoveredValue7 + (1);
                                    int recoveredValue127 = (int)(recoveredValue125);
                                    int recoveredValue128 = (int)(recoveredValue126);
                                    int recoveredValue129 = (int)(recoveredValue126);
                                    recoveredValue6 = recoveredValue127;
                                    recoveredValue7 = recoveredValue128;
                                    recoveredValue8 = recoveredValue129;
                                    continue looprecoveredValue9;
                                 } else {
                                    int recoveredValue130 = recoveredValue112 + (1);
                                    int recoveredValue131 = (int)(recoveredValue116);
                                    int recoveredValue132 = (int)(recoveredValue130);
                                    int recoveredValue133 = (int)(recoveredValue116);
                                    recoveredValue111 = recoveredValue131;
                                    recoveredValue112 = recoveredValue132;
                                    recoveredValue113 = recoveredValue133;
                                    continue looprecoveredValue114;
                                 }
                              }
                           } else {
                              int recoveredValue134 = recoveredValue107 + (-16);
                              byte recoveredValue135 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u00A9_;
                              this.spr_u222F__u00B6__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (byte)(recoveredValue135), (int)(240));
                              int recoveredValue136 = (int)(recoveredValue134);
                              int recoveredValue137 = (int)(recoveredValue134);
                              recoveredValue107 = recoveredValue136;
                              recoveredValue108 = recoveredValue137;
                              continue looprecoveredValue109;
                           }
                        }
                     } else {
                        this.spr_u2514__u00B6__uFEFF__u2014_();
                        int recoveredValue138 = (int)(recoveredValue6);
                        int recoveredValue139 = (int)(recoveredValue6);
                        looprecoveredValue140: while (true) {
                           if (recoveredValue139 <= 15) {
                              int recoveredValue141 = 1;
                              int recoveredValue142 = (int)(recoveredValue103);
                              int recoveredValue143 = (int)(recoveredValue141);
                              int recoveredValue144 = (int)(recoveredValue103);
                              looprecoveredValue145: while (true) {
                                 int recoveredValue146 = (recoveredValue144 >> 1);
                                 int recoveredValue147 = recoveredValue146;
                                 if (recoveredValue146 == 0) {
                                    int recoveredValue148 = com.spire.presentation.packages.sprjefa.spr_u201D_;
                                    if (!(recoveredValue143 <= recoveredValue148)) {
                                       com.spire.presentation.packages.sprcqq recoveredValue152 = new com.spire.presentation.packages.sprcqq((java.lang.String)((com.spire.presentation.packages.sprigf.spr_u2156__u201C_((java.lang.String)(("]\\{\u001d{^k\u001d|Rz["))))));
                                       throw recoveredValue152;
                                    }
                                    byte recoveredValue153 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u00A9_;
                                    int recoveredValue154 = (recoveredValue138 << 4);
                                    int recoveredValue155 = (recoveredValue154 + recoveredValue143);
                                    this.spr_u222F__u00B6__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (byte)(recoveredValue153), (int)(recoveredValue155));
                                    this.spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue105), (int)(recoveredValue143));
                                    int recoveredValue156 = 0;
                                    int recoveredValue157 = recoveredValue7 + (1);
                                    int recoveredValue158 = (int)(recoveredValue156);
                                    int recoveredValue159 = (int)(recoveredValue157);
                                    int recoveredValue160 = (int)(recoveredValue157);
                                    recoveredValue6 = recoveredValue158;
                                    recoveredValue7 = recoveredValue159;
                                    recoveredValue8 = recoveredValue160;
                                    continue looprecoveredValue9;
                                 } else {
                                    int recoveredValue161 = recoveredValue143 + (1);
                                    int recoveredValue162 = (int)(recoveredValue147);
                                    int recoveredValue163 = (int)(recoveredValue161);
                                    int recoveredValue164 = (int)(recoveredValue147);
                                    recoveredValue142 = recoveredValue162;
                                    recoveredValue143 = recoveredValue163;
                                    recoveredValue144 = recoveredValue164;
                                    continue looprecoveredValue145;
                                 }
                              }
                           } else {
                              int recoveredValue165 = recoveredValue138 + (-16);
                              byte recoveredValue166 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u00A9_;
                              this.spr_u222F__u00B6__uFEFF__u2014_((boolean)(((0 & 1) != 0)), (byte)(recoveredValue166), (int)(240));
                              int recoveredValue167 = (int)(recoveredValue165);
                              int recoveredValue168 = (int)(recoveredValue165);
                              recoveredValue138 = recoveredValue167;
                              recoveredValue139 = recoveredValue168;
                              continue looprecoveredValue140;
                           }
                        }
                     }
                  } else {
                     int recoveredValue169 = recoveredValue6 + (1);
                     int recoveredValue170 = recoveredValue7 + (1);
                     int recoveredValue171 = (int)(recoveredValue169);
                     int recoveredValue172 = (int)(recoveredValue170);
                     int recoveredValue173 = (int)(recoveredValue170);
                     recoveredValue6 = recoveredValue171;
                     recoveredValue7 = recoveredValue172;
                     recoveredValue8 = recoveredValue173;
                     continue looprecoveredValue9;
                  }
               }
            } else {
               int recoveredValue174 = recoveredValue6 + (1);
               int recoveredValue175 = recoveredValue7 + (1);
               int recoveredValue176 = (int)(recoveredValue174);
               int recoveredValue177 = (int)(recoveredValue175);
               int recoveredValue178 = (int)(recoveredValue175);
               recoveredValue6 = recoveredValue176;
               recoveredValue7 = recoveredValue177;
               recoveredValue8 = recoveredValue178;
               continue looprecoveredValue9;
            }
         }
      }
   }

   @Override
   public void spr_u2509__u00A7__uFEFF__u2014_/* $VF was: spr┉§﻿— */(sprucfa[] asprucfa) {
      switch (this.spr_u203C_) {
         case 0:

            this.spr_u2153__u00A7__uFEFF__u2014_/* $VF was: spr⅓§﻿— */(asprucfa);
            return;
         case 1:
            this.spr_u2523__u00A7__uFEFF__u2014_/* $VF was: spr┣§﻿— */(asprucfa);
            return;
         case 2:
            this.spr_u253F__u00A7__uFEFF__u2014_/* $VF was: spr┿§﻿— */(asprucfa);
            return;
         case 3:
            this.spr_u2019__u00B6__uFEFF__u2014_/* $VF was: spr’¶﻿— */(asprucfa);
            return;
         default:
            throw new sprawja();
      }
   }

   public void spr_u253F__u00A7__uFEFF__u2014_/* $VF was: spr┿§﻿— */(sprucfa[] asprucfa) {
      int i;
      for (int j = i = 0; j < this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u2153__u00B6__uFEFF__u2014_/* $VF was: spr⅓¶﻿— */(); j = i) {
         short short1 = asprucfa[i].spr_u2534__u00AE_/* $VF was: spr┴® */()[0];
         int k = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */().spr_u252C__u00B6__uFEFF__u2014_/* $VF was: spr┬¶﻿— */();
         i++;
         this.spr_u2507__u00B6__uFEFF__u2014_/* $VF was: spr┇¶﻿— */(short1 >> k, 1);
      }
   }

   public void spr_u2019__u00B6__uFEFF__u2014_/* $VF was: spr’¶﻿— */(sprucfa[] asprucfa) {
      int i = 0;
      int[] aint1 = new int[sprnafa.spr_u2031_];
      char c0 = '\u0001';
      int[] aint = aint1;

      sprbgfa sprbgfa;
      int j;
      for (int l1 = j = (sprbgfa = this.spr_u2533__u00A7__uFEFF__u2014_/* $VF was: spr┳§﻿— */().spr_u257F__u2026__uFEFF__u2014_/* $VF was: spr╿…﻿— */()).spr_u00B6_ & 255; l1 <= (sprbgfa.spr_u203C_ & 255); l1 = ++j) {
         int k;
         if ((k = asprucfa[0].spr_u232C__u00A9_/* $VF was: spr⌬© */(spriffa.spr_u201D_[j])) < 0) {
            k = -k;
         }

         k >>= sprbgfa.spr_u252C__u00B6__uFEFF__u2014_/* $VF was: spr┬¶﻿— */();
         if ((aint[j] = k) == 1) {
            i = j;
         }
      }

      j = 0;
      int k1 = 0;
      int l = this.spr_u201C_;

      int i1;
      for (int i2 = i1 = sprbgfa.spr_u00B6_ & 255; i2 <= (sprbgfa.spr_u203C_ & 255); i2 = ++i1) {
         int j1;
         if ((j1 = aint[i1]) == 0) {
            j++;
         } else {
            for (int j2 = j; j2 > 15 && i1 <= i; j2 = j) {
               this.spr_u2514__u00B6__uFEFF__u2014_/* $VF was: spr└¶﻿— */();
               j -= 16;
               this.spr_u222F__u00B6__uFEFF__u2014_/* $VF was: spr∯¶﻿— */(false, this.spr_u00A9_, 240);
               this.spr_u2535__u00B6__uFEFF__u2014_/* $VF was: spr┵¶﻿— */(l, k1);
               l = 0;
               k1 = 0;
            }

            if (j1 > 1) {
               int k2 = l + k1;
               c0 = (char)(j1 & 1);
               k1++;
               this.spr_u2026_[k2] = c0;
            } else {
               this.spr_u2514__u00B6__uFEFF__u2014_/* $VF was: spr└¶﻿— */();
               this.spr_u222F__u00B6__uFEFF__u2014_/* $VF was: spr∯¶﻿— */(false, this.spr_u00A9_, (j << 4) + 1);
               j1 = asprucfa[0].spr_u2534__u00AE_/* $VF was: spr┴® */()[spriffa.spr_u201D_[i1]] < 0 ? 0 : 1;
               this.spr_u2507__u00B6__uFEFF__u2014_/* $VF was: spr┇¶﻿— */(j1, 1);
               this.spr_u2535__u00B6__uFEFF__u2014_/* $VF was: spr┵¶﻿— */(l, k1);
               l = 0;
               k1 = 0;
               j = 0;
            }
         }
      }

      if (j > 0 || k1 > 0) {
         this.spr_u2031_++;
         this.spr_u201C_ += k1;
         if (this.spr_u2031_ == 32767 || this.spr_u201C_ > 1000 - sprnafa.spr_u2031_ + 1) {
            this.spr_u2514__u00B6__uFEFF__u2014_/* $VF was: spr└¶﻿— */();
         }
      }
   }

   @Override
   public void spr_u25A1__u00A7__uFEFF__u2014_/* $VF was: spr□§﻿— */() {
      this.spr_u2514__u00B6__uFEFF__u2014_/* $VF was: spr└¶﻿— */();
      this.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   private void spr_u2514__u00B6__uFEFF__u2014_() {
      if (this.spr_u2031_ > 0) {
         int var1 = this.spr_u2031_;
         int var2 = 0;

         for(int var10000 = var1; (var1 = var10000 >> 1) != 0; ++var2) {
            var10000 = var1;
         }

         if (var2 > 14) {
            throw new sprcqq(sprjre.spr_u2156__u201C_("W>y-?&v8l\"q,?(p/z"));
         }

         this.spr_u222F__u00B6__uFEFF__u2014_(false, this.spr_u00A9_, var2 << 4);
         if (var2 != 0) {
            this.spr_u2507__u00B6__uFEFF__u2014_(this.spr_u2031_, var2);
         }

         int var10001 = this.spr_u2031_ = 0;
         this.spr_u2535__u00B6__uFEFF__u2014_(0, this.spr_u201C_);
         this.spr_u201C_ = var10001;
      }

   }

   private void spr_u222F__u00B6__uFEFF__u2014_(boolean arg0, byte arg1, int arg2) {
      boolean recoveredValue0 = this.spr_u00B6_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if ((arg0 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprpjfa recoveredValue1 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
            com.spire.presentation.packages.sprtyo recoveredValue2 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue1)).spr_u2122__u00AE__uFEFF__u2014_();
            java.lang.Byte recoveredValue3 = java.lang.Byte.valueOf((byte)(arg1));
            java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.sprtyo)(recoveredValue2)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue3));
            com.spire.presentation.packages.spridfa recoveredValue5 = (com.spire.presentation.packages.spridfa)(recoveredValue4);
            int[] recoveredValue6 = ((com.spire.presentation.packages.spridfa)(recoveredValue5)).spr_u00AE__u2026__uFEFF__u2014_();
            int recoveredValue7 = recoveredValue6[arg2];
            com.spire.presentation.packages.sprpjfa recoveredValue8 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
            com.spire.presentation.packages.sprtyo recoveredValue9 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue8)).spr_u2122__u00AE__uFEFF__u2014_();
            java.lang.Byte recoveredValue10 = java.lang.Byte.valueOf((byte)(arg1));
            java.lang.Object recoveredValue11 = ((com.spire.presentation.packages.sprtyo)(recoveredValue9)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.spridfa recoveredValue12 = (com.spire.presentation.packages.spridfa)(recoveredValue11);
            int[] recoveredValue13 = ((com.spire.presentation.packages.spridfa)(recoveredValue12)).spr_u232E__u2026__uFEFF__u2014_();
            int recoveredValue14 = recoveredValue13[arg2];
            this.spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue7), (int)(recoveredValue14));
            return;
         } else {
            int recoveredValue15 = (arg1 & 255);
            int recoveredValue16 = (16 + recoveredValue15);
            byte recoveredValue17 = (byte)(recoveredValue16);
            byte recoveredValue18 = recoveredValue17;
            com.spire.presentation.packages.sprpjfa recoveredValue19 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
            com.spire.presentation.packages.sprtyo recoveredValue20 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue19)).spr_u2122__u00AE__uFEFF__u2014_();
            java.lang.Byte recoveredValue21 = java.lang.Byte.valueOf((byte)(recoveredValue18));
            java.lang.Object recoveredValue22 = ((com.spire.presentation.packages.sprtyo)(recoveredValue20)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue21));
            com.spire.presentation.packages.spridfa recoveredValue23 = (com.spire.presentation.packages.spridfa)(recoveredValue22);
            int[] recoveredValue24 = ((com.spire.presentation.packages.spridfa)(recoveredValue23)).spr_u00AE__u2026__uFEFF__u2014_();
            int recoveredValue25 = recoveredValue24[arg2];
            com.spire.presentation.packages.sprpjfa recoveredValue26 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
            com.spire.presentation.packages.sprtyo recoveredValue27 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue26)).spr_u2122__u00AE__uFEFF__u2014_();
            java.lang.Byte recoveredValue28 = java.lang.Byte.valueOf((byte)(recoveredValue18));
            java.lang.Object recoveredValue29 = ((com.spire.presentation.packages.sprtyo)(recoveredValue27)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue28));
            com.spire.presentation.packages.spridfa recoveredValue30 = (com.spire.presentation.packages.spridfa)(recoveredValue29);
            int[] recoveredValue31 = ((com.spire.presentation.packages.spridfa)(recoveredValue30)).spr_u232E__u2026__uFEFF__u2014_();
            int recoveredValue32 = recoveredValue31[arg2];
            this.spr_u2507__u00B6__uFEFF__u2014_((int)(recoveredValue25), (int)(recoveredValue32));
            return;
         }
      } else {
         long[][] recoveredValue33 = this.spr_u2018_;
         int recoveredValue34 = (arg1 & 255);
         long[] recoveredValue35 = recoveredValue33[recoveredValue34];
         long recoveredValue36 = recoveredValue35[arg2];
         long recoveredValue37 = (recoveredValue36 + 1L);
         recoveredValue35[arg2] = recoveredValue37;
         return;
      }
   }

   private void spr_u2507__u00B6__uFEFF__u2014_(int arg0, int arg1) {
      if (!this.spr_u00B6_) {
         this.spr_u2533__u00A7__uFEFF__u2014_().spr_u2584__u00B6__uFEFF__u2014_().spr_u2507__u00B6__uFEFF__u2014_(arg0, arg1);
      }

   }

   private void spr_u2535__u00B6__uFEFF__u2014_(int arg0, int arg1) {
      if (!this.spr_u00B6_) {
         int var3;
         for(int var10000 = var3 = 0; var10000 < arg1; var10000 = var3) {
            int var10002 = arg0 + var3;
            ++var3;
            this.spr_u2507__u00B6__uFEFF__u2014_(this.spr_u2026_[var10002], 1);
         }

      }
   }

   private void spr_u222D__u00AE_() {
      boolean recoveredValue0 = this.spr_u00B6_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return;
      } else {
         com.spire.presentation.packages.sprpjfa recoveredValue1 = ((com.spire.presentation.packages.sprcafa)(this)).spr_u2533__u00A7__uFEFF__u2014_();
         com.spire.presentation.packages.sprsjfa recoveredValue2 = ((com.spire.presentation.packages.sprpjfa)(recoveredValue1)).spr_u2584__u00B6__uFEFF__u2014_();
         ((com.spire.presentation.packages.sprsjfa)(recoveredValue2)).spr_u222D__u00AE_();
         return;
      }
   }
}
