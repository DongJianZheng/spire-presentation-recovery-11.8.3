package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Vector;

public class sprgze {
   private byte[] spr_u00A7_;
   private boolean spr_u2046_;
   private sprkff[] spr_u2122_;
   private int spr_u2021_;
   private int spr_u2022_;
   private sprgf spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private spryf spr_u00B6_;
   private boolean spr_u201C_;
   private Vector spr_u2018_;
   private byte[][] spr_u2020_;
   private Vector[] spr_u2026_;
   private Vector spr_u203C_;
   private int[] spr_u201D_;
   private int spr_u2031_;

   public sprkff[] spr_u2520__u203B_/* $VF was: spr┠※ */() {
      return sprsye.spr_u2581__u222E_/* $VF was: spr▁∮ */(this.spr_u2122_);
   }

   public int[] spr_u244A__u2042_/* $VF was: spr⑊⁂ */() {
      int i;
      if (this.spr_u2018_ == null) {
         i = 0;
      } else {
         i = this.spr_u2018_.size();
      }

      int[] aint1 = new int[8 + this.spr_u2022_ + i];
      int k1 = 1;
      int[] aint = aint1;
      aint[0] = this.spr_u2022_;
      aint[1] = this.spr_u2019_;
      aint[2] = this.spr_u2021_;
      aint[3] = this.spr_u2031_;
      aint[4] = this.spr_u00A9_;
      sprgze sprgze;
      if (this.spr_u201C_) {
         sprgze = this;
         aint[5] = 1;
      } else {
         aint[5] = 0;
         sprgze = this;
      }

      if (sprgze.spr_u2046_) {
         aint[6] = 1;
         aint1 = aint;
      } else {
         aint[6] = 0;
         aint1 = aint;
      }

      aint1[7] = i;

      int j;
      for (int k = j = 0; k < this.spr_u2022_; k = j) {
         int j1 = 8 + j;
         k1 = this.spr_u201D_[j];
         j++;
         aint[j1] = k1;
      }

      for (int l = j = 0; l < i; l = j) {
         int i1 = 8 + this.spr_u2022_ + j;
         k1 = (Integer)this.spr_u203C_.elementAt(j);
         j++;
         aint[i1] = k1;
      }

      return aint;
   }

   public sprgze(int i, int j, spryf spryf) {
      this.spr_u2022_ = i;
      this.spr_u00B6_ = spryf;
      this.spr_u00AE_ = spryf.spr_u2500_/* $VF was: spr─ */();
      this.spr_u2019_ = this.spr_u00AE_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u2021_ = j;
      int[] aint = new int[i];
      boolean flag1 = true;
      this.spr_u201D_ = aint;
      this.spr_u2020_ = new byte[i][this.spr_u2019_];
      byte[] abyte = new byte[this.spr_u2019_];
      boolean flag2 = true;
      this.spr_u00A7_ = abyte;
      Vector[] avector1 = new Vector[this.spr_u2021_ - 1];
      boolean flag = true;
      this.spr_u2026_ = avector1;

      int k;
      for (int i1 = k = 0; i1 < j - 1; i1 = k) {
         Vector[] avector = this.spr_u2026_;
         int l = k;
         Vector vector = new Vector();
         k++;
         avector[l] = vector;
      }
   }

   public Vector[] spr_u25A8__u2042_/* $VF was: spr▨⁂ */() {
      return sprsye.spr_u254B__u2046_/* $VF was: spr╋⁆ */(this.spr_u2026_);
   }

   public byte[][] spr_u2526__u203B_/* $VF was: spr┦※ */() {
      return sprsye.spr_u2522__u201D_/* $VF was: spr┢” */(this.spr_u2020_);
   }

   public boolean spr_u2500__u203B_/* $VF was: spr─※ */() {
      return this.spr_u201C_;
   }

   public void spr_u322F__u20E0__u2042_/* $VF was: spr㈯⃠⁂ */(byte[] abyte, byte[] abyte1) {
      if (this.spr_u00A9_ < this.spr_u2022_ - this.spr_u2021_ && this.spr_u2031_ - 2 == this.spr_u201D_[0]) {
         this.spr_u2585__u2042_/* $VF was: spr▅⁂ */(abyte, this.spr_u00A9_);
         this.spr_u00A9_++;
         this.spr_u2031_ *= 2;
      }

      this.spr_u25A2__u2046_/* $VF was: spr▢⁆ */(abyte1);
   }

   public void spr_u25A2__u2046_(byte[] arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201C_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.io.PrintStream recoveredValue1 = java.lang.System.out;
         java.lang.String recoveredValue2 = "\u0004;?t=!3<p! 01 5'p2?&p\u0000\"15uq";
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprxll.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         ((java.io.PrintStream)(recoveredValue1)).print((java.lang.String)(recoveredValue3));
         return;
      }
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2046_;
      if (!((recoveredValue4 ? 1 : 0) != 0)) {
         java.io.PrintStream recoveredValue5 = java.lang.System.err;
         java.lang.String recoveredValue6 = "]AI_HcuxYmvo:bux:etene{`sv\u007fh;";
         java.lang.String recoveredValue7 = com.spire.presentation.packages.sprcgo.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
         ((java.io.PrintStream)(recoveredValue5)).println((java.lang.String)(recoveredValue7));
         return;
      }
      int[] recoveredValue8 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201D_;
      int recoveredValue9 = recoveredValue8[0];
      int recoveredValue10 = (recoveredValue9 + 1);
      recoveredValue8[0] = recoveredValue10;
      int[] recoveredValue11 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201D_;
      int recoveredValue12 = recoveredValue11[0];
      joinrecoveredValue13: {
if (recoveredValue12 != 1) {
         int[] recoveredValue14 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201D_;
         int recoveredValue15 = recoveredValue14[0];
         joinrecoveredValue16: {
   if (recoveredValue15 != 3) {
            
            break joinrecoveredValue16;
         } else {
            int recoveredValue18 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2022_;
            int recoveredValue19 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2021_;
            if (recoveredValue18 <= recoveredValue19) {
               
               break joinrecoveredValue16;
            } else {
               com.spire.presentation.packages.sprkff[] recoveredValue21 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2122_;
               com.spire.presentation.packages.sprkff recoveredValue22 = recoveredValue21[0];
               ((com.spire.presentation.packages.sprkff)(recoveredValue22)).spr_u2523__u203B_((byte[])(arg0));
               
               break joinrecoveredValue16;
            }
         }
         }
         
         break joinrecoveredValue13;
      } else {
         byte[][] recoveredValue25 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2020_;
         byte[] recoveredValue26 = recoveredValue25[0];
         int recoveredValue27 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2019_;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue26), (int)(0), (int)(recoveredValue27));
         
         break joinrecoveredValue13;
      }
      }
      int[] recoveredValue29 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201D_;
      int recoveredValue30 = recoveredValue29[0];
      int recoveredValue31 = (recoveredValue30 - 3);
      int recoveredValue32 = (recoveredValue31 % 2);
      joinrecoveredValue33: {
if (recoveredValue32 != 0) {
         
         break joinrecoveredValue33;
      } else {
         int[] recoveredValue35 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201D_;
         int recoveredValue36 = recoveredValue35[0];
         if (recoveredValue36 < 3) {
            
            break joinrecoveredValue33;
         } else {
            int recoveredValue38 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2022_;
            int recoveredValue39 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2021_;
            if (recoveredValue38 != recoveredValue39) {
               
               break joinrecoveredValue33;
            } else {
               java.util.Vector[] recoveredValue41 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2026_;
               java.util.Vector recoveredValue42 = recoveredValue41[0];
               ((java.util.Vector)(recoveredValue42)).insertElementAt((java.lang.Object)(arg0), (int)(0));
               
               break joinrecoveredValue33;
            }
         }
      }
      }
      int[] recoveredValue44 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201D_;
      int recoveredValue45 = recoveredValue44[0];
      if (!(recoveredValue45 != 0)) {
         java.util.Vector recoveredValue46 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2018_;
         ((java.util.Vector)(recoveredValue46)).addElement((java.lang.Object)(arg0));
         java.util.Vector recoveredValue47 = ((com.spire.presentation.packages.sprgze)(this)).spr_u203C_;
         java.lang.Integer recoveredValue48 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(0));
         ((java.util.Vector)(recoveredValue47)).addElement((java.lang.Object)(recoveredValue48));
         return;
      }
      int recoveredValue49 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2019_;
      byte[] recoveredValue50 = new byte[recoveredValue49];
      byte[] recoveredValue51 = recoveredValue50;
      int recoveredValue52 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2019_;
      int recoveredValue53 = (recoveredValue52 << 1);
      byte[] recoveredValue54 = new byte[recoveredValue53];
      byte[] recoveredValue55 = recoveredValue54;
      int recoveredValue56 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2019_;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue51), (int)(0), (int)(recoveredValue56));
      int recoveredValue57 = 0;
      byte[] recoveredValue58 = (byte[])(recoveredValue51);
      int recoveredValue59 = (int)(recoveredValue57);
      looprecoveredValue60: while (true) {
         byte[] recoveredValue61 = (byte[])(recoveredValue58);
         int recoveredValue62 = (int)(recoveredValue59);
         com.spire.presentation.packages.sprgze recoveredValue63 = (com.spire.presentation.packages.sprgze)(this);
         looprecoveredValue64: while (true) {
            java.util.Vector recoveredValue65 = ((com.spire.presentation.packages.sprgze)(recoveredValue63)).spr_u2018_;
            int recoveredValue66 = ((java.util.Vector)(recoveredValue65)).size();
            if (recoveredValue66 <= 0) {
               java.util.Vector recoveredValue67 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2018_;
               ((java.util.Vector)(recoveredValue67)).addElement((java.lang.Object)(recoveredValue61));
               java.util.Vector recoveredValue68 = ((com.spire.presentation.packages.sprgze)(this)).spr_u203C_;
               java.lang.Integer recoveredValue69 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue62));
               ((java.util.Vector)(recoveredValue68)).addElement((java.lang.Object)(recoveredValue69));
               int recoveredValue70 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2022_;
               joinrecoveredValue71: {
         if (recoveredValue62 != recoveredValue70) {
                  
                  break joinrecoveredValue71;
               } else {
                  ((com.spire.presentation.packages.sprgze)(this)).spr_u201C_ = ((1 & 1) != 0);
                  ((com.spire.presentation.packages.sprgze)(this)).spr_u2046_ = ((0 & 1) != 0);
                  java.util.Vector recoveredValue73 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2018_;
                  java.lang.Object recoveredValue74 = ((java.util.Vector)(recoveredValue73)).lastElement();
                  byte[] recoveredValue75 = (byte[])((java.lang.Object)(recoveredValue74));
                  byte[] recoveredValue76 = (byte[])((java.lang.Object)(recoveredValue75));
                  ((com.spire.presentation.packages.sprgze)(this)).spr_u00A7_ = recoveredValue76;
                  
                  break joinrecoveredValue71;
               }
               }
               return;
            } else {
               java.util.Vector recoveredValue78 = ((com.spire.presentation.packages.sprgze)(this)).spr_u203C_;
               java.lang.Object recoveredValue79 = ((java.util.Vector)(recoveredValue78)).lastElement();
               java.lang.Integer recoveredValue80 = (java.lang.Integer)((java.lang.Object)(recoveredValue79));
               int recoveredValue81 = ((java.lang.Integer)(recoveredValue80)).intValue();
               if (recoveredValue62 != recoveredValue81) {
                  java.util.Vector recoveredValue82 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2018_;
                  ((java.util.Vector)(recoveredValue82)).addElement((java.lang.Object)(recoveredValue61));
                  java.util.Vector recoveredValue83 = ((com.spire.presentation.packages.sprgze)(this)).spr_u203C_;
                  java.lang.Integer recoveredValue84 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue62));
                  ((java.util.Vector)(recoveredValue83)).addElement((java.lang.Object)(recoveredValue84));
                  int recoveredValue85 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2022_;
                  joinrecoveredValue86: {
            if (recoveredValue62 != recoveredValue85) {
                     
                     break joinrecoveredValue86;
                  } else {
                     ((com.spire.presentation.packages.sprgze)(this)).spr_u201C_ = ((1 & 1) != 0);
                     ((com.spire.presentation.packages.sprgze)(this)).spr_u2046_ = ((0 & 1) != 0);
                     java.util.Vector recoveredValue88 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2018_;
                     java.lang.Object recoveredValue89 = ((java.util.Vector)(recoveredValue88)).lastElement();
                     byte[] recoveredValue90 = (byte[])((java.lang.Object)(recoveredValue89));
                     byte[] recoveredValue91 = (byte[])((java.lang.Object)(recoveredValue90));
                     ((com.spire.presentation.packages.sprgze)(this)).spr_u00A7_ = recoveredValue91;
                     
                     break joinrecoveredValue86;
                  }
                  }
                  return;
               } else {
                  java.util.Vector recoveredValue93 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2018_;
                  java.lang.Object recoveredValue94 = ((java.util.Vector)(recoveredValue93)).lastElement();
                  int recoveredValue95 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2019_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue94), (int)(0), (java.lang.Object)(recoveredValue55), (int)(0), (int)(recoveredValue95));
                  java.util.Vector recoveredValue96 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2018_;
                  java.util.Vector recoveredValue97 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2018_;
                  int recoveredValue98 = ((java.util.Vector)(recoveredValue97)).size();
                  int recoveredValue99 = (recoveredValue98 - 1);
                  ((java.util.Vector)(recoveredValue96)).removeElementAt((int)(recoveredValue99));
                  java.util.Vector recoveredValue100 = ((com.spire.presentation.packages.sprgze)(this)).spr_u203C_;
                  java.util.Vector recoveredValue101 = ((com.spire.presentation.packages.sprgze)(this)).spr_u203C_;
                  int recoveredValue102 = ((java.util.Vector)(recoveredValue101)).size();
                  int recoveredValue103 = (recoveredValue102 - 1);
                  ((java.util.Vector)(recoveredValue100)).removeElementAt((int)(recoveredValue103));
                  int recoveredValue104 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2019_;
                  int recoveredValue105 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2019_;
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue61), (int)(0), (java.lang.Object)(recoveredValue55), (int)(recoveredValue104), (int)(recoveredValue105));
                  com.spire.presentation.packages.sprgf recoveredValue106 = ((com.spire.presentation.packages.sprgze)(this)).spr_u00AE_;
                  int recoveredValue107 = recoveredValue55.length;
                  ((com.spire.presentation.packages.sprgf)(recoveredValue106)).spr_u2449_((byte[])(recoveredValue55), (int)(0), (int)(recoveredValue107));
                  com.spire.presentation.packages.sprgf recoveredValue108 = ((com.spire.presentation.packages.sprgze)(this)).spr_u00AE_;
                  int recoveredValue109 = ((com.spire.presentation.packages.sprgf)(recoveredValue108)).spr_u2522__uFEFF__u2014_();
                  byte[] recoveredValue110 = new byte[recoveredValue109];
                  byte[] recoveredValue111 = recoveredValue110;
                  com.spire.presentation.packages.sprgf recoveredValue112 = ((com.spire.presentation.packages.sprgze)(this)).spr_u00AE_;
                  int recoveredValue113 = recoveredValue62 + (1);
                  int recoveredValue114 = ((com.spire.presentation.packages.sprgf)(recoveredValue112)).spr_u257E_((byte[])(recoveredValue111), (int)(0));
                  int recoveredValue115 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2022_;
                  if (recoveredValue113 >= recoveredValue115) {
                     byte[] recoveredValue116 = (byte[])(recoveredValue111);
                     int recoveredValue117 = (int)(recoveredValue113);
                     recoveredValue58 = recoveredValue116;
                     recoveredValue59 = recoveredValue117;
                     continue looprecoveredValue60;
                  } else {
                     int[] recoveredValue118 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201D_;
                     int recoveredValue119 = recoveredValue118[recoveredValue113];
                     int recoveredValue120 = (recoveredValue119 + 1);
                     recoveredValue118[recoveredValue113] = recoveredValue120;
                     int[] recoveredValue121 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201D_;
                     int recoveredValue122 = recoveredValue121[recoveredValue113];
                     joinrecoveredValue123: {
               if (recoveredValue122 != 1) {
                        
                        break joinrecoveredValue123;
                     } else {
                        byte[][] recoveredValue125 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2020_;
                        byte[] recoveredValue126 = recoveredValue125[recoveredValue113];
                        int recoveredValue127 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2019_;
                        java.lang.System.arraycopy((java.lang.Object)(recoveredValue111), (int)(0), (java.lang.Object)(recoveredValue126), (int)(0), (int)(recoveredValue127));
                        
                        break joinrecoveredValue123;
                     }
                     }
                     int recoveredValue129 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2022_;
                     int recoveredValue130 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2021_;
                     int recoveredValue131 = (recoveredValue129 - recoveredValue130);
                     if (recoveredValue113 < recoveredValue131) {
                        int[] recoveredValue132 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201D_;
                        int recoveredValue133 = recoveredValue132[recoveredValue113];
                        if (recoveredValue133 != 3) {
                           byte[] recoveredValue134 = (byte[])(recoveredValue111);
                           int recoveredValue135 = (int)(recoveredValue113);
                           recoveredValue58 = recoveredValue134;
                           recoveredValue59 = recoveredValue135;
                           continue looprecoveredValue60;
                        } else {
                           com.spire.presentation.packages.sprkff[] recoveredValue136 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2122_;
                           com.spire.presentation.packages.sprkff recoveredValue137 = recoveredValue136[recoveredValue113];
                           ((com.spire.presentation.packages.sprkff)(recoveredValue137)).spr_u2523__u203B_((byte[])(recoveredValue111));
                           byte[] recoveredValue138 = (byte[])(recoveredValue111);
                           int recoveredValue139 = (int)(recoveredValue113);
                           com.spire.presentation.packages.sprgze recoveredValue140 = (com.spire.presentation.packages.sprgze)(this);
                           recoveredValue61 = recoveredValue138;
                           recoveredValue62 = recoveredValue139;
                           recoveredValue63 = recoveredValue140;
                           continue looprecoveredValue64;
                        }
                     } else {
                        joinrecoveredValue141: {
                  if (recoveredValue113 != 0) {
                           
                           break joinrecoveredValue141;
                        } else {
                           java.io.PrintStream recoveredValue143 = java.lang.System.out;
                           java.lang.String recoveredValue144 = "\u001d\uffa9\uffad\uffa9\u0000";
                           java.lang.String recoveredValue145 = com.spire.presentation.packages.sprxll.spr_u2156__u201C_((java.lang.String)(recoveredValue144));
                           ((java.io.PrintStream)(recoveredValue143)).println((java.lang.String)(recoveredValue145));
                           
                           break joinrecoveredValue141;
                        }
                        }
                        int[] recoveredValue147 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201D_;
                        int recoveredValue148 = recoveredValue147[recoveredValue113];
                        int recoveredValue149 = (recoveredValue148 - 3);
                        int recoveredValue150 = (recoveredValue149 % 2);
                        if (recoveredValue150 != 0) {
                           byte[] recoveredValue151 = (byte[])(recoveredValue111);
                           int recoveredValue152 = (int)(recoveredValue113);
                           recoveredValue58 = recoveredValue151;
                           recoveredValue59 = recoveredValue152;
                           continue looprecoveredValue60;
                        } else {
                           int[] recoveredValue153 = ((com.spire.presentation.packages.sprgze)(this)).spr_u201D_;
                           int recoveredValue154 = recoveredValue153[recoveredValue113];
                           if (recoveredValue154 < 3) {
                              byte[] recoveredValue155 = (byte[])(recoveredValue111);
                              int recoveredValue156 = (int)(recoveredValue113);
                              recoveredValue58 = recoveredValue155;
                              recoveredValue59 = recoveredValue156;
                              continue looprecoveredValue60;
                           } else {
                              java.util.Vector[] recoveredValue157 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2026_;
                              int recoveredValue158 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2022_;
                              int recoveredValue159 = ((com.spire.presentation.packages.sprgze)(this)).spr_u2021_;
                              int recoveredValue160 = (recoveredValue158 - recoveredValue159);
                              int recoveredValue161 = (recoveredValue113 - recoveredValue160);
                              java.util.Vector recoveredValue162 = recoveredValue157[recoveredValue161];
                              ((java.util.Vector)(recoveredValue162)).insertElementAt((java.lang.Object)(recoveredValue111), (int)(0));
                              byte[] recoveredValue163 = (byte[])(recoveredValue111);
                              int recoveredValue164 = (int)(recoveredValue113);
                              com.spire.presentation.packages.sprgze recoveredValue165 = (com.spire.presentation.packages.sprgze)(this);
                              recoveredValue61 = recoveredValue163;
                              recoveredValue62 = recoveredValue164;
                              recoveredValue63 = recoveredValue165;
                              continue looprecoveredValue64;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public String toString() {
      String s = "";
      int i;
      if (this.spr_u2018_ == null) {
         i = 0;
      } else {
         i = this.spr_u2018_.size();
      }

      int j;
      for (int l = j = 0; l < 8 + this.spr_u2022_ + i; l = j) {
         StringBuilder stringbuilder = new StringBuilder().insert(0, s).append(this.spr_u244A__u2042_/* $VF was: spr⑊⁂ */()[j]);
         j++;
         s = stringbuilder.append(" ").toString();
      }

      for (int k = j = 0; k < 1 + this.spr_u2022_ + i; k = j) {
         StringBuilder stringbuilder1 = new StringBuilder()
            .insert(0, s)
            .append(new String(sprfqe.spr_u251C__u201D_/* $VF was: spr├” */(this.spr_u2013__u203B_/* $VF was: spr–※ */()[j])));
         j++;
         s = stringbuilder1.append(" ").toString();
      }

      return new StringBuilder().insert(0, s).append("  ").append(this.spr_u00B6_.spr_u2500_/* $VF was: spr─ */().spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()).toString();
   }

   public void spr_u232E__u203B_/* $VF was: spr⌮※ */(Vector vector) {
      sprkff[] asprkff1 = new sprkff[this.spr_u2022_ - this.spr_u2021_];
      boolean flag = true;
      this.spr_u2122_ = asprkff1;

      int i;
      for (int k1 = i = 0; k1 < this.spr_u2022_ - this.spr_u2021_; k1 = i) {
         sprkff[] asprkff = this.spr_u2122_;
         int i1 = i;
         sprkff sprkff = new sprkff(vector, i, this.spr_u00B6_.spr_u2500_/* $VF was: spr─ */());
         i++;
         asprkff[i1] = sprkff;
      }

      int[] aint = new int[this.spr_u2022_];
      boolean flag1 = true;
      this.spr_u201D_ = aint;
      this.spr_u2020_ = new byte[this.spr_u2022_][this.spr_u2019_];
      int k = 0;
      byte[] abyte = new byte[this.spr_u2019_];
      boolean flag2 = true;
      this.spr_u00A7_ = abyte;
      this.spr_u2018_ = new Vector();
      this.spr_u203C_ = new Vector();
      this.spr_u2046_ = true;
      this.spr_u201C_ = false;

      for (int j = 0; k < this.spr_u2022_; k = j) {
         this.spr_u201D_[j++] = -1;
      }

      Vector[] avector1 = new Vector[this.spr_u2021_ - 1];
      flag = true;
      this.spr_u2026_ = avector1;

      for (int l = i = 0; l < this.spr_u2021_ - 1; l = i) {
         Vector[] avector = this.spr_u2026_;
         int j1 = i;
         Vector vector1 = new Vector();
         i++;
         avector[j1] = vector1;
      }

      this.spr_u2031_ = 3;
      this.spr_u00A9_ = 0;
   }

   public Vector spr_u2550__u2042_/* $VF was: spr═⁂ */() {
      Vector vector = new Vector();
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2018_.elements();

      while (enumeration1.hasMoreElements()) {
         enumeration1 = enumeration;
         vector.addElement(enumeration.nextElement());
      }

      return vector;
   }

   public boolean spr_u222F__u203B_/* $VF was: spr∯※ */() {
      return this.spr_u2046_;
   }

   public byte[][] spr_u2013__u203B_/* $VF was: spr–※ */() {
      int i;
      if (this.spr_u2018_ == null) {
         i = 0;
      } else {
         i = this.spr_u2018_.size();
      }

      byte[][] abyte;
      byte[][] abyte2 = abyte = new byte[1 + this.spr_u2022_ + i][64];
      int k1 = 0;
      abyte2[0] = this.spr_u00A7_;

      for (int j = 0; k1 < this.spr_u2022_; k1 = j) {
         int i1 = 1 + j;
         byte[] abyte3 = this.spr_u2020_[j];
         j++;
         abyte[i1] = abyte3;
      }

      int k;
      for (int l = k = 0; l < i; l = k) {
         int j1 = 1 + this.spr_u2022_ + k;
         byte[] abyte1 = (byte[])this.spr_u2018_.elementAt(k);
         k++;
         abyte[j1] = abyte1;
      }

      return abyte;
   }

   public void spr_u2585__u2042_/* $VF was: spr▅⁂ */(byte[] abyte, int i) {
      this.spr_u2122_[i].spr_u2553__u203B_/* $VF was: spr╓※ */(abyte);
   }

   public byte[] spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u00A7_);
   }
}
